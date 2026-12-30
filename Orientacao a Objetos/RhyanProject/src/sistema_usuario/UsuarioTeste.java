package sistema_usuario;

public class UsuarioTeste {

	public static void main(String[] args) throws Exception{
        Usuario user1 = new UsuarioComum("José","12345-A23");
        Usuario user2 = new Administradores("José","12345-A23");
        user1.realizarLogin("José","12345-A23");
       
	}

}
