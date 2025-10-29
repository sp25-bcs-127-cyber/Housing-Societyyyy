public class MainDemo{


       public static void main(String[] args){
CityHousing city=new CityHousing(2);

HousingSociety society1=new HousingSociety("Green Villas",2);
Block blockA=new Block("A",3,1);

Plot p1=new Plot("",Plottype.RES_5_MARLA,Shapetype.RECTANGLE,112.5,5000000);
CornerPlot p2=new CornerPlot("",Plottype.RES_10_MARLA,Shapetype.RECTANGLE,225,9000000,50);
Park park1=new Park("A Park",Shapetype.RECTANGLE,40,50);
Shop s1=new Shop("S1",2000000);
Shop s2=new Shop("S2",2200000);

blockA.addPlot(p1);
blockA.addPlot(p2);
blockA.addPark(park1);
blockA.addShop(s1);
blockA.addShop(s2);

society1.addBlock(blockA);
city.addSociety(society1);

System.out.println(p1.getSummary());
System.out.println(p2.getSummary());
System.out.println("Park area: "+park1.getArea());
System.out.println("Vacant shops: "+blockA.getMarket().findVacantShops().length);


blockA.displayLayout();
}
}