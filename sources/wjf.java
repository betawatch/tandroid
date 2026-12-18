// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class wjf {
    public static final cu9 a(Throwable th) {
        th.getClass();
        return new cu9(th);
    }

    public static final void b(Object obj) {
        if (obj instanceof cu9) {
            throw ((cu9) obj).a;
        }
    }
}
