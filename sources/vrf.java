// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class vrf implements ftf {
    public static final vrf b = new vrf(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ vrf(byte b2) {
        this.a = b2;
    }

    @Override // ftf
    public final utf zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!xrf.class.isAssignableFrom(cls)) {
                    eg6.i("Unsupported message type: ".concat(cls.getName()));
                    return null;
                }
                try {
                    return (utf) xrf.k(cls.asSubclass(xrf.class)).h(3, null);
                } catch (Exception e) {
                    lec.g("Unable to get message info for ".concat(cls.getName()), e);
                    return null;
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // ftf
    public final boolean zzc(Class cls) {
        switch (this.a) {
            case 0:
                return xrf.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
