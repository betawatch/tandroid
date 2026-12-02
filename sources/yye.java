// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class yye implements l5f {
    public static final yye b = new yye(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ yye(byte b2) {
        this.a = b2;
    }

    @Override // l5f
    public final boolean zza(Class cls) {
        switch (this.a) {
            case 0:
                return vye.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }

    @Override // l5f
    public final a8f zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!vye.class.isAssignableFrom(cls)) {
                    String name = cls.getName();
                    throw new IllegalArgumentException(name.length() != 0 ? "Unsupported message type: ".concat(name) : new String("Unsupported message type: "));
                }
                try {
                    return (a8f) vye.f(cls.asSubclass(vye.class)).d(3);
                } catch (Exception e) {
                    String name2 = cls.getName();
                    throw new RuntimeException(name2.length() != 0 ? "Unable to get message info for ".concat(name2) : new String("Unable to get message info for "), e);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }
}
