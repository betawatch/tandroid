// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class z35 implements hh7 {
    public static final z35 b = new z35(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ z35(byte b2) {
        this.a = b2;
    }

    @Override // hh7
    public final lk9 a(Class cls) {
        switch (this.a) {
            case 0:
                if (!c45.class.isAssignableFrom(cls)) {
                    po6.j("Unsupported message type: ".concat(cls.getName()));
                    return null;
                }
                try {
                    return (lk9) c45.d(cls.asSubclass(c45.class)).c(3);
                } catch (Exception e) {
                    zwd.h("Unable to get message info for ".concat(cls.getName()), e);
                    return null;
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // hh7
    public final boolean b(Class cls) {
        switch (this.a) {
            case 0:
                return c45.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
