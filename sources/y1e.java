// default package

/* loaded from: classes.dex */
public final class y1e implements s9e {
    public static final y1e b = new y1e(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ y1e(byte b2) {
        this.a = b2;
    }

    @Override // s9e
    public final boolean zza(Class cls) {
        switch (this.a) {
            case 0:
                return b2e.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }

    @Override // s9e
    public final ide zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!b2e.class.isAssignableFrom(cls)) {
                    String name = cls.getName();
                    throw new IllegalArgumentException(name.length() != 0 ? "Unsupported message type: ".concat(name) : new String("Unsupported message type: "));
                }
                try {
                    return (ide) b2e.d(cls.asSubclass(b2e.class)).a(3);
                } catch (Exception e) {
                    String name2 = cls.getName();
                    throw new RuntimeException(name2.length() != 0 ? "Unable to get message info for ".concat(name2) : new String("Unable to get message info for "), e);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }
}
