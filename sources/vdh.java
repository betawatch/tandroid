// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class vdh {
    public void a(rbh rbhVar, rbh rbhVar2) {
        rbhVar.b = rbhVar2;
    }

    public void b(rbh rbhVar, Thread thread) {
        rbhVar.a = thread;
    }

    public boolean c(sgh sghVar, aog aogVar, aog aogVar2) {
        synchronized (sghVar) {
            if (sghVar.b != aogVar) {
                return false;
            }
            sghVar.b = aogVar2;
            return true;
        }
    }

    public boolean d(sgh sghVar, Object obj, Object obj2) {
        synchronized (sghVar) {
            if (sghVar.a != obj) {
                return false;
            }
            sghVar.a = obj2;
            return true;
        }
    }

    public boolean e(sgh sghVar, rbh rbhVar, rbh rbhVar2) {
        synchronized (sghVar) {
            if (sghVar.c != rbhVar) {
                return false;
            }
            sghVar.c = rbhVar2;
            return true;
        }
    }
}
