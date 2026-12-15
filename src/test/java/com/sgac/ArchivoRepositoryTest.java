package com.sgac;
import com.sgac.model.Cliente;
import com.sgac.repository.ArchivoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.nio.file.Path;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
class ArchivoRepositoryTest {
 @TempDir Path temp;
 @Test void guardaYCargaClientes(){var r=new ArchivoRepository(temp);r.guardarClientes(List.of(new Cliente("C1","Ana","","")));assertEquals("Ana",r.leerClientes().getFirst().nombre());}
}
