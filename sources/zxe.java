// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class zxe implements m4f {
    public static final zxe b = new zxe(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ zxe(byte b2) {
        this.a = b2;
    }

    @Override // m4f
    public final boolean zza(Class cls) {
        switch (this.a) {
            case 0:
                return wxe.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }

    @Override // m4f
    public final a7f zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!wxe.class.isAssignableFrom(cls)) {
                    String name = cls.getName();
                    throw new IllegalArgumentException(name.length() != 0 ? "Unsupported message type: ".concat(name) : new String("Unsupported message type: "));
                }
                try {
                    return (a7f) wxe.f(cls.asSubclass(wxe.class)).d(3);
                } catch (Exception e) {
                    String name2 = cls.getName();
                    throw new RuntimeException(name2.length() != 0 ? "Unable to get message info for ".concat(name2) : new String("Unable to get message info for "), e);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }
}
