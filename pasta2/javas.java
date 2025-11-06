import java.util.*;
import java.time.*;
import java.time.format.DateTimeFormatter;

public class UserStore {
    private static final Map<String, User> usersByCpf = new HashMap<>();
    private static final Map<String, User> usersByName = new HashMap<>();

    public static class User {
        public String email;
        public String name;
        public LocalDate birth;
        public String phone;
        public String cpf;
        public String pass;
        public User(String email,String name,LocalDate birth,String phone,String cpf,String pass){
            this.email=email;this.name=name;this.birth=birth;this.phone=phone;this.cpf=cpf;this.pass=pass;
        }
    }

    public static boolean register(String email,String name,String birthIso,String phone,String cpf,String pass){
        LocalDate birth = LocalDate.parse(birthIso);
        if (Period.between(birth, LocalDate.now()).getYears() < 14) return false;
        if (usersByCpf.containsKey(cpf) || usersByName.containsKey(name.toLowerCase())) return false;
        User u = new User(email,name,birth,phone,cpf,pass);
        usersByCpf.put(cpf, u);
        usersByName.put(name.toLowerCase(), u);
        return true;
    }

    public static User authenticate(String id,String pass){
        User u = usersByCpf.getOrDefault(id, usersByName.get(id.toLowerCase()));
        if (u==null) return null;
        return u.pass.equals(pass) ? u : null;
    }

    // método de teste rápido
    public static void main(String[] args){
        register("a@a.com","João Silva","2010-05-01","(11)99999-9999","12345678900","senha");
        User ok = authenticate("12345678900","senha");
        System.out.println(ok!=null ? "Autenticado: "+ok.name : "Falha ao autenticar");
    }
}