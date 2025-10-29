public class CityHousing{

private HousingSociety[] societies;
private int societyCount;

public CityHousing(int capacity){
societies = new HousingSociety[capacity];
societyCount = 0;


}

public void addSociety(HousingSociety society){

if (societyCount==societies.length){

HousingSociety[] bigger=new HousingSociety[societies.length+2];

for(int i= 0;i<societies.length;i++){

bigger[i]=societies[i];
}
societies=bigger;
}
societies[societyCount++]=society;
}

public HousingSociety[] getSocieties(){
return societies;
}
}