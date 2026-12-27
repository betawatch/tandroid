// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class vxg implements j4h {
    public static final vxg b = new vxg(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ vxg(byte b2) {
        this.a = b2;
    }

    @Override // j4h
    public final boolean zza(Class cls) {
        switch (this.a) {
            case 0:
                return sxg.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }

    @Override // j4h
    public final x6h zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!sxg.class.isAssignableFrom(cls)) {
                    String name = cls.getName();
                    throw new IllegalArgumentException(name.length() != 0 ? "Unsupported message type: ".concat(name) : new String("Unsupported message type: "));
                }
                try {
                    return (x6h) sxg.f(cls.asSubclass(sxg.class)).d(3);
                } catch (Exception e) {
                    String name2 = cls.getName();
                    throw new RuntimeException(name2.length() != 0 ? "Unable to get message info for ".concat(name2) : new String("Unable to get message info for "), e);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }
}
