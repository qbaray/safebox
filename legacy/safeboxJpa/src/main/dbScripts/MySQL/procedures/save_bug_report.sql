DELIMITER $$

DROP PROCEDURE IF EXISTS `save_bug_report`$$

CREATE DEFINER=`qbaray`@`%` PROCEDURE `save_bug_report`(
	IN logId VARCHAR(30),
	IN logSubject VARCHAR(30),
	IN logRef VARCHAR(10),
	IN logDescription VARCHAR(399),
	IN logType VARCHAR(30))
BEGIN
	
	INSERT INTO gplog.logs (id,
				log_number,
				log_status,
				log_datetime,
				log_description,
				log_module,
				log_type,
				user_id,
				customer_id,
				parent_log,
				isdeleted,
				assigned_by,
				ref_number,
				working,
				closed_datetime)
	VALUES(logId,
	       logSubject,
	       'Open',
	       NOW(),
	       logDescription,
	       'SAFEBOX',
	       logType,
	       'ADMIN',
	       'SAFEBOX',
	       NULL,
	       'N',
	       NULL,
	       logRef,
	       'N',
	       NULL);
	       					
	COMMIT;				
	
    END$$

DELIMITER ;