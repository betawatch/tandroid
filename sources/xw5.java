// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class xw5 implements y59, cba {
    public final Object a;

    public /* synthetic */ xw5(Object obj) {
        this.a = obj;
    }

    public static xw5 a(Object obj) {
        if (obj != null) {
            return new xw5(obj);
        }
        xad.f("instance cannot be null");
        return null;
    }

    @Override // z59
    public final Object get() {
        return this.a;
    }
}
