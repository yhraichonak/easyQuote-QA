package com.amag.easyquote.at.utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class AllureHelper
{

    static void processPendingResults(String dirPath){
        Stream<Path> paths=null;
        try
        {
            paths = Files.list(Paths.get(dirPath));
        }catch (IOException ex){
            throw new RuntimeException(ex);
        }
        for (Path file:paths.collect(Collectors.toList())){
            try
            {
                substAllurePendingResult(file);
            }catch (Throwable t){}
        }

    }

    public static void substAllurePendingResult(Path path)throws Exception{
        ObjectMapper mapper = new ObjectMapper();
        JsonNode rootNode = new ObjectMapper().readTree(new File(path.toString()));
        if (rootNode.get("statusDetails").toString().contains("PendingException")){
            ((ObjectNode)rootNode).put("status","pending");
            ObjectNode newLabel=((ObjectNode)rootNode.get("labels").get(0)).deepCopy();
            newLabel.put("name","feature");
            newLabel.put("value","[NOT IMPL]");
            ((ArrayNode)rootNode.get("labels")).add(newLabel);
        }

        File file = new File(path.toString());
        try {
            mapper.writeValue(file, rootNode);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args){
        processPendingResults(args[0]);
    }

}