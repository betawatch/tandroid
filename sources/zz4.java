// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class zz4 implements pb7 {
    public static final zz4 b = new zz4(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ zz4(byte b2) {
        this.a = b2;
    }

    @Override // pb7
    public final dd9 a(Class cls) {
        switch (this.a) {
            case 0:
                if (!c05.class.isAssignableFrom(cls)) {
                    ej6.j("Unsupported message type: ".concat(cls.getName()));
                    return null;
                }
                try {
                    return (dd9) c05.d(cls.asSubclass(c05.class)).c(3);
                } catch (Exception e) {
                    cze.g("Unable to get message info for ".concat(cls.getName()), e);
                    return null;
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // pb7
    public final boolean b(Class cls) {
        switch (this.a) {
            case 0:
                return c05.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
