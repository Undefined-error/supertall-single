package com.ruoyi.test.controller;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.config.DatabaseConfig;
import com.ruoyi.test.domain.TestTwodb;
import com.ruoyi.test.service.ITestTwodbService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;

/**
 * 参数配置 信息操作处理
 * 
 * @author ruoyi
 */
@RestController
@RequestMapping("/test/twodb")
public class TestTwodbController extends BaseController
{
    private String prefix = "test/twodb";

    @Autowired
    private ITestTwodbService configService;


    /**
     * 查询参数配置列表
     */
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(TestTwodb config)
    {
        startPage();
        List<TestTwodb> list = configService.selectConfigList(config);
//        Map<String,Object> druidMap = DatabaseConfig.getDruid();
//        DataSourceType[] datasourceTypes = DataSourceType.values();
//        String[] dsStrs = new String[datasourceTypes.length];
//        for(int i = 0;i<datasourceTypes.length;i++){
//            dsStrs[i] = String.valueOf(datasourceTypes[i]).toLowerCase();
//        }
//        System.out.println("==druidMap==="+druidMap.toString());
//        List<Map<String,Object>> dbConfigList = new ArrayList<>();
//        Map<String,Object> dbConfigmap = new HashMap<>();
//        List<String> strList = new ArrayList();
//        for(int i =0;i<dsStrs.length;i++){
//            Map<String,Object> tempMap = (Map)druidMap.get(dsStrs[i]);
//            if(null==tempMap.get("enabled")){
//                strList.add(tempMap.get("driverClassName").toString());
//            }else if("true".equals(tempMap.get("enabled").toString().toLowerCase())){
//                strList.add(tempMap.get("driverClassName").toString());
//            }
//        }
//        for( String str:strList){
//            for(DatabaseType dt: DatabaseType.values()){
//                if(dt.getDriverClass().equals(str)){
//                    dbConfigmap.put(dt.toString(),dt.toString());
//                    break;
//                }
//            }
//        }
//        System.out.println("===========dbConfigmap========="+ dbConfigmap.toString());

//        List<Map<String,Object>> databaseConfigList = new ArrayList<>();
//        Map<String,Object> druidMap = DatabaseConfig.getDruid();
//        DataSourceType[] datasourceTypes = DataSourceType.values();
//        for(int i = 0;i<datasourceTypes.length;i++){
//            Map<String,Object> dbConfigmap = new HashMap<>();
//            String dataSourceType = String.valueOf(datasourceTypes[i]).toLowerCase();
//            dbConfigmap.put("dataSourceType",dataSourceType);
//            Map<String,Object> tempDbMap = (Map)druidMap.get(dataSourceType);
//            String driverClassName = tempDbMap.get("driverClassName").toString();
//            if(null==tempDbMap.get("enabled")){
//                dbConfigmap.put("driverClassName",driverClassName);
//                for(DatabaseType dt: DatabaseType.values()){
//                    if(dt.getDriverClass().equals(driverClassName)){
//                        dbConfigmap.put("databaseType",dt.toString());
//                        break;
//                    }
//                }
//            }else if("true".equals(tempDbMap.get("enabled").toString().toLowerCase())){
//                dbConfigmap.put("driverClassName",tempDbMap.get("driverClassName").toString());
//                for(DatabaseType dt: DatabaseType.values()){
//                    if(dt.getDriverClass().equals(driverClassName)){
//                        dbConfigmap.put("databaseType",dt.toString());
//                        break;
//                    }
//                }
//            }
//            databaseConfigList.add(dbConfigmap);
//        }
//        System.out.println("===databaseConfigList===="+databaseConfigList.toString());

        return getDataTable(list);
//        return null;
    }

   }
