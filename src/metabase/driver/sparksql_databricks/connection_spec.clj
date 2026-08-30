(ns metabase.driver.sparksql_databricks.connection_spec
  (:require [metabase.driver.sql_jdbc :as sql-jdbc]))

(defmethod sql-jdbc/connection-details->spec :sparksql-databricks [details]
  (sql-jdbc/default-connection-spec details))
