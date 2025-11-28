package com.sistrans.repository;

import com.sistrans.dto.Rfc1HistorialDTO;
import com.sistrans.dto.Rfc2TopConductorDTO;
import com.sistrans.dto.Rfc3GananciasVehiculoDTO;
import com.sistrans.dto.Rfc4UsoServicioDTO;
import com.sistrans.entity.Usuario;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.aggregation.Aggregation;
import org.springframework.data.mongodb.core.aggregation.AggregationResults;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

import static org.springframework.data.mongodb.core.aggregation.Aggregation.*;

@Repository
public class RfcRepository {

        @Autowired
        private MongoTemplate mongoTemplate;

        public List<Rfc1HistorialDTO> rfc1Historial(String cedula, Integer limite) {

                Long cedulaLong = Long.parseLong(cedula);

                Aggregation aggregation = newAggregation(
                                match(Criteria.where("cedulaConductor").is(cedulaLong)),
                                sort(Sort.Direction.DESC, "fechaHoraInicio"),
                                limite != null && limite > 0 ? limit(limite) : skip(0),
                                lookup("usuarios", "cedulaConductor", "cedula", "conductorInfo"),
                                unwind("conductorInfo"),
                                project()
                                                .and("_id").as("idServicio")
                                                .and("fechaHoraInicio").as("fechaInicio")
                                                .and("fechaHoraFin").as("fechaFin")
                                                .and("costoTotal").as("costoTotal")
                                                .and("tipo").as("tipoServicio")
                                                .and("puntoPartida.direccion").as("puntoPartida")
                                                .and("conductorInfo.nombre").as("nombreConductor")
                                                .and("placaVehiculo").as("placaVehiculo"));

                AggregationResults<Rfc1HistorialDTO> results = mongoTemplate.aggregate(aggregation, "servicios",
                                Rfc1HistorialDTO.class);
                return results.getMappedResults();
        }

        // RFC2 - Top Conductores
        public List<Rfc2TopConductorDTO> rfc2TopConductores(Integer limite) {
                Aggregation aggregation = newAggregation(
                                group("cedulaConductor").count().as("totalServiciosPrestados"),
                                sort(Sort.Direction.DESC, "totalServiciosPrestados"),
                                limite != null && limite > 0 ? limit(limite) : skip(0),
                                lookup("usuarios", "_id", "cedula", "conductorInfo"),
                                unwind("conductorInfo"),
                                project()
                                                .and("_id").as("cedula")
                                                .and("conductorInfo.nombre").as("nombre")
                                                .and("conductorInfo.correo").as("correo")
                                                .and("totalServiciosPrestados").as("totalServiciosPrestados"));

                AggregationResults<Rfc2TopConductorDTO> results = mongoTemplate.aggregate(aggregation, "servicios",
                                Rfc2TopConductorDTO.class);
                return results.getMappedResults();
        }

        // RFC3 - Ganancias por Conductor
        public List<Rfc3GananciasVehiculoDTO> rfc3GananciasPorConductor(String cedulaConductor) {
                Long cedulaLong = Long.parseLong(cedulaConductor);

                Aggregation aggregation = newAggregation(
                                match(Criteria.where("cedulaConductor").is(cedulaLong)),
                                project("placaVehiculo", "tipo", "costoTotal")
                                                .andExpression("costoTotal * 0.60").as("ganancia"),
                                group("placaVehiculo", "tipo").sum("ganancia").as("gananciaTotal"),
                                sort(Sort.Direction.DESC, "gananciaTotal"),
                                project()
                                                .and("_id.placaVehiculo").as("placaVehiculo")
                                                .and("_id.tipo").as("tipoServicio")
                                                .and("gananciaTotal").as("gananciaTotal"));

                AggregationResults<Rfc3GananciasVehiculoDTO> results = mongoTemplate.aggregate(aggregation, "servicios",
                                Rfc3GananciasVehiculoDTO.class);
                return results.getMappedResults();
        }

        // RFC4 - Uso de Servicios (Now RFC3 per user request)
        public List<Rfc4UsoServicioDTO> rfc4UsoServicios(LocalDateTime desde, LocalDateTime hasta, String ciudad) {
                Criteria criteria = new Criteria();
                if (desde != null && hasta != null) {
                        criteria = Criteria.where("fechaHoraInicio").gte(desde).lte(hasta);
                }

                if (ciudad != null && !ciudad.isEmpty()) {
                        criteria.and("puntoPartida.ciudad").is(ciudad);
                }

                Aggregation aggregation = newAggregation(
                                match(criteria),
                                facet()
                                                .and(count().as("total")).as("totalCount")
                                                .and(group("tipo", "nivelTransporte").count().as("numeroViajes"))
                                                .as("groupedCounts"),
                                unwind("groupedCounts"),
                                unwind("totalCount"),
                                project()
                                                .and("groupedCounts._id.tipo").as("tipo")
                                                .and("groupedCounts._id.nivelTransporte").as("nivelTransporte")
                                                .and("groupedCounts.numeroViajes").as("numeroDeViajes")
                                                .andExpression("(groupedCounts.numeroViajes * 100.0) / totalCount.total")
                                                .as("porcentajeDelTotal"),
                                sort(Sort.Direction.DESC, "numeroDeViajes"));

                AggregationResults<Rfc4UsoServicioDTO> results = mongoTemplate.aggregate(aggregation, "servicios",
                                Rfc4UsoServicioDTO.class);
                return results.getMappedResults();
        }
}
