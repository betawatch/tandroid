// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class xye implements k5f {
    public static final xye b = new xye(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ xye(byte b2) {
        this.a = b2;
    }

    @Override // k5f
    public final boolean zza(Class cls) {
        switch (this.a) {
            case 0:
                return uye.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }

    @Override // k5f
    public final z7f zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!uye.class.isAssignableFrom(cls)) {
                    String name = cls.getName();
                    throw new IllegalArgumentException(name.length() != 0 ? "Unsupported message type: ".concat(name) : new String("Unsupported message type: "));
                }
                try {
                    return (z7f) uye.f(cls.asSubclass(uye.class)).d(3);
                } catch (Exception e) {
                    String name2 = cls.getName();
                    throw new RuntimeException(name2.length() != 0 ? "Unable to get message info for ".concat(name2) : new String("Unable to get message info for "), e);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }
}
