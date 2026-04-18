package HashMap;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

 class HashMapp<Key,Value> {
	 float load_Factory=0.4f;
private class Entry{
	Key key;
	Value val;
	
	
	Entry(Key key,Value val){
		this.key = key;
		this.val=val;
		}
	}
private int listsize=4;
private int entryCount;
List<LinkedList<Entry>> list;

public HashMapp(){
	this.list=new ArrayList<>(this.listsize);
	for(int i=0;i<listsize;i++) {
		this.list.add(new LinkedList<>());
	}
	this.entryCount=0;
}

void put(Key key ,Value val) {
	int index=hash(key);
	
	for(Entry e:list.get(index)){
		if(e.key.equals(key)) {
			e.val=val;
//			System.out.println("updated");
//			System.out.println(key+" = "+val );
			return;
		}
	}

	this.list.get(index).add(new Entry(key,val));
	this.entryCount++;
//	System.out.println("inserted" );
//	System.out.println(key+" = "+val );
	
	double lembda = entryCount/list.size();
	if(lembda>this.load_Factory) {
		 resize();
		 
	}
	
	
}
public boolean conatinKey(Key key) {
	int index=hash(key);
	for(Entry e:list.get(index)){
		if(e.key.equals(key)) {
		return true;
		}
		
	}
	return false;
	}

public boolean conatinValue(Value val) {
	
	  for (int i = 0; i < listsize; i++) {
          for (Entry e : list.get(i)) {
        	  if(e.val.equals(val)) {
        		  return true;
        	  } 
             }
          }
	
	return false;
	}


private void resize() {
//	  System.out.println("Resizing from " + listsize + " to " + (listsize+5));
	 int newlistsize = (listsize+5);
	  ArrayList<LinkedList<Entry>> newlist = new ArrayList<>(newlistsize);
	   for (int i = 0; i < newlistsize; i++) {
		   newlist.add(new LinkedList<>());
       }
	
	   for (int i = 0; i < listsize; i++) {
//		   System.out.println("old size "+listsize);
           for (Entry e : list.get(i)) {
               int Index = hash(e.key);
//               System.out.println(Index);
               newlist.get(Index).add(e);
           }
       }
	   

       list = newlist;
       listsize = newlistsize;
}

public void remove(Key key) {
	int index=hash(key);
	  System.out.println("index "+index); 
    for (Entry e : list.get(index)) {
        if (e.key.equals(key)) {
            list.get(index).remove(e); 
            System.out.println("Node is Removed "+e.key); 
            return ; 
        }
    }
    System.out.println("Key is Not Found"); 
}


public void keyset() {
	System.out.print("[");
	for(int i=0;i<listsize;i++) {
		for(Entry e : list.get(i)) {
			System.out.print(e.key+" ");
		}
	}
	System.out.println("]");
}

public void print() {

	   for (int i = 0; i < listsize; i++) {
           for (Entry e : list.get(i)) {
        	 
        	   System.out.println(i+" "+" key "+e.key+" = "+"value "+e.val);
           }
       }
	   
}

//put
//get
//private resize
//keySet()
//size()
//containsKey()
//containsValue()
//remove()

private int hash(Key key) {
	int i =Math.abs(key.hashCode()) % list.size();
	return i;
}

public void showIndexOfKey(Key key) {
	int index=hash(key);
	System.out.print(index);
}
}


public class HashMap{
public static void main(String arr[]) {

	HashMapp<Integer,String> h= new HashMapp<>();

h.put(1, "kalpana");
h.put(1, "kalpana");
h.put(2, "shubhi");
h.put(3, "kalpana");
h.put(4, "kalpana");
h.put(5, "kalpana");
h.put(6, "kalpana");
h.put(7, "kalpana");


h.keyset();
h.print();

System.out.println(h.conatinKey(10));
System.out.println(h.conatinValue("jaya"));

}}
