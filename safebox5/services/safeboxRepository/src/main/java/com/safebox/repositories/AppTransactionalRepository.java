package com.safebox.repositories;

import java.sql.Connection;

import javax.naming.InitialContext;
import javax.sql.DataSource;

import com.jsqlbuilder.model.ModelAbstract;
import com.jsqlbuilder.repositories.AbstractTransactionalRepository;
import com.safebox.repositories.conn.ApplicationResource;

public abstract class AppTransactionalRepository<T extends ModelAbstract<T>> extends AbstractTransactionalRepository<T> {

	@Override
	protected Connection getNewConnection() throws Exception {
		InitialContext ctx = new InitialContext();
		DataSource ds = (DataSource) ctx.lookup(ApplicationResource.CONNECTION_RESOURCE);
		Connection connection = ds.getConnection();		
		setAutoCommit(connection, false);
		return connection;
	}
	
	public void setAutoCommit(final Connection conn, final boolean value) {
		try {
			if(conn.getAutoCommit() != value) {
				conn.setAutoCommit(value);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
