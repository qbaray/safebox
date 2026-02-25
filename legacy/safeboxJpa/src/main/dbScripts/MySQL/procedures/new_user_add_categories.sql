DELIMITER $$

DROP PROCEDURE IF EXISTS `new_user_add_categories`$$

CREATE DEFINER=`qbaray`@`%` PROCEDURE `new_user_add_categories`(IN userId VARCHAR(30))
BEGIN
	DECLARE cur_done BOOLEAN DEFAULT FALSE;
	DECLARE categId VARCHAR(30);
	DECLARE scategory VARCHAR(60);
	DECLARE issystem CHAR(1);
	DECLARE sinout VARCHAR(4);
	DECLARE iCount INT DEFAULT 1;
	
	DECLARE curCategs CURSOR FOR 
		SELECT id, 
		       category,
		       is_system,
		       in_out
		FROM base_trans_categories;
		
       DECLARE CONTINUE HANDLER 
		FOR NOT FOUND SET cur_done = TRUE;
		
	SET iCount = 1;
	
	OPEN curCategs;
	
		cur_loop: LOOP
			FETCH curCategs INTO categId,
					     scategory,
					     issystem,
					     sinout;
			IF cur_done THEN
				LEAVE cur_loop;
			END IF;				
			
			INSERT INTO trans_categories(id,
				    category,
				    base_id,
				    is_system,
				    user_id,
				    in_out)
			VALUES(CONCAT(userId,iCount),
					scategory,
					categId,
					issystem,
					userId,
					sinout);		
					
			SET iCount = iCount + 1;			
									
		END LOOP;
	
	CLOSE curCategs;	 		
    END$$

DELIMITER ;