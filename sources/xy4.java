// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class xy4 implements na7 {
    public static final xy4 b = new xy4(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ xy4(byte b2) {
        this.a = b2;
    }

    @Override // na7
    public final yb9 a(Class cls) {
        switch (this.a) {
            case 0:
                if (!az4.class.isAssignableFrom(cls)) {
                    hi6.j("Unsupported message type: ".concat(cls.getName()));
                    return null;
                }
                try {
                    return (yb9) az4.d(cls.asSubclass(az4.class)).c(3);
                } catch (Exception e) {
                    pfc.h("Unable to get message info for ".concat(cls.getName()), e);
                    return null;
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // na7
    public final boolean b(Class cls) {
        switch (this.a) {
            case 0:
                return az4.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
