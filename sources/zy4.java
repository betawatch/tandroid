// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class zy4 implements pa7 {
    public static final zy4 b = new zy4(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ zy4(byte b2) {
        this.a = b2;
    }

    @Override // pa7
    public final ac9 a(Class cls) {
        switch (this.a) {
            case 0:
                if (!cz4.class.isAssignableFrom(cls)) {
                    ji6.j("Unsupported message type: ".concat(cls.getName()));
                    return null;
                }
                try {
                    return (ac9) cz4.d(cls.asSubclass(cz4.class)).c(3);
                } catch (Exception e) {
                    rfc.h("Unable to get message info for ".concat(cls.getName()), e);
                    return null;
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // pa7
    public final boolean b(Class cls) {
        switch (this.a) {
            case 0:
                return cz4.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
