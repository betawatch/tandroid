// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class w2f implements k9f {
    public static final w2f b = new w2f(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ w2f(byte b2) {
        this.a = b2;
    }

    @Override // k9f
    public final boolean zza(Class cls) {
        switch (this.a) {
            case 0:
                return t2f.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }

    @Override // k9f
    public final ybf zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!t2f.class.isAssignableFrom(cls)) {
                    String name = cls.getName();
                    throw new IllegalArgumentException(name.length() != 0 ? "Unsupported message type: ".concat(name) : new String("Unsupported message type: "));
                }
                try {
                    return (ybf) t2f.f(cls.asSubclass(t2f.class)).d(3);
                } catch (Exception e) {
                    String name2 = cls.getName();
                    throw new RuntimeException(name2.length() != 0 ? "Unable to get message info for ".concat(name2) : new String("Unable to get message info for "), e);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }
}
