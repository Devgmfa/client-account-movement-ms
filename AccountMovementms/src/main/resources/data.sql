INSERT INTO accounts (account_number, account_type, initial_balance, current_balance, status, client_id)
VALUES ('478758', 'Ahorros', 2000, 2000, true, 'CL1')
ON CONFLICT DO NOTHING;

INSERT INTO accounts (account_number, account_type, initial_balance, current_balance, status, client_id)
VALUES ('225487', 'Corriente', 100, 100, true, 'CL2')
ON CONFLICT DO NOTHING;

INSERT INTO accounts (account_number, account_type, initial_balance, current_balance, status, client_id)
VALUES ('495878', 'Ahorros', 0, 0, true, 'CL3')
ON CONFLICT DO NOTHING;

INSERT INTO accounts (account_number, account_type, initial_balance, current_balance, status, client_id)
VALUES ('496825', 'Ahorros', 540, 540, true, 'CL2')
ON CONFLICT DO NOTHING;

INSERT INTO client_info (client_id, name, gender, age, identification, address, phone, status)
VALUES ('CL1', 'Jose Lema', 'Male', 30, '123', 'Otavalo sn y principal', '098254785', true)
ON CONFLICT DO NOTHING;

INSERT INTO client_info (client_id, name, gender, age, identification, address, phone, status)
VALUES ('CL2', 'Marianela Montalvo', 'Female', 28, '456', 'Amazonas y NNUU', '097548965', true)
ON CONFLICT DO NOTHING;

INSERT INTO client_info (client_id, name, gender, age, identification, address, phone, status)
VALUES ('CL3', 'Juan Osorio', 'Male', 35, '789', '13 junio y Equinoccial', '098874587', true)
ON CONFLICT DO NOTHING;