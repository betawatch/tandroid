// default package

/* loaded from: classes.dex */
public final class wvd implements s3e {
    public static final wvd b = new wvd(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ wvd(byte b2) {
        this.a = b2;
    }

    @Override // s3e
    public final boolean zza(Class cls) {
        switch (this.a) {
            case 0:
                return zvd.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }

    @Override // s3e
    public final i7e zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!zvd.class.isAssignableFrom(cls)) {
                    String name = cls.getName();
                    throw new IllegalArgumentException(name.length() != 0 ? "Unsupported message type: ".concat(name) : new String("Unsupported message type: "));
                }
                try {
                    return (i7e) zvd.d(cls.asSubclass(zvd.class)).a(3);
                } catch (Exception e) {
                    String name2 = cls.getName();
                    throw new RuntimeException(name2.length() != 0 ? "Unable to get message info for ".concat(name2) : new String("Unable to get message info for "), e);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }
}
