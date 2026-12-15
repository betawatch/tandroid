// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class wy4 implements ma7 {
    public static final wy4 b = new wy4(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ wy4(byte b2) {
        this.a = b2;
    }

    @Override // ma7
    public final xb9 a(Class cls) {
        switch (this.a) {
            case 0:
                if (!zy4.class.isAssignableFrom(cls)) {
                    gi6.j("Unsupported message type: ".concat(cls.getName()));
                    return null;
                }
                try {
                    return (xb9) zy4.d(cls.asSubclass(zy4.class)).c(3);
                } catch (Exception e) {
                    nfc.h("Unable to get message info for ".concat(cls.getName()), e);
                    return null;
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // ma7
    public final boolean b(Class cls) {
        switch (this.a) {
            case 0:
                return zy4.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
