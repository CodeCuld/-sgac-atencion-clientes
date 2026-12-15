package com.sgac;
import com.sgac.repository.ArchivoRepository;
import com.sgac.service.ClienteService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.nio.file.Path;
import static org.junit.jupiter.api.Assertions.*;
class ClienteServiceTest {
 @TempDir Path temp;
 @Test void registraYBuscaCliente(){var s=new ClienteService(new ArchivoRepository(temp));s.cargar();s.registrar("C01","Ana Torres","987654321","ana@test.com");assertEquals("Ana Torres",s.buscar("C01").orElseThrow().nombre());}
 @Test void rechazaCodigoDuplicado(){var s=new ClienteService(new ArchivoRepository(temp));s.registrar("C01","Ana",""," ");assertThrows(IllegalArgumentException.class,()->s.registrar("C01","Luis","",""));}
}
