// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
