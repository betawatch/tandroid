// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class yx4 implements q87 {
    public static final yx4 b = new yx4(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ yx4(byte b2) {
        this.a = b2;
    }

    @Override // q87
    public final o99 a(Class cls) {
        switch (this.a) {
            case 0:
                if (!by4.class.isAssignableFrom(cls)) {
                    zf6.i("Unsupported message type: ".concat(cls.getName()));
                    return null;
                }
                try {
                    return (o99) by4.d(cls.asSubclass(by4.class)).c(3);
                } catch (Exception e) {
                    ucc.g("Unable to get message info for ".concat(cls.getName()), e);
                    return null;
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // q87
    public final boolean b(Class cls) {
        switch (this.a) {
            case 0:
                return by4.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
