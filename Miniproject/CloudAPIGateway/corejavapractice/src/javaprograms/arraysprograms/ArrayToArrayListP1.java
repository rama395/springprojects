package javaprograms.arraysprograms;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class ArrayToArrayListP1
{
    public static void main(String[] args) {
        String[] arr={"BlueBerry","Litchi","Grapes","Oranges","Watermelon"};
        arrayToArrayList(arr);
        addAll(arr);
        arraysAddAll(arr);
        arrayToArrayListUsingStreams(arr);
        arrayListToArray();

    }
    private static void arrayToArrayList(String[] arr)
    {
        List<String> stringList=new ArrayList<>(Arrays.asList(arr));
        System.out.println(stringList);
    }
    private static void addAll(String[] arr)
    {
        List<String> stringList=new ArrayList<>();
        Collections.addAll(stringList,arr);
        System.out.println(stringList);
    }
    private static void arraysAddAll(String[] arr)
    {
        List<String> stringList=new ArrayList<>();
        stringList.addAll(Arrays.asList(arr));
        System.out.println(stringList);
    }
    private static void arrayToArrayListUsingStreams(String[] arr)
    {
        List<Object> objectList=Arrays.stream(arr).collect(Collectors.toList());
        System.out.println(objectList);
    }
    //ArrayList to array
    private static void arrayListToArray()
    {
        List<String> list=new ArrayList<>();
        list.add("BlueBerry");
        list.add("Orange");
        list.add("Litchi");
        list.add("Watermelon");
        list.add("Grapes");
        String[] arr=new String[list.size()];
        list.toArray(arr);
        for (String s:arr)
        {
            System.out.println(s);
        }
    }
}
