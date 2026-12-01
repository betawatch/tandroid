// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class vw4 implements m77 {
    public static final vw4 b = new vw4(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ vw4(byte b2) {
        this.a = b2;
    }

    @Override // m77
    public final l79 a(Class cls) {
        switch (this.a) {
            case 0:
                if (!yw4.class.isAssignableFrom(cls)) {
                    ue6.j("Unsupported message type: ".concat(cls.getName()));
                    return null;
                }
                try {
                    return (l79) yw4.d(cls.asSubclass(yw4.class)).c(3);
                } catch (Exception e) {
                    kic.g("Unable to get message info for ".concat(cls.getName()), e);
                    return null;
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // m77
    public final boolean b(Class cls) {
        switch (this.a) {
            case 0:
                return yw4.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
