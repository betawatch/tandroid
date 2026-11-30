// default package

/* loaded from: classes.dex */
public final class yrd implements vzd {
    public static final yrd b = new yrd(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ yrd(byte b2) {
        this.a = b2;
    }

    @Override // vzd
    public final boolean zza(Class cls) {
        switch (this.a) {
            case 0:
                return bsd.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }

    @Override // vzd
    public final l3e zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!bsd.class.isAssignableFrom(cls)) {
                    String name = cls.getName();
                    throw new IllegalArgumentException(name.length() != 0 ? "Unsupported message type: ".concat(name) : new String("Unsupported message type: "));
                }
                try {
                    return (l3e) bsd.d(cls.asSubclass(bsd.class)).a(3);
                } catch (Exception e) {
                    String name2 = cls.getName();
                    throw new RuntimeException(name2.length() != 0 ? "Unable to get message info for ".concat(name2) : new String("Unable to get message info for "), e);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }
}
