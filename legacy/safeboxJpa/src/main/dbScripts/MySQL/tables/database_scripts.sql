CREATE TABLE `ejb__timer__tbl` (
  `CREATIONTIMERAW` bigint(20) NOT NULL,
  `BLOB` blob,
  `TIMERID` varchar(255) NOT NULL,
  `CONTAINERID` bigint(20) NOT NULL,
  `OWNERID` varchar(255) DEFAULT NULL,
  `STATE` int(11) NOT NULL,
  `PKHASHCODE` int(11) NOT NULL,
  `INTERVALDURATION` bigint(20) NOT NULL,
  `INITIALEXPIRATIONRAW` bigint(20) NOT NULL,
  `LASTEXPIRATIONRAW` bigint(20) NOT NULL,
  `SCHEDULE` varchar(255) DEFAULT NULL,
  `APPLICATIONID` bigint(20) NOT NULL,
  PRIMARY KEY (`TIMERID`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;


CREATE TABLE `persons` (
  `id` varchar(30) NOT NULL,
  `firstname` varchar(60) DEFAULT NULL,
  `lastname` varchar(60) DEFAULT NULL,
  `dob` date DEFAULT NULL,
  `email` varchar(60) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

CREATE TABLE `users` (
  `id` varchar(30) NOT NULL,
  `cuser` varchar(60) DEFAULT NULL,
  `cpass` varchar(60) DEFAULT NULL,
  `reg_date` date DEFAULT NULL,
  `active` char(1) DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `unique_user` (`cuser`),
  CONSTRAINT `USER_PERSON` FOREIGN KEY (`id`) REFERENCES `persons` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

CREATE TABLE `audit` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `table_name` varchar(30) DEFAULT NULL,
  `field_id` varchar(30) DEFAULT NULL,
  `field_name` varchar(30) DEFAULT NULL,
  `old_value` varchar(30) DEFAULT NULL,
  `new_value` varchar(30) DEFAULT NULL,
  `date_time` datetime DEFAULT NULL,
  `modified_by` varchar(30) DEFAULT NULL,
  `trans_type` char(1) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=12 DEFAULT CHARSET=latin1;

CREATE TABLE `audit_insert` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `record_id` varchar(30) NOT NULL,
  `inserted_by` varchar(90) DEFAULT NULL,
  `date_time` datetime DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `recd_unique` (`record_id`)
) ENGINE=InnoDB AUTO_INCREMENT=16 DEFAULT CHARSET=latin1;

CREATE TABLE `logged_in_audit` (
  `conn_id` int(11) DEFAULT NULL,
  `user_id` varchar(30) DEFAULT NULL,
  UNIQUE KEY `conn_user` (`conn_id`,`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

CREATE TABLE `logged_in_history` (
  `user_id` varchar(30) NOT NULL,
  `last_login_date` datetime DEFAULT NULL,
  PRIMARY KEY (`user_id`),
  CONSTRAINT `fk_user_login_hist` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

CREATE TABLE `recents` (
  `id` varchar(30) NOT NULL,
  `access_key` varchar(30) DEFAULT NULL,
  `class_name` varchar(60) DEFAULT NULL,
  `description` varchar(60) DEFAULT NULL,
  `type` varchar(10) DEFAULT NULL,
  `user_id` varchar(30) DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `KEY_USER` (`user_id`,`class_name`),
  CONSTRAINT `FGK_USER` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

CREATE TABLE `acctypes` (
  `id` varchar(30) NOT NULL,
  `acctype` varchar(60) NOT NULL,
  `user_id` varchar(30) NOT NULL,
  `isdeleted` varchar(1) DEFAULT 'N',
  `haslimit` varchar(1) DEFAULT 'N',
  PRIMARY KEY (`id`),
  UNIQUE KEY `acc_user` (`acctype`,`user_id`),
  KEY `fk01` (`user_id`),
  CONSTRAINT `fk01` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

CREATE TABLE `accounts` (
  `id` varchar(30) NOT NULL,
  `name` varchar(60) NOT NULL,
  `acctype` varchar(60) NOT NULL,
  `acclimit` double DEFAULT NULL,
  `user_id` varchar(30) NOT NULL,
  `balance` double DEFAULT NULL,
  `isdeleted` varchar(1) DEFAULT 'N',
  `floor_balance` double DEFAULT '0',
  `round_up` varchar(1) DEFAULT 'Y',
  PRIMARY KEY (`id`),
  UNIQUE KEY `unique_name_user` (`name`,`user_id`),
  KEY `fk_user` (`user_id`),
  CONSTRAINT `fk_user` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

CREATE TABLE `balance` (
  `id` varchar(30) NOT NULL,
  `amount` double DEFAULT NULL,
  `description` varchar(199) DEFAULT NULL,
  `account_id` varchar(30) DEFAULT NULL,
  `user_id` varchar(30) DEFAULT NULL,
  `transaction_date` datetime DEFAULT NULL,
  `balance` double DEFAULT NULL,
  `floor_balance` double DEFAULT NULL,
  `rounded_amount` double DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `fk001` (`account_id`),
  CONSTRAINT `fk001` FOREIGN KEY (`account_id`) REFERENCES `accounts` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

CREATE TABLE `bill_setup` (
  `id` varchar(30) NOT NULL,
  `bill_desc` varchar(60) DEFAULT NULL,
  `amount` double DEFAULT NULL,
  `next_due_date` date DEFAULT NULL,
  `frequency` varchar(11) DEFAULT NULL,
  `user_id` varchar(30) DEFAULT NULL,
  `day1` int(11) DEFAULT NULL,
  `day2` int(11) DEFAULT NULL,
  `balance` double DEFAULT NULL,
  `linked_to_account` varchar(30) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `fgk_user1` (`user_id`),
  CONSTRAINT `fgk_user1` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;


CREATE TABLE `bill_pay_history` (
  `id` varchar(30) NOT NULL,
  `bill_id` varchar(30) DEFAULT NULL,
  `bill_desc` varchar(60) DEFAULT NULL,
  `amount_paid` double DEFAULT NULL,
  `date_paid` date DEFAULT NULL,
  `due_date` date DEFAULT NULL,
  `balance` double DEFAULT NULL,
  `user_id` varchar(30) DEFAULT NULL,
  `other_fees` double DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `fgk_user_id` (`user_id`),
  CONSTRAINT `fgk_trans` FOREIGN KEY (`id`) REFERENCES `balance` (`id`),
  CONSTRAINT `fgk_user_id` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

alter table balance
add column conf_number varchar(80)
default NULL;

alter table balance
add column trans_notes varchar(299)
default NULL;

CREATE TABLE `bill_detail` (
  `id` varchar(30) NOT NULL,
  `bill_id` varchar(30) NOT NULL,
  `detail_name` varchar(60) NOT NULL,
  `detail_value` varchar(80) NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `IDX_DETAIL_NAME` (`bill_id`,`detail_name`),
  CONSTRAINT `FKG_BILL` FOREIGN KEY (`bill_id`) REFERENCES `bill_setup` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;


ALTER TABLE balance ADD COLUMN voided VARCHAR(1);

ALTER TABLE balance ADD COLUMN void_trans_id VARCHAR(30);

ALTER TABLE accounts DROP COLUMN balance;

ALTER TABLE users ADD COLUMN pattern_login VARCHAR(30);

CREATE UNIQUE INDEX idx_pattern_login
ON users(pattern_login);

ALTER TABLE users ADD COLUMN reset_passcode VARCHAR(1);

ALTER TABLE audit_insert ADD COLUMN table_name VARCHAR(30);

CREATE TABLE `audit_log` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `log_msg` varchar(199) DEFAULT NULL,
  `msg_type` varchar(1) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=latin1;

ALTER TABLE audit_log ADD COLUMN date_time DATETIME;

CREATE TABLE `base_trans_categories` (
  `id` varchar(30) NOT NULL,
  `category` varchar(60) NOT NULL,
  `is_system` char(1) DEFAULT NULL,
  `in_out` VARCHAR(4),
  PRIMARY KEY (`id`),
  UNIQUE KEY `idx_caregory` (`category`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

CREATE TABLE `trans_categories` (
  `id` varchar(60) NOT NULL,
  `category` varchar(60) NOT NULL,
  `base_id` varchar(30) DEFAULT NULL,
  `is_system` char(1) DEFAULT NULL,
  `user_id` varchar(30) NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `idx_categ_user` (`category`,`user_id`),
  KEY `fgk_user_categ` (`user_id`),
  CONSTRAINT `fgk_user_categ` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

CREATE TABLE `trans_descriptions` (
  `id` varchar(60) NOT NULL,
  `description` varchar(199) NOT NULL,
  `category_id` varchar(30) NOT NULL,
  `is_system` char(1) DEFAULT NULL,
  `user_id` VARCHAR(30) DEFAULT NULL,
  `in_out` char(1) DEFAULT NULL,
  `bill_id` VARCHAR(30) DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `idx_category_desc` (`description`,`category_id`),
  KEY `fgk_desc_categ` (`category_id`),
  CONSTRAINT `fgk_desc_categ` FOREIGN KEY (`category_id`) REFERENCES `trans_categories` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

INSERT INTO base_trans_categories(id,category,is_system, in_out)
VALUES('BILL','Billings','Y', 'OUT');
INSERT INTO base_trans_categories(id,category,is_system, in_out)
VALUES('VOID','Voided Transactions','Y', 'OUT');
INSERT INTO base_trans_categories(id,category,is_system, in_out)
VALUES('MARKET','Market','N', 'OUT');
INSERT INTO base_trans_categories(id,category,is_system, in_out)
VALUES('FUEL','Car Fuel','N', 'OUT');
INSERT INTO base_trans_categories(id,category,is_system, in_out)
VALUES('SHOP','Shopping','N', 'OUT');
INSERT INTO base_trans_categories(id,category,is_system, in_out)
VALUES('OTHERS','Others','N', 'BOTH');

INSERT INTO persons (id, firstname, lastname, dob,email)
VALUES('INTERFACE','INTERFACE',NULL,NULL,NULL);

INSERT INTO users(id, cuser,cpass,reg_date,active,pattern_login,reset_passcode)
VALUES('INTERFACE','INTERFACE','231',DATE(NOW()),'Y',NULL,'N');

COMMIT;

ALTER TABLE trans_descriptions ADD COLUMN is_deleted CHAR(1) DEFAULT 'N';

ALTER TABLE bill_setup ADD COLUMN is_deleted CHAR(1) DEFAULT 'N';

DROP INDEX recd_unique ON audit_insert;

CREATE UNIQUE INDEX recd_unique
ON audit_insert(record_id, table_name);

CREATE UNIQUE INDEX idx_desc_user
ON bill_setup(bill_desc, user_id);

ALTER TABLE balance
ADD CONSTRAINT 
FOREIGN KEY fgk_desc (description)
REFERENCES trans_descriptions(id);

ALTER TABLE trans_categories ADD COLUMN in_out VARCHAR(1) DEFAULT 'B';

ALTER TABLE trans_categories ADD COLUMN is_deleted VARCHAR(1) DEFAULT 'N';

ALTER TABLE balance ADD COLUMN reason VARCHAR(199);

ALTER TABLE persons ADD COLUMN dtype VARCHAR(1);

UPDATE persons SET dtype = 'C';
COMMIT;

CREATE TABLE `seq_id` (
  `id` varchar(30) NOT NULL,
  `char1` varchar(1) DEFAULT NULL,
  `char2` varchar(1) DEFAULT NULL,
  `num_part` bigint(11) NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

ALTER TABLE audit MODIFY COLUMN old_value VARCHAR(299);

ALTER TABLE audit MODIFY COLUMN new_value VARCHAR(299);

ALTER TABLE accounts DROP FOREIGN KEY fk_user;

ALTER TABLE accounts
DROP INDEX unique_name_user;

ALTER TABLE accounts
DROP COLUMN user_id;

ALTER TABLE accounts 
ADD CONSTRAINT 
FOREIGN KEY fk_acc_type(acctype)
REFERENCES acctypes(id);

ALTER TABLE logged_in_audit
ADD CONSTRAINT
FOREIGN KEY fk_logged_user (user_id)
REFERENCES users(id);

ALTER TABLE audit_insert MODIFY COLUMN id VARCHAR(30);

CREATE TABLE audit_master AS (SELECT * FROM audit);

DROP TABLE audit;

ALTER TABLE audit_master MODIFY COLUMN id VARCHAR(30);

UPDATE audit_master SET id = CONCAT('audit',id);

COMMIT;

CREATE UNIQUE INDEX audit_master_id
ON audit_master(id);

ALTER TABLE bill_setup
MODIFY user_id VARCHAR(30) NOT NULL;

ALTER TABLE balance ADD COLUMN dtype VARCHAR(1);

UPDATE balance
SET dtype = 'H'
WHERE id IN (SELECT id FROM bill_pay_history);

commit;

ALTER TABLE accounts ADD COLUMN balance DOUBLE;

ALTER TABLE trans_categories MODIFY COLUMN in_out VARCHAR(4);

ALTER TABLE trans_descriptions MODIFY COLUMN in_out VARCHAR(4);

ALTER TABLE bill_pay_history DROP FOREIGN KEY fgk_trans;

ALTER TABLE bill_pay_history DROP FOREIGN KEY fgk_user_id;

ALTER TABLE bill_pay_history DROP COLUMN user_id;

ALTER TABLE bill_pay_history
ADD FOREIGN KEY fgk_bill (bill_id)
REFERENCES bill_setup(id);

ALTER TABLE bill_pay_history ADD COLUMN conf_number VARCHAR(80);

ALTER TABLE bill_pay_history ADD COLUMN account_id VARCHAR(30);

CREATE TABLE `account_groups` (
  `id` varchar(30) NOT NULL,
  `group_name` varchar(60) NOT NULL,
  `user_id` varchar(30) NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `unq_group` (`group_name`,`user_id`),
  KEY `fgk_group_user` (`user_id`),
  CONSTRAINT `fgk_group_user` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

ALTER TABLE accounts
ADD COLUMN group_id VARCHAR(30);

ALTER TABLE accounts
ADD FOREIGN KEY fgk_acc_group (group_id)
REFERENCES account_groups(id);

ALTER TABLE account_groups ADD COLUMN is_deleted VARCHAR(1);

ALTER TABLE users
ADD COLUMN default_trans_account VARCHAR (30);

ALTER TABLE users
ADD FOREIGN KEY fgk_dflt_trans_acc (default_trans_account)
REFERENCES accounts(id);

ALTER TABLE bill_setup
ADD COLUMN dflt_pay_account VARCHAR (30);

ALTER TABLE bill_setup
ADD FOREIGN KEY fgk_dflt_pay_acc (dflt_pay_account)
REFERENCES accounts(id);

CREATE TABLE `bug_report` (
  `id` varchar(30) NOT NULL,
  `report_type` varchar(30) NOT NULL,
  `report_subject` varchar(199) NOT NULL,
  `report_desc` varchar(399) NOT NULL,
  `reported_by` varchar(60) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

ALTER TABLE balance ADD COLUMN transfer_in_out VARCHAR(3);

ALTER TABLE balance ADD COLUMN transfer_account_id VARCHAR(30);

CREATE TABLE `cookie_by_user` (
  `id` varchar(30) NOT NULL,
  `user_id` varchar(30) NOT NULL,
  `cookie_name` varchar(60) NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `UNQ_USER_COOKIE` (`user_id`,`cookie_name`),
  CONSTRAINT `KRK_USER` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

DROP INDEX idx_pattern_login ON users;

DROP TABLE cookie_by_user;

ALTER TABLE accounts
ADD COLUMN hide_home VARCHAR(1) DEFAULT 'N';

CREATE TABLE `planning_setup` (
  `id` varchar(30) NOT NULL,
  `plan_name` varchar(30) NOT NULL,
  `date_from` date NOT NULL,
  `date_to` date NOT NULL,
  `amount` decimal(10,0) NOT NULL,
  `closed` varchar(1) DEFAULT 'N',
  `user_id` varchar(30) NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `UNQ_NAME` (`plan_name`,`user_id`),
  KEY `FGK_PLAN_USER` (`user_id`),
  CONSTRAINT `FGK_PLAN_USER` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

CREATE TABLE `planning_accounts` (
  `id` varchar(30) NOT NULL,
  `planning_id` varchar(30) NOT NULL,
  `account_id` varchar(30) NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `idx_plan_acc` (`planning_id`,`account_id`),
  KEY `fgk_plan_account` (`account_id`),
  CONSTRAINT `fgk_plan_account` FOREIGN KEY (`account_id`) REFERENCES `accounts` (`id`),
  CONSTRAINT `fgk_planning` FOREIGN KEY (`planning_id`) REFERENCES `planning_setup` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

alter table planning_setup add column created_date date;

ALTER TABLE balance ADD COLUMN report_planning VARCHAR(1) DEFAULT 'N';

ALTER TABLE planning_setup MODIFY COLUMN date_from DATETIME;
 
 ALTER TABLE planning_setup MODIFY COLUMN date_to DATETIME;
 
 CREATE TABLE `category_account_type` (
  `id` varchar(30) NOT NULL,
  `category_id` varchar(30) NOT NULL,
  `acc_type_id` varchar(30) NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

ALTER TABLE trans_categories ADD COLUMN req_trans_acc VARCHAR(1) DEFAULT  'N';

ALTER TABLE bill_setup
ADD COLUMN is_automatic VARCHAR(1);

ALTER TABLE bill_setup
ADD COLUMN is_credit_cycle_closing VARCHAR(1);

ALTER TABLE bill_setup
ADD COLUMN monthly_flat_fee DOUBLE;

ALTER TABLE bill_setup
ADD COLUMN monthly_apr DOUBLE;

INSERT INTO trans_categories
(id, category, base_id, is_system, user_id, in_out, is_deleted, req_trans_acc)
VALUES('BALADJUSTMENT', 'Balance Adjustment', NULL, 'Y', 'usr1438806437875150', 'BOTH', 'N', 'N');

INSERT INTO trans_descriptions
(id, description, category_id, is_system, user_id, in_out, is_deleted, bill_id)
VALUES('CREDITBALADJUSTMENT', 'Credit Balance Adjustment', 'BALADJUSTMENT', 'Y', 'usr1438806437875150', 'BOTH', 'N', NULL);

COMMIT;
