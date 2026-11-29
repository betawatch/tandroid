// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class yv4 implements e67 {
    public static final yv4 b = new yv4(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ yv4(byte b2) {
        this.a = b2;
    }

    @Override // e67
    public final k59 a(Class cls) {
        switch (this.a) {
            case 0:
                if (!bw4.class.isAssignableFrom(cls)) {
                    no5.i("Unsupported message type: ".concat(cls.getName()));
                    return null;
                }
                try {
                    return (k59) bw4.d(cls.asSubclass(bw4.class)).c(3);
                } catch (Exception e) {
                    okb.h("Unable to get message info for ".concat(cls.getName()), e);
                    return null;
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // e67
    public final boolean b(Class cls) {
        switch (this.a) {
            case 0:
                return bw4.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
