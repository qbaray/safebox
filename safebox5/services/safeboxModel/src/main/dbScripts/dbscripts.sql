CREATE TABLE ejb__timer__tbl (
  CREATIONTIMERAW bigint NOT NULL,
  BLOB bytea,
  TIMERID varchar(255) NOT NULL,
  CONTAINERID bigint NOT NULL,
  OWNERID varchar(255) DEFAULT NULL,
  STATE int NOT NULL,
  PKHASHCODE int NOT NULL,
  INTERVALDURATION bigint NOT NULL,
  INITIALEXPIRATIONRAW bigint NOT NULL,
  LASTEXPIRATIONRAW bigint NOT NULL,
  SCHEDULE varchar(255) DEFAULT NULL,
  APPLICATIONID bigint NOT NULL,
  PRIMARY KEY (TIMERID));

CREATE TABLE seq_id (
  id varchar(30) NOT NULL,
  char1 varchar(1) DEFAULT NULL,
  char2 varchar(1) DEFAULT NULL,
  num_part bigint NOT NULL,
  id_qualifier varchar(3),
  PRIMARY KEY (id)
);

CREATE TABLE audit_insert (
  id VARCHAR(30) NOT NULL,
  record_id VARCHAR(30) NOT NULL,
  inserted_by VARCHAR(90) NOT NULL,
  date_time timestamp NOT NULL,
  table_name VARCHAR(30) NOT NULL,
  PRIMARY KEY (id)
);

CREATE UNIQUE INDEX recd_unique
ON audit_insert(record_id,table_name);

CREATE TABLE audit_master (
  id VARCHAR(30) NOT NULL,
  table_name VARCHAR(30) NOT NULL,
  field_id VARCHAR(30) NOT NULL,
  field_name VARCHAR(30) NOT NULL,
  old_value VARCHAR(299) DEFAULT NULL,
  new_value VARCHAR(299) DEFAULT NULL,
  date_time timestamp NOT NULL,
  modified_by VARCHAR(30) NOT NULL,
  trans_type CHAR(1) DEFAULT NULL,
  PRIMARY KEY (id)
);

CREATE TABLE users (
  id varchar(30) NOT NULL,
  user_name varchar(60) NOT NULL,
  user_password varchar(60) NOT NULL,
  first_name varchar(60) NOT NULL,
  last_name varchar(60) NOT NULL,
  reg_date timestamp NOT NULL,	
  email varchar(80) NOT NULL,
  PRIMARY KEY (id)
);

CREATE UNIQUE INDEX idx_user_name
ON users(user_name);

CREATE UNIQUE INDEX idx_user_email
ON users(email);


alter table users
add column user_token varchar(80);

alter table users
add column user_token_expiry timestamp;