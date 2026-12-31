// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class yri implements iti {
    public static final yri b = new yri(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ yri(byte b2) {
        this.a = b2;
    }

    @Override // iti
    public final xti zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!asi.class.isAssignableFrom(cls)) {
                    qf6.j("Unsupported message type: ".concat(cls.getName()));
                    return null;
                }
                try {
                    return (xti) asi.k(cls.asSubclass(asi.class)).h(3, null);
                } catch (Exception e) {
                    v8f.h("Unable to get message info for ".concat(cls.getName()), e);
                    return null;
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // iti
    public final boolean zzc(Class cls) {
        switch (this.a) {
            case 0:
                return asi.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
