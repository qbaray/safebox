/*ALTER TABLE bill_setup
ADD COLUMN is_automatic VARCHAR(1);

ALTER TABLE bill_setup
ADD COLUMN is_credit_cycle_closing VARCHAR(1);

ALTER TABLE bill_setup
ADD COLUMN monthly_flat_fee DOUBLE;

ALTER TABLE bill_setup
ADD COLUMN monthly_apr DOUBLE;*/

INSERT INTO trans_categories
(id, category, base_id, is_system, user_id, in_out, is_deleted, req_trans_acc)
VALUES('BALADJUSTMENT', 'Balance Adjustment', NULL, 'Y', 'usr1438806437875150', 'BOTH', 'N', 'N');

INSERT INTO trans_descriptions
(id, description, category_id, is_system, user_id, in_out, is_deleted, bill_id)
VALUES('CREDITBALADJUSTMENT', 'Credit Balance Adjustment', 'BALADJUSTMENT', 'Y', 'usr1438806437875150', 'BOTH', 'N', NULL);

COMMIT;
