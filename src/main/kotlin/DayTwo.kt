
fun main() {
    println(travel("r", input.map{
        when(it){
            'r' -> 1
            'v' -> 2
            'b' -> 3
            'g' -> 4
            'y' -> 5
            'o' -> 6
            else -> throw Exception("how did i get here?")
        }
    }.sorted()
        .map{
            when(it){
                1-> "r"
               2 -> "v"
                3-> "b"
               4-> "g"
               5-> "y"
               6->  "o"
                else -> throw Exception("how did i get here?")
            }
        }.toList()))
}

fun travel(current: String, program:List<String>):Int {
    if(program.isEmpty()){
        return 0
    }else if (current == program.first()){
        return 6 + travel(current, program.drop(1))
    }else {
        val first = program.first()
        val start = waypoints.indexOf(current)
        val beginningDropped = waypoints.drop(start)
        val end = beginningDropped.indexOf(first)
        return end + travel(first, program.drop(1))
    }
}

val waypoints = "roygbvroygbv"

val input = "vobroyyyrrvyyyyyorvbyrobrvyyvryybyvyrrvvbovorvvobvbvyvyryrvbyyyyvyvbyvrovoobvvvyooyrvbyrvyoyooyyyvobryyrbyrybyobyvboryvrobyyvoooyyvvvoorovrbryrroryyrroyyyybovbovboorvovvrbvrybryyvbyoovrybrryvryvyrbyvybvovrorbrvyvyvbvyrrybyvvbrbrvryyybyobbvyryorvooybvrvybyyyryvbbrbyvvyryrvbovrrbobyrbrbvbvyrobyyvyrorbrbbybvbyobrbyryvyyyrovyvrrrvvyboyrbvyrvbryrrrrbbrvbrvyrryrorrbyyrroovybryvvbyobyyyyboyrvvyooboooyyybbbyyyvobyrrbrorrrrrryoyvbyvbyrvrvrvyoyvvvyvbyvbyorrvvybyyvbyvoryrvbrvrbvvbovrbrvoybbbvovboovyrvrvobyvoorybyvybbyyvryryvyryrrvorbyrobrvbvyybyvyryvvyvyvrybyrybbyyorbvryrbyrbyyorbvvyrvyyvyvyryrvorrorvyrrvyrrbvvvvrovyoyoybrryrbrryyryrbvyvbyyyvybrroyyoyrrborroyyrbrovvvroboybvryryvvobbvbvyovorvrbyvvyyvyvoobroyyyvyovyyrbobvyrooroyvyvbyoboovyyvrbvyvyyrryroybrybooybbyyvyvyoyybvryybvobobyyoryyryrryyoooorrvvbyybyyobyvvrrorrvyboorrooyovyyvyybrvryyvobborrroboyvyvvrrvrorbroryyrvyyrybyryvrryoryoybyyybrbvyryryvbrbovrovrvyroorobyvvvooybyvrvrbyrbyvbvybvrbroyrvvrbyrryrrbrrvyrvyryyyvrroyvbryovvvvoryrryobyorrybyrbryrbyryyyoryvovvorrrvvyryrovvoyyoorrvyyoybrvyvrvyyrorbyvvovrvryryb"