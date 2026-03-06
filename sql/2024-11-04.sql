alter table "ry-cay".project
    rename column "generatedBy" to user_id;

alter table "ry-cay".project
    rename column "createdAt" to created_at;

alter table "ry-cay".project
    rename column "updatedAt" to updated_at;

alter table "ry-cay".project
    rename column "deletedAt" to deleted_at;

comment on column "ry-cay".project.district is '行政区';

alter table "ry-cay".project_link_by_organization
    rename column "projectId" to project_id;

alter table "ry-cay".project_link_by_organization
alter column project_id type int8 using project_id::int8;

alter table "ry-cay".project_link_by_organization
    rename column "organizationId" to organization_id;

alter table "ry-cay".project_link_by_organization
alter column organization_id type int8 using organization_id::int8;

alter table "ry-cay".project_link_by_organization
    rename column "generatedBy" to user_id;

alter table "ry-cay".project_link_by_organization
alter column user_id type int8 using user_id::int8;

alter table "ry-cay".project_link_by_organization
    rename column "createdAt" to create_time;

alter table "ry-cay".project_link_by_organization
    rename column "updatedAt" to update_at;

alter table "ry-cay".project_link_by_organization
    rename column deleted_time to delete_time;
alter table "ry-cay".project
    rename column deleted_at to delete_time;

alter table "ry-cay".project
alter column delete_time type timestamp using delete_time::timestamp;
create table "ry-cay".project_model_media
(
    id            int8,
    original_name varchar,
    media_id      integer,
    create_time   timestamp
);

comment on table "ry-cay".project_model_media is '项目模型文件管理表';



alter table "ry-cay".project_model_media
    add project_id integer;

comment on column "ry-cay".project_model_media.project_id is '项目id';

alter table "ry-cay".project
    rename column created_at to create_time;

alter table "ry-cay".project
    rename column updated_at to update_time;

alter table "ry-cay".project
alter column cover type json using cover::json;

alter table "ry-cay".project_model_media
    alter column create_time set default now();

alter table "ry-cay".project_model_media
    add file_size int8;

alter table "ry-cay".project
alter column user_id type int8 using user_id::int8;
