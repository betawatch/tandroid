// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class xwe implements k3f {
    public static final xwe b = new xwe(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ xwe(byte b2) {
        this.a = b2;
    }

    @Override // k3f
    public final boolean zza(Class cls) {
        switch (this.a) {
            case 0:
                return uwe.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }

    @Override // k3f
    public final y5f zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!uwe.class.isAssignableFrom(cls)) {
                    String name = cls.getName();
                    throw new IllegalArgumentException(name.length() != 0 ? "Unsupported message type: ".concat(name) : new String("Unsupported message type: "));
                }
                try {
                    return (y5f) uwe.f(cls.asSubclass(uwe.class)).d(3);
                } catch (Exception e) {
                    String name2 = cls.getName();
                    throw new RuntimeException(name2.length() != 0 ? "Unable to get message info for ".concat(name2) : new String("Unable to get message info for "), e);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }
}
