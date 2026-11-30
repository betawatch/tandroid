// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class v8f {
    public void a(m7f m7fVar, m7f m7fVar2) {
        m7fVar.b = m7fVar2;
    }

    public void b(m7f m7fVar, Thread thread) {
        m7fVar.a = thread;
    }

    public boolean c(mcf mcfVar, tje tjeVar, tje tjeVar2) {
        synchronized (mcfVar) {
            if (mcfVar.b != tjeVar) {
                return false;
            }
            mcfVar.b = tjeVar2;
            return true;
        }
    }

    public boolean d(mcf mcfVar, Object obj, Object obj2) {
        synchronized (mcfVar) {
            if (mcfVar.a != obj) {
                return false;
            }
            mcfVar.a = obj2;
            return true;
        }
    }

    public boolean e(mcf mcfVar, m7f m7fVar, m7f m7fVar2) {
        synchronized (mcfVar) {
            if (mcfVar.c != m7fVar) {
                return false;
            }
            mcfVar.c = m7fVar2;
            return true;
        }
    }
}
