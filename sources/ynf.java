// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ynf implements ipf {
    public static final ynf b = new ynf(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ ynf(byte b2) {
        this.a = b2;
    }

    @Override // ipf
    public final xpf zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!aof.class.isAssignableFrom(cls)) {
                    wd6.i("Unsupported message type: ".concat(cls.getName()));
                    return null;
                }
                try {
                    return (xpf) aof.k(cls.asSubclass(aof.class)).h(3, null);
                } catch (Exception e) {
                    fhc.g("Unable to get message info for ".concat(cls.getName()), e);
                    return null;
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // ipf
    public final boolean zzc(Class cls) {
        switch (this.a) {
            case 0:
                return aof.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
