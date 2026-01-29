package com.neon.tech

import javax.sql.DataSource
import jakarta.ws.rs.GET
import jakarta.ws.rs.Path
import jakarta.ws.rs.Produces
import jakarta.ws.rs.core.MediaType

@Path("/postgres")
class PostgresResource(
    private val dataSource: DataSource
) {
    @GET
    @Path("/version")
    @Produces(MediaType.TEXT_PLAIN)
    fun getVersion(): String {
        return dataSource.connection.use { conn ->
            val metaData = conn.metaData
            "${metaData.databaseProductName} ${metaData.databaseProductVersion}"
        }
    }
}