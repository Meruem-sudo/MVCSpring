INSERT INTO `permessi`(`permission_type`) 
SELECT 'ADMIN'
WHERE NOT EXISTS(
SELECT 1 FROM permessi where permission_type='ADMIN'
);

INSERT INTO `permessi`(`permission_type`) 
SELECT 'USER'
WHERE NOT EXISTS(
SELECT 1 FROM permessi where permission_type='USER'
);