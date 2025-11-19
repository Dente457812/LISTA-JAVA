package ads.coding.lista.ex02;

public class PortaComTranca {
    public boolean portaAberta = true;
    public boolean portaFechada = true;
    public boolean fechaduraTrancada = true;
    public boolean fechaduraDestrancada = true;
    
 public void abrirPorta() {
    	
    	if(fechaduraDestrancada) {
    		 portaAberta = true;
    		 System.out.println( "porta foi aberta ");
    	}
    	else { 
    		System.out.println( "porta nao pode ser aberta,  a fechadura esta trancada");	
    		
    	}
    }
    
    public void fecharPorta() { 
    	
    	portaFechada = true;
    }
    
    public void trancarFechadura() {
    	
    	if(portaFechada) {
         fechaduraTrancada = true;	
         System.out.println( "a porta foi trancada");
 			
    	}else {
    		System.out.println( "você tem que fechar a porta para trancar a fechadura");
    		
    	}
    }
    
    public void destrancarFechadura() {
    	
    	 if(portaFechada) {
    		 fechaduraDestrancada = true;
    		 
    	 }else {
    		 System.out.println( "você tem que fechar a porta para destrancar a fechadura");
    	 }
    	
    	
    }
    
}

