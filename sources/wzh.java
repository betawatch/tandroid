// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class wzh {
    public static final bo9 a(Throwable th) {
        th.getClass();
        return new bo9(th);
    }

    public static final void b(Object obj) {
        if (obj instanceof bo9) {
            throw ((bo9) obj).a;
        }
    }
}
