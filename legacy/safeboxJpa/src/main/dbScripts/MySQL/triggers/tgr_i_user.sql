DELIMITER $$

DROP TRIGGER /*!50032 IF EXISTS */ `tgr_i_user`$$

CREATE TRIGGER `tgr_i_user` AFTER INSERT ON `users` 
       FOR EACH ROW BEGIN    
       CALL new_user_add_categories(NEW.id);				
END;
$$

DELIMITER ;