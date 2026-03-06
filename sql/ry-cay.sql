/*
 Navicat Premium Data Transfer

 Source Server         : conn
 Source Server Type    : PostgreSQL
 Source Server Version : 140013 (140013)
 Source Host           : 192.168.5.100:5432
 Source Catalog        : sx
 Source Schema         : ry-cay

 Target Server Type    : PostgreSQL
 Target Server Version : 140013 (140013)
 File Encoding         : 65001

 Date: 01/11/2024 10:40:02
*/


-- ----------------------------
-- Sequence structure for corp_apply_id_seq
-- ----------------------------
DROP SEQUENCE IF EXISTS "ry-cay"."corp_apply_id_seq";
CREATE SEQUENCE "ry-cay"."corp_apply_id_seq" 
INCREMENT 1
MINVALUE  1
MAXVALUE 2147483647
START 1
CACHE 1;

-- ----------------------------
-- Sequence structure for corp_id_seq
-- ----------------------------
DROP SEQUENCE IF EXISTS "ry-cay"."corp_id_seq";
CREATE SEQUENCE "ry-cay"."corp_id_seq" 
INCREMENT 1
MINVALUE  1
MAXVALUE 2147483647
START 1
CACHE 1;

-- ----------------------------
-- Sequence structure for device_list_id_seq
-- ----------------------------
DROP SEQUENCE IF EXISTS "ry-cay"."device_list_id_seq";
CREATE SEQUENCE "ry-cay"."device_list_id_seq" 
INCREMENT 1
MINVALUE  1
MAXVALUE 2147483647
START 1
CACHE 1;

-- ----------------------------
-- Sequence structure for drone_device_id_seq
-- ----------------------------
DROP SEQUENCE IF EXISTS "ry-cay"."drone_device_id_seq";
CREATE SEQUENCE "ry-cay"."drone_device_id_seq" 
INCREMENT 1
MINVALUE  1
MAXVALUE 2147483647
START 1
CACHE 1;

-- ----------------------------
-- Sequence structure for drone_dvr_video_id_seq
-- ----------------------------
DROP SEQUENCE IF EXISTS "ry-cay"."drone_dvr_video_id_seq";
CREATE SEQUENCE "ry-cay"."drone_dvr_video_id_seq" 
INCREMENT 1
MINVALUE  1
MAXVALUE 2147483647
START 1
CACHE 1;

-- ----------------------------
-- Sequence structure for drone_maintain_recode_id_seq
-- ----------------------------
DROP SEQUENCE IF EXISTS "ry-cay"."drone_maintain_recode_id_seq";
CREATE SEQUENCE "ry-cay"."drone_maintain_recode_id_seq" 
INCREMENT 1
MINVALUE  1
MAXVALUE 2147483647
START 1
CACHE 1;

-- ----------------------------
-- Sequence structure for drone_operator_id_seq
-- ----------------------------
DROP SEQUENCE IF EXISTS "ry-cay"."drone_operator_id_seq";
CREATE SEQUENCE "ry-cay"."drone_operator_id_seq" 
INCREMENT 1
MINVALUE  1
MAXVALUE 2147483647
START 1
CACHE 1;

-- ----------------------------
-- Sequence structure for fire_device_info_id_seq
-- ----------------------------
DROP SEQUENCE IF EXISTS "ry-cay"."fire_device_info_id_seq";
CREATE SEQUENCE "ry-cay"."fire_device_info_id_seq" 
INCREMENT 1
MINVALUE  1
MAXVALUE 9223372036854775807
START 1
CACHE 1;

-- ----------------------------
-- Sequence structure for gen_table_column_column_id_seq
-- ----------------------------
DROP SEQUENCE IF EXISTS "ry-cay"."gen_table_column_column_id_seq";
CREATE SEQUENCE "ry-cay"."gen_table_column_column_id_seq" 
INCREMENT 1
MINVALUE  1
MAXVALUE 9223372036854775807
START 1
CACHE 20;

-- ----------------------------
-- Sequence structure for gen_table_table_id_seq
-- ----------------------------
DROP SEQUENCE IF EXISTS "ry-cay"."gen_table_table_id_seq";
CREATE SEQUENCE "ry-cay"."gen_table_table_id_seq" 
INCREMENT 1
MINVALUE  1
MAXVALUE 9223372036854775807
START 1
CACHE 20;

-- ----------------------------
-- Sequence structure for session_id_seq
-- ----------------------------
DROP SEQUENCE IF EXISTS "ry-cay"."session_id_seq";
CREATE SEQUENCE "ry-cay"."session_id_seq" 
INCREMENT 1
MINVALUE  1
MAXVALUE 2147483647
START 1
CACHE 1;

-- ----------------------------
-- Sequence structure for sys_config_config_id_seq
-- ----------------------------
DROP SEQUENCE IF EXISTS "ry-cay"."sys_config_config_id_seq";
CREATE SEQUENCE "ry-cay"."sys_config_config_id_seq" 
INCREMENT 1
MINVALUE  1
MAXVALUE 9223372036854775807
START 1
CACHE 20;

-- ----------------------------
-- Sequence structure for sys_dept_dept_id_seq
-- ----------------------------
DROP SEQUENCE IF EXISTS "ry-cay"."sys_dept_dept_id_seq";
CREATE SEQUENCE "ry-cay"."sys_dept_dept_id_seq" 
INCREMENT 1
MINVALUE  1
MAXVALUE 9223372036854775807
START 1
CACHE 20;

-- ----------------------------
-- Sequence structure for sys_dict_data_dict_code_seq
-- ----------------------------
DROP SEQUENCE IF EXISTS "ry-cay"."sys_dict_data_dict_code_seq";
CREATE SEQUENCE "ry-cay"."sys_dict_data_dict_code_seq" 
INCREMENT 1
MINVALUE  1
MAXVALUE 9223372036854775807
START 1
CACHE 20;

-- ----------------------------
-- Sequence structure for sys_dict_type_dict_id_seq
-- ----------------------------
DROP SEQUENCE IF EXISTS "ry-cay"."sys_dict_type_dict_id_seq";
CREATE SEQUENCE "ry-cay"."sys_dict_type_dict_id_seq" 
INCREMENT 1
MINVALUE  1
MAXVALUE 9223372036854775807
START 1
CACHE 20;

-- ----------------------------
-- Sequence structure for sys_job_job_id_seq
-- ----------------------------
DROP SEQUENCE IF EXISTS "ry-cay"."sys_job_job_id_seq";
CREATE SEQUENCE "ry-cay"."sys_job_job_id_seq" 
INCREMENT 1
MINVALUE  1
MAXVALUE 9223372036854775807
START 1
CACHE 20;

-- ----------------------------
-- Sequence structure for sys_job_log_job_log_id_seq
-- ----------------------------
DROP SEQUENCE IF EXISTS "ry-cay"."sys_job_log_job_log_id_seq";
CREATE SEQUENCE "ry-cay"."sys_job_log_job_log_id_seq" 
INCREMENT 1
MINVALUE  1
MAXVALUE 9223372036854775807
START 1
CACHE 20;

-- ----------------------------
-- Sequence structure for sys_logininfor_info_id_seq
-- ----------------------------
DROP SEQUENCE IF EXISTS "ry-cay"."sys_logininfor_info_id_seq";
CREATE SEQUENCE "ry-cay"."sys_logininfor_info_id_seq" 
INCREMENT 1
MINVALUE  1
MAXVALUE 9223372036854775807
START 1
CACHE 20;

-- ----------------------------
-- Sequence structure for sys_menu_menu_id_seq
-- ----------------------------
DROP SEQUENCE IF EXISTS "ry-cay"."sys_menu_menu_id_seq";
CREATE SEQUENCE "ry-cay"."sys_menu_menu_id_seq" 
INCREMENT 1
MINVALUE  1
MAXVALUE 9223372036854775807
START 1
CACHE 20;

-- ----------------------------
-- Sequence structure for sys_notice_notice_id_seq
-- ----------------------------
DROP SEQUENCE IF EXISTS "ry-cay"."sys_notice_notice_id_seq";
CREATE SEQUENCE "ry-cay"."sys_notice_notice_id_seq" 
INCREMENT 1
MINVALUE  1
MAXVALUE 9223372036854775807
START 1
CACHE 20;

-- ----------------------------
-- Sequence structure for sys_oper_log_oper_id_seq
-- ----------------------------
DROP SEQUENCE IF EXISTS "ry-cay"."sys_oper_log_oper_id_seq";
CREATE SEQUENCE "ry-cay"."sys_oper_log_oper_id_seq" 
INCREMENT 1
MINVALUE  1
MAXVALUE 9223372036854775807
START 1
CACHE 20;

-- ----------------------------
-- Sequence structure for sys_post_post_id_seq
-- ----------------------------
DROP SEQUENCE IF EXISTS "ry-cay"."sys_post_post_id_seq";
CREATE SEQUENCE "ry-cay"."sys_post_post_id_seq" 
INCREMENT 1
MINVALUE  1
MAXVALUE 9223372036854775807
START 1
CACHE 20;

-- ----------------------------
-- Sequence structure for sys_role_role_id_seq
-- ----------------------------
DROP SEQUENCE IF EXISTS "ry-cay"."sys_role_role_id_seq";
CREATE SEQUENCE "ry-cay"."sys_role_role_id_seq" 
INCREMENT 1
MINVALUE  1
MAXVALUE 9223372036854775807
START 1
CACHE 20;

-- ----------------------------
-- Sequence structure for sys_user_user_id_seq
-- ----------------------------
DROP SEQUENCE IF EXISTS "ry-cay"."sys_user_user_id_seq";
CREATE SEQUENCE "ry-cay"."sys_user_user_id_seq" 
INCREMENT 1
MINVALUE  1
MAXVALUE 9223372036854775807
START 1
CACHE 20;

-- ----------------------------
-- Table structure for corp
-- ----------------------------
DROP TABLE IF EXISTS "ry-cay"."corp";
CREATE TABLE "ry-cay"."corp" (
  "id" int8 NOT NULL DEFAULT nextval('"ry-cay".corp_id_seq'::regclass),
  "corp_name" varchar(255) COLLATE "pg_catalog"."default",
  "cover_img" varchar(255) COLLATE "pg_catalog"."default",
  "founder" int4,
  "createdAt" timestamptz(6) NOT NULL,
  "updatedAt" timestamptz(6) NOT NULL
)
;
COMMENT ON COLUMN "ry-cay"."corp"."id" IS '主键';
COMMENT ON COLUMN "ry-cay"."corp"."corp_name" IS '公司名称';
COMMENT ON COLUMN "ry-cay"."corp"."cover_img" IS '封面';
COMMENT ON COLUMN "ry-cay"."corp"."founder" IS '创建人';

-- ----------------------------
-- Records of corp
-- ----------------------------
INSERT INTO "ry-cay"."corp" VALUES (1, '麦斯科技有限公司

', NULL, NULL, '2024-08-09 03:18:26-07', '2024-08-09 03:18:56-07');

-- ----------------------------
-- Table structure for corp_apply
-- ----------------------------
DROP TABLE IF EXISTS "ry-cay"."corp_apply";
CREATE TABLE "ry-cay"."corp_apply" (
  "id" int8 NOT NULL DEFAULT nextval('"ry-cay".corp_apply_id_seq'::regclass),
  "corp_id" int8,
  "user_id" int8,
  "status" varchar(255) COLLATE "pg_catalog"."default" NOT NULL,
  "createdAt" timestamptz(6) NOT NULL,
  "updatedAt" timestamptz(6) NOT NULL
)
;
COMMENT ON COLUMN "ry-cay"."corp_apply"."id" IS '主键';

-- ----------------------------
-- Records of corp_apply
-- ----------------------------
INSERT INTO "ry-cay"."corp_apply" VALUES (1, 1, 1, '正常', '2024-08-09 03:19:53-07', '2024-08-09 03:19:56-07');

-- ----------------------------
-- Table structure for device_list
-- ----------------------------
DROP TABLE IF EXISTS "ry-cay"."device_list";
CREATE TABLE "ry-cay"."device_list" (
  "id" int8 NOT NULL DEFAULT nextval('"ry-cay".device_list_id_seq'::regclass),
  "name" varchar COLLATE "pg_catalog"."default",
  "describe" varchar COLLATE "pg_catalog"."default",
  "category" varchar COLLATE "pg_catalog"."default",
  "created_at" timestamp(6) DEFAULT now(),
  "networking_mode" varchar COLLATE "pg_catalog"."default",
  "product_type" int4
)
;

-- ----------------------------
-- Records of device_list
-- ----------------------------
INSERT INTO "ry-cay"."device_list" VALUES (1, '烟雾报警器60001', 'B座101', '烟雾', '2024-08-09 18:50:46', '无线', 1);

-- ----------------------------
-- Table structure for fire_device_info
-- ----------------------------
DROP TABLE IF EXISTS "ry-cay"."fire_device_info";
CREATE TABLE "ry-cay"."fire_device_info" (
  "id" int8 NOT NULL DEFAULT nextval('"ry-cay".fire_device_info_id_seq'::regclass),
  "name" varchar COLLATE "pg_catalog"."default",
  "address" varchar COLLATE "pg_catalog"."default",
  "status" varchar COLLATE "pg_catalog"."default",
  "value" varchar COLLATE "pg_catalog"."default",
  "created_at" timestamp(6) DEFAULT now()
)
;

-- ----------------------------
-- Records of fire_device_info
-- ----------------------------
INSERT INTO "ry-cay"."fire_device_info" VALUES (1, '烟雾报警器60001', 'B座101', '正常', '2%obs/m', '2024-08-09 18:52:59');

-- ----------------------------
-- Table structure for gen_table
-- ----------------------------
DROP TABLE IF EXISTS "ry-cay"."gen_table";
CREATE TABLE "ry-cay"."gen_table" (
  "table_id" int8 NOT NULL DEFAULT nextval('"ry-cay".gen_table_table_id_seq'::regclass),
  "data_source_type" varchar(100) COLLATE "pg_catalog"."default",
  "database_type" varchar(100) COLLATE "pg_catalog"."default",
  "table_name" varchar(200) COLLATE "pg_catalog"."default" DEFAULT ''::character varying,
  "table_comment" varchar(500) COLLATE "pg_catalog"."default" DEFAULT ''::character varying,
  "sub_table_name" varchar(64) COLLATE "pg_catalog"."default" DEFAULT NULL::character varying,
  "sub_table_fk_name" varchar(64) COLLATE "pg_catalog"."default" DEFAULT NULL::character varying,
  "class_name" varchar(100) COLLATE "pg_catalog"."default" DEFAULT ''::character varying,
  "tpl_category" varchar(200) COLLATE "pg_catalog"."default" DEFAULT 'crud'::character varying,
  "tpl_web_type" varchar(30) COLLATE "pg_catalog"."default" DEFAULT ''::character varying,
  "package_name" varchar(100) COLLATE "pg_catalog"."default",
  "module_name" varchar(30) COLLATE "pg_catalog"."default",
  "business_name" varchar(30) COLLATE "pg_catalog"."default",
  "function_name" varchar(50) COLLATE "pg_catalog"."default",
  "function_author" varchar(50) COLLATE "pg_catalog"."default",
  "gen_type" char(1) COLLATE "pg_catalog"."default" DEFAULT '0'::bpchar,
  "gen_path" varchar(200) COLLATE "pg_catalog"."default" DEFAULT '/'::character varying,
  "options" varchar(1000) COLLATE "pg_catalog"."default",
  "create_by" varchar(64) COLLATE "pg_catalog"."default" DEFAULT ''::character varying,
  "create_time" timestamp(6),
  "update_by" varchar(64) COLLATE "pg_catalog"."default" DEFAULT ''::character varying,
  "update_time" timestamp(6),
  "remark" varchar(500) COLLATE "pg_catalog"."default" DEFAULT NULL::character varying
)
;
COMMENT ON COLUMN "ry-cay"."gen_table"."table_id" IS '编号';
COMMENT ON COLUMN "ry-cay"."gen_table"."data_source_type" IS '数据源类型';
COMMENT ON COLUMN "ry-cay"."gen_table"."database_type" IS '数据库类型';
COMMENT ON COLUMN "ry-cay"."gen_table"."table_name" IS '表名称';
COMMENT ON COLUMN "ry-cay"."gen_table"."table_comment" IS '表描述';
COMMENT ON COLUMN "ry-cay"."gen_table"."sub_table_name" IS '关联子表的表名';
COMMENT ON COLUMN "ry-cay"."gen_table"."sub_table_fk_name" IS '子表关联的外键名';
COMMENT ON COLUMN "ry-cay"."gen_table"."class_name" IS '实体类名称';
COMMENT ON COLUMN "ry-cay"."gen_table"."tpl_category" IS '使用的模板（crud单表操作 tree树表操作）';
COMMENT ON COLUMN "ry-cay"."gen_table"."tpl_web_type" IS '前端模板类型（element-ui模版 element-plus模版）';
COMMENT ON COLUMN "ry-cay"."gen_table"."package_name" IS '生成包路径';
COMMENT ON COLUMN "ry-cay"."gen_table"."module_name" IS '生成模块名';
COMMENT ON COLUMN "ry-cay"."gen_table"."business_name" IS '生成业务名';
COMMENT ON COLUMN "ry-cay"."gen_table"."function_name" IS '生成功能名';
COMMENT ON COLUMN "ry-cay"."gen_table"."function_author" IS '生成功能作者';
COMMENT ON COLUMN "ry-cay"."gen_table"."gen_type" IS '生成代码方式（0zip压缩包 1自定义路径）';
COMMENT ON COLUMN "ry-cay"."gen_table"."gen_path" IS '生成路径（不填默认项目路径）';
COMMENT ON COLUMN "ry-cay"."gen_table"."options" IS '其它生成选项';
COMMENT ON COLUMN "ry-cay"."gen_table"."create_by" IS '创建者';
COMMENT ON COLUMN "ry-cay"."gen_table"."create_time" IS '创建时间';
COMMENT ON COLUMN "ry-cay"."gen_table"."update_by" IS '更新者';
COMMENT ON COLUMN "ry-cay"."gen_table"."update_time" IS '更新时间';
COMMENT ON COLUMN "ry-cay"."gen_table"."remark" IS '备注';
COMMENT ON TABLE "ry-cay"."gen_table" IS '代码生成业务表';

-- ----------------------------
-- Records of gen_table
-- ----------------------------

-- ----------------------------
-- Table structure for gen_table_column
-- ----------------------------
DROP TABLE IF EXISTS "ry-cay"."gen_table_column";
CREATE TABLE "ry-cay"."gen_table_column" (
  "column_id" int8 NOT NULL DEFAULT nextval('"ry-cay".gen_table_column_column_id_seq'::regclass),
  "table_id" varchar(64) COLLATE "pg_catalog"."default",
  "column_name" varchar(200) COLLATE "pg_catalog"."default",
  "column_comment" varchar(500) COLLATE "pg_catalog"."default",
  "column_type" varchar(100) COLLATE "pg_catalog"."default",
  "java_type" varchar(500) COLLATE "pg_catalog"."default",
  "java_field" varchar(200) COLLATE "pg_catalog"."default",
  "is_pk" char(1) COLLATE "pg_catalog"."default",
  "is_increment" char(1) COLLATE "pg_catalog"."default",
  "is_required" char(1) COLLATE "pg_catalog"."default",
  "is_insert" char(1) COLLATE "pg_catalog"."default",
  "is_edit" char(1) COLLATE "pg_catalog"."default",
  "is_list" char(1) COLLATE "pg_catalog"."default",
  "is_query" char(1) COLLATE "pg_catalog"."default",
  "query_type" varchar(200) COLLATE "pg_catalog"."default" DEFAULT 'EQ'::character varying,
  "html_type" varchar(200) COLLATE "pg_catalog"."default",
  "dict_type" varchar(200) COLLATE "pg_catalog"."default" DEFAULT ''::character varying,
  "sort" int4,
  "create_by" varchar(64) COLLATE "pg_catalog"."default" DEFAULT ''::character varying,
  "create_time" timestamp(6),
  "update_by" varchar(64) COLLATE "pg_catalog"."default" DEFAULT ''::character varying,
  "update_time" timestamp(6)
)
;
COMMENT ON COLUMN "ry-cay"."gen_table_column"."column_id" IS '编号';
COMMENT ON COLUMN "ry-cay"."gen_table_column"."table_id" IS '归属表编号';
COMMENT ON COLUMN "ry-cay"."gen_table_column"."column_name" IS '列名称';
COMMENT ON COLUMN "ry-cay"."gen_table_column"."column_comment" IS '列描述';
COMMENT ON COLUMN "ry-cay"."gen_table_column"."column_type" IS '列类型';
COMMENT ON COLUMN "ry-cay"."gen_table_column"."java_type" IS 'JAVA类型';
COMMENT ON COLUMN "ry-cay"."gen_table_column"."java_field" IS 'JAVA字段名';
COMMENT ON COLUMN "ry-cay"."gen_table_column"."is_pk" IS '是否主键（1是）';
COMMENT ON COLUMN "ry-cay"."gen_table_column"."is_increment" IS '是否自增（1是）';
COMMENT ON COLUMN "ry-cay"."gen_table_column"."is_required" IS '是否必填（1是）';
COMMENT ON COLUMN "ry-cay"."gen_table_column"."is_insert" IS '是否为插入字段（1是）';
COMMENT ON COLUMN "ry-cay"."gen_table_column"."is_edit" IS '是否编辑字段（1是）';
COMMENT ON COLUMN "ry-cay"."gen_table_column"."is_list" IS '是否列表字段（1是）';
COMMENT ON COLUMN "ry-cay"."gen_table_column"."is_query" IS '是否查询字段（1是）';
COMMENT ON COLUMN "ry-cay"."gen_table_column"."query_type" IS '查询方式（等于、不等于、大于、小于、范围）';
COMMENT ON COLUMN "ry-cay"."gen_table_column"."html_type" IS '显示类型（文本框、文本域、下拉框、复选框、单选框、日期控件）';
COMMENT ON COLUMN "ry-cay"."gen_table_column"."dict_type" IS '字典类型';
COMMENT ON COLUMN "ry-cay"."gen_table_column"."sort" IS '排序';
COMMENT ON COLUMN "ry-cay"."gen_table_column"."create_by" IS '创建者';
COMMENT ON COLUMN "ry-cay"."gen_table_column"."create_time" IS '创建时间';
COMMENT ON COLUMN "ry-cay"."gen_table_column"."update_by" IS '更新者';
COMMENT ON COLUMN "ry-cay"."gen_table_column"."update_time" IS '更新时间';
COMMENT ON TABLE "ry-cay"."gen_table_column" IS '代码生成业务表字段';

-- ----------------------------
-- Records of gen_table_column
-- ----------------------------

-- ----------------------------
-- Table structure for project
-- ----------------------------
DROP TABLE IF EXISTS "ry-cay"."project";
CREATE TABLE "ry-cay"."project" (
  "id" int8 NOT NULL,
  "model" varchar COLLATE "pg_catalog"."default" NOT NULL,
  "name" varchar COLLATE "pg_catalog"."default",
  "description" varchar COLLATE "pg_catalog"."default",
  "createdAt" timestamp(6) DEFAULT now(),
  "updatedAt" timestamp(6) DEFAULT now(),
  "district" varchar COLLATE "pg_catalog"."default",
  "status" int4 DEFAULT 1,
  "cover" varchar COLLATE "pg_catalog"."default",
  "generatedBy" varchar COLLATE "pg_catalog"."default",
  "keeper" varchar COLLATE "pg_catalog"."default",
  "deletedAt" timestamp(6)
)
;
COMMENT ON COLUMN "ry-cay"."project"."id" IS '项目ID';
COMMENT ON COLUMN "ry-cay"."project"."model" IS '项目模型';
COMMENT ON COLUMN "ry-cay"."project"."name" IS '项目名称';
COMMENT ON COLUMN "ry-cay"."project"."description" IS '项目描述';

-- ----------------------------
-- Records of project
-- ----------------------------
INSERT INTO "ry-cay"."project" VALUES (1, '无', '智慧楼宇', '智能监控', '2024-08-09 18:24:30', '2024-08-09 18:24:33', 'B座', 1, '无', '李', '李', NULL);

-- ----------------------------
-- Table structure for project_application
-- ----------------------------
DROP TABLE IF EXISTS "ry-cay"."project_application";
CREATE TABLE "ry-cay"."project_application" (
  "id" int8 NOT NULL,
  "name" varchar(255) COLLATE "pg_catalog"."default" NOT NULL,
  "generated" varchar(255) COLLATE "pg_catalog"."default",
  "created_time" timestamp(6),
  "description" varchar COLLATE "pg_catalog"."default",
  "file" varchar(255) COLLATE "pg_catalog"."default",
  "course" varchar(255) COLLATE "pg_catalog"."default",
  "status" int4,
  "version" varchar COLLATE "pg_catalog"."default",
  "pre_application" varchar COLLATE "pg_catalog"."default",
  "logo" varchar COLLATE "pg_catalog"."default",
  "version_status" int4,
  "parent_version" varchar COLLATE "pg_catalog"."default"
)
;
COMMENT ON COLUMN "ry-cay"."project_application"."id" IS '应用id';
COMMENT ON COLUMN "ry-cay"."project_application"."name" IS '应用名称';
COMMENT ON COLUMN "ry-cay"."project_application"."generated" IS '创建人';
COMMENT ON COLUMN "ry-cay"."project_application"."created_time" IS '创建时间';
COMMENT ON COLUMN "ry-cay"."project_application"."description" IS '应用描述';
COMMENT ON COLUMN "ry-cay"."project_application"."file" IS '应用文件';
COMMENT ON COLUMN "ry-cay"."project_application"."course" IS '教程文件';

-- ----------------------------
-- Records of project_application
-- ----------------------------

-- ----------------------------
-- Table structure for project_department
-- ----------------------------
DROP TABLE IF EXISTS "ry-cay"."project_department";
CREATE TABLE "ry-cay"."project_department" (
  "id" int8,
  "name" varchar COLLATE "pg_catalog"."default",
  "description" varchar COLLATE "pg_catalog"."default",
  "parentId" int8,
  "generatedBy" varchar COLLATE "pg_catalog"."default",
  "projectId" int8,
  "createdAt" timestamp(6) DEFAULT now(),
  "updatedAt" timestamp(6) DEFAULT now(),
  "deletedAt" timestamp(6),
  "tiers" varchar COLLATE "pg_catalog"."default"
)
;
COMMENT ON TABLE "ry-cay"."project_department" IS '组织';

-- ----------------------------
-- Records of project_department
-- ----------------------------
INSERT INTO "ry-cay"."project_department" VALUES (1, 'a', 'f', 0, '1', 1, '2024-10-11 02:41:38.329971', '2024-10-11 02:41:38.329971', NULL, NULL);

-- ----------------------------
-- Table structure for project_link_by_organization
-- ----------------------------
DROP TABLE IF EXISTS "ry-cay"."project_link_by_organization";
CREATE TABLE "ry-cay"."project_link_by_organization" (
  "id" varchar COLLATE "pg_catalog"."default" NOT NULL,
  "projectId" varchar COLLATE "pg_catalog"."default" NOT NULL,
  "organizationId" varchar COLLATE "pg_catalog"."default" NOT NULL,
  "generatedBy" varchar COLLATE "pg_catalog"."default" NOT NULL,
  "createdAt" timestamp(6) DEFAULT now(),
  "updatedAt" timestamp(6) DEFAULT now(),
  "deleted_time" timestamp(6)
)
;

-- ----------------------------
-- Records of project_link_by_organization
-- ----------------------------

-- ----------------------------
-- Table structure for project_organization
-- ----------------------------
DROP TABLE IF EXISTS "ry-cay"."project_organization";
CREATE TABLE "ry-cay"."project_organization" (
  "name" varchar COLLATE "pg_catalog"."default",
  "description" varchar COLLATE "pg_catalog"."default",
  "cover" varchar COLLATE "pg_catalog"."default",
  "generatedBy" int8,
  "createdAt" timestamp(6) DEFAULT now(),
  "updatedAt" timestamp(6) DEFAULT now(),
  "id" int8 NOT NULL,
  "parentId" int8,
  "status" int4 DEFAULT 1,
  "district" varchar COLLATE "pg_catalog"."default",
  "deletedAt" timestamp(6),
  "chain" varchar COLLATE "pg_catalog"."default"
)
;
COMMENT ON TABLE "ry-cay"."project_organization" IS '父级链路追踪';

-- ----------------------------
-- Records of project_organization
-- ----------------------------
INSERT INTO "ry-cay"."project_organization" VALUES ('o1', 'w', 'w', NULL, '2024-10-11 02:09:23.519561', '2024-10-11 02:09:23.519561', 1, NULL, 1, NULL, NULL, NULL);

-- ----------------------------
-- Table structure for project_organization_department
-- ----------------------------
DROP TABLE IF EXISTS "ry-cay"."project_organization_department";
CREATE TABLE "ry-cay"."project_organization_department" (
  "id" int8,
  "name" varchar COLLATE "pg_catalog"."default",
  "description" varchar COLLATE "pg_catalog"."default",
  "parentId" int8,
  "createdAt" timestamp(6) DEFAULT now(),
  "updatedAt" timestamp(6) DEFAULT now(),
  "generatedBy" varchar COLLATE "pg_catalog"."default",
  "organizationId" varchar COLLATE "pg_catalog"."default",
  "deletedAt" timestamp(6),
  "tiers" varchar COLLATE "pg_catalog"."default"
)
;

-- ----------------------------
-- Records of project_organization_department
-- ----------------------------

-- ----------------------------
-- Table structure for project_product_category
-- ----------------------------
DROP TABLE IF EXISTS "ry-cay"."project_product_category";
CREATE TABLE "ry-cay"."project_product_category" (
  "id" int8 NOT NULL,
  "name" varchar(255) COLLATE "pg_catalog"."default",
  "remark" varchar(255) COLLATE "pg_catalog"."default",
  "type" varchar(255) COLLATE "pg_catalog"."default",
  "create_time" timestamp(6),
  "update_time" timestamp(6),
  "generated_by" varchar(255) COLLATE "pg_catalog"."default"
)
;

-- ----------------------------
-- Records of project_product_category
-- ----------------------------
INSERT INTO "ry-cay"."project_product_category" VALUES (1, '智慧工程', '无', '无', '2024-08-09 18:55:19', '2024-08-09 18:55:22', '李');

-- ----------------------------
-- Table structure for qrtz_blob_triggers
-- ----------------------------
DROP TABLE IF EXISTS "ry-cay"."qrtz_blob_triggers";
CREATE TABLE "ry-cay"."qrtz_blob_triggers" (
  "sched_name" varchar(120) COLLATE "pg_catalog"."default" NOT NULL,
  "trigger_name" varchar(200) COLLATE "pg_catalog"."default" NOT NULL,
  "trigger_group" varchar(200) COLLATE "pg_catalog"."default" NOT NULL,
  "blob_data" bytea
)
;
COMMENT ON COLUMN "ry-cay"."qrtz_blob_triggers"."sched_name" IS '调度名称';
COMMENT ON COLUMN "ry-cay"."qrtz_blob_triggers"."trigger_name" IS 'qrtz_triggers表trigger_name的外键';
COMMENT ON COLUMN "ry-cay"."qrtz_blob_triggers"."trigger_group" IS 'qrtz_triggers表trigger_group的外键';
COMMENT ON COLUMN "ry-cay"."qrtz_blob_triggers"."blob_data" IS '存放持久化Trigger对象';
COMMENT ON TABLE "ry-cay"."qrtz_blob_triggers" IS 'Blob类型的触发器表';

-- ----------------------------
-- Records of qrtz_blob_triggers
-- ----------------------------

-- ----------------------------
-- Table structure for qrtz_calendars
-- ----------------------------
DROP TABLE IF EXISTS "ry-cay"."qrtz_calendars";
CREATE TABLE "ry-cay"."qrtz_calendars" (
  "sched_name" varchar(120) COLLATE "pg_catalog"."default" NOT NULL,
  "calendar_name" varchar(200) COLLATE "pg_catalog"."default" NOT NULL,
  "calendar" bytea NOT NULL
)
;
COMMENT ON COLUMN "ry-cay"."qrtz_calendars"."sched_name" IS '调度名称';
COMMENT ON COLUMN "ry-cay"."qrtz_calendars"."calendar_name" IS '日历名称';
COMMENT ON COLUMN "ry-cay"."qrtz_calendars"."calendar" IS '存放持久化calendar对象';
COMMENT ON TABLE "ry-cay"."qrtz_calendars" IS '日历信息表';

-- ----------------------------
-- Records of qrtz_calendars
-- ----------------------------

-- ----------------------------
-- Table structure for qrtz_cron_triggers
-- ----------------------------
DROP TABLE IF EXISTS "ry-cay"."qrtz_cron_triggers";
CREATE TABLE "ry-cay"."qrtz_cron_triggers" (
  "sched_name" varchar(120) COLLATE "pg_catalog"."default" NOT NULL,
  "trigger_name" varchar(200) COLLATE "pg_catalog"."default" NOT NULL,
  "trigger_group" varchar(200) COLLATE "pg_catalog"."default" NOT NULL,
  "cron_expression" varchar(120) COLLATE "pg_catalog"."default" NOT NULL,
  "time_zone_id" varchar(80) COLLATE "pg_catalog"."default"
)
;
COMMENT ON COLUMN "ry-cay"."qrtz_cron_triggers"."sched_name" IS '调度名称';
COMMENT ON COLUMN "ry-cay"."qrtz_cron_triggers"."trigger_name" IS 'qrtz_triggers表trigger_name的外键';
COMMENT ON COLUMN "ry-cay"."qrtz_cron_triggers"."trigger_group" IS 'qrtz_triggers表trigger_group的外键';
COMMENT ON COLUMN "ry-cay"."qrtz_cron_triggers"."cron_expression" IS 'cron表达式';
COMMENT ON COLUMN "ry-cay"."qrtz_cron_triggers"."time_zone_id" IS '时区';
COMMENT ON TABLE "ry-cay"."qrtz_cron_triggers" IS 'Cron类型的触发器表';

-- ----------------------------
-- Records of qrtz_cron_triggers
-- ----------------------------

-- ----------------------------
-- Table structure for qrtz_fired_triggers
-- ----------------------------
DROP TABLE IF EXISTS "ry-cay"."qrtz_fired_triggers";
CREATE TABLE "ry-cay"."qrtz_fired_triggers" (
  "sched_name" varchar(120) COLLATE "pg_catalog"."default" NOT NULL,
  "entry_id" varchar(95) COLLATE "pg_catalog"."default" NOT NULL,
  "trigger_name" varchar(200) COLLATE "pg_catalog"."default" NOT NULL,
  "trigger_group" varchar(200) COLLATE "pg_catalog"."default" NOT NULL,
  "instance_name" varchar(200) COLLATE "pg_catalog"."default" NOT NULL,
  "fired_time" int8 NOT NULL,
  "sched_time" int8 NOT NULL,
  "priority" int4 NOT NULL,
  "state" varchar(16) COLLATE "pg_catalog"."default" NOT NULL,
  "job_name" varchar(200) COLLATE "pg_catalog"."default",
  "job_group" varchar(200) COLLATE "pg_catalog"."default",
  "is_nonconcurrent" bool,
  "requests_recovery" bool
)
;
COMMENT ON COLUMN "ry-cay"."qrtz_fired_triggers"."sched_name" IS '调度名称';
COMMENT ON COLUMN "ry-cay"."qrtz_fired_triggers"."entry_id" IS '调度器实例id';
COMMENT ON COLUMN "ry-cay"."qrtz_fired_triggers"."trigger_name" IS 'qrtz_triggers表trigger_name的外键';
COMMENT ON COLUMN "ry-cay"."qrtz_fired_triggers"."trigger_group" IS 'qrtz_triggers表trigger_group的外键';
COMMENT ON COLUMN "ry-cay"."qrtz_fired_triggers"."instance_name" IS '调度器实例名';
COMMENT ON COLUMN "ry-cay"."qrtz_fired_triggers"."fired_time" IS '触发的时间';
COMMENT ON COLUMN "ry-cay"."qrtz_fired_triggers"."sched_time" IS '定时器制定的时间';
COMMENT ON COLUMN "ry-cay"."qrtz_fired_triggers"."priority" IS '优先级';
COMMENT ON COLUMN "ry-cay"."qrtz_fired_triggers"."state" IS '状态';
COMMENT ON COLUMN "ry-cay"."qrtz_fired_triggers"."job_name" IS '任务名称';
COMMENT ON COLUMN "ry-cay"."qrtz_fired_triggers"."job_group" IS '任务组名';
COMMENT ON COLUMN "ry-cay"."qrtz_fired_triggers"."is_nonconcurrent" IS '是否并发';
COMMENT ON COLUMN "ry-cay"."qrtz_fired_triggers"."requests_recovery" IS '是否接受恢复执行';
COMMENT ON TABLE "ry-cay"."qrtz_fired_triggers" IS '已触发的触发器表';

-- ----------------------------
-- Records of qrtz_fired_triggers
-- ----------------------------

-- ----------------------------
-- Table structure for qrtz_job_details
-- ----------------------------
DROP TABLE IF EXISTS "ry-cay"."qrtz_job_details";
CREATE TABLE "ry-cay"."qrtz_job_details" (
  "sched_name" varchar(120) COLLATE "pg_catalog"."default" NOT NULL,
  "job_name" varchar(200) COLLATE "pg_catalog"."default" NOT NULL,
  "job_group" varchar(200) COLLATE "pg_catalog"."default" NOT NULL,
  "description" varchar(250) COLLATE "pg_catalog"."default",
  "job_class_name" varchar(250) COLLATE "pg_catalog"."default" NOT NULL,
  "is_durable" bool NOT NULL,
  "is_nonconcurrent" bool NOT NULL,
  "is_update_data" bool NOT NULL,
  "requests_recovery" bool NOT NULL,
  "job_data" bytea
)
;
COMMENT ON COLUMN "ry-cay"."qrtz_job_details"."sched_name" IS '调度名称';
COMMENT ON COLUMN "ry-cay"."qrtz_job_details"."job_name" IS '任务名称';
COMMENT ON COLUMN "ry-cay"."qrtz_job_details"."job_group" IS '任务组名';
COMMENT ON COLUMN "ry-cay"."qrtz_job_details"."description" IS '相关介绍';
COMMENT ON COLUMN "ry-cay"."qrtz_job_details"."job_class_name" IS '执行任务类名称';
COMMENT ON COLUMN "ry-cay"."qrtz_job_details"."is_durable" IS '是否持久化';
COMMENT ON COLUMN "ry-cay"."qrtz_job_details"."is_nonconcurrent" IS '是否并发';
COMMENT ON COLUMN "ry-cay"."qrtz_job_details"."is_update_data" IS '是否更新数据';
COMMENT ON COLUMN "ry-cay"."qrtz_job_details"."requests_recovery" IS '是否接受恢复执行';
COMMENT ON COLUMN "ry-cay"."qrtz_job_details"."job_data" IS '存放持久化job对象';
COMMENT ON TABLE "ry-cay"."qrtz_job_details" IS '任务详细信息表';

-- ----------------------------
-- Records of qrtz_job_details
-- ----------------------------

-- ----------------------------
-- Table structure for qrtz_locks
-- ----------------------------
DROP TABLE IF EXISTS "ry-cay"."qrtz_locks";
CREATE TABLE "ry-cay"."qrtz_locks" (
  "sched_name" varchar(120) COLLATE "pg_catalog"."default" NOT NULL,
  "lock_name" varchar(40) COLLATE "pg_catalog"."default" NOT NULL
)
;
COMMENT ON COLUMN "ry-cay"."qrtz_locks"."sched_name" IS '调度名称';
COMMENT ON COLUMN "ry-cay"."qrtz_locks"."lock_name" IS '悲观锁名称';
COMMENT ON TABLE "ry-cay"."qrtz_locks" IS '存储的悲观锁信息表';

-- ----------------------------
-- Records of qrtz_locks
-- ----------------------------

-- ----------------------------
-- Table structure for qrtz_paused_trigger_grps
-- ----------------------------
DROP TABLE IF EXISTS "ry-cay"."qrtz_paused_trigger_grps";
CREATE TABLE "ry-cay"."qrtz_paused_trigger_grps" (
  "sched_name" varchar(120) COLLATE "pg_catalog"."default" NOT NULL,
  "trigger_group" varchar(200) COLLATE "pg_catalog"."default" NOT NULL
)
;
COMMENT ON COLUMN "ry-cay"."qrtz_paused_trigger_grps"."sched_name" IS '调度名称';
COMMENT ON COLUMN "ry-cay"."qrtz_paused_trigger_grps"."trigger_group" IS 'qrtz_triggers表trigger_group的外键';
COMMENT ON TABLE "ry-cay"."qrtz_paused_trigger_grps" IS '暂停的触发器表';

-- ----------------------------
-- Records of qrtz_paused_trigger_grps
-- ----------------------------

-- ----------------------------
-- Table structure for qrtz_scheduler_state
-- ----------------------------
DROP TABLE IF EXISTS "ry-cay"."qrtz_scheduler_state";
CREATE TABLE "ry-cay"."qrtz_scheduler_state" (
  "sched_name" varchar(120) COLLATE "pg_catalog"."default" NOT NULL,
  "instance_name" varchar(200) COLLATE "pg_catalog"."default" NOT NULL,
  "last_checkin_time" int8 NOT NULL,
  "checkin_interval" int8 NOT NULL
)
;
COMMENT ON COLUMN "ry-cay"."qrtz_scheduler_state"."sched_name" IS '调度名称';
COMMENT ON COLUMN "ry-cay"."qrtz_scheduler_state"."instance_name" IS '实例名称';
COMMENT ON COLUMN "ry-cay"."qrtz_scheduler_state"."last_checkin_time" IS '上次检查时间';
COMMENT ON COLUMN "ry-cay"."qrtz_scheduler_state"."checkin_interval" IS '检查间隔时间';
COMMENT ON TABLE "ry-cay"."qrtz_scheduler_state" IS '调度器状态表';

-- ----------------------------
-- Records of qrtz_scheduler_state
-- ----------------------------

-- ----------------------------
-- Table structure for qrtz_simple_triggers
-- ----------------------------
DROP TABLE IF EXISTS "ry-cay"."qrtz_simple_triggers";
CREATE TABLE "ry-cay"."qrtz_simple_triggers" (
  "sched_name" varchar(120) COLLATE "pg_catalog"."default" NOT NULL,
  "trigger_name" varchar(200) COLLATE "pg_catalog"."default" NOT NULL,
  "trigger_group" varchar(200) COLLATE "pg_catalog"."default" NOT NULL,
  "repeat_count" int8 NOT NULL,
  "repeat_interval" int8 NOT NULL,
  "times_triggered" int8 NOT NULL
)
;
COMMENT ON COLUMN "ry-cay"."qrtz_simple_triggers"."sched_name" IS '调度名称';
COMMENT ON COLUMN "ry-cay"."qrtz_simple_triggers"."trigger_name" IS 'qrtz_triggers表trigger_name的外键';
COMMENT ON COLUMN "ry-cay"."qrtz_simple_triggers"."trigger_group" IS 'qrtz_triggers表trigger_group的外键';
COMMENT ON COLUMN "ry-cay"."qrtz_simple_triggers"."repeat_count" IS '重复的次数统计';
COMMENT ON COLUMN "ry-cay"."qrtz_simple_triggers"."repeat_interval" IS '重复的间隔时间';
COMMENT ON COLUMN "ry-cay"."qrtz_simple_triggers"."times_triggered" IS '已经触发的次数';
COMMENT ON TABLE "ry-cay"."qrtz_simple_triggers" IS '简单触发器的信息表';

-- ----------------------------
-- Records of qrtz_simple_triggers
-- ----------------------------

-- ----------------------------
-- Table structure for qrtz_simprop_triggers
-- ----------------------------
DROP TABLE IF EXISTS "ry-cay"."qrtz_simprop_triggers";
CREATE TABLE "ry-cay"."qrtz_simprop_triggers" (
  "sched_name" varchar(120) COLLATE "pg_catalog"."default" NOT NULL,
  "trigger_name" varchar(200) COLLATE "pg_catalog"."default" NOT NULL,
  "trigger_group" varchar(200) COLLATE "pg_catalog"."default" NOT NULL,
  "str_prop_1" varchar(512) COLLATE "pg_catalog"."default",
  "str_prop_2" varchar(512) COLLATE "pg_catalog"."default",
  "str_prop_3" varchar(512) COLLATE "pg_catalog"."default",
  "int_prop_1" int4,
  "int_prop_2" int4,
  "long_prop_1" int8,
  "long_prop_2" int8,
  "dec_prop_1" numeric(13,4),
  "dec_prop_2" numeric(13,4),
  "bool_prop_1" bool,
  "bool_prop_2" bool
)
;
COMMENT ON COLUMN "ry-cay"."qrtz_simprop_triggers"."sched_name" IS '调度名称';
COMMENT ON COLUMN "ry-cay"."qrtz_simprop_triggers"."trigger_name" IS 'qrtz_triggers表trigger_name的外键';
COMMENT ON COLUMN "ry-cay"."qrtz_simprop_triggers"."trigger_group" IS 'qrtz_triggers表trigger_group的外键';
COMMENT ON COLUMN "ry-cay"."qrtz_simprop_triggers"."str_prop_1" IS 'String类型的trigger的第一个参数';
COMMENT ON COLUMN "ry-cay"."qrtz_simprop_triggers"."str_prop_2" IS 'String类型的trigger的第二个参数';
COMMENT ON COLUMN "ry-cay"."qrtz_simprop_triggers"."str_prop_3" IS 'String类型的trigger的第三个参数';
COMMENT ON COLUMN "ry-cay"."qrtz_simprop_triggers"."int_prop_1" IS 'int类型的trigger的第一个参数';
COMMENT ON COLUMN "ry-cay"."qrtz_simprop_triggers"."int_prop_2" IS 'int类型的trigger的第二个参数';
COMMENT ON COLUMN "ry-cay"."qrtz_simprop_triggers"."long_prop_1" IS 'long类型的trigger的第一个参数';
COMMENT ON COLUMN "ry-cay"."qrtz_simprop_triggers"."long_prop_2" IS 'long类型的trigger的第二个参数';
COMMENT ON COLUMN "ry-cay"."qrtz_simprop_triggers"."dec_prop_1" IS 'decimal类型的trigger的第一个参数';
COMMENT ON COLUMN "ry-cay"."qrtz_simprop_triggers"."dec_prop_2" IS 'decimal类型的trigger的第二个参数';
COMMENT ON COLUMN "ry-cay"."qrtz_simprop_triggers"."bool_prop_1" IS 'Boolean类型的trigger的第一个参数';
COMMENT ON COLUMN "ry-cay"."qrtz_simprop_triggers"."bool_prop_2" IS 'Boolean类型的trigger的第二个参数';
COMMENT ON TABLE "ry-cay"."qrtz_simprop_triggers" IS '同步机制的行锁表';

-- ----------------------------
-- Records of qrtz_simprop_triggers
-- ----------------------------

-- ----------------------------
-- Table structure for qrtz_triggers
-- ----------------------------
DROP TABLE IF EXISTS "ry-cay"."qrtz_triggers";
CREATE TABLE "ry-cay"."qrtz_triggers" (
  "sched_name" varchar(120) COLLATE "pg_catalog"."default" NOT NULL,
  "trigger_name" varchar(200) COLLATE "pg_catalog"."default" NOT NULL,
  "trigger_group" varchar(200) COLLATE "pg_catalog"."default" NOT NULL,
  "job_name" varchar(200) COLLATE "pg_catalog"."default" NOT NULL,
  "job_group" varchar(200) COLLATE "pg_catalog"."default" NOT NULL,
  "description" varchar(250) COLLATE "pg_catalog"."default",
  "next_fire_time" int8,
  "prev_fire_time" int8,
  "priority" int4,
  "trigger_state" varchar(16) COLLATE "pg_catalog"."default" NOT NULL,
  "trigger_type" varchar(8) COLLATE "pg_catalog"."default" NOT NULL,
  "start_time" int8 NOT NULL,
  "end_time" int8,
  "calendar_name" varchar(200) COLLATE "pg_catalog"."default",
  "misfire_instr" int2,
  "job_data" bytea
)
;
COMMENT ON COLUMN "ry-cay"."qrtz_triggers"."sched_name" IS '调度名称';
COMMENT ON COLUMN "ry-cay"."qrtz_triggers"."trigger_name" IS '触发器的名字';
COMMENT ON COLUMN "ry-cay"."qrtz_triggers"."trigger_group" IS '触发器所属组的名字';
COMMENT ON COLUMN "ry-cay"."qrtz_triggers"."job_name" IS 'qrtz_job_details表job_name的外键';
COMMENT ON COLUMN "ry-cay"."qrtz_triggers"."job_group" IS 'qrtz_job_details表job_group的外键';
COMMENT ON COLUMN "ry-cay"."qrtz_triggers"."description" IS '相关介绍';
COMMENT ON COLUMN "ry-cay"."qrtz_triggers"."next_fire_time" IS '上一次触发时间（毫秒）';
COMMENT ON COLUMN "ry-cay"."qrtz_triggers"."prev_fire_time" IS '下一次触发时间（默认为-1表示不触发）';
COMMENT ON COLUMN "ry-cay"."qrtz_triggers"."priority" IS '优先级';
COMMENT ON COLUMN "ry-cay"."qrtz_triggers"."trigger_state" IS '触发器状态';
COMMENT ON COLUMN "ry-cay"."qrtz_triggers"."trigger_type" IS '触发器的类型';
COMMENT ON COLUMN "ry-cay"."qrtz_triggers"."start_time" IS '开始时间';
COMMENT ON COLUMN "ry-cay"."qrtz_triggers"."end_time" IS '结束时间';
COMMENT ON COLUMN "ry-cay"."qrtz_triggers"."calendar_name" IS '日程表名称';
COMMENT ON COLUMN "ry-cay"."qrtz_triggers"."misfire_instr" IS '补偿执行的策略';
COMMENT ON COLUMN "ry-cay"."qrtz_triggers"."job_data" IS '存放持久化job对象';
COMMENT ON TABLE "ry-cay"."qrtz_triggers" IS '触发器详细信息表';

-- ----------------------------
-- Records of qrtz_triggers
-- ----------------------------

-- ----------------------------
-- Table structure for sys_config
-- ----------------------------
DROP TABLE IF EXISTS "ry-cay"."sys_config";
CREATE TABLE "ry-cay"."sys_config" (
  "config_id" int8 NOT NULL DEFAULT nextval('"ry-cay".sys_config_config_id_seq'::regclass),
  "config_name" varchar(100) COLLATE "pg_catalog"."default" DEFAULT '0'::character varying,
  "config_key" varchar(100) COLLATE "pg_catalog"."default" DEFAULT ''::character varying,
  "config_value" varchar(100) COLLATE "pg_catalog"."default" DEFAULT ''::character varying,
  "config_type" char(1) COLLATE "pg_catalog"."default" DEFAULT ''::bpchar,
  "create_by" varchar(64) COLLATE "pg_catalog"."default" DEFAULT ''::character varying,
  "create_time" timestamp(6),
  "update_by" varchar(64) COLLATE "pg_catalog"."default" DEFAULT ''::character varying,
  "update_time" timestamp(6),
  "remark" varchar(500) COLLATE "pg_catalog"."default" DEFAULT ''::character varying
)
;
COMMENT ON COLUMN "ry-cay"."sys_config"."config_id" IS '参数主键';
COMMENT ON COLUMN "ry-cay"."sys_config"."config_name" IS '参数名称';
COMMENT ON COLUMN "ry-cay"."sys_config"."config_key" IS '参数键名';
COMMENT ON COLUMN "ry-cay"."sys_config"."config_value" IS '参数键值';
COMMENT ON COLUMN "ry-cay"."sys_config"."config_type" IS '系统内置（Y是 N否）';
COMMENT ON COLUMN "ry-cay"."sys_config"."create_by" IS '创建者';
COMMENT ON COLUMN "ry-cay"."sys_config"."create_time" IS '创建时间';
COMMENT ON COLUMN "ry-cay"."sys_config"."update_by" IS '更新者';
COMMENT ON COLUMN "ry-cay"."sys_config"."update_time" IS '更新时间';
COMMENT ON COLUMN "ry-cay"."sys_config"."remark" IS '备注';
COMMENT ON TABLE "ry-cay"."sys_config" IS '参数配置表';

-- ----------------------------
-- Records of sys_config
-- ----------------------------
INSERT INTO "ry-cay"."sys_config" VALUES (1, '主框架页-默认皮肤样式名称', 'sys.index.skinName', 'skin-blue', 'Y', 'admin', '2024-10-29 20:33:34.629215', '', NULL, '蓝色 skin-blue、绿色 skin-green、紫色 skin-purple、红色 skin-red、黄色 skin-yellow');
INSERT INTO "ry-cay"."sys_config" VALUES (2, '用户管理-账号初始密码', 'sys.user.initPassword', '123456', 'Y', 'admin', '2024-10-29 20:33:34.641104', '', NULL, '初始化密码 123456');
INSERT INTO "ry-cay"."sys_config" VALUES (3, '主框架页-侧边栏主题', 'sys.index.sideTheme', 'theme-dark', 'Y', 'admin', '2024-10-29 20:33:34.647056', '', NULL, '深色主题theme-dark，浅色主题theme-light');
INSERT INTO "ry-cay"."sys_config" VALUES (4, '账号自助-验证码开关', 'sys.account.captchaEnabled', 'true', 'Y', 'admin', '2024-10-29 20:33:34.658157', '', NULL, '是否开启验证码功能（true开启，false关闭）');
INSERT INTO "ry-cay"."sys_config" VALUES (5, '账号自助-是否开启用户注册功能', 'sys.account.registerUser', 'false', 'Y', 'admin', '2024-10-29 20:33:34.676157', '', NULL, '是否开启注册用户功能（true开启，false关闭）');
INSERT INTO "ry-cay"."sys_config" VALUES (6, '用户登录-黑名单列表', 'sys.login.blackIPList', '', 'Y', 'admin', '2024-10-29 20:33:34.698218', '', NULL, '设置登录IP黑名单限制，多个匹配项以;分隔，支持匹配（*通配、网段）');

-- ----------------------------
-- Table structure for sys_dept
-- ----------------------------
DROP TABLE IF EXISTS "ry-cay"."sys_dept";
CREATE TABLE "ry-cay"."sys_dept" (
  "dept_id" int8 NOT NULL DEFAULT nextval('"ry-cay".sys_dept_dept_id_seq'::regclass),
  "parent_id" int8 DEFAULT 0,
  "ancestors" varchar(50) COLLATE "pg_catalog"."default",
  "dept_name" varchar(30) COLLATE "pg_catalog"."default" DEFAULT ''::character varying,
  "order_num" int4 DEFAULT 0,
  "leader" varchar(20) COLLATE "pg_catalog"."default" DEFAULT ''::character varying,
  "phone" varchar(20) COLLATE "pg_catalog"."default" DEFAULT ''::character varying,
  "email" varchar(20) COLLATE "pg_catalog"."default" DEFAULT ''::character varying,
  "status" char(1) COLLATE "pg_catalog"."default" DEFAULT '0'::bpchar,
  "del_flag" char(1) COLLATE "pg_catalog"."default",
  "create_by" varchar(64) COLLATE "pg_catalog"."default" DEFAULT ''::character varying,
  "create_time" timestamp(6),
  "update_by" varchar(64) COLLATE "pg_catalog"."default" DEFAULT ''::character varying,
  "update_time" timestamp(6)
)
;
COMMENT ON COLUMN "ry-cay"."sys_dept"."dept_id" IS '部门id';
COMMENT ON COLUMN "ry-cay"."sys_dept"."parent_id" IS '父部门id';
COMMENT ON COLUMN "ry-cay"."sys_dept"."ancestors" IS '祖级列表';
COMMENT ON COLUMN "ry-cay"."sys_dept"."dept_name" IS '部门名称';
COMMENT ON COLUMN "ry-cay"."sys_dept"."order_num" IS '显示顺序';
COMMENT ON COLUMN "ry-cay"."sys_dept"."leader" IS '负责人';
COMMENT ON COLUMN "ry-cay"."sys_dept"."phone" IS '联系电话';
COMMENT ON COLUMN "ry-cay"."sys_dept"."email" IS '邮箱';
COMMENT ON COLUMN "ry-cay"."sys_dept"."status" IS '部门状态:0正常,1停用';
COMMENT ON COLUMN "ry-cay"."sys_dept"."del_flag" IS '删除标志（0代表存在 2代表删除）';
COMMENT ON COLUMN "ry-cay"."sys_dept"."create_by" IS '创建者';
COMMENT ON COLUMN "ry-cay"."sys_dept"."create_time" IS '创建时间';
COMMENT ON COLUMN "ry-cay"."sys_dept"."update_by" IS '更新者';
COMMENT ON COLUMN "ry-cay"."sys_dept"."update_time" IS '更新时间';
COMMENT ON TABLE "ry-cay"."sys_dept" IS '部门表';

-- ----------------------------
-- Records of sys_dept
-- ----------------------------
INSERT INTO "ry-cay"."sys_dept" VALUES (100, 0, '0', '若依科技', 0, '若依', '15888888888', 'ry@qq.com', '0', '0', 'admin', '2024-10-29 20:33:29.623372', '', NULL);
INSERT INTO "ry-cay"."sys_dept" VALUES (101, 100, '0,100', '深圳总公司', 1, '若依', '15888888888', 'ry@qq.com', '0', '0', 'admin', '2024-10-29 20:33:29.645439', '', NULL);
INSERT INTO "ry-cay"."sys_dept" VALUES (102, 100, '0,100', '长沙分公司', 2, '若依', '15888888888', 'ry@qq.com', '0', '0', 'admin', '2024-10-29 20:33:29.653002', '', NULL);
INSERT INTO "ry-cay"."sys_dept" VALUES (103, 101, '0,100,101', '研发部门', 1, '若依', '15888888888', 'ry@qq.com', '0', '0', 'admin', '2024-10-29 20:33:29.667168', '', NULL);
INSERT INTO "ry-cay"."sys_dept" VALUES (104, 101, '0,100,101', '市场部门', 2, '若依', '15888888888', 'ry@qq.com', '0', '0', 'admin', '2024-10-29 20:33:29.672115', '', NULL);
INSERT INTO "ry-cay"."sys_dept" VALUES (105, 101, '0,100,101', '测试部门', 3, '若依', '15888888888', 'ry@qq.com', '0', '0', 'admin', '2024-10-29 20:33:29.689063', '', NULL);
INSERT INTO "ry-cay"."sys_dept" VALUES (106, 101, '0,100,101', '财务部门', 4, '若依', '15888888888', 'ry@qq.com', '0', '0', 'admin', '2024-10-29 20:33:29.701183', '', NULL);
INSERT INTO "ry-cay"."sys_dept" VALUES (107, 101, '0,100,101', '运维部门', 5, '若依', '15888888888', 'ry@qq.com', '0', '0', 'admin', '2024-10-29 20:33:29.712357', '', NULL);
INSERT INTO "ry-cay"."sys_dept" VALUES (108, 102, '0,100,102', '市场部门', 1, '若依', '15888888888', 'ry@qq.com', '0', '0', 'admin', '2024-10-29 20:33:29.745232', '', NULL);
INSERT INTO "ry-cay"."sys_dept" VALUES (109, 102, '0,100,102', '财务部门', 2, '若依', '15888888888', 'ry@qq.com', '0', '0', 'admin', '2024-10-29 20:33:29.751256', '', NULL);

-- ----------------------------
-- Table structure for sys_dict_data
-- ----------------------------
DROP TABLE IF EXISTS "ry-cay"."sys_dict_data";
CREATE TABLE "ry-cay"."sys_dict_data" (
  "dict_code" int8 NOT NULL DEFAULT nextval('"ry-cay".sys_dict_data_dict_code_seq'::regclass),
  "dict_sort" int4 DEFAULT 0,
  "dict_label" varchar(100) COLLATE "pg_catalog"."default" DEFAULT ''::character varying,
  "dict_value" varchar(100) COLLATE "pg_catalog"."default" DEFAULT ''::character varying,
  "dict_type" varchar(100) COLLATE "pg_catalog"."default" DEFAULT ''::character varying,
  "css_class" varchar(100) COLLATE "pg_catalog"."default",
  "list_class" varchar(100) COLLATE "pg_catalog"."default",
  "is_default" char(1) COLLATE "pg_catalog"."default",
  "status" char(1) COLLATE "pg_catalog"."default" DEFAULT '0'::bpchar,
  "create_by" varchar(64) COLLATE "pg_catalog"."default" DEFAULT ''::character varying,
  "create_time" timestamp(6),
  "update_by" varchar(64) COLLATE "pg_catalog"."default" DEFAULT ''::character varying,
  "update_time" timestamp(6),
  "remark" varchar(500) COLLATE "pg_catalog"."default" DEFAULT ''::character varying
)
;
COMMENT ON COLUMN "ry-cay"."sys_dict_data"."dict_code" IS '字典编码';
COMMENT ON COLUMN "ry-cay"."sys_dict_data"."dict_sort" IS '字典排序';
COMMENT ON COLUMN "ry-cay"."sys_dict_data"."dict_label" IS '字典标签';
COMMENT ON COLUMN "ry-cay"."sys_dict_data"."dict_value" IS '字典键值';
COMMENT ON COLUMN "ry-cay"."sys_dict_data"."dict_type" IS '字典类型';
COMMENT ON COLUMN "ry-cay"."sys_dict_data"."css_class" IS '样式属性（其他样式扩展）';
COMMENT ON COLUMN "ry-cay"."sys_dict_data"."list_class" IS '表格回显样式';
COMMENT ON COLUMN "ry-cay"."sys_dict_data"."is_default" IS '是否默认（Y是 N否）';
COMMENT ON COLUMN "ry-cay"."sys_dict_data"."status" IS '状态（0正常 1停用）';
COMMENT ON COLUMN "ry-cay"."sys_dict_data"."create_by" IS '创建者';
COMMENT ON COLUMN "ry-cay"."sys_dict_data"."create_time" IS '创建时间';
COMMENT ON COLUMN "ry-cay"."sys_dict_data"."update_by" IS '更新者';
COMMENT ON COLUMN "ry-cay"."sys_dict_data"."update_time" IS '更新时间';
COMMENT ON COLUMN "ry-cay"."sys_dict_data"."remark" IS '备注';
COMMENT ON TABLE "ry-cay"."sys_dict_data" IS '字典数据表';

-- ----------------------------
-- Records of sys_dict_data
-- ----------------------------
INSERT INTO "ry-cay"."sys_dict_data" VALUES (1, 1, '男', '0', 'sys_user_sex', '', '', 'Y', '0', 'admin', '2024-10-29 20:33:34.066235', '', NULL, '性别男');
INSERT INTO "ry-cay"."sys_dict_data" VALUES (2, 2, '女', '1', 'sys_user_sex', '', '', 'N', '0', 'admin', '2024-10-29 20:33:34.0775', '', NULL, '性别女');
INSERT INTO "ry-cay"."sys_dict_data" VALUES (3, 3, '未知', '2', 'sys_user_sex', '', '', 'N', '0', 'admin', '2024-10-29 20:33:34.099338', '', NULL, '性别未知');
INSERT INTO "ry-cay"."sys_dict_data" VALUES (4, 1, '显示', '0', 'sys_show_hide', '', 'primary', 'Y', '0', 'admin', '2024-10-29 20:33:34.11036', '', NULL, '显示菜单');
INSERT INTO "ry-cay"."sys_dict_data" VALUES (5, 2, '隐藏', '1', 'sys_show_hide', '', 'danger', 'N', '0', 'admin', '2024-10-29 20:33:34.121393', '', NULL, '隐藏菜单');
INSERT INTO "ry-cay"."sys_dict_data" VALUES (6, 1, '正常', '0', 'sys_normal_disable', '', 'primary', 'Y', '0', 'admin', '2024-10-29 20:33:34.129436', '', NULL, '正常状态');
INSERT INTO "ry-cay"."sys_dict_data" VALUES (7, 2, '停用', '1', 'sys_normal_disable', '', 'danger', 'N', '0', 'admin', '2024-10-29 20:33:34.140519', '', NULL, '停用状态');
INSERT INTO "ry-cay"."sys_dict_data" VALUES (8, 1, '正常', '0', 'sys_job_status', '', 'primary', 'Y', '0', 'admin', '2024-10-29 20:33:34.162018', '', NULL, '正常状态');
INSERT INTO "ry-cay"."sys_dict_data" VALUES (9, 2, '暂停', '1', 'sys_job_status', '', 'danger', 'N', '0', 'admin', '2024-10-29 20:33:34.173056', '', NULL, '停用状态');
INSERT INTO "ry-cay"."sys_dict_data" VALUES (10, 1, '默认', 'DEFAULT', 'sys_job_group', '', '', 'Y', '0', 'admin', '2024-10-29 20:33:34.181102', '', NULL, '默认分组');
INSERT INTO "ry-cay"."sys_dict_data" VALUES (11, 2, '系统', 'SYSTEM', 'sys_job_group', '', '', 'N', '0', 'admin', '2024-10-29 20:33:34.192104', '', NULL, '系统分组');
INSERT INTO "ry-cay"."sys_dict_data" VALUES (12, 1, '是', 'Y', 'sys_yes_no', '', 'primary', 'Y', '0', 'admin', '2024-10-29 20:33:34.203214', '', NULL, '系统默认是');
INSERT INTO "ry-cay"."sys_dict_data" VALUES (13, 2, '否', 'N', 'sys_yes_no', '', 'danger', 'N', '0', 'admin', '2024-10-29 20:33:34.21418', '', NULL, '系统默认否');
INSERT INTO "ry-cay"."sys_dict_data" VALUES (14, 1, '通知', '1', 'sys_notice_type', '', 'warning', 'Y', '0', 'admin', '2024-10-29 20:33:34.225264', '', NULL, '通知');
INSERT INTO "ry-cay"."sys_dict_data" VALUES (15, 2, '公告', '2', 'sys_notice_type', '', 'success', 'N', '0', 'admin', '2024-10-29 20:33:34.236275', '', NULL, '公告');
INSERT INTO "ry-cay"."sys_dict_data" VALUES (16, 1, '正常', '0', 'sys_notice_status', '', 'primary', 'Y', '0', 'admin', '2024-10-29 20:33:34.247325', '', NULL, '正常状态');
INSERT INTO "ry-cay"."sys_dict_data" VALUES (17, 2, '关闭', '1', 'sys_notice_status', '', 'danger', 'N', '0', 'admin', '2024-10-29 20:33:34.258381', '', NULL, '关闭状态');
INSERT INTO "ry-cay"."sys_dict_data" VALUES (18, 99, '其他', '0', 'sys_oper_type', '', 'info', 'N', '0', 'admin', '2024-10-29 20:33:34.268368', '', NULL, '其他操作');
INSERT INTO "ry-cay"."sys_dict_data" VALUES (19, 1, '新增', '1', 'sys_oper_type', '', 'info', 'N', '0', 'admin', '2024-10-29 20:33:34.283416', '', NULL, '新增操作');
INSERT INTO "ry-cay"."sys_dict_data" VALUES (20, 2, '修改', '2', 'sys_oper_type', '', 'info', 'N', '0', 'admin', '2024-10-29 20:33:34.289405', '', NULL, '修改操作');
INSERT INTO "ry-cay"."sys_dict_data" VALUES (21, 3, '删除', '3', 'sys_oper_type', '', 'danger', 'N', '0', 'admin', '2024-10-29 20:33:34.295432', '', NULL, '删除操作');
INSERT INTO "ry-cay"."sys_dict_data" VALUES (22, 4, '授权', '4', 'sys_oper_type', '', 'primary', 'N', '0', 'admin', '2024-10-29 20:33:34.311493', '', NULL, '授权操作');
INSERT INTO "ry-cay"."sys_dict_data" VALUES (23, 5, '导出', '5', 'sys_oper_type', '', 'warning', 'N', '0', 'admin', '2024-10-29 20:33:34.323045', '', NULL, '导出操作');
INSERT INTO "ry-cay"."sys_dict_data" VALUES (24, 6, '导入', '6', 'sys_oper_type', '', 'warning', 'N', '0', 'admin', '2024-10-29 20:33:34.334139', '', NULL, '导入操作');
INSERT INTO "ry-cay"."sys_dict_data" VALUES (25, 7, '强退', '7', 'sys_oper_type', '', 'danger', 'N', '0', 'admin', '2024-10-29 20:33:34.346095', '', NULL, '强退操作');
INSERT INTO "ry-cay"."sys_dict_data" VALUES (26, 8, '生成代码', '8', 'sys_oper_type', '', 'warning', 'N', '0', 'admin', '2024-10-29 20:33:34.357188', '', NULL, '生成操作');
INSERT INTO "ry-cay"."sys_dict_data" VALUES (27, 9, '清空数据', '9', 'sys_oper_type', '', 'danger', 'N', '0', 'admin', '2024-10-29 20:33:34.368233', '', NULL, '清空操作');
INSERT INTO "ry-cay"."sys_dict_data" VALUES (28, 1, '成功', '0', 'sys_common_status', '', 'primary', 'N', '0', 'admin', '2024-10-29 20:33:34.379228', '', NULL, '正常状态');
INSERT INTO "ry-cay"."sys_dict_data" VALUES (29, 2, '失败', '1', 'sys_common_status', '', 'danger', 'N', '0', 'admin', '2024-10-29 20:33:34.397244', '', NULL, '停用状态');
INSERT INTO "ry-cay"."sys_dict_data" VALUES (101, 1, 'PostgreSQL', 'PostgreSQL', 'database_type', '', 'primary', 'Y', '0', 'admin', '2024-10-29 20:33:34.408385', '', NULL, 'PostgreSQL数据库');
INSERT INTO "ry-cay"."sys_dict_data" VALUES (102, 2, 'Oracle', 'Oracle', 'database_type', '', 'default', 'N', '0', 'admin', '2024-10-29 20:33:34.419316', '', NULL, 'Oracle数据库');
INSERT INTO "ry-cay"."sys_dict_data" VALUES (103, 3, 'MySQL', 'MySQL', 'database_type', '', 'default', 'N', '0', 'admin', '2024-10-29 20:33:34.424329', '', NULL, 'MySQL数据库');
INSERT INTO "ry-cay"."sys_dict_data" VALUES (104, 4, 'DB2', 'DB2', 'database_type', '', 'default', 'N', '0', 'admin', '2024-10-29 20:33:34.438415', '', NULL, 'DB2数据库');

-- ----------------------------
-- Table structure for sys_dict_type
-- ----------------------------
DROP TABLE IF EXISTS "ry-cay"."sys_dict_type";
CREATE TABLE "ry-cay"."sys_dict_type" (
  "dict_id" int8 NOT NULL DEFAULT nextval('"ry-cay".sys_dict_type_dict_id_seq'::regclass),
  "dict_name" varchar(100) COLLATE "pg_catalog"."default" DEFAULT ''::character varying,
  "dict_type" varchar(100) COLLATE "pg_catalog"."default" DEFAULT ''::character varying,
  "status" char(1) COLLATE "pg_catalog"."default" DEFAULT '0'::bpchar,
  "create_by" varchar(64) COLLATE "pg_catalog"."default" DEFAULT ''::character varying,
  "create_time" timestamp(6),
  "update_by" varchar(64) COLLATE "pg_catalog"."default" DEFAULT ''::character varying,
  "update_time" timestamp(6),
  "remark" varchar(500) COLLATE "pg_catalog"."default" DEFAULT ''::character varying
)
;
COMMENT ON COLUMN "ry-cay"."sys_dict_type"."dict_id" IS '字典主键';
COMMENT ON COLUMN "ry-cay"."sys_dict_type"."dict_name" IS '字典名称';
COMMENT ON COLUMN "ry-cay"."sys_dict_type"."dict_type" IS '字典类型';
COMMENT ON COLUMN "ry-cay"."sys_dict_type"."status" IS '状态（0正常 1停用）';
COMMENT ON COLUMN "ry-cay"."sys_dict_type"."create_by" IS '创建者';
COMMENT ON COLUMN "ry-cay"."sys_dict_type"."create_time" IS '创建时间';
COMMENT ON COLUMN "ry-cay"."sys_dict_type"."update_by" IS '更新者';
COMMENT ON COLUMN "ry-cay"."sys_dict_type"."update_time" IS '更新时间';
COMMENT ON COLUMN "ry-cay"."sys_dict_type"."remark" IS '备注';
COMMENT ON TABLE "ry-cay"."sys_dict_type" IS '字典类型表';

-- ----------------------------
-- Records of sys_dict_type
-- ----------------------------
INSERT INTO "ry-cay"."sys_dict_type" VALUES (1, '用户性别', 'sys_user_sex', '0', 'admin', '2024-10-29 20:33:33.706368', '', NULL, '用户性别列表');
INSERT INTO "ry-cay"."sys_dict_type" VALUES (2, '菜单状态', 'sys_show_hide', '0', 'admin', '2024-10-29 20:33:33.715212', '', NULL, '菜单状态列表');
INSERT INTO "ry-cay"."sys_dict_type" VALUES (3, '系统开关', 'sys_normal_disable', '0', 'admin', '2024-10-29 20:33:33.727199', '', NULL, '系统开关列表');
INSERT INTO "ry-cay"."sys_dict_type" VALUES (4, '任务状态', 'sys_job_status', '0', 'admin', '2024-10-29 20:33:33.738193', '', NULL, '任务状态列表');
INSERT INTO "ry-cay"."sys_dict_type" VALUES (5, '任务分组', 'sys_job_group', '0', 'admin', '2024-10-29 20:33:33.749304', '', NULL, '任务分组列表');
INSERT INTO "ry-cay"."sys_dict_type" VALUES (6, '系统是否', 'sys_yes_no', '0', 'admin', '2024-10-29 20:33:33.760258', '', NULL, '系统是否列表');
INSERT INTO "ry-cay"."sys_dict_type" VALUES (7, '通知类型', 'sys_notice_type', '0', 'admin', '2024-10-29 20:33:33.767301', '', NULL, '通知类型列表');
INSERT INTO "ry-cay"."sys_dict_type" VALUES (8, '通知状态', 'sys_notice_status', '0', 'admin', '2024-10-29 20:33:33.778342', '', NULL, '通知状态列表');
INSERT INTO "ry-cay"."sys_dict_type" VALUES (9, '操作类型', 'sys_oper_type', '0', 'admin', '2024-10-29 20:33:33.800386', '', NULL, '操作类型列表');
INSERT INTO "ry-cay"."sys_dict_type" VALUES (10, '系统状态', 'sys_common_status', '0', 'admin', '2024-10-29 20:33:33.811433', '', NULL, '登录状态列表');
INSERT INTO "ry-cay"."sys_dict_type" VALUES (11, '数据库类型', 'database_type', '0', 'admin', '2024-10-29 20:33:33.818464', '', NULL, '本系统连接了几类数据源');

-- ----------------------------
-- Table structure for sys_job
-- ----------------------------
DROP TABLE IF EXISTS "ry-cay"."sys_job";
CREATE TABLE "ry-cay"."sys_job" (
  "job_id" int8 NOT NULL DEFAULT nextval('"ry-cay".sys_job_job_id_seq'::regclass),
  "job_name" varchar(64) COLLATE "pg_catalog"."default" NOT NULL DEFAULT ''::character varying,
  "job_group" varchar(64) COLLATE "pg_catalog"."default" NOT NULL DEFAULT ''::character varying,
  "invoke_target" varchar(500) COLLATE "pg_catalog"."default" NOT NULL,
  "cron_expression" varchar(255) COLLATE "pg_catalog"."default" DEFAULT ''::character varying,
  "misfire_policy" varchar(20) COLLATE "pg_catalog"."default" DEFAULT '3'::character varying,
  "concurrent" char(1) COLLATE "pg_catalog"."default" DEFAULT '1'::bpchar,
  "status" char(1) COLLATE "pg_catalog"."default" DEFAULT '0'::bpchar,
  "create_by" varchar(64) COLLATE "pg_catalog"."default" DEFAULT ''::character varying,
  "create_time" timestamp(6),
  "update_by" varchar(64) COLLATE "pg_catalog"."default" DEFAULT ''::character varying,
  "update_time" timestamp(6),
  "remark" varchar(500) COLLATE "pg_catalog"."default" DEFAULT ''::character varying
)
;
COMMENT ON COLUMN "ry-cay"."sys_job"."job_id" IS '任务ID';
COMMENT ON COLUMN "ry-cay"."sys_job"."job_name" IS '任务名称';
COMMENT ON COLUMN "ry-cay"."sys_job"."job_group" IS '任务组名';
COMMENT ON COLUMN "ry-cay"."sys_job"."invoke_target" IS '调用目标字符串';
COMMENT ON COLUMN "ry-cay"."sys_job"."cron_expression" IS 'cron执行表达式';
COMMENT ON COLUMN "ry-cay"."sys_job"."misfire_policy" IS '计划执行错误策略（1立即执行 2执行一次 3放弃执行）';
COMMENT ON COLUMN "ry-cay"."sys_job"."concurrent" IS '是否并发执行（0允许 1禁止）';
COMMENT ON COLUMN "ry-cay"."sys_job"."status" IS '状态（0正常 1暂停）';
COMMENT ON COLUMN "ry-cay"."sys_job"."create_by" IS '创建者';
COMMENT ON COLUMN "ry-cay"."sys_job"."create_time" IS '创建时间';
COMMENT ON COLUMN "ry-cay"."sys_job"."update_by" IS '更新者';
COMMENT ON COLUMN "ry-cay"."sys_job"."update_time" IS '更新时间';
COMMENT ON COLUMN "ry-cay"."sys_job"."remark" IS '备注信息';
COMMENT ON TABLE "ry-cay"."sys_job" IS '定时任务调度表';

-- ----------------------------
-- Records of sys_job
-- ----------------------------
INSERT INTO "ry-cay"."sys_job" VALUES (1, '系统默认（无参）', 'DEFAULT', 'ryTask.ryNoParams', '0/10 * * * * ?', '3', '1', '1', 'admin', '2024-10-29 20:33:35.116698', '', NULL, '');
INSERT INTO "ry-cay"."sys_job" VALUES (2, '系统默认（有参）', 'DEFAULT', 'ryTask.ryParams(''ry'')', '0/15 * * * * ?', '3', '1', '1', 'admin', '2024-10-29 20:33:35.128038', '', NULL, '');
INSERT INTO "ry-cay"."sys_job" VALUES (3, '系统默认（多参）', 'DEFAULT', 'ryTask.ryMultipleParams(''ry'', true, 2000L, 316.50D, 100)', '0/20 * * * * ?', '3', '1', '1', 'admin', '2024-10-29 20:33:35.139137', '', NULL, '');

-- ----------------------------
-- Table structure for sys_job_log
-- ----------------------------
DROP TABLE IF EXISTS "ry-cay"."sys_job_log";
CREATE TABLE "ry-cay"."sys_job_log" (
  "job_log_id" int8 NOT NULL DEFAULT nextval('"ry-cay".sys_job_log_job_log_id_seq'::regclass),
  "job_name" varchar(64) COLLATE "pg_catalog"."default" NOT NULL,
  "job_group" varchar(64) COLLATE "pg_catalog"."default" NOT NULL,
  "invoke_target" varchar(500) COLLATE "pg_catalog"."default" NOT NULL,
  "job_message" varchar(500) COLLATE "pg_catalog"."default",
  "status" char(1) COLLATE "pg_catalog"."default" DEFAULT '0'::bpchar,
  "exception_info" varchar(2000) COLLATE "pg_catalog"."default",
  "create_time" timestamp(6)
)
;
COMMENT ON COLUMN "ry-cay"."sys_job_log"."job_log_id" IS '任务日志ID';
COMMENT ON COLUMN "ry-cay"."sys_job_log"."job_name" IS '任务名称';
COMMENT ON COLUMN "ry-cay"."sys_job_log"."job_group" IS '任务组名';
COMMENT ON COLUMN "ry-cay"."sys_job_log"."invoke_target" IS '调用目标字符串';
COMMENT ON COLUMN "ry-cay"."sys_job_log"."job_message" IS '日志信息';
COMMENT ON COLUMN "ry-cay"."sys_job_log"."status" IS '执行状态（0正常 1失败）';
COMMENT ON COLUMN "ry-cay"."sys_job_log"."exception_info" IS '异常信息';
COMMENT ON COLUMN "ry-cay"."sys_job_log"."create_time" IS '创建时间';
COMMENT ON TABLE "ry-cay"."sys_job_log" IS '定时任务调度日志表';

-- ----------------------------
-- Records of sys_job_log
-- ----------------------------

-- ----------------------------
-- Table structure for sys_logininfor
-- ----------------------------
DROP TABLE IF EXISTS "ry-cay"."sys_logininfor";
CREATE TABLE "ry-cay"."sys_logininfor" (
  "info_id" int8 NOT NULL DEFAULT nextval('"ry-cay".sys_logininfor_info_id_seq'::regclass),
  "user_name" varchar(50) COLLATE "pg_catalog"."default" DEFAULT ''::character varying,
  "ipaddr" varchar(128) COLLATE "pg_catalog"."default" DEFAULT ''::character varying,
  "login_location" varchar(255) COLLATE "pg_catalog"."default" DEFAULT ''::character varying,
  "browser" varchar(50) COLLATE "pg_catalog"."default" DEFAULT ''::character varying,
  "os" varchar(50) COLLATE "pg_catalog"."default" DEFAULT ''::character varying,
  "status" char(1) COLLATE "pg_catalog"."default" DEFAULT '0'::bpchar,
  "msg" varchar(255) COLLATE "pg_catalog"."default" DEFAULT ''::character varying,
  "login_time" timestamp(6)
)
;
COMMENT ON COLUMN "ry-cay"."sys_logininfor"."info_id" IS '访问ID';
COMMENT ON COLUMN "ry-cay"."sys_logininfor"."user_name" IS '用户账号';
COMMENT ON COLUMN "ry-cay"."sys_logininfor"."ipaddr" IS '登录IP地址';
COMMENT ON COLUMN "ry-cay"."sys_logininfor"."login_location" IS '登录地点';
COMMENT ON COLUMN "ry-cay"."sys_logininfor"."browser" IS '浏览器类型';
COMMENT ON COLUMN "ry-cay"."sys_logininfor"."os" IS '操作系统';
COMMENT ON COLUMN "ry-cay"."sys_logininfor"."status" IS '登录状态 0成功 1失败';
COMMENT ON COLUMN "ry-cay"."sys_logininfor"."msg" IS '提示消息';
COMMENT ON COLUMN "ry-cay"."sys_logininfor"."login_time" IS '访问时间';
COMMENT ON TABLE "ry-cay"."sys_logininfor" IS '系统访问记录';

-- ----------------------------
-- Records of sys_logininfor
-- ----------------------------
INSERT INTO "ry-cay"."sys_logininfor" VALUES (100, 'admin', '127.0.0.1', '内网IP', 'Chrome 13', 'Windows 10', '0', '登录成功', '2024-10-30 11:33:56.469103');
INSERT INTO "ry-cay"."sys_logininfor" VALUES (120, 'admin', '127.0.0.1', '内网IP', 'Chrome 13', 'Windows 10', '0', '登录成功', '2024-10-30 14:32:48.914594');
INSERT INTO "ry-cay"."sys_logininfor" VALUES (140, 'admin', '127.0.0.1', '内网IP', 'Chrome 13', 'Windows 10', '0', '退出成功', '2024-10-30 14:46:37.760224');
INSERT INTO "ry-cay"."sys_logininfor" VALUES (141, 'admin', '127.0.0.1', '内网IP', 'Chrome 13', 'Windows 10', '0', '登录成功', '2024-10-30 14:46:55.433476');
INSERT INTO "ry-cay"."sys_logininfor" VALUES (160, 'admin', '127.0.0.1', '内网IP', 'Chrome 13', 'Windows 10', '0', '登录成功', '2024-10-31 11:30:26.281804');
INSERT INTO "ry-cay"."sys_logininfor" VALUES (180, 'admin', '127.0.0.1', '内网IP', 'Chrome 13', 'Windows 10', '1', '验证码已失效', '2024-10-31 14:49:24.823524');
INSERT INTO "ry-cay"."sys_logininfor" VALUES (181, 'admin', '127.0.0.1', '内网IP', 'Chrome 13', 'Windows 10', '0', '登录成功', '2024-10-31 14:49:28.519388');
INSERT INTO "ry-cay"."sys_logininfor" VALUES (182, 'admin', '127.0.0.1', '内网IP', 'Chrome 13', 'Windows 10', '0', '退出成功', '2024-10-31 14:51:26.122347');
INSERT INTO "ry-cay"."sys_logininfor" VALUES (183, 'admin', '127.0.0.1', '内网IP', 'Chrome 13', 'Windows 10', '0', '登录成功', '2024-10-31 14:51:38.372182');
INSERT INTO "ry-cay"."sys_logininfor" VALUES (200, NULL, '127.0.0.1', '内网IP', 'Chrome 13', 'Windows 10', '1', '验证码已失效', '2024-10-31 15:01:41.426312');
INSERT INTO "ry-cay"."sys_logininfor" VALUES (201, 'admin', '127.0.0.1', '内网IP', 'Chrome 13', 'Windows 10', '0', '退出成功', '2024-10-31 15:01:53.795387');
INSERT INTO "ry-cay"."sys_logininfor" VALUES (202, 'admin', '127.0.0.1', '内网IP', 'Chrome 13', 'Windows 10', '0', '登录成功', '2024-10-31 15:02:02.429307');
INSERT INTO "ry-cay"."sys_logininfor" VALUES (203, 'admin', '127.0.0.1', '内网IP', 'Chrome 13', 'Windows 10', '0', '退出成功', '2024-10-31 15:02:29.969266');
INSERT INTO "ry-cay"."sys_logininfor" VALUES (204, NULL, '127.0.0.1', '内网IP', 'Chrome 13', 'Windows 10', '1', '验证码已失效', '2024-10-31 15:03:04.472505');
INSERT INTO "ry-cay"."sys_logininfor" VALUES (220, NULL, '127.0.0.1', '内网IP', 'Chrome 13', 'Windows 10', '1', '* 必须填写', '2024-10-31 15:06:42.676831');
INSERT INTO "ry-cay"."sys_logininfor" VALUES (221, NULL, '127.0.0.1', '内网IP', 'Chrome 13', 'Windows 10', '1', '* 必须填写', '2024-10-31 15:07:05.854927');
INSERT INTO "ry-cay"."sys_logininfor" VALUES (222, NULL, '127.0.0.1', '内网IP', 'Chrome 13', 'Windows 10', '1', '* 必须填写', '2024-10-31 15:07:41.131348');
INSERT INTO "ry-cay"."sys_logininfor" VALUES (223, 'admin', '127.0.0.1', '内网IP', 'Chrome 13', 'Windows 10', '0', '登录成功', '2024-10-31 15:10:04.547898');
INSERT INTO "ry-cay"."sys_logininfor" VALUES (240, '1', '127.0.0.1', '内网IP', 'Chrome 13', 'Windows 10', '1', '用户不存在/密码错误', '2024-10-31 15:12:47.96424');
INSERT INTO "ry-cay"."sys_logininfor" VALUES (241, 'admin', '127.0.0.1', '内网IP', 'Chrome 13', 'Windows 10', '0', '登录成功', '2024-10-31 15:12:55.207376');
INSERT INTO "ry-cay"."sys_logininfor" VALUES (224, 'admin', '127.0.0.1', '内网IP', 'Chrome 13', 'Windows 10', '0', '登录成功', '2024-10-31 15:18:57.911107');
INSERT INTO "ry-cay"."sys_logininfor" VALUES (260, 'admin', '127.0.0.1', '内网IP', 'Chrome 13', 'Windows 10', '1', '密码输入错误1次', '2024-10-31 17:17:23.431776');
INSERT INTO "ry-cay"."sys_logininfor" VALUES (280, 'admin', '127.0.0.1', '内网IP', 'Chrome 13', 'Windows 10', '1', '用户不存在/密码错误', '2024-10-31 17:17:23.431483');
INSERT INTO "ry-cay"."sys_logininfor" VALUES (281, 'admin', '127.0.0.1', '内网IP', 'Chrome 13', 'Windows 10', '0', '登录成功', '2024-10-31 17:17:31.726094');
INSERT INTO "ry-cay"."sys_logininfor" VALUES (261, 'admin', '127.0.0.1', '内网IP', 'Chrome 13', 'Windows 10', '0', '登录成功', '2024-10-31 17:25:25.40382');
INSERT INTO "ry-cay"."sys_logininfor" VALUES (262, 'admin', '127.0.0.1', '内网IP', 'Chrome 13', 'Windows 10', '1', '密码输入错误1次', '2024-10-31 17:40:46.385295');
INSERT INTO "ry-cay"."sys_logininfor" VALUES (263, 'admin', '127.0.0.1', '内网IP', 'Chrome 13', 'Windows 10', '1', '用户不存在/密码错误', '2024-10-31 17:40:46.504482');
INSERT INTO "ry-cay"."sys_logininfor" VALUES (300, 'admin', '127.0.0.1', '内网IP', 'Chrome 13', 'Windows 10', '0', '登录成功', '2024-10-31 17:40:55.934626');
INSERT INTO "ry-cay"."sys_logininfor" VALUES (264, 'admin', '127.0.0.1', '内网IP', 'Chrome 13', 'Windows 10', '0', '登录成功', '2024-10-31 17:42:12.33155');
INSERT INTO "ry-cay"."sys_logininfor" VALUES (265, 'admin', '127.0.0.1', '内网IP', 'Chrome 13', 'Windows 10', '0', '登录成功', '2024-10-31 17:43:21.520213');
INSERT INTO "ry-cay"."sys_logininfor" VALUES (266, 'admin', '127.0.0.1', '内网IP', 'Chrome 13', 'Windows 10', '0', '登录成功', '2024-10-31 17:48:28.483488');
INSERT INTO "ry-cay"."sys_logininfor" VALUES (301, 'admin', '127.0.0.1', '内网IP', 'Chrome 13', 'Windows 10', '0', '登录成功', '2024-10-31 17:49:44.697256');

-- ----------------------------
-- Table structure for sys_menu
-- ----------------------------
DROP TABLE IF EXISTS "ry-cay"."sys_menu";
CREATE TABLE "ry-cay"."sys_menu" (
  "menu_id" int8 NOT NULL DEFAULT nextval('"ry-cay".sys_menu_menu_id_seq'::regclass),
  "menu_name" varchar(50) COLLATE "pg_catalog"."default" NOT NULL,
  "parent_id" int8 DEFAULT 0,
  "order_num" int4,
  "path" varchar(200) COLLATE "pg_catalog"."default" DEFAULT ''::character varying,
  "component" varchar(255) COLLATE "pg_catalog"."default" DEFAULT NULL::character varying,
  "query" varchar(255) COLLATE "pg_catalog"."default" DEFAULT NULL::character varying,
  "is_frame" varchar(4) COLLATE "pg_catalog"."default" DEFAULT '1'::character varying,
  "is_cache" varchar(4) COLLATE "pg_catalog"."default" DEFAULT '0'::character varying,
  "menu_type" char(1) COLLATE "pg_catalog"."default" DEFAULT ''::bpchar,
  "visible" char(1) COLLATE "pg_catalog"."default" DEFAULT '0'::bpchar,
  "status" char(1) COLLATE "pg_catalog"."default" DEFAULT '0'::bpchar,
  "perms" varchar(100) COLLATE "pg_catalog"."default" DEFAULT NULL::character varying,
  "icon" varchar(100) COLLATE "pg_catalog"."default" DEFAULT '#'::character varying,
  "create_by" varchar(64) COLLATE "pg_catalog"."default" DEFAULT ''::character varying,
  "create_time" timestamp(6),
  "update_by" varchar(64) COLLATE "pg_catalog"."default" DEFAULT ''::character varying,
  "update_time" timestamp(6),
  "remark" varchar(500) COLLATE "pg_catalog"."default" DEFAULT ''::character varying
)
;
COMMENT ON COLUMN "ry-cay"."sys_menu"."menu_id" IS '菜单ID';
COMMENT ON COLUMN "ry-cay"."sys_menu"."menu_name" IS '菜单名称';
COMMENT ON COLUMN "ry-cay"."sys_menu"."parent_id" IS '父菜单ID';
COMMENT ON COLUMN "ry-cay"."sys_menu"."order_num" IS '显示顺序';
COMMENT ON COLUMN "ry-cay"."sys_menu"."path" IS '路由地址';
COMMENT ON COLUMN "ry-cay"."sys_menu"."component" IS '组件路径';
COMMENT ON COLUMN "ry-cay"."sys_menu"."query" IS '路由参数';
COMMENT ON COLUMN "ry-cay"."sys_menu"."is_frame" IS '是否为外链（0是 1否）';
COMMENT ON COLUMN "ry-cay"."sys_menu"."is_cache" IS '是否缓存（0缓存 1不缓存）';
COMMENT ON COLUMN "ry-cay"."sys_menu"."menu_type" IS '菜单类型（M目录 C菜单 F按钮）';
COMMENT ON COLUMN "ry-cay"."sys_menu"."visible" IS '菜单状态:0显示,1隐藏';
COMMENT ON COLUMN "ry-cay"."sys_menu"."status" IS '菜单状态（0正常 1停用）';
COMMENT ON COLUMN "ry-cay"."sys_menu"."perms" IS '权限标识';
COMMENT ON COLUMN "ry-cay"."sys_menu"."icon" IS '菜单图标';
COMMENT ON COLUMN "ry-cay"."sys_menu"."create_by" IS '创建者';
COMMENT ON COLUMN "ry-cay"."sys_menu"."create_time" IS '创建时间';
COMMENT ON COLUMN "ry-cay"."sys_menu"."update_by" IS '更新者';
COMMENT ON COLUMN "ry-cay"."sys_menu"."update_time" IS '更新时间';
COMMENT ON COLUMN "ry-cay"."sys_menu"."remark" IS '备注';
COMMENT ON TABLE "ry-cay"."sys_menu" IS '菜单权限表';

-- ----------------------------
-- Records of sys_menu
-- ----------------------------
INSERT INTO "ry-cay"."sys_menu" VALUES (1, '系统管理', 0, 1, 'system', NULL, '', '1', '0', 'M', '0', '0', '', 'system', 'admin', '2024-10-29 20:33:30.851195', '', NULL, '系统管理目录');
INSERT INTO "ry-cay"."sys_menu" VALUES (2, '系统监控', 0, 2, 'monitor', NULL, '', '1', '0', 'M', '0', '0', '', 'monitor', 'admin', '2024-10-29 20:33:30.863276', '', NULL, '系统监控目录');
INSERT INTO "ry-cay"."sys_menu" VALUES (3, '系统工具', 0, 3, 'tool', NULL, '', '1', '0', 'M', '0', '0', '', 'tool', 'admin', '2024-10-29 20:33:30.86927', '', NULL, '系统工具目录');
INSERT INTO "ry-cay"."sys_menu" VALUES (4, '若依官网', 0, 4, 'http://ruoyi.vip', NULL, '', '0', '0', 'M', '0', '0', '', 'guide', 'admin', '2024-10-29 20:33:30.880447', '', NULL, '若依官网地址');
INSERT INTO "ry-cay"."sys_menu" VALUES (100, '用户管理', 1, 1, 'user', 'system/user/index', '', '1', '0', 'C', '0', '0', 'system:user:list', 'user', 'admin', '2024-10-29 20:33:30.902347', '', NULL, '用户管理菜单');
INSERT INTO "ry-cay"."sys_menu" VALUES (101, '角色管理', 1, 2, 'role', 'system/role/index', '', '1', '0', 'C', '0', '0', 'system:role:list', 'peoples', 'admin', '2024-10-29 20:33:30.913419', '', NULL, '角色管理菜单');
INSERT INTO "ry-cay"."sys_menu" VALUES (102, '菜单管理', 1, 3, 'menu', 'system/menu/index', '', '1', '0', 'C', '0', '0', 'system:menu:list', 'tree-table', 'admin', '2024-10-29 20:33:30.921421', '', NULL, '菜单管理菜单');
INSERT INTO "ry-cay"."sys_menu" VALUES (103, '部门管理', 1, 4, 'dept', 'system/dept/index', '', '1', '0', 'C', '0', '0', 'system:dept:list', 'tree', 'admin', '2024-10-29 20:33:30.932487', '', NULL, '部门管理菜单');
INSERT INTO "ry-cay"."sys_menu" VALUES (104, '岗位管理', 1, 5, 'post', 'system/post/index', '', '1', '0', 'C', '0', '0', 'system:post:list', 'post', 'admin', '2024-10-29 20:33:30.939451', '', NULL, '岗位管理菜单');
INSERT INTO "ry-cay"."sys_menu" VALUES (105, '字典管理', 1, 6, 'dict', 'system/dict/index', '', '1', '0', 'C', '0', '0', 'system:dict:list', 'dict', 'admin', '2024-10-29 20:33:30.958034', '', NULL, '字典管理菜单');
INSERT INTO "ry-cay"."sys_menu" VALUES (106, '参数设置', 1, 7, 'config', 'system/config/index', '', '1', '0', 'C', '0', '0', 'system:config:list', 'edit', 'admin', '2024-10-29 20:33:30.984458', '', NULL, '参数设置菜单');
INSERT INTO "ry-cay"."sys_menu" VALUES (107, '通知公告', 1, 8, 'notice', 'system/notice/index', '', '1', '0', 'C', '0', '0', 'system:notice:list', 'message', 'admin', '2024-10-29 20:33:30.99614', '', NULL, '通知公告菜单');
INSERT INTO "ry-cay"."sys_menu" VALUES (108, '日志管理', 1, 9, 'log', '', '', '1', '0', 'M', '0', '0', '', 'log', 'admin', '2024-10-29 20:33:31.007191', '', NULL, '日志管理菜单');
INSERT INTO "ry-cay"."sys_menu" VALUES (109, '在线用户', 2, 1, 'online', 'monitor/online/index', '', '1', '0', 'C', '0', '0', 'monitor:online:list', 'online', 'admin', '2024-10-29 20:33:31.018206', '', NULL, '在线用户菜单');
INSERT INTO "ry-cay"."sys_menu" VALUES (110, '定时任务', 2, 2, 'job', 'monitor/job/index', '', '1', '0', 'C', '0', '0', 'monitor:job:list', 'job', 'admin', '2024-10-29 20:33:31.024305', '', NULL, '定时任务菜单');
INSERT INTO "ry-cay"."sys_menu" VALUES (111, '数据监控', 2, 3, 'druid', 'monitor/druid/index', '', '1', '0', 'C', '0', '0', 'monitor:druid:list', 'druid', 'admin', '2024-10-29 20:33:31.036265', '', NULL, '数据监控菜单');
INSERT INTO "ry-cay"."sys_menu" VALUES (112, '服务监控', 2, 4, 'server', 'monitor/server/index', '', '1', '0', 'C', '0', '0', 'monitor:server:list', 'server', 'admin', '2024-10-29 20:33:31.041357', '', NULL, '服务监控菜单');
INSERT INTO "ry-cay"."sys_menu" VALUES (113, '缓存监控', 2, 5, 'cache', 'monitor/cache/index', '', '1', '0', 'C', '0', '0', 'monitor:cache:list', 'redis', 'admin', '2024-10-29 20:33:31.056396', '', NULL, '缓存监控菜单');
INSERT INTO "ry-cay"."sys_menu" VALUES (114, '缓存列表', 2, 6, 'cacheList', 'monitor/cache/list', '', '1', '0', 'C', '0', '0', 'monitor:cache:list', 'redis-list', 'admin', '2024-10-29 20:33:31.076449', '', NULL, '缓存列表菜单');
INSERT INTO "ry-cay"."sys_menu" VALUES (115, '表单构建', 3, 1, 'build', 'tool/build/index', '', '1', '0', 'C', '0', '0', 'tool:build:list', 'build', 'admin', '2024-10-29 20:33:31.087521', '', NULL, '表单构建菜单');
INSERT INTO "ry-cay"."sys_menu" VALUES (116, '代码生成', 3, 2, 'gen', 'tool/gen/index', '', '1', '0', 'C', '0', '0', 'tool:gen:list', 'code', 'admin', '2024-10-29 20:33:31.108999', '', NULL, '代码生成菜单');
INSERT INTO "ry-cay"."sys_menu" VALUES (117, '系统接口', 3, 3, 'swagger', 'tool/swagger/index', '', '1', '0', 'C', '0', '0', 'tool:swagger:list', 'swagger', 'admin', '2024-10-29 20:33:31.120128', '', NULL, '系统接口菜单');
INSERT INTO "ry-cay"."sys_menu" VALUES (500, '操作日志', 108, 1, 'operlog', 'monitor/operlog/index', '', '1', '0', 'C', '0', '0', 'monitor:operlog:list', 'form', 'admin', '2024-10-29 20:33:31.128076', '', NULL, '操作日志菜单');
INSERT INTO "ry-cay"."sys_menu" VALUES (501, '登录日志', 108, 2, 'logininfor', 'monitor/logininfor/index', '', '1', '0', 'C', '0', '0', 'monitor:logininfor:list', 'logininfor', 'admin', '2024-10-29 20:33:31.140084', '', NULL, '登录日志菜单');
INSERT INTO "ry-cay"."sys_menu" VALUES (1000, '用户查询', 100, 1, '', '', '', '1', '0', 'F', '0', '0', 'system:user:query', '#', 'admin', '2024-10-29 20:33:31.151126', '', NULL, '');
INSERT INTO "ry-cay"."sys_menu" VALUES (1001, '用户新增', 100, 2, '', '', '', '1', '0', 'F', '0', '0', 'system:user:add', '#', 'admin', '2024-10-29 20:33:31.162153', '', NULL, '');
INSERT INTO "ry-cay"."sys_menu" VALUES (1002, '用户修改', 100, 3, '', '', '', '1', '0', 'F', '0', '0', 'system:user:edit', '#', 'admin', '2024-10-29 20:33:31.173185', '', NULL, '');
INSERT INTO "ry-cay"."sys_menu" VALUES (1003, '用户删除', 100, 4, '', '', '', '1', '0', 'F', '0', '0', 'system:user:remove', '#', 'admin', '2024-10-29 20:33:31.180272', '', NULL, '');
INSERT INTO "ry-cay"."sys_menu" VALUES (1004, '用户导出', 100, 5, '', '', '', '1', '0', 'F', '0', '0', 'system:user:export', '#', 'admin', '2024-10-29 20:33:31.191237', '', NULL, '');
INSERT INTO "ry-cay"."sys_menu" VALUES (1005, '用户导入', 100, 6, '', '', '', '1', '0', 'F', '0', '0', 'system:user:import', '#', 'admin', '2024-10-29 20:33:31.202277', '', NULL, '');
INSERT INTO "ry-cay"."sys_menu" VALUES (1006, '重置密码', 100, 7, '', '', '', '1', '0', 'F', '0', '0', 'system:user:resetPwd', '#', 'admin', '2024-10-29 20:33:31.213315', '', NULL, '');
INSERT INTO "ry-cay"."sys_menu" VALUES (1007, '角色查询', 101, 1, '', '', '', '1', '0', 'F', '0', '0', 'system:role:query', '#', 'admin', '2024-10-29 20:33:31.224416', '', NULL, '');
INSERT INTO "ry-cay"."sys_menu" VALUES (1008, '角色新增', 101, 2, '', '', '', '1', '0', 'F', '0', '0', 'system:role:add', '#', 'admin', '2024-10-29 20:33:31.23039', '', NULL, '');
INSERT INTO "ry-cay"."sys_menu" VALUES (1009, '角色修改', 101, 3, '', '', '', '1', '0', 'F', '0', '0', 'system:role:edit', '#', 'admin', '2024-10-29 20:33:31.24143', '', NULL, '');
INSERT INTO "ry-cay"."sys_menu" VALUES (1010, '角色删除', 101, 4, '', '', '', '1', '0', 'F', '0', '0', 'system:role:remove', '#', 'admin', '2024-10-29 20:33:31.252546', '', NULL, '');
INSERT INTO "ry-cay"."sys_menu" VALUES (1011, '角色导出', 101, 5, '', '', '', '1', '0', 'F', '0', '0', 'system:role:export', '#', 'admin', '2024-10-29 20:33:31.272743', '', NULL, '');
INSERT INTO "ry-cay"."sys_menu" VALUES (1012, '菜单查询', 102, 1, '', '', '', '1', '0', 'F', '0', '0', 'system:menu:query', '#', 'admin', '2024-10-29 20:33:31.285082', '', NULL, '');
INSERT INTO "ry-cay"."sys_menu" VALUES (1013, '菜单新增', 102, 2, '', '', '', '1', '0', 'F', '0', '0', 'system:menu:add', '#', 'admin', '2024-10-29 20:33:31.29909', '', NULL, '');
INSERT INTO "ry-cay"."sys_menu" VALUES (1014, '菜单修改', 102, 3, '', '', '', '1', '0', 'F', '0', '0', 'system:menu:edit', '#', 'admin', '2024-10-29 20:33:31.310117', '', NULL, '');
INSERT INTO "ry-cay"."sys_menu" VALUES (1015, '菜单删除', 102, 4, '', '', '', '1', '0', 'F', '0', '0', 'system:menu:remove', '#', 'admin', '2024-10-29 20:33:31.32129', '', NULL, '');
INSERT INTO "ry-cay"."sys_menu" VALUES (1016, '部门查询', 103, 1, '', '', '', '1', '0', 'F', '0', '0', 'system:dept:query', '#', 'admin', '2024-10-29 20:33:31.343229', '', NULL, '');
INSERT INTO "ry-cay"."sys_menu" VALUES (1017, '部门新增', 103, 2, '', '', '', '1', '0', 'F', '0', '0', 'system:dept:add', '#', 'admin', '2024-10-29 20:33:31.354266', '', NULL, '');
INSERT INTO "ry-cay"."sys_menu" VALUES (1018, '部门修改', 103, 3, '', '', '', '1', '0', 'F', '0', '0', 'system:dept:edit', '#', 'admin', '2024-10-29 20:33:31.365292', '', NULL, '');
INSERT INTO "ry-cay"."sys_menu" VALUES (1019, '部门删除', 103, 4, '', '', '', '1', '0', 'F', '0', '0', 'system:dept:remove', '#', 'admin', '2024-10-29 20:33:31.376323', '', NULL, '');
INSERT INTO "ry-cay"."sys_menu" VALUES (1020, '岗位查询', 104, 1, '', '', '', '1', '0', 'F', '0', '0', 'system:post:query', '#', 'admin', '2024-10-29 20:33:31.394422', '', NULL, '');
INSERT INTO "ry-cay"."sys_menu" VALUES (1021, '岗位新增', 104, 2, '', '', '', '1', '0', 'F', '0', '0', 'system:post:add', '#', 'admin', '2024-10-29 20:33:31.416455', '', NULL, '');
INSERT INTO "ry-cay"."sys_menu" VALUES (1022, '岗位修改', 104, 3, '', '', '', '1', '0', 'F', '0', '0', 'system:post:edit', '#', 'admin', '2024-10-29 20:33:31.427487', '', NULL, '');
INSERT INTO "ry-cay"."sys_menu" VALUES (1023, '岗位删除', 104, 4, '', '', '', '1', '0', 'F', '0', '0', 'system:post:remove', '#', 'admin', '2024-10-29 20:33:31.434038', '', NULL, '');
INSERT INTO "ry-cay"."sys_menu" VALUES (1024, '岗位导出', 104, 5, '', '', '', '1', '0', 'F', '0', '0', 'system:post:export', '#', 'admin', '2024-10-29 20:33:31.443061', '', NULL, '');
INSERT INTO "ry-cay"."sys_menu" VALUES (1025, '字典查询', 105, 1, '#', '', '', '1', '0', 'F', '0', '0', 'system:dict:query', '#', 'admin', '2024-10-29 20:33:31.454075', '', NULL, '');
INSERT INTO "ry-cay"."sys_menu" VALUES (1026, '字典新增', 105, 2, '#', '', '', '1', '0', 'F', '0', '0', 'system:dict:add', '#', 'admin', '2024-10-29 20:33:31.465187', '', NULL, '');
INSERT INTO "ry-cay"."sys_menu" VALUES (1027, '字典修改', 105, 3, '#', '', '', '1', '0', 'F', '0', '0', 'system:dict:edit', '#', 'admin', '2024-10-29 20:33:31.486234', '', NULL, '');
INSERT INTO "ry-cay"."sys_menu" VALUES (1028, '字典删除', 105, 4, '#', '', '', '1', '0', 'F', '0', '0', 'system:dict:remove', '#', 'admin', '2024-10-29 20:33:31.508039', '', NULL, '');
INSERT INTO "ry-cay"."sys_menu" VALUES (1029, '字典导出', 105, 5, '#', '', '', '1', '0', 'F', '0', '0', 'system:dict:export', '#', 'admin', '2024-10-29 20:33:31.519264', '', NULL, '');
INSERT INTO "ry-cay"."sys_menu" VALUES (1030, '参数查询', 106, 1, '#', '', '', '1', '0', 'F', '0', '0', 'system:config:query', '#', 'admin', '2024-10-29 20:33:31.530303', '', NULL, '');
INSERT INTO "ry-cay"."sys_menu" VALUES (1031, '参数新增', 106, 2, '#', '', '', '1', '0', 'F', '0', '0', 'system:config:add', '#', 'admin', '2024-10-29 20:33:31.537386', '', NULL, '');
INSERT INTO "ry-cay"."sys_menu" VALUES (1032, '参数修改', 106, 3, '#', '', '', '1', '0', 'F', '0', '0', 'system:config:edit', '#', 'admin', '2024-10-29 20:33:31.549361', '', NULL, '');
INSERT INTO "ry-cay"."sys_menu" VALUES (1033, '参数删除', 106, 4, '#', '', '', '1', '0', 'F', '0', '0', 'system:config:remove', '#', 'admin', '2024-10-29 20:33:31.557413', '', NULL, '');
INSERT INTO "ry-cay"."sys_menu" VALUES (1034, '参数导出', 106, 5, '#', '', '', '1', '0', 'F', '0', '0', 'system:config:export', '#', 'admin', '2024-10-29 20:33:31.562401', '', NULL, '');
INSERT INTO "ry-cay"."sys_menu" VALUES (1035, '公告查询', 107, 1, '#', '', '', '1', '0', 'F', '0', '0', 'system:notice:query', '#', 'admin', '2024-10-29 20:33:31.573433', '', NULL, '');
INSERT INTO "ry-cay"."sys_menu" VALUES (1036, '公告新增', 107, 2, '#', '', '', '1', '0', 'F', '0', '0', 'system:notice:add', '#', 'admin', '2024-10-29 20:33:31.585064', '', NULL, '');
INSERT INTO "ry-cay"."sys_menu" VALUES (1037, '公告修改', 107, 3, '#', '', '', '1', '0', 'F', '0', '0', 'system:notice:edit', '#', 'admin', '2024-10-29 20:33:31.600021', '', NULL, '');
INSERT INTO "ry-cay"."sys_menu" VALUES (1038, '公告删除', 107, 4, '#', '', '', '1', '0', 'F', '0', '0', 'system:notice:remove', '#', 'admin', '2024-10-29 20:33:31.611074', '', NULL, '');
INSERT INTO "ry-cay"."sys_menu" VALUES (1039, '操作查询', 500, 1, '#', '', '', '1', '0', 'F', '0', '0', 'monitor:operlog:query', '#', 'admin', '2024-10-29 20:33:31.622155', '', NULL, '');
INSERT INTO "ry-cay"."sys_menu" VALUES (1040, '操作删除', 500, 2, '#', '', '', '1', '0', 'F', '0', '0', 'monitor:operlog:remove', '#', 'admin', '2024-10-29 20:33:31.633125', '', NULL, '');
INSERT INTO "ry-cay"."sys_menu" VALUES (1041, '日志导出', 500, 3, '#', '', '', '1', '0', 'F', '0', '0', 'monitor:operlog:export', '#', 'admin', '2024-10-29 20:33:31.640224', '', NULL, '');
INSERT INTO "ry-cay"."sys_menu" VALUES (1042, '登录查询', 501, 1, '#', '', '', '1', '0', 'F', '0', '0', 'monitor:logininfor:query', '#', 'admin', '2024-10-29 20:33:31.644186', '', NULL, '');
INSERT INTO "ry-cay"."sys_menu" VALUES (1043, '登录删除', 501, 2, '#', '', '', '1', '0', 'F', '0', '0', 'monitor:logininfor:remove', '#', 'admin', '2024-10-29 20:33:31.655218', '', NULL, '');
INSERT INTO "ry-cay"."sys_menu" VALUES (1044, '日志导出', 501, 3, '#', '', '', '1', '0', 'F', '0', '0', 'monitor:logininfor:export', '#', 'admin', '2024-10-29 20:33:31.661205', '', NULL, '');
INSERT INTO "ry-cay"."sys_menu" VALUES (1045, '账户解锁', 501, 4, '#', '', '', '1', '0', 'F', '0', '0', 'monitor:logininfor:unlock', '#', 'admin', '2024-10-29 20:33:31.680283', '', NULL, '');
INSERT INTO "ry-cay"."sys_menu" VALUES (1046, '在线查询', 109, 1, '#', '', '', '1', '0', 'F', '0', '0', 'monitor:online:query', '#', 'admin', '2024-10-29 20:33:31.691409', '', NULL, '');
INSERT INTO "ry-cay"."sys_menu" VALUES (1047, '批量强退', 109, 2, '#', '', '', '1', '0', 'F', '0', '0', 'monitor:online:batchLogout', '#', 'admin', '2024-10-29 20:33:31.703383', '', NULL, '');
INSERT INTO "ry-cay"."sys_menu" VALUES (1048, '单条强退', 109, 3, '#', '', '', '1', '0', 'F', '0', '0', 'monitor:online:forceLogout', '#', 'admin', '2024-10-29 20:33:31.714439', '', NULL, '');
INSERT INTO "ry-cay"."sys_menu" VALUES (1049, '任务查询', 110, 1, '#', '', '', '1', '0', 'F', '0', '0', 'monitor:job:query', '#', 'admin', '2024-10-29 20:33:31.725555', '', NULL, '');
INSERT INTO "ry-cay"."sys_menu" VALUES (1050, '任务新增', 110, 2, '#', '', '', '1', '0', 'F', '0', '0', 'monitor:job:add', '#', 'admin', '2024-10-29 20:33:31.743524', '', NULL, '');
INSERT INTO "ry-cay"."sys_menu" VALUES (1051, '任务修改', 110, 3, '#', '', '', '1', '0', 'F', '0', '0', 'monitor:job:edit', '#', 'admin', '2024-10-29 20:33:31.755055', '', NULL, '');
INSERT INTO "ry-cay"."sys_menu" VALUES (1052, '任务删除', 110, 4, '#', '', '', '1', '0', 'F', '0', '0', 'monitor:job:remove', '#', 'admin', '2024-10-29 20:33:31.777102', '', NULL, '');
INSERT INTO "ry-cay"."sys_menu" VALUES (1053, '状态修改', 110, 5, '#', '', '', '1', '0', 'F', '0', '0', 'monitor:job:changeStatus', '#', 'admin', '2024-10-29 20:33:31.795192', '', NULL, '');
INSERT INTO "ry-cay"."sys_menu" VALUES (1054, '任务导出', 110, 6, '#', '', '', '1', '0', 'F', '0', '0', 'monitor:job:export', '#', 'admin', '2024-10-29 20:33:31.806158', '', NULL, '');
INSERT INTO "ry-cay"."sys_menu" VALUES (1055, '生成查询', 116, 1, '#', '', '', '1', '0', 'F', '0', '0', 'tool:gen:query', '#', 'admin', '2024-10-29 20:33:31.817195', '', NULL, '');
INSERT INTO "ry-cay"."sys_menu" VALUES (1056, '生成修改', 116, 2, '#', '', '', '1', '0', 'F', '0', '0', 'tool:gen:edit', '#', 'admin', '2024-10-29 20:33:31.828234', '', NULL, '');
INSERT INTO "ry-cay"."sys_menu" VALUES (1057, '生成删除', 116, 3, '#', '', '', '1', '0', 'F', '0', '0', 'tool:gen:remove', '#', 'admin', '2024-10-29 20:33:31.834341', '', NULL, '');
INSERT INTO "ry-cay"."sys_menu" VALUES (1058, '导入代码', 116, 4, '#', '', '', '1', '0', 'F', '0', '0', 'tool:gen:import', '#', 'admin', '2024-10-29 20:33:31.85032', '', NULL, '');
INSERT INTO "ry-cay"."sys_menu" VALUES (1059, '预览代码', 116, 5, '#', '', '', '1', '0', 'F', '0', '0', 'tool:gen:preview', '#', 'admin', '2024-10-29 20:33:31.863346', '', NULL, '');
INSERT INTO "ry-cay"."sys_menu" VALUES (1060, '生成代码', 116, 6, '#', '', '', '1', '0', 'F', '0', '0', 'tool:gen:code', '#', 'admin', '2024-10-29 20:33:31.874371', '', NULL, '');

-- ----------------------------
-- Table structure for sys_notice
-- ----------------------------
DROP TABLE IF EXISTS "ry-cay"."sys_notice";
CREATE TABLE "ry-cay"."sys_notice" (
  "notice_id" int8 NOT NULL DEFAULT nextval('"ry-cay".sys_notice_notice_id_seq'::regclass),
  "notice_title" varchar(50) COLLATE "pg_catalog"."default" NOT NULL,
  "notice_type" char(1) COLLATE "pg_catalog"."default" NOT NULL,
  "notice_content" text COLLATE "pg_catalog"."default",
  "status" char(1) COLLATE "pg_catalog"."default" DEFAULT '0'::bpchar,
  "create_by" varchar(64) COLLATE "pg_catalog"."default" DEFAULT ''::character varying,
  "create_time" timestamp(6),
  "update_by" varchar(64) COLLATE "pg_catalog"."default" DEFAULT ''::character varying,
  "update_time" timestamp(6),
  "remark" varchar(255) COLLATE "pg_catalog"."default"
)
;
COMMENT ON COLUMN "ry-cay"."sys_notice"."notice_id" IS '公告ID';
COMMENT ON COLUMN "ry-cay"."sys_notice"."notice_title" IS '公告标题';
COMMENT ON COLUMN "ry-cay"."sys_notice"."notice_type" IS '公告类型（1通知 2公告）';
COMMENT ON COLUMN "ry-cay"."sys_notice"."notice_content" IS '公告内容';
COMMENT ON COLUMN "ry-cay"."sys_notice"."status" IS '公告状态（0正常 1关闭）';
COMMENT ON COLUMN "ry-cay"."sys_notice"."create_by" IS '创建者';
COMMENT ON COLUMN "ry-cay"."sys_notice"."create_time" IS '创建时间';
COMMENT ON COLUMN "ry-cay"."sys_notice"."update_by" IS '更新者';
COMMENT ON COLUMN "ry-cay"."sys_notice"."update_time" IS '更新时间';
COMMENT ON COLUMN "ry-cay"."sys_notice"."remark" IS '备注';
COMMENT ON TABLE "ry-cay"."sys_notice" IS '通知公告表';

-- ----------------------------
-- Records of sys_notice
-- ----------------------------
INSERT INTO "ry-cay"."sys_notice" VALUES (1, '温馨提醒：2018-07-01 若依新版本发布啦', '2', '新版本内容', '0', 'admin', '2024-10-29 20:33:35.515266', '', NULL, '管理员');
INSERT INTO "ry-cay"."sys_notice" VALUES (2, '维护通知：2018-07-01 若依系统凌晨维护', '1', '维护内容', '0', 'admin', '2024-10-29 20:33:35.529304', '', NULL, '管理员');

-- ----------------------------
-- Table structure for sys_oper_log
-- ----------------------------
DROP TABLE IF EXISTS "ry-cay"."sys_oper_log";
CREATE TABLE "ry-cay"."sys_oper_log" (
  "oper_id" int8 NOT NULL DEFAULT nextval('"ry-cay".sys_oper_log_oper_id_seq'::regclass),
  "title" varchar(50) COLLATE "pg_catalog"."default" DEFAULT ''::character varying,
  "business_type" int4 DEFAULT 0,
  "method" varchar(100) COLLATE "pg_catalog"."default" DEFAULT ''::character varying,
  "request_method" varchar(10) COLLATE "pg_catalog"."default" DEFAULT ''::character varying,
  "operator_type" int4 DEFAULT 0,
  "oper_name" varchar(50) COLLATE "pg_catalog"."default" DEFAULT ''::character varying,
  "dept_name" varchar(50) COLLATE "pg_catalog"."default" DEFAULT ''::character varying,
  "oper_url" varchar(255) COLLATE "pg_catalog"."default" DEFAULT ''::character varying,
  "oper_ip" varchar(30) COLLATE "pg_catalog"."default" DEFAULT ''::character varying,
  "oper_location" varchar(255) COLLATE "pg_catalog"."default" DEFAULT ''::character varying,
  "oper_param" varchar(2000) COLLATE "pg_catalog"."default" DEFAULT ''::character varying,
  "json_result" varchar(2000) COLLATE "pg_catalog"."default" DEFAULT ''::character varying,
  "status" int4 DEFAULT 0,
  "error_msg" varchar(2000) COLLATE "pg_catalog"."default" DEFAULT ''::character varying,
  "oper_time" timestamp(6),
  "cost_time" int8 DEFAULT 0
)
;
COMMENT ON COLUMN "ry-cay"."sys_oper_log"."oper_id" IS '日志主键';
COMMENT ON COLUMN "ry-cay"."sys_oper_log"."title" IS '模块标题';
COMMENT ON COLUMN "ry-cay"."sys_oper_log"."business_type" IS '业务类型（0其它 1新增 2修改 3删除）';
COMMENT ON COLUMN "ry-cay"."sys_oper_log"."method" IS '方法名称';
COMMENT ON COLUMN "ry-cay"."sys_oper_log"."request_method" IS '请求方式';
COMMENT ON COLUMN "ry-cay"."sys_oper_log"."operator_type" IS '操作类别（0其它 1后台用户 2手机端用户）';
COMMENT ON COLUMN "ry-cay"."sys_oper_log"."oper_name" IS '操作人员';
COMMENT ON COLUMN "ry-cay"."sys_oper_log"."dept_name" IS '部门名称';
COMMENT ON COLUMN "ry-cay"."sys_oper_log"."oper_url" IS '请求URL';
COMMENT ON COLUMN "ry-cay"."sys_oper_log"."oper_ip" IS '主机地址';
COMMENT ON COLUMN "ry-cay"."sys_oper_log"."oper_location" IS '操作地点';
COMMENT ON COLUMN "ry-cay"."sys_oper_log"."oper_param" IS '请求参数';
COMMENT ON COLUMN "ry-cay"."sys_oper_log"."json_result" IS '返回参数';
COMMENT ON COLUMN "ry-cay"."sys_oper_log"."status" IS '操作状态（0正常 1异常）';
COMMENT ON COLUMN "ry-cay"."sys_oper_log"."error_msg" IS '错误消息';
COMMENT ON COLUMN "ry-cay"."sys_oper_log"."oper_time" IS '操作时间';
COMMENT ON COLUMN "ry-cay"."sys_oper_log"."cost_time" IS '消耗时间';
COMMENT ON TABLE "ry-cay"."sys_oper_log" IS '操作日志记录';

-- ----------------------------
-- Records of sys_oper_log
-- ----------------------------
INSERT INTO "ry-cay"."sys_oper_log" VALUES (100, '代码生成', 6, 'com.ruoyi.generator.controller.GenController.importTableSave()', 'POST', 1, 'admin', '研发部门', '/tool/gen/importTable', '127.0.0.1', '内网IP', '{"tables":"project","dataSourceType":"MASTER"}', '{"msg":"操作成功","code":200}', 0, NULL, '2024-10-30 14:44:35.620126', 409);
INSERT INTO "ry-cay"."sys_oper_log" VALUES (120, '代码生成', 3, 'com.ruoyi.generator.controller.GenController.remove()', 'DELETE', 1, 'admin', '研发部门', '/tool/gen/1', '127.0.0.1', '内网IP', '{}', '{"msg":"操作成功","code":200}', 0, NULL, '2024-10-30 14:45:02.051336', 99);

-- ----------------------------
-- Table structure for sys_post
-- ----------------------------
DROP TABLE IF EXISTS "ry-cay"."sys_post";
CREATE TABLE "ry-cay"."sys_post" (
  "post_id" int8 NOT NULL DEFAULT nextval('"ry-cay".sys_post_post_id_seq'::regclass),
  "post_code" varchar(64) COLLATE "pg_catalog"."default" NOT NULL,
  "post_name" varchar(100) COLLATE "pg_catalog"."default" NOT NULL,
  "post_sort" int4 NOT NULL,
  "status" char(1) COLLATE "pg_catalog"."default" NOT NULL,
  "create_by" varchar(64) COLLATE "pg_catalog"."default" DEFAULT ''::character varying,
  "create_time" timestamp(6),
  "update_by" varchar(64) COLLATE "pg_catalog"."default" DEFAULT ''::character varying,
  "update_time" timestamp(6),
  "remark" varchar(500) COLLATE "pg_catalog"."default" DEFAULT ''::character varying
)
;
COMMENT ON COLUMN "ry-cay"."sys_post"."post_id" IS '岗位ID';
COMMENT ON COLUMN "ry-cay"."sys_post"."post_code" IS '岗位编码';
COMMENT ON COLUMN "ry-cay"."sys_post"."post_name" IS '岗位名称';
COMMENT ON COLUMN "ry-cay"."sys_post"."post_sort" IS '显示顺序';
COMMENT ON COLUMN "ry-cay"."sys_post"."status" IS '状态（0正常 1停用）';
COMMENT ON COLUMN "ry-cay"."sys_post"."create_by" IS '创建者';
COMMENT ON COLUMN "ry-cay"."sys_post"."create_time" IS '创建时间';
COMMENT ON COLUMN "ry-cay"."sys_post"."update_by" IS '更新者';
COMMENT ON COLUMN "ry-cay"."sys_post"."update_time" IS '更新时间';
COMMENT ON COLUMN "ry-cay"."sys_post"."remark" IS '备注';
COMMENT ON TABLE "ry-cay"."sys_post" IS '岗位信息表';

-- ----------------------------
-- Records of sys_post
-- ----------------------------
INSERT INTO "ry-cay"."sys_post" VALUES (1, 'ceo', '董事长', 1, '0', 'admin', '2024-10-29 20:33:30.282418', '', '2024-10-29 20:33:30.282418', '');
INSERT INTO "ry-cay"."sys_post" VALUES (2, 'se', '项目经理', 2, '0', 'admin', '2024-10-29 20:33:30.287421', '', '2024-10-29 20:33:30.287421', '');
INSERT INTO "ry-cay"."sys_post" VALUES (3, 'hr', '人力资源', 3, '0', 'admin', '2024-10-29 20:33:30.30048', '', '2024-10-29 20:33:30.30048', '');
INSERT INTO "ry-cay"."sys_post" VALUES (4, 'user', '普通员工', 4, '0', 'admin', '2024-10-29 20:33:30.311505', '', '2024-10-29 20:33:30.311505', '');

-- ----------------------------
-- Table structure for sys_role
-- ----------------------------
DROP TABLE IF EXISTS "ry-cay"."sys_role";
CREATE TABLE "ry-cay"."sys_role" (
  "role_id" int8 NOT NULL DEFAULT nextval('"ry-cay".sys_role_role_id_seq'::regclass),
  "role_name" varchar(30) COLLATE "pg_catalog"."default" NOT NULL,
  "role_key" varchar(100) COLLATE "pg_catalog"."default" NOT NULL,
  "role_sort" int4,
  "data_scope" char(1) COLLATE "pg_catalog"."default",
  "menu_check_strictly" int4 DEFAULT 1,
  "dept_check_strictly" int4 DEFAULT 1,
  "status" char(1) COLLATE "pg_catalog"."default" DEFAULT '0'::bpchar,
  "del_flag" char(1) COLLATE "pg_catalog"."default" DEFAULT '0'::bpchar,
  "create_by" varchar(64) COLLATE "pg_catalog"."default" DEFAULT ''::character varying,
  "create_time" timestamp(6),
  "update_by" varchar(64) COLLATE "pg_catalog"."default" DEFAULT ''::character varying,
  "update_time" timestamp(6),
  "remark" varchar(500) COLLATE "pg_catalog"."default" DEFAULT ''::character varying
)
;
COMMENT ON COLUMN "ry-cay"."sys_role"."role_id" IS '角色ID';
COMMENT ON COLUMN "ry-cay"."sys_role"."role_name" IS '角色名称';
COMMENT ON COLUMN "ry-cay"."sys_role"."role_key" IS '角色权限字符串';
COMMENT ON COLUMN "ry-cay"."sys_role"."role_sort" IS '显示顺序';
COMMENT ON COLUMN "ry-cay"."sys_role"."data_scope" IS '数据范围（1：全部数据权限 2：自定数据权限）';
COMMENT ON COLUMN "ry-cay"."sys_role"."menu_check_strictly" IS '菜单树选择项是否关联显示';
COMMENT ON COLUMN "ry-cay"."sys_role"."dept_check_strictly" IS '部门树选择项是否关联显示';
COMMENT ON COLUMN "ry-cay"."sys_role"."status" IS '角色状态（0正常 1停用）';
COMMENT ON COLUMN "ry-cay"."sys_role"."del_flag" IS '删除标志（0代表存在 2代表删除）';
COMMENT ON COLUMN "ry-cay"."sys_role"."create_by" IS '创建者';
COMMENT ON COLUMN "ry-cay"."sys_role"."create_time" IS '创建时间';
COMMENT ON COLUMN "ry-cay"."sys_role"."update_by" IS '更新者';
COMMENT ON COLUMN "ry-cay"."sys_role"."update_time" IS '更新时间';
COMMENT ON COLUMN "ry-cay"."sys_role"."remark" IS '备注';
COMMENT ON TABLE "ry-cay"."sys_role" IS '角色信息表';

-- ----------------------------
-- Records of sys_role
-- ----------------------------
INSERT INTO "ry-cay"."sys_role" VALUES (1, '超级管理员', 'admin', 1, '1', 1, 1, '0', '0', 'admin', '2024-10-29 20:33:30.541219', '', NULL, '超级管理员');
INSERT INTO "ry-cay"."sys_role" VALUES (2, '普通角色', 'common', 2, '2', 1, 1, '0', '0', 'admin', '2024-10-29 20:33:30.552317', '', NULL, '普通角色');

-- ----------------------------
-- Table structure for sys_role_dept
-- ----------------------------
DROP TABLE IF EXISTS "ry-cay"."sys_role_dept";
CREATE TABLE "ry-cay"."sys_role_dept" (
  "role_id" int8 NOT NULL,
  "dept_id" int8 NOT NULL
)
;
COMMENT ON COLUMN "ry-cay"."sys_role_dept"."role_id" IS '用户ID';
COMMENT ON COLUMN "ry-cay"."sys_role_dept"."dept_id" IS '部门ID';
COMMENT ON TABLE "ry-cay"."sys_role_dept" IS '角色和部门关联表';

-- ----------------------------
-- Records of sys_role_dept
-- ----------------------------
INSERT INTO "ry-cay"."sys_role_dept" VALUES (2, 100);
INSERT INTO "ry-cay"."sys_role_dept" VALUES (2, 101);
INSERT INTO "ry-cay"."sys_role_dept" VALUES (2, 105);

-- ----------------------------
-- Table structure for sys_role_menu
-- ----------------------------
DROP TABLE IF EXISTS "ry-cay"."sys_role_menu";
CREATE TABLE "ry-cay"."sys_role_menu" (
  "role_id" int8 NOT NULL,
  "menu_id" int8 NOT NULL
)
;
COMMENT ON COLUMN "ry-cay"."sys_role_menu"."role_id" IS '角色ID';
COMMENT ON COLUMN "ry-cay"."sys_role_menu"."menu_id" IS '菜单ID';
COMMENT ON TABLE "ry-cay"."sys_role_menu" IS '角色和菜单关联表';

-- ----------------------------
-- Records of sys_role_menu
-- ----------------------------
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 1);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 2);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 3);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 4);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 100);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 101);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 102);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 103);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 104);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 105);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 106);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 107);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 108);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 109);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 110);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 111);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 112);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 113);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 114);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 115);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 116);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 117);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 500);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 501);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 1000);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 1001);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 1002);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 1003);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 1004);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 1005);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 1006);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 1007);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 1008);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 1009);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 1010);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 1011);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 1012);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 1013);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 1014);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 1015);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 1016);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 1017);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 1018);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 1019);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 1020);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 1021);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 1022);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 1023);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 1024);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 1025);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 1026);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 1027);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 1028);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 1029);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 1030);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 1031);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 1032);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 1033);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 1034);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 1035);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 1036);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 1037);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 1038);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 1039);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 1040);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 1041);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 1042);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 1043);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 1044);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 1045);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 1046);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 1047);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 1048);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 1049);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 1050);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 1051);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 1052);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 1053);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 1054);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 1055);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 1056);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 1057);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 1058);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 1059);
INSERT INTO "ry-cay"."sys_role_menu" VALUES (2, 1060);

-- ----------------------------
-- Table structure for sys_user
-- ----------------------------
DROP TABLE IF EXISTS "ry-cay"."sys_user";
CREATE TABLE "ry-cay"."sys_user" (
  "user_id" int8 NOT NULL DEFAULT nextval('"ry-cay".sys_user_user_id_seq'::regclass),
  "dept_id" int8,
  "user_name" varchar(30) COLLATE "pg_catalog"."default" DEFAULT ''::character varying,
  "nick_name" varchar(30) COLLATE "pg_catalog"."default" DEFAULT ''::character varying,
  "user_type" varchar(2) COLLATE "pg_catalog"."default" DEFAULT '00'::character varying,
  "email" varchar(100) COLLATE "pg_catalog"."default" DEFAULT ''::character varying,
  "phonenumber" varchar(20) COLLATE "pg_catalog"."default" DEFAULT ''::character varying,
  "sex" char(1) COLLATE "pg_catalog"."default" DEFAULT '0'::bpchar,
  "avatar" varchar(100) COLLATE "pg_catalog"."default",
  "password" varchar(100) COLLATE "pg_catalog"."default" DEFAULT ''::character varying,
  "status" char(1) COLLATE "pg_catalog"."default" DEFAULT '0'::bpchar,
  "del_flag" char(1) COLLATE "pg_catalog"."default" DEFAULT ''::bpchar,
  "login_ip" varchar(128) COLLATE "pg_catalog"."default" DEFAULT ''::character varying,
  "login_date" timestamp(6),
  "create_by" varchar(64) COLLATE "pg_catalog"."default" DEFAULT ''::character varying,
  "create_time" timestamp(6),
  "update_by" varchar(64) COLLATE "pg_catalog"."default" DEFAULT ''::character varying,
  "update_time" timestamp(6),
  "remark" varchar(500) COLLATE "pg_catalog"."default",
  "organization_id" int8
)
;
COMMENT ON COLUMN "ry-cay"."sys_user"."user_id" IS '用户ID';
COMMENT ON COLUMN "ry-cay"."sys_user"."dept_id" IS '部门ID';
COMMENT ON COLUMN "ry-cay"."sys_user"."user_name" IS '用户账号';
COMMENT ON COLUMN "ry-cay"."sys_user"."nick_name" IS '用户昵称';
COMMENT ON COLUMN "ry-cay"."sys_user"."user_type" IS '用户类型（00系统用户）';
COMMENT ON COLUMN "ry-cay"."sys_user"."email" IS '用户邮箱';
COMMENT ON COLUMN "ry-cay"."sys_user"."phonenumber" IS '手机号码';
COMMENT ON COLUMN "ry-cay"."sys_user"."sex" IS '用户性别（0男 1女 2未知）';
COMMENT ON COLUMN "ry-cay"."sys_user"."avatar" IS '头像地址';
COMMENT ON COLUMN "ry-cay"."sys_user"."password" IS '密码';
COMMENT ON COLUMN "ry-cay"."sys_user"."status" IS '帐号状态:0正常,1停用';
COMMENT ON COLUMN "ry-cay"."sys_user"."del_flag" IS '删除标志（0代表存在 2代表删除）';
COMMENT ON COLUMN "ry-cay"."sys_user"."login_ip" IS '最后登录IP';
COMMENT ON COLUMN "ry-cay"."sys_user"."login_date" IS '最后登录时间';
COMMENT ON COLUMN "ry-cay"."sys_user"."create_by" IS '创建者';
COMMENT ON COLUMN "ry-cay"."sys_user"."create_time" IS '创建时间';
COMMENT ON COLUMN "ry-cay"."sys_user"."update_by" IS '更新者';
COMMENT ON COLUMN "ry-cay"."sys_user"."update_time" IS '更新时间';
COMMENT ON COLUMN "ry-cay"."sys_user"."remark" IS '备注';
COMMENT ON COLUMN "ry-cay"."sys_user"."organization_id" IS '组织ID';
COMMENT ON TABLE "ry-cay"."sys_user" IS '用户信息表';

-- ----------------------------
-- Records of sys_user
-- ----------------------------
INSERT INTO "ry-cay"."sys_user" VALUES (2, 105, 'ry', '若依', '00', 'ry@qq.com', '15666666666', '1', '', '$2a$10$7JB720yubVSZvUI0rEqK/.VqGOZTH.ulu33dHOiBE8ByOhJIrdAu2', '0', '0', '127.0.0.1', '2024-10-29 20:33:30.095382', 'admin', '2024-10-29 20:33:30.095382', '', NULL, '测试员', NULL);
INSERT INTO "ry-cay"."sys_user" VALUES (1, 103, 'admin', '若依', '00', 'ry@163.com', '15888888888', '1', '', '$2a$10$7JB720yubVSZvUI0rEqK/.VqGOZTH.ulu33dHOiBE8ByOhJIrdAu2', '0', '0', '127.0.0.1', '2024-10-31 17:49:44.221', 'admin', '2024-10-29 20:33:30.084305', '', '2024-10-31 17:49:44.685847', '管理员', NULL);

-- ----------------------------
-- Table structure for sys_user_post
-- ----------------------------
DROP TABLE IF EXISTS "ry-cay"."sys_user_post";
CREATE TABLE "ry-cay"."sys_user_post" (
  "user_id" int8 NOT NULL,
  "post_id" int8 NOT NULL
)
;
COMMENT ON COLUMN "ry-cay"."sys_user_post"."user_id" IS '用户ID';
COMMENT ON COLUMN "ry-cay"."sys_user_post"."post_id" IS '岗位ID';
COMMENT ON TABLE "ry-cay"."sys_user_post" IS '用户与岗位关联表';

-- ----------------------------
-- Records of sys_user_post
-- ----------------------------
INSERT INTO "ry-cay"."sys_user_post" VALUES (1, 1);
INSERT INTO "ry-cay"."sys_user_post" VALUES (2, 2);

-- ----------------------------
-- Table structure for sys_user_role
-- ----------------------------
DROP TABLE IF EXISTS "ry-cay"."sys_user_role";
CREATE TABLE "ry-cay"."sys_user_role" (
  "user_id" int8 NOT NULL,
  "role_id" int8 NOT NULL
)
;
COMMENT ON COLUMN "ry-cay"."sys_user_role"."user_id" IS '用户ID';
COMMENT ON COLUMN "ry-cay"."sys_user_role"."role_id" IS '角色ID';
COMMENT ON TABLE "ry-cay"."sys_user_role" IS '用户和角色关联表';

-- ----------------------------
-- Records of sys_user_role
-- ----------------------------
INSERT INTO "ry-cay"."sys_user_role" VALUES (1, 1);
INSERT INTO "ry-cay"."sys_user_role" VALUES (2, 2);

-- ----------------------------
-- Function structure for find_in_set
-- ----------------------------
DROP FUNCTION IF EXISTS "ry-cay"."find_in_set"(int8, varchar);
CREATE OR REPLACE FUNCTION "ry-cay"."find_in_set"(int8, varchar)
  RETURNS "pg_catalog"."bool" AS $BODY$
DECLARE
  STR ALIAS FOR $1;
  STRS ALIAS FOR $2;
  POS INTEGER;
  STATUS BOOLEAN;
BEGIN
	SELECT POSITION( ','||STR||',' IN ','||STRS||',') INTO POS;
	IF POS > 0 THEN
	  STATUS = TRUE;
	ELSE
	  STATUS = FALSE;
	END IF;
	RETURN STATUS;
END;
$BODY$
  LANGUAGE plpgsql VOLATILE
  COST 100;

-- ----------------------------
-- Alter sequences owned by
-- ----------------------------
ALTER SEQUENCE "ry-cay"."corp_apply_id_seq"
OWNED BY "ry-cay"."corp_apply"."id";
SELECT setval('"ry-cay"."corp_apply_id_seq"', 1, false);

-- ----------------------------
-- Alter sequences owned by
-- ----------------------------
ALTER SEQUENCE "ry-cay"."corp_id_seq"
OWNED BY "ry-cay"."corp"."id";
SELECT setval('"ry-cay"."corp_id_seq"', 1, false);

-- ----------------------------
-- Alter sequences owned by
-- ----------------------------
ALTER SEQUENCE "ry-cay"."device_list_id_seq"
OWNED BY "ry-cay"."device_list"."id";
SELECT setval('"ry-cay"."device_list_id_seq"', 1, false);

-- ----------------------------
-- Alter sequences owned by
-- ----------------------------
SELECT setval('"ry-cay"."drone_device_id_seq"', 1, false);

-- ----------------------------
-- Alter sequences owned by
-- ----------------------------
SELECT setval('"ry-cay"."drone_dvr_video_id_seq"', 1, false);

-- ----------------------------
-- Alter sequences owned by
-- ----------------------------
SELECT setval('"ry-cay"."drone_maintain_recode_id_seq"', 1, false);

-- ----------------------------
-- Alter sequences owned by
-- ----------------------------
SELECT setval('"ry-cay"."drone_operator_id_seq"', 1, false);

-- ----------------------------
-- Alter sequences owned by
-- ----------------------------
SELECT setval('"ry-cay"."fire_device_info_id_seq"', 1, false);

-- ----------------------------
-- Alter sequences owned by
-- ----------------------------
ALTER SEQUENCE "ry-cay"."gen_table_column_column_id_seq"
OWNED BY "ry-cay"."gen_table_column"."column_id";
SELECT setval('"ry-cay"."gen_table_column_column_id_seq"', 20, true);

-- ----------------------------
-- Alter sequences owned by
-- ----------------------------
ALTER SEQUENCE "ry-cay"."gen_table_table_id_seq"
OWNED BY "ry-cay"."gen_table"."table_id";
SELECT setval('"ry-cay"."gen_table_table_id_seq"', 20, true);

-- ----------------------------
-- Alter sequences owned by
-- ----------------------------
SELECT setval('"ry-cay"."session_id_seq"', 1, false);

-- ----------------------------
-- Alter sequences owned by
-- ----------------------------
ALTER SEQUENCE "ry-cay"."sys_config_config_id_seq"
OWNED BY "ry-cay"."sys_config"."config_id";
SELECT setval('"ry-cay"."sys_config_config_id_seq"', 100, false);

-- ----------------------------
-- Alter sequences owned by
-- ----------------------------
ALTER SEQUENCE "ry-cay"."sys_dept_dept_id_seq"
OWNED BY "ry-cay"."sys_dept"."dept_id";
SELECT setval('"ry-cay"."sys_dept_dept_id_seq"', 200, false);

-- ----------------------------
-- Alter sequences owned by
-- ----------------------------
ALTER SEQUENCE "ry-cay"."sys_dict_data_dict_code_seq"
OWNED BY "ry-cay"."sys_dict_data"."dict_code";
SELECT setval('"ry-cay"."sys_dict_data_dict_code_seq"', 200, false);

-- ----------------------------
-- Alter sequences owned by
-- ----------------------------
ALTER SEQUENCE "ry-cay"."sys_dict_type_dict_id_seq"
OWNED BY "ry-cay"."sys_dict_type"."dict_id";
SELECT setval('"ry-cay"."sys_dict_type_dict_id_seq"', 100, false);

-- ----------------------------
-- Alter sequences owned by
-- ----------------------------
ALTER SEQUENCE "ry-cay"."sys_job_job_id_seq"
OWNED BY "ry-cay"."sys_job"."job_id";
SELECT setval('"ry-cay"."sys_job_job_id_seq"', 100, false);

-- ----------------------------
-- Alter sequences owned by
-- ----------------------------
ALTER SEQUENCE "ry-cay"."sys_job_log_job_log_id_seq"
OWNED BY "ry-cay"."sys_job_log"."job_log_id";
SELECT setval('"ry-cay"."sys_job_log_job_log_id_seq"', 1, false);

-- ----------------------------
-- Alter sequences owned by
-- ----------------------------
ALTER SEQUENCE "ry-cay"."sys_logininfor_info_id_seq"
OWNED BY "ry-cay"."sys_logininfor"."info_id";
SELECT setval('"ry-cay"."sys_logininfor_info_id_seq"', 319, true);

-- ----------------------------
-- Alter sequences owned by
-- ----------------------------
ALTER SEQUENCE "ry-cay"."sys_menu_menu_id_seq"
OWNED BY "ry-cay"."sys_menu"."menu_id";
SELECT setval('"ry-cay"."sys_menu_menu_id_seq"', 2000, false);

-- ----------------------------
-- Alter sequences owned by
-- ----------------------------
ALTER SEQUENCE "ry-cay"."sys_notice_notice_id_seq"
OWNED BY "ry-cay"."sys_notice"."notice_id";
SELECT setval('"ry-cay"."sys_notice_notice_id_seq"', 10, false);

-- ----------------------------
-- Alter sequences owned by
-- ----------------------------
ALTER SEQUENCE "ry-cay"."sys_oper_log_oper_id_seq"
OWNED BY "ry-cay"."sys_oper_log"."oper_id";
SELECT setval('"ry-cay"."sys_oper_log_oper_id_seq"', 139, true);

-- ----------------------------
-- Alter sequences owned by
-- ----------------------------
ALTER SEQUENCE "ry-cay"."sys_post_post_id_seq"
OWNED BY "ry-cay"."sys_post"."post_id";
SELECT setval('"ry-cay"."sys_post_post_id_seq"', 10, false);

-- ----------------------------
-- Alter sequences owned by
-- ----------------------------
ALTER SEQUENCE "ry-cay"."sys_role_role_id_seq"
OWNED BY "ry-cay"."sys_role"."role_id";
SELECT setval('"ry-cay"."sys_role_role_id_seq"', 100, false);

-- ----------------------------
-- Alter sequences owned by
-- ----------------------------
ALTER SEQUENCE "ry-cay"."sys_user_user_id_seq"
OWNED BY "ry-cay"."sys_user"."user_id";
SELECT setval('"ry-cay"."sys_user_user_id_seq"', 100, false);

-- ----------------------------
-- Primary Key structure for table gen_table
-- ----------------------------
ALTER TABLE "ry-cay"."gen_table" ADD CONSTRAINT "pk_gen_table" PRIMARY KEY ("table_id");

-- ----------------------------
-- Primary Key structure for table gen_table_column
-- ----------------------------
ALTER TABLE "ry-cay"."gen_table_column" ADD CONSTRAINT "pk_gen_table_column" PRIMARY KEY ("column_id");

-- ----------------------------
-- Primary Key structure for table qrtz_blob_triggers
-- ----------------------------
ALTER TABLE "ry-cay"."qrtz_blob_triggers" ADD CONSTRAINT "qrtz_blob_triggers_pkey" PRIMARY KEY ("sched_name", "trigger_name", "trigger_group");

-- ----------------------------
-- Primary Key structure for table qrtz_calendars
-- ----------------------------
ALTER TABLE "ry-cay"."qrtz_calendars" ADD CONSTRAINT "qrtz_calendars_pkey" PRIMARY KEY ("sched_name", "calendar_name");

-- ----------------------------
-- Primary Key structure for table qrtz_cron_triggers
-- ----------------------------
ALTER TABLE "ry-cay"."qrtz_cron_triggers" ADD CONSTRAINT "qrtz_cron_triggers_pkey" PRIMARY KEY ("sched_name", "trigger_name", "trigger_group");

-- ----------------------------
-- Indexes structure for table qrtz_fired_triggers
-- ----------------------------
CREATE INDEX "idx_qrtz_ft_inst_job_req_rcvry" ON "ry-cay"."qrtz_fired_triggers" USING btree (
  "sched_name" COLLATE "pg_catalog"."default" "pg_catalog"."text_ops" ASC NULLS LAST,
  "instance_name" COLLATE "pg_catalog"."default" "pg_catalog"."text_ops" ASC NULLS LAST,
  "requests_recovery" "pg_catalog"."bool_ops" ASC NULLS LAST
);
CREATE INDEX "idx_qrtz_ft_j_g" ON "ry-cay"."qrtz_fired_triggers" USING btree (
  "sched_name" COLLATE "pg_catalog"."default" "pg_catalog"."text_ops" ASC NULLS LAST,
  "job_name" COLLATE "pg_catalog"."default" "pg_catalog"."text_ops" ASC NULLS LAST,
  "job_group" COLLATE "pg_catalog"."default" "pg_catalog"."text_ops" ASC NULLS LAST
);
CREATE INDEX "idx_qrtz_ft_jg" ON "ry-cay"."qrtz_fired_triggers" USING btree (
  "sched_name" COLLATE "pg_catalog"."default" "pg_catalog"."text_ops" ASC NULLS LAST,
  "job_group" COLLATE "pg_catalog"."default" "pg_catalog"."text_ops" ASC NULLS LAST
);
CREATE INDEX "idx_qrtz_ft_t_g" ON "ry-cay"."qrtz_fired_triggers" USING btree (
  "sched_name" COLLATE "pg_catalog"."default" "pg_catalog"."text_ops" ASC NULLS LAST,
  "trigger_name" COLLATE "pg_catalog"."default" "pg_catalog"."text_ops" ASC NULLS LAST,
  "trigger_group" COLLATE "pg_catalog"."default" "pg_catalog"."text_ops" ASC NULLS LAST
);
CREATE INDEX "idx_qrtz_ft_tg" ON "ry-cay"."qrtz_fired_triggers" USING btree (
  "sched_name" COLLATE "pg_catalog"."default" "pg_catalog"."text_ops" ASC NULLS LAST,
  "trigger_group" COLLATE "pg_catalog"."default" "pg_catalog"."text_ops" ASC NULLS LAST
);
CREATE INDEX "idx_qrtz_ft_trig_inst_name" ON "ry-cay"."qrtz_fired_triggers" USING btree (
  "sched_name" COLLATE "pg_catalog"."default" "pg_catalog"."text_ops" ASC NULLS LAST,
  "instance_name" COLLATE "pg_catalog"."default" "pg_catalog"."text_ops" ASC NULLS LAST
);

-- ----------------------------
-- Primary Key structure for table qrtz_fired_triggers
-- ----------------------------
ALTER TABLE "ry-cay"."qrtz_fired_triggers" ADD CONSTRAINT "qrtz_fired_triggers_pkey" PRIMARY KEY ("sched_name", "entry_id");

-- ----------------------------
-- Indexes structure for table qrtz_job_details
-- ----------------------------
CREATE INDEX "idx_qrtz_j_grp" ON "ry-cay"."qrtz_job_details" USING btree (
  "sched_name" COLLATE "pg_catalog"."default" "pg_catalog"."text_ops" ASC NULLS LAST,
  "job_group" COLLATE "pg_catalog"."default" "pg_catalog"."text_ops" ASC NULLS LAST
);
CREATE INDEX "idx_qrtz_j_req_recovery" ON "ry-cay"."qrtz_job_details" USING btree (
  "sched_name" COLLATE "pg_catalog"."default" "pg_catalog"."text_ops" ASC NULLS LAST,
  "requests_recovery" "pg_catalog"."bool_ops" ASC NULLS LAST
);

-- ----------------------------
-- Primary Key structure for table qrtz_job_details
-- ----------------------------
ALTER TABLE "ry-cay"."qrtz_job_details" ADD CONSTRAINT "qrtz_job_details_pkey" PRIMARY KEY ("sched_name", "job_name", "job_group");

-- ----------------------------
-- Primary Key structure for table qrtz_locks
-- ----------------------------
ALTER TABLE "ry-cay"."qrtz_locks" ADD CONSTRAINT "qrtz_locks_pkey" PRIMARY KEY ("sched_name", "lock_name");

-- ----------------------------
-- Primary Key structure for table qrtz_paused_trigger_grps
-- ----------------------------
ALTER TABLE "ry-cay"."qrtz_paused_trigger_grps" ADD CONSTRAINT "qrtz_paused_trigger_grps_pkey" PRIMARY KEY ("sched_name", "trigger_group");

-- ----------------------------
-- Primary Key structure for table qrtz_scheduler_state
-- ----------------------------
ALTER TABLE "ry-cay"."qrtz_scheduler_state" ADD CONSTRAINT "qrtz_scheduler_state_pkey" PRIMARY KEY ("sched_name", "instance_name");

-- ----------------------------
-- Primary Key structure for table qrtz_simple_triggers
-- ----------------------------
ALTER TABLE "ry-cay"."qrtz_simple_triggers" ADD CONSTRAINT "qrtz_simple_triggers_pkey" PRIMARY KEY ("sched_name", "trigger_name", "trigger_group");

-- ----------------------------
-- Primary Key structure for table qrtz_simprop_triggers
-- ----------------------------
ALTER TABLE "ry-cay"."qrtz_simprop_triggers" ADD CONSTRAINT "qrtz_simprop_triggers_pkey" PRIMARY KEY ("sched_name", "trigger_name", "trigger_group");

-- ----------------------------
-- Indexes structure for table qrtz_triggers
-- ----------------------------
CREATE INDEX "idx_qrtz_t_c" ON "ry-cay"."qrtz_triggers" USING btree (
  "sched_name" COLLATE "pg_catalog"."default" "pg_catalog"."text_ops" ASC NULLS LAST,
  "calendar_name" COLLATE "pg_catalog"."default" "pg_catalog"."text_ops" ASC NULLS LAST
);
CREATE INDEX "idx_qrtz_t_g" ON "ry-cay"."qrtz_triggers" USING btree (
  "sched_name" COLLATE "pg_catalog"."default" "pg_catalog"."text_ops" ASC NULLS LAST,
  "trigger_group" COLLATE "pg_catalog"."default" "pg_catalog"."text_ops" ASC NULLS LAST
);
CREATE INDEX "idx_qrtz_t_j" ON "ry-cay"."qrtz_triggers" USING btree (
  "sched_name" COLLATE "pg_catalog"."default" "pg_catalog"."text_ops" ASC NULLS LAST,
  "job_name" COLLATE "pg_catalog"."default" "pg_catalog"."text_ops" ASC NULLS LAST,
  "job_group" COLLATE "pg_catalog"."default" "pg_catalog"."text_ops" ASC NULLS LAST
);
CREATE INDEX "idx_qrtz_t_jg" ON "ry-cay"."qrtz_triggers" USING btree (
  "sched_name" COLLATE "pg_catalog"."default" "pg_catalog"."text_ops" ASC NULLS LAST,
  "job_group" COLLATE "pg_catalog"."default" "pg_catalog"."text_ops" ASC NULLS LAST
);
CREATE INDEX "idx_qrtz_t_n_g_state" ON "ry-cay"."qrtz_triggers" USING btree (
  "sched_name" COLLATE "pg_catalog"."default" "pg_catalog"."text_ops" ASC NULLS LAST,
  "trigger_group" COLLATE "pg_catalog"."default" "pg_catalog"."text_ops" ASC NULLS LAST,
  "trigger_state" COLLATE "pg_catalog"."default" "pg_catalog"."text_ops" ASC NULLS LAST
);
CREATE INDEX "idx_qrtz_t_n_state" ON "ry-cay"."qrtz_triggers" USING btree (
  "sched_name" COLLATE "pg_catalog"."default" "pg_catalog"."text_ops" ASC NULLS LAST,
  "trigger_name" COLLATE "pg_catalog"."default" "pg_catalog"."text_ops" ASC NULLS LAST,
  "trigger_group" COLLATE "pg_catalog"."default" "pg_catalog"."text_ops" ASC NULLS LAST,
  "trigger_state" COLLATE "pg_catalog"."default" "pg_catalog"."text_ops" ASC NULLS LAST
);
CREATE INDEX "idx_qrtz_t_next_fire_time" ON "ry-cay"."qrtz_triggers" USING btree (
  "sched_name" COLLATE "pg_catalog"."default" "pg_catalog"."text_ops" ASC NULLS LAST,
  "next_fire_time" "pg_catalog"."int8_ops" ASC NULLS LAST
);
CREATE INDEX "idx_qrtz_t_nft_misfire" ON "ry-cay"."qrtz_triggers" USING btree (
  "sched_name" COLLATE "pg_catalog"."default" "pg_catalog"."text_ops" ASC NULLS LAST,
  "misfire_instr" "pg_catalog"."int2_ops" ASC NULLS LAST,
  "next_fire_time" "pg_catalog"."int8_ops" ASC NULLS LAST
);
CREATE INDEX "idx_qrtz_t_nft_st" ON "ry-cay"."qrtz_triggers" USING btree (
  "sched_name" COLLATE "pg_catalog"."default" "pg_catalog"."text_ops" ASC NULLS LAST,
  "trigger_state" COLLATE "pg_catalog"."default" "pg_catalog"."text_ops" ASC NULLS LAST,
  "next_fire_time" "pg_catalog"."int8_ops" ASC NULLS LAST
);
CREATE INDEX "idx_qrtz_t_nft_st_misfire" ON "ry-cay"."qrtz_triggers" USING btree (
  "sched_name" COLLATE "pg_catalog"."default" "pg_catalog"."text_ops" ASC NULLS LAST,
  "misfire_instr" "pg_catalog"."int2_ops" ASC NULLS LAST,
  "next_fire_time" "pg_catalog"."int8_ops" ASC NULLS LAST,
  "trigger_state" COLLATE "pg_catalog"."default" "pg_catalog"."text_ops" ASC NULLS LAST
);
CREATE INDEX "idx_qrtz_t_nft_st_misfire_grp" ON "ry-cay"."qrtz_triggers" USING btree (
  "sched_name" COLLATE "pg_catalog"."default" "pg_catalog"."text_ops" ASC NULLS LAST,
  "misfire_instr" "pg_catalog"."int2_ops" ASC NULLS LAST,
  "next_fire_time" "pg_catalog"."int8_ops" ASC NULLS LAST,
  "trigger_group" COLLATE "pg_catalog"."default" "pg_catalog"."text_ops" ASC NULLS LAST,
  "trigger_state" COLLATE "pg_catalog"."default" "pg_catalog"."text_ops" ASC NULLS LAST
);
CREATE INDEX "idx_qrtz_t_state" ON "ry-cay"."qrtz_triggers" USING btree (
  "sched_name" COLLATE "pg_catalog"."default" "pg_catalog"."text_ops" ASC NULLS LAST,
  "trigger_state" COLLATE "pg_catalog"."default" "pg_catalog"."text_ops" ASC NULLS LAST
);

-- ----------------------------
-- Primary Key structure for table qrtz_triggers
-- ----------------------------
ALTER TABLE "ry-cay"."qrtz_triggers" ADD CONSTRAINT "qrtz_triggers_pkey" PRIMARY KEY ("sched_name", "trigger_name", "trigger_group");

-- ----------------------------
-- Primary Key structure for table sys_config
-- ----------------------------
ALTER TABLE "ry-cay"."sys_config" ADD CONSTRAINT "pk_sys_config" PRIMARY KEY ("config_id");

-- ----------------------------
-- Primary Key structure for table sys_dept
-- ----------------------------
ALTER TABLE "ry-cay"."sys_dept" ADD CONSTRAINT "pk_sys_dept" PRIMARY KEY ("dept_id");

-- ----------------------------
-- Primary Key structure for table sys_dict_data
-- ----------------------------
ALTER TABLE "ry-cay"."sys_dict_data" ADD CONSTRAINT "pk_sys_dict_data" PRIMARY KEY ("dict_code");

-- ----------------------------
-- Uniques structure for table sys_dict_type
-- ----------------------------
ALTER TABLE "ry-cay"."sys_dict_type" ADD CONSTRAINT "sys_dict_type_dict_type_key" UNIQUE ("dict_type");

-- ----------------------------
-- Primary Key structure for table sys_dict_type
-- ----------------------------
ALTER TABLE "ry-cay"."sys_dict_type" ADD CONSTRAINT "pk_sys_dict_type" PRIMARY KEY ("dict_id");

-- ----------------------------
-- Primary Key structure for table sys_job
-- ----------------------------
ALTER TABLE "ry-cay"."sys_job" ADD CONSTRAINT "pk_sys_job" PRIMARY KEY ("job_id", "job_name", "job_group");

-- ----------------------------
-- Primary Key structure for table sys_job_log
-- ----------------------------
ALTER TABLE "ry-cay"."sys_job_log" ADD CONSTRAINT "pk_sys_job_log" PRIMARY KEY ("job_log_id");

-- ----------------------------
-- Indexes structure for table sys_logininfor
-- ----------------------------
CREATE INDEX "idx_sys_logininfor_lt" ON "ry-cay"."sys_logininfor" USING btree (
  "login_time" "pg_catalog"."timestamp_ops" ASC NULLS LAST
);
CREATE INDEX "idx_sys_logininfor_s" ON "ry-cay"."sys_logininfor" USING btree (
  "status" COLLATE "pg_catalog"."default" "pg_catalog"."bpchar_ops" ASC NULLS LAST
);

-- ----------------------------
-- Primary Key structure for table sys_logininfor
-- ----------------------------
ALTER TABLE "ry-cay"."sys_logininfor" ADD CONSTRAINT "pk_sys_logininfor" PRIMARY KEY ("info_id");

-- ----------------------------
-- Primary Key structure for table sys_menu
-- ----------------------------
ALTER TABLE "ry-cay"."sys_menu" ADD CONSTRAINT "pk_sys_menu" PRIMARY KEY ("menu_id");

-- ----------------------------
-- Primary Key structure for table sys_notice
-- ----------------------------
ALTER TABLE "ry-cay"."sys_notice" ADD CONSTRAINT "pk_sys_notice" PRIMARY KEY ("notice_id");

-- ----------------------------
-- Indexes structure for table sys_oper_log
-- ----------------------------
CREATE INDEX "idx_sys_oper_log_bt" ON "ry-cay"."sys_oper_log" USING btree (
  "business_type" "pg_catalog"."int4_ops" ASC NULLS LAST
);
CREATE INDEX "idx_sys_oper_log_ot" ON "ry-cay"."sys_oper_log" USING btree (
  "oper_time" "pg_catalog"."timestamp_ops" ASC NULLS LAST
);
CREATE INDEX "idx_sys_oper_log_s" ON "ry-cay"."sys_oper_log" USING btree (
  "status" "pg_catalog"."int4_ops" ASC NULLS LAST
);

-- ----------------------------
-- Primary Key structure for table sys_oper_log
-- ----------------------------
ALTER TABLE "ry-cay"."sys_oper_log" ADD CONSTRAINT "pk_sys_oper_log" PRIMARY KEY ("oper_id");

-- ----------------------------
-- Primary Key structure for table sys_post
-- ----------------------------
ALTER TABLE "ry-cay"."sys_post" ADD CONSTRAINT "pk_sys_post" PRIMARY KEY ("post_id");

-- ----------------------------
-- Primary Key structure for table sys_role
-- ----------------------------
ALTER TABLE "ry-cay"."sys_role" ADD CONSTRAINT "pk_sys_role" PRIMARY KEY ("role_id");

-- ----------------------------
-- Primary Key structure for table sys_role_dept
-- ----------------------------
ALTER TABLE "ry-cay"."sys_role_dept" ADD CONSTRAINT "pk_sys_role_dept" PRIMARY KEY ("role_id", "dept_id");

-- ----------------------------
-- Primary Key structure for table sys_role_menu
-- ----------------------------
ALTER TABLE "ry-cay"."sys_role_menu" ADD CONSTRAINT "pk_sys_role_menu" PRIMARY KEY ("role_id", "menu_id");

-- ----------------------------
-- Primary Key structure for table sys_user
-- ----------------------------
ALTER TABLE "ry-cay"."sys_user" ADD CONSTRAINT "pk_sys_user" PRIMARY KEY ("user_id");

-- ----------------------------
-- Primary Key structure for table sys_user_post
-- ----------------------------
ALTER TABLE "ry-cay"."sys_user_post" ADD CONSTRAINT "pk_sys_user_post" PRIMARY KEY ("user_id", "post_id");

-- ----------------------------
-- Primary Key structure for table sys_user_role
-- ----------------------------
ALTER TABLE "ry-cay"."sys_user_role" ADD CONSTRAINT "pk_sys_user_role" PRIMARY KEY ("user_id", "role_id");

-- ----------------------------
-- Foreign Keys structure for table qrtz_blob_triggers
-- ----------------------------
ALTER TABLE "ry-cay"."qrtz_blob_triggers" ADD CONSTRAINT "qrtz_blob_triggers_sched_name_trigger_name_trigger_group_fkey" FOREIGN KEY ("sched_name", "trigger_name", "trigger_group") REFERENCES "ry-cay"."qrtz_triggers" ("sched_name", "trigger_name", "trigger_group") ON DELETE NO ACTION ON UPDATE NO ACTION;

-- ----------------------------
-- Foreign Keys structure for table qrtz_cron_triggers
-- ----------------------------
ALTER TABLE "ry-cay"."qrtz_cron_triggers" ADD CONSTRAINT "qrtz_cron_triggers_sched_name_trigger_name_trigger_group_fkey" FOREIGN KEY ("sched_name", "trigger_name", "trigger_group") REFERENCES "ry-cay"."qrtz_triggers" ("sched_name", "trigger_name", "trigger_group") ON DELETE NO ACTION ON UPDATE NO ACTION;

-- ----------------------------
-- Foreign Keys structure for table qrtz_simple_triggers
-- ----------------------------
ALTER TABLE "ry-cay"."qrtz_simple_triggers" ADD CONSTRAINT "qrtz_simple_triggers_sched_name_trigger_name_trigger_group_fkey" FOREIGN KEY ("sched_name", "trigger_name", "trigger_group") REFERENCES "ry-cay"."qrtz_triggers" ("sched_name", "trigger_name", "trigger_group") ON DELETE NO ACTION ON UPDATE NO ACTION;

-- ----------------------------
-- Foreign Keys structure for table qrtz_simprop_triggers
-- ----------------------------
ALTER TABLE "ry-cay"."qrtz_simprop_triggers" ADD CONSTRAINT "qrtz_simprop_triggers_sched_name_trigger_name_trigger_grou_fkey" FOREIGN KEY ("sched_name", "trigger_name", "trigger_group") REFERENCES "ry-cay"."qrtz_triggers" ("sched_name", "trigger_name", "trigger_group") ON DELETE NO ACTION ON UPDATE NO ACTION;

-- ----------------------------
-- Foreign Keys structure for table qrtz_triggers
-- ----------------------------
ALTER TABLE "ry-cay"."qrtz_triggers" ADD CONSTRAINT "qrtz_triggers_sched_name_job_name_job_group_fkey" FOREIGN KEY ("sched_name", "job_name", "job_group") REFERENCES "ry-cay"."qrtz_job_details" ("sched_name", "job_name", "job_group") ON DELETE NO ACTION ON UPDATE NO ACTION;
