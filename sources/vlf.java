// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class vlf {
    public static final vlf c;
    public static final vlf d;
    public final boolean a;
    public final RuntimeException b;

    static {
        if (dmf.d) {
            d = null;
            c = null;
        } else {
            d = new vlf(false, null);
            c = new vlf(true, null);
        }
    }

    public vlf(boolean z, RuntimeException runtimeException) {
        this.a = z;
        this.b = runtimeException;
    }
}
