// for loops
// ranges example for alphabet
fun alphabet(){
    println(".......ranges example for chracter from a to z......")
    for(i in 'a'..'z'){
        println(i + "");
    }
}
// ranges example for numbers
fun numbers(){
    println(".......ranges example for numbers 1 to 100 with step 3......")
    for(i in 1..100 step 3){
        println(i);
    }
}
// ranges example for numbers down to 1
fun downTo5(){
    println(".......ranges example for numbers down to 1......")
    for(i in 5 downTo 1){
        println(i);
    }
}
// array of
fun arrayforloopiteration(){
    println(".......array iteration in for loop.......")
    var x=arrayOf("I",2,"Muhammad Munir");
    for(i in x){
        println(i);
    }
}
fun main(){
    alphabet();
    numbers()
    downTo5();
    arrayforloopiteration()
}