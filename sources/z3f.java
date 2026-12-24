// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class z3f {
    public static s2b a;

    public static final void a() {
        try {
            s2b s2bVar = a;
            if (s2bVar == null) {
                s2bVar = (s2b) ((ya3) ((hs4) hr4.c().b(hs4.class))).o.get();
                s2bVar.getClass();
                a = s2bVar;
            }
            if (s2bVar == null) {
                q46.e("sharedSessionRepository");
                throw null;
            }
            if (s2bVar.i) {
                if (s2bVar != null) {
                    s2bVar.a();
                } else {
                    q46.e("sharedSessionRepository");
                    throw null;
                }
            }
        } catch (Exception unused) {
        }
    }
}
