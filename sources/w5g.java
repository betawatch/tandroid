// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class w5g implements g7g {
    public static final w5g b = new w5g(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ w5g(byte b2) {
        this.a = b2;
    }

    @Override // g7g
    public final v7g zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!y5g.class.isAssignableFrom(cls)) {
                    to6.k("Unsupported message type: ".concat(cls.getName()));
                    return null;
                }
                try {
                    return (v7g) y5g.k(cls.asSubclass(y5g.class)).h(3, null);
                } catch (Exception e) {
                    qac.h("Unable to get message info for ".concat(cls.getName()), e);
                    return null;
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // g7g
    public final boolean zzc(Class cls) {
        switch (this.a) {
            case 0:
                return y5g.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
