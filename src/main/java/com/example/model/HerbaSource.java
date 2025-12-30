package com.example.model;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class HerbaSource implements DataAccassible<Herba> {

    RestApi database;
    public HerbaSource(RestApi database){
        this.database = database;
    }


    @Override
    public List<Herba> get() {
        try {
            return tryGet();
        } catch (Exception e) {
            System.err.println(e.getMessage());
            return null;
        }
    }

    private List<Herba> tryGet() throws Exception{
        String json = database.fetchData("herbs");
        // System.out.println("DEBUG - Nyers JSON: " + json);

        Gson gson = new Gson();
        JsonObject response = JsonParser.parseString(json).getAsJsonObject();

        String data = response.get("data").toString();
        Herba[] herbs = gson.fromJson(data, Herba[].class);

        return new ArrayList<Herba>(Arrays.asList(herbs));
    }


    @Override
    public void add(Herba data) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'edit'");
    }


    @Override
    public void edit(Herba data, int id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'edit'");
    }

    @Override
    public void delete(int id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'delete'");
    } 
}
