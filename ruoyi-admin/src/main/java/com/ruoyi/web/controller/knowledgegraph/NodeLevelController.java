package com.ruoyi.web.controller.knowledgegraph;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.ruoyi.common.annotation.Anonymous;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.graph.domain.GraphNode;
import com.ruoyi.graph.domain.NodeLevel;
import com.ruoyi.graph.service.NodeLevelService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/node")
public class NodeLevelController {
    @Resource
    private NodeLevelService nodeLevelService;

    @GetMapping("/newGraph")
    @Anonymous
    public Map<String, Object> getNewGraph() {

        List<NodeLevel> list = nodeLevelService.list();
        List<Map<String,String>>  relations =  nodeLevelService.selectRelation();
        for (Map<String,String> relation:relations){
            if (!relation.containsKey("type")){
                relation.put("type","");
            }
        }
        Map<String,Object> result = new HashMap<>();
        result.put("nodes",list);
        result.put("links",relations);
        return result;
    }
}
