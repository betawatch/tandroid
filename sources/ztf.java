// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ztf implements jvf {
    public static final ztf b = new ztf(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ ztf(byte b2) {
        this.a = b2;
    }

    @Override // jvf
    public final yvf zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!buf.class.isAssignableFrom(cls)) {
                    ei6.j("Unsupported message type: ".concat(cls.getName()));
                    return null;
                }
                try {
                    return (yvf) buf.k(cls.asSubclass(buf.class)).h(3, null);
                } catch (Exception e) {
                    gfc.h("Unable to get message info for ".concat(cls.getName()), e);
                    return null;
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // jvf
    public final boolean zzc(Class cls) {
        switch (this.a) {
            case 0:
                return buf.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
