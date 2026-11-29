// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class z8e extends nve {
    private static final z8e zzf;
    private static volatile d4f zzg;
    private int zzc;
    private String zzd = "";
    private String zze = "";

    static {
        z8e z8eVar = new z8e();
        zzf = z8eVar;
        nve.g(z8e.class, z8eVar);
    }

    public static y8e k() {
        return (y8e) ((jve) zzf.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [d4f, java.lang.Object] */
    @Override // nve
    public final Object d(int i) {
        d4f d4fVar;
        switch (mae.a[i - 1]) {
            case 1:
                return new z8e();
            case 2:
                return new y8e(zzf);
            case 3:
                return new s4f(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                d4f d4fVar2 = zzg;
                if (d4fVar2 != null) {
                    return d4fVar2;
                }
                synchronized (z8e.class) {
                    d4f d4fVar3 = zzg;
                    d4fVar = d4fVar3;
                    if (d4fVar3 == null) {
                        ?? iveVar = new ive();
                        zzg = iveVar;
                        d4fVar = iveVar;
                    }
                }
                return d4fVar;
            case 6:
                return (byte) 1;
            default:
                w3d.b();
            case 7:
                return null;
        }
    }

    public final void j(String str) {
        str.getClass();
        this.zzc |= 1;
        this.zzd = str;
    }

    public final void m(String str) {
        this.zzc |= 2;
        this.zze = str;
    }
}
