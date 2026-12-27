// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class xoh implements hqh {
    public static final xoh b = new xoh(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ xoh(byte b2) {
        this.a = b2;
    }

    @Override // hqh
    public final wqh zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!zoh.class.isAssignableFrom(cls)) {
                    no6.j("Unsupported message type: ".concat(cls.getName()));
                    return null;
                }
                try {
                    return (wqh) zoh.k(cls.asSubclass(zoh.class)).h(3, null);
                } catch (Exception e) {
                    mvd.h("Unable to get message info for ".concat(cls.getName()), e);
                    return null;
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // hqh
    public final boolean zzc(Class cls) {
        switch (this.a) {
            case 0:
                return zoh.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
