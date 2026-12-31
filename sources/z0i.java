// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class z0i implements m7i {
    public static final z0i b = new z0i(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ z0i(byte b2) {
        this.a = b2;
    }

    @Override // m7i
    public final boolean zza(Class cls) {
        switch (this.a) {
            case 0:
                return w0i.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }

    @Override // m7i
    public final bai zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!w0i.class.isAssignableFrom(cls)) {
                    String name = cls.getName();
                    throw new IllegalArgumentException(name.length() != 0 ? "Unsupported message type: ".concat(name) : new String("Unsupported message type: "));
                }
                try {
                    return (bai) w0i.f(cls.asSubclass(w0i.class)).d(3);
                } catch (Exception e) {
                    String name2 = cls.getName();
                    throw new RuntimeException(name2.length() != 0 ? "Unable to get message info for ".concat(name2) : new String("Unable to get message info for "), e);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }
}
