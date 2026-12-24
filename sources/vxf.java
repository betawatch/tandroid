// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class vxf implements fzf {
    public static final vxf b = new vxf(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ vxf(byte b2) {
        this.a = b2;
    }

    @Override // fzf
    public final uzf zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!xxf.class.isAssignableFrom(cls)) {
                    vi6.i("Unsupported message type: ".concat(cls.getName()));
                    return null;
                }
                try {
                    return (uzf) xxf.k(cls.asSubclass(xxf.class)).h(3, null);
                } catch (Exception e) {
                    xhc.h("Unable to get message info for ".concat(cls.getName()), e);
                    return null;
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // fzf
    public final boolean zzc(Class cls) {
        switch (this.a) {
            case 0:
                return xxf.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
