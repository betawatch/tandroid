// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class w0f {
    public static final ah9 a(Throwable th) {
        th.getClass();
        return new ah9(th);
    }

    public static final void b(Object obj) {
        if (obj instanceof ah9) {
            throw ((ah9) obj).a;
        }
    }
}
