package com.qrkj.tools;

public class JsConfig {

	/*
	 * sql数据库驱动
	 */
	public static String webServerCfn = "com.microsoft.sqlserver.jdbc.SQLServerDriver";
	/**
	 * 站点过磅数据保存库 path:站点IP;serverPort:该公司数据库端口号;serverName:该公司数据库名称
	 */
	public static String webFrpServerUrl = "jdbc:sqlserver://{path}:{serverPort};databaseName={serverName}";

	/**
	 * oracle数据库驱动
	 */
	public static String webOracleServerCfn = "oracle.jdbc.driver.OracleDriver";

	/**
	 * oracle数据库连接地址
	 */
	public static String webOracleFrpServerUrl = "jdbc:oracle:thin:@{serverPath}:{serverPort}{serverName}";

}
