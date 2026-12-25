// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class vef implements jlf {
    public static final vef b = new vef(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ vef(byte b2) {
        this.a = b2;
    }

    @Override // jlf
    public final boolean zza(Class cls) {
        switch (this.a) {
            case 0:
                return sef.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }

    @Override // jlf
    public final wnf zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!sef.class.isAssignableFrom(cls)) {
                    String name = cls.getName();
                    throw new IllegalArgumentException(name.length() != 0 ? "Unsupported message type: ".concat(name) : new String("Unsupported message type: "));
                }
                try {
                    return (wnf) sef.f(cls.asSubclass(sef.class)).d(3);
                } catch (Exception e) {
                    String name2 = cls.getName();
                    throw new RuntimeException(name2.length() != 0 ? "Unable to get message info for ".concat(name2) : new String("Unable to get message info for "), e);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }
}
