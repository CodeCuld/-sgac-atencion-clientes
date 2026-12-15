package com.sgac;
import com.sgac.repository.ArchivoRepository;
import com.sgac.service.TurnoService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.nio.file.Path;
import static org.junit.jupiter.api.Assertions.*;
class TurnoServiceTest {
 @TempDir Path temp;
 @Test void atiendeEnOrdenFifo(){var s=new TurnoService(new ArchivoRepository(temp));s.generar("C1","Ana");s.generar("C2","Luis");assertEquals("T-001",s.atenderSiguiente().orElseThrow().numero());assertEquals("T-002",s.siguienteEnCola().orElseThrow().numero());}
 @Test void deshacerRestauraUltimaAtencion(){var s=new TurnoService(new ArchivoRepository(temp));s.generar("C1","Ana");s.atenderSiguiente();assertEquals(0,s.cantidadPendiente());assertTrue(s.deshacer());assertEquals(1,s.cantidadPendiente());assertEquals(0,s.cantidadAtendida());}
 @Test void cancelaTurnoPendiente(){var s=new TurnoService(new ArchivoRepository(temp));var t=s.generar("C1","Ana");assertTrue(s.cancelar(t.numero(),"No se presentó"));assertEquals(0,s.cantidadPendiente());assertEquals(1,s.cantidadCancelada());}
}
