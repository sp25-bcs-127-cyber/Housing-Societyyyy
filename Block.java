public class Block{
private String blockName;
private Plot[] plots;
private int plotCount;
private int streetNumber;
private CommercialMarket market;
private Park[] parks;
private int parkCount;

public Block(String blockName,int plotCapacity,int streetNumber){
this.blockName=blockName;
this.plots=new Plot[plotCapacity];
this.plotCount=0;
this.streetNumber=streetNumber;
this.market=new CommercialMarket(5);
this.parks=new Park[plotCapacity]; // assume max parks same as plots
this.parkCount=0;
}

public void addPlot(Plot plot){
if(plotCount==plots.length){
Plot[] bigger=new Plot[plots.length+2];
for(int i=0;i<plots.length;i++){
bigger[i]=plots[i];
}
plots=bigger;
}
String houseNumber=String.format("%03d",plotCount+1);
plot.id=streetNumber+"-"+houseNumber;
plots[plotCount++]=plot;
}

public void addPark(Park park){
if(parkCount==parks.length){
Park[] bigger=new Park[parks.length+2];
for(int i=0;i<parks.length;i++){
bigger[i]=parks[i];
}
parks=bigger;
}
parks[parkCount++]=park;
}

public void addShop(Shop shop){
market.addShop(shop);
}

public Plot[] getPlots(){
return plots;
}

public CommercialMarket getMarket(){
return market;
}

public void displayLayout(){
System.out.println("Layout of Block "+blockName+" (Street "+streetNumber+")");
// Display plots
for(int i=0;i<plotCount;i++){
Plot p=plots[i];
if(p instanceof CornerPlot){
System.out.print("["+p.getId()+"(C)] ");
}else{
System.out.print("["+p.getId()+"] ");
}
if((i+1)%3==0){
System.out.println();
}
}
System.out.println();
// Display parks
for(int i=0;i<parkCount;i++){
System.out.print("[Park:"+parks[i].getParkName()+"] ");
}
if(parkCount>0) System.out.println();
// Display vacant shops
Shop[] vacantShops=market.findVacantShops();
if(vacantShops.length>0){
System.out.print("Vacant Shops: ");
for(Shop s:vacantShops){
System.out.print("["+s.getShopID()+"] ");
}
System.out.println();
}
}
}