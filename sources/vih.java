// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class vih {
    public static fta a;

    public static final void a() {
        try {
            fta ftaVar = a;
            if (ftaVar == null) {
                ftaVar = (fta) ((u73) ((eo4) en4.c().b(eo4.class))).o.get();
                ftaVar.getClass();
                a = ftaVar;
            }
            if (ftaVar == null) {
                vy5.f("sharedSessionRepository");
                throw null;
            }
            if (ftaVar.i) {
                if (ftaVar != null) {
                    ftaVar.a();
                } else {
                    vy5.f("sharedSessionRepository");
                    throw null;
                }
            }
        } catch (Exception unused) {
        }
    }
}
