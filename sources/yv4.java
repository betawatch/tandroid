// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class yv4 implements m67 {
    public static final yv4 b = new yv4(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ yv4(byte b2) {
        this.a = b2;
    }

    @Override // m67
    public final j69 a(Class cls) {
        switch (this.a) {
            case 0:
                if (!bw4.class.isAssignableFrom(cls)) {
                    wd6.i("Unsupported message type: ".concat(cls.getName()));
                    return null;
                }
                try {
                    return (j69) bw4.d(cls.asSubclass(bw4.class)).c(3);
                } catch (Exception e) {
                    fhc.g("Unable to get message info for ".concat(cls.getName()), e);
                    return null;
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // m67
    public final boolean b(Class cls) {
        switch (this.a) {
            case 0:
                return bw4.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
