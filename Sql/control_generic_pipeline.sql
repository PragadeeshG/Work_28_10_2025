create table if not exists control_generic_pipeline(
ctrl_generic_pipeline_code bigint not null,
ctrl_generic_pipeline_name varchar(255) null,
ctrl_generic_pipeline_desc varchar(255) null,
remarks varchar(255) null,
creation_date varchar(255) null,
modified_date varchar(255) null,
entity_state varchar(255) null,
constraint control_generic_pipeline_pk primary key(ctrl_generic_pipeline_code));