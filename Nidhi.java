import java.util.*;

public class Nidhi{

static class Point{
int x,y;
Point(int x,int y){
this.x=x;
this.y=y;
}
@Override
public boolean equals(Object obj){
if(this==obj){
return true;
}
if(!(obj instanceof Point)){
return false;
}

Point p=(Point) obj;

return this.x==p.x && this.y==p.y;
}

@Override

public int hashCode(){
return 31*x+y;
}
}

static class Command{
int existingCube;
int newCube;
String direction;

Command(int existingCube,int newCube,String direction){
this.existingCube=existingCube;
this.newCube=newCube;
this.direction=direction;
}
}

public static void main(String args[]){
Scanner sc=new Scanner(System.in);
int n=sc.nextInt();

ArrayList<Command> commands=new ArrayList<>();

for(int i=0;i<n;i++){
int existingCube=sc.nextInt();
int newCube=sc.nextInt();
String direction=sc.next();

commands.add(new Command(existingCube,newCube,direction));
}

HashMap<Integer,Point> cubePosition=new HashMap<>();

HashMap<Point,Integer> positionCube=new HashMap<>();

Point start=new Point(0,0);

cubePosition.put(1,start);
positionCube.put(start,1);

commands.sort((a,b)->{
if(a.existingCube != b.existingCube){
return Integer.compare(
a.existingCube,b.existingCube
);
}

return Integer.compare(a.newCube,b.newCube);
});

for(Command cmd:commands){
Point oldPosition=cubePosition.get(cmd.existingCube);

int x=oldPosition.x;

int y=oldPosition.y;

int newX=x;
int newY=y;

if(cmd.direction.equalsIgnoreCase("up") || cmd.direction.equalsIgnoreCase("top")){
newY++;
}
else if(cmd.direction.equalsIgnoreCase("down")){
newY--;
}
else if(cmd.direction.equalsIgnoreCase("left")){
newX--;
}
else if(cmd.direction.equalsIgnoreCase("right")){

newX++;

}
Point newPosition=new Point(newX,newY);

Integer oldCube=positionCube.get(newPosition);

if(oldCube != null){
cubePosition.remove(oldCube);
}

cubePosition.put(cmd.newCube,newPosition);

positionCube.put(newPosition,cmd.newCube);
}

int targetCube=sc.nextInt();

Point targetPosition=cubePosition.get(targetCube);

int x=targetPosition.x;
int y=targetPosition.y;

Integer up=positionCube.get(new Point(x,y+1));

Integer down=positionCube.get(new Point(x,y-1));

Integer left=positionCube.get(new Point(x-1,y));

Integer right=positionCube.get(new Point(x+1,y));

System.out.println((up==null? -1:up)+" "+ (down == null ? -1 :down)+" "+(left==null ? -1 :left)+ " " +(right==null ? -1:right));


}
}