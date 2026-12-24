// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class zbe {
    public static final zbe c;
    public static final zbe d;
    public final boolean a;
    public final RuntimeException b;

    static {
        if (rce.f) {
            d = null;
            c = null;
        } else {
            d = new zbe(false, null);
            c = new zbe(true, null);
        }
    }

    public zbe(boolean z, RuntimeException runtimeException) {
        this.a = z;
        this.b = runtimeException;
    }
}
