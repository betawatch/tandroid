// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class z3g {
    public static xof a;

    public static synchronized h3g a(k2g k2gVar) {
        h3g h3gVar;
        synchronized (z3g.class) {
            xof xofVar = a;
            if (xofVar == null) {
                xofVar = new xof((byte) 3);
                a = xofVar;
            }
            h3gVar = (h3g) xofVar.c(k2gVar);
        }
        return h3gVar;
    }
}
