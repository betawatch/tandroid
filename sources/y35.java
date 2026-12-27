// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class y35 implements tg7 {
    public static final y35 b = new y35(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ y35(byte b2) {
        this.a = b2;
    }

    @Override // tg7
    public final lj9 a(Class cls) {
        switch (this.a) {
            case 0:
                if (!b45.class.isAssignableFrom(cls)) {
                    no6.j("Unsupported message type: ".concat(cls.getName()));
                    return null;
                }
                try {
                    return (lj9) b45.d(cls.asSubclass(b45.class)).c(3);
                } catch (Exception e) {
                    mvd.h("Unable to get message info for ".concat(cls.getName()), e);
                    return null;
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // tg7
    public final boolean b(Class cls) {
        switch (this.a) {
            case 0:
                return b45.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
