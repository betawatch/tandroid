// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class yz4 implements ja7 {
    public static final yz4 b = new yz4(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ yz4(byte b2) {
        this.a = b2;
    }

    @Override // ja7
    public final kb9 a(Class cls) {
        switch (this.a) {
            case 0:
                if (!b05.class.isAssignableFrom(cls)) {
                    ji6.l("Unsupported message type: ".concat(cls.getName()));
                    return null;
                }
                try {
                    return (kb9) b05.d(cls.asSubclass(b05.class)).c(3);
                } catch (Exception e) {
                    wte.i("Unable to get message info for ".concat(cls.getName()), e);
                    return null;
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // ja7
    public final boolean b(Class cls) {
        switch (this.a) {
            case 0:
                return b05.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
