create table if not exists file_based_control_generic_pipeline(
ctrl_generic_pipeline_code bigint not null,
modular_data varchar(255) null,
data_reqion varchar(255) null,
ctrl_generic_pipeline_team varchar(255) null,
contact varchar(255) null,
creation_date varchar(255) null,
modified_date varchar(255) null,
entity_state varchar(255) null,
constraint file_based_control_generic_pipeline_pk primary key(ctrl_generic_pipeline_code));