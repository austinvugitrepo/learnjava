public class Doggo {
 public static void main(String[] args){
  Dog d = new Dog("Jeremy", 16); // create d object from Dog class passing Jim and 16 as my parameters 
  d.bark();  // making the object bark
 }
}

class Dog { // if u make it public class like above u need to put it into a separate file
//object's variables
private String name; //string is capitalized cuz its object not primitive
private int age;

 public Dog(String name, int age){
 this.name = name;  // passing parameters to object's variables
 this.age = age;
 }

 public void bark(){ // no similar name parameters so u use the object name without this.
 System.out.println(name + " the " + age + " year old dog says: Woof!");
 }
}
 
