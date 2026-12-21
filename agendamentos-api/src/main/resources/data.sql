-- Carga inicial das faixas de taxa (antecedência em dias corridos)
INSERT INTO transfer_fee_rule (min_days, max_days, fixed_fee, percentage) VALUES (0,   0,  3.00, 0.0250);
INSERT INTO transfer_fee_rule (min_days, max_days, fixed_fee, percentage) VALUES (1,  10, 12.00, 0.0000);
INSERT INTO transfer_fee_rule (min_days, max_days, fixed_fee, percentage) VALUES (11, 20,  0.00, 0.0820);
INSERT INTO transfer_fee_rule (min_days, max_days, fixed_fee, percentage) VALUES (21, 30,  0.00, 0.0690);
INSERT INTO transfer_fee_rule (min_days, max_days, fixed_fee, percentage) VALUES (31, 40,  0.00, 0.0470);
INSERT INTO transfer_fee_rule (min_days, max_days, fixed_fee, percentage) VALUES (41, 50,  0.00, 0.0170);

-- Dados mockados para demonstração e testes

-- Correntistas (o primeiro é a seguradora, com CNPJ; os demais, com CPF)
INSERT INTO account_holder (account_number, holder_name, document) VALUES ('0123456789', 'SEGURADORA TOKYO MARINE', '12345678000195');
INSERT INTO account_holder (account_number, holder_name, document) VALUES ('9876543210', 'MARIA APARECIDA SOUZA', '11144477735');
INSERT INTO account_holder (account_number, holder_name, document) VALUES ('1111111111', 'JOAO PEDRO ALMEIDA', '52998224725');
INSERT INTO account_holder (account_number, holder_name, document) VALUES ('2222222222', 'ANA CAROLINA LIMA', '39053344705');
INSERT INTO account_holder (account_number, holder_name, document) VALUES ('3333333333', 'CARLOS EDUARDO PEREIRA', '16899535009');
INSERT INTO account_holder (account_number, holder_name, document) VALUES ('4444444444', 'FERNANDA RIBEIRO COSTA', '93541134780');
INSERT INTO account_holder (account_number, holder_name, document) VALUES ('5555555555', 'RICARDO MENDES OLIVEIRA', '86288366757');
INSERT INTO account_holder (account_number, holder_name, document) VALUES ('6666666666', 'PATRICIA GOMES SANTOS', '71460258886');

-- Agendamentos (fee calculada conforme as regras da V2, HALF_UP com 2 casas)
INSERT INTO transfer (source_account, destination_account, amount, fee, transfer_date, scheduling_date) VALUES ('0123456789', '9876543210', 1000.00, 28.00, DATE '2026-12-21', DATE '2026-12-21'); -- 0 dia(s)
INSERT INTO transfer (source_account, destination_account, amount, fee, transfer_date, scheduling_date) VALUES ('1111111111', '2222222222', 500.00, 12.00, DATE '2026-12-29', DATE '2026-12-21'); -- 8 dia(s)
INSERT INTO transfer (source_account, destination_account, amount, fee, transfer_date, scheduling_date) VALUES ('0123456789', '3333333333', 750.40, 21.76, DATE '2026-12-21', DATE '2026-12-21'); -- 0 dia(s)
INSERT INTO transfer (source_account, destination_account, amount, fee, transfer_date, scheduling_date) VALUES ('0123456789', '4444444444', 1234.56, 12.00, DATE '2026-12-31', DATE '2026-12-21'); -- 10 dia(s)
INSERT INTO transfer (source_account, destination_account, amount, fee, transfer_date, scheduling_date) VALUES ('0123456789', '5555555555', 1000.00, 82.00, DATE '2027-01-05', DATE '2026-12-21'); -- 15 dia(s)
INSERT INTO transfer (source_account, destination_account, amount, fee, transfer_date, scheduling_date) VALUES ('2222222222', '0123456789', 2500.50, 172.53, DATE '2027-01-15', DATE '2026-12-21'); -- 25 dia(s)
INSERT INTO transfer (source_account, destination_account, amount, fee, transfer_date, scheduling_date) VALUES ('0123456789', '6666666666', 3200.75, 150.44, DATE '2027-01-25', DATE '2026-12-21'); -- 35 dia(s)
INSERT INTO transfer (source_account, destination_account, amount, fee, transfer_date, scheduling_date) VALUES ('3333333333', '0123456789', 10000.00, 170.00, DATE '2027-02-04', DATE '2026-12-21'); -- 45 dia(s)
INSERT INTO transfer (source_account, destination_account, amount, fee, transfer_date, scheduling_date) VALUES ('0123456789', '9876543210', 1800.00, 147.60, DATE '2026-12-30', DATE '2026-12-18'); -- 12 dia(s)
INSERT INTO transfer (source_account, destination_account, amount, fee, transfer_date, scheduling_date) VALUES ('4444444444', '1111111111', 5000.00, 345.00, DATE '2027-01-19', DATE '2026-12-20'); -- 30 dia(s)
INSERT INTO transfer (source_account, destination_account, amount, fee, transfer_date, scheduling_date) VALUES ('0123456789', '2222222222', 4200.00, 197.40, DATE '2027-01-28', DATE '2026-12-19'); -- 40 dia(s)
INSERT INTO transfer (source_account, destination_account, amount, fee, transfer_date, scheduling_date) VALUES ('5555555555', '6666666666', 8000.00, 136.00, DATE '2027-02-03', DATE '2026-12-15'); -- 50 dia(s)