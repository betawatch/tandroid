// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class yrf {
    public void a(ypf ypfVar, ypf ypfVar2) {
        ypfVar.b = ypfVar2;
    }

    public void b(ypf ypfVar, Thread thread) {
        ypfVar.a = thread;
    }

    public boolean c(zuf zufVar, g2f g2fVar, g2f g2fVar2) {
        synchronized (zufVar) {
            if (zufVar.b != g2fVar) {
                return false;
            }
            zufVar.b = g2fVar2;
            return true;
        }
    }

    public boolean d(zuf zufVar, Object obj, Object obj2) {
        synchronized (zufVar) {
            if (zufVar.a != obj) {
                return false;
            }
            zufVar.a = obj2;
            return true;
        }
    }

    public boolean e(zuf zufVar, ypf ypfVar, ypf ypfVar2) {
        synchronized (zufVar) {
            if (zufVar.c != ypfVar) {
                return false;
            }
            zufVar.c = ypfVar2;
            return true;
        }
    }
}
