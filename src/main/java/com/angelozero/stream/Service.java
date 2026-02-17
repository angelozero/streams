package com.angelozero.stream;

import java.util.ArrayList;
import java.util.List;

public class Service {

    private final List<Data> dataList;

    public Service() {
        dataList = new ArrayList<Data>();
        for (int i = 0; i < 10000000; i++) {
            //Thread.sleep(10);
            dataList.add(new Data(i, "foo-" + i, "bar" + i));
        }

        System.out.println("\n\nFIM DA LISTA\n\n");
    }

    public List<Data> getData() {

        return this.dataList;


    }
}
