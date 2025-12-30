package com.example.control;

import java.util.List;

import com.example.model.Herba;
import com.example.model.HerbaSource;
import com.example.model.RestApi;
import com.example.view.MainView;

public class MainController {
    HerbaSource herbaSource = new HerbaSource(new RestApi());
    public void start() {
        List<Herba> herbsList = herbaSource.get(); 
        MainView mv = new MainView();
        mv.showHerbs(herbsList);
    }
}
