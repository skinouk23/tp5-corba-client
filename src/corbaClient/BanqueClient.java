package corbaClient;

import java.util.Properties;
import javax.naming.Context;
import javax.naming.InitialContext;

import corbaBanque.Compte;
import corbaBanque.IBanqueRemote;
import corbaBanque.IBanqueRemoteHelper;

public class BanqueClient {
    public static void main(String[] args) {
        try {
            System.out.println("🚀 Client CORBA Banque...");
            
            Properties props = new Properties();
            props.put(Context.INITIAL_CONTEXT_FACTORY, "com.sun.jndi.cosnaming.CNCtxFactory");
            props.put(Context.PROVIDER_URL, "iiop://localhost:900");
            
            Context context = new InitialContext(props);
            org.omg.CORBA.Object objRef = (org.omg.CORBA.Object) context.lookup("Banque");
            IBanqueRemote banque = IBanqueRemoteHelper.narrow(objRef);
            
            System.out.println("✅ Connecté au serveur Banque");
            
            // Tests simples
            Compte c1 = new Compte(1, 1000.0f);
            banque.creerCompte(c1);
            
            banque.verser(500.0f, 1);
            
            Compte result = banque.getCompte(1);
            System.out.println("Solde compte 1: " + result.solde);
            
            System.out.println("🎉 Tests réussis!");
            
        } catch (Exception e) {
            System.err.println("❌ Erreur client: " + e.getMessage());
        }
    }
}