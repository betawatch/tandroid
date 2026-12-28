// default package

/* loaded from: classes.dex */
public final class ykg implements ssg {
    public static final ykg b = new ykg(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ ykg(byte b2) {
        this.a = b2;
    }

    @Override // ssg
    public final boolean zza(Class cls) {
        switch (this.a) {
            case 0:
                return blg.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }

    @Override // ssg
    public final jwg zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!blg.class.isAssignableFrom(cls)) {
                    String name = cls.getName();
                    throw new IllegalArgumentException(name.length() != 0 ? "Unsupported message type: ".concat(name) : new String("Unsupported message type: "));
                }
                try {
                    return (jwg) blg.d(cls.asSubclass(blg.class)).a(3);
                } catch (Exception e) {
                    String name2 = cls.getName();
                    throw new RuntimeException(name2.length() != 0 ? "Unable to get message info for ".concat(name2) : new String("Unable to get message info for "), e);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }
}
