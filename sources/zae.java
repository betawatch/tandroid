// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class zae extends uwe {
    private static final zae zzj;
    private static volatile j5f zzk;
    private int zzc;
    private long zze;
    private fae zzf;
    private sae zzh;
    private hae zzi;
    private String zzd = "";
    private String zzg = "";

    static {
        zae zaeVar = new zae();
        zzj = zaeVar;
        uwe.g(zae.class, zaeVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [j5f, java.lang.Object] */
    @Override // uwe
    public final Object d(int i) {
        j5f j5fVar;
        switch (sbe.a[i - 1]) {
            case 1:
                return new zae();
            case 2:
                return new gae(zzj);
            case 3:
                return new y5f(zzj, "\u0001\u0006\u0000\u0001\u0001\u0011\u0006\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001\u0003ဉ\u0002\u0006ဈ\u0003\u0010ဉ\u0004\u0011ဉ\u0005", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                j5f j5fVar2 = zzk;
                if (j5fVar2 != null) {
                    return j5fVar2;
                }
                synchronized (zae.class) {
                    j5f j5fVar3 = zzk;
                    j5fVar = j5fVar3;
                    if (j5fVar3 == null) {
                        ?? pweVar = new pwe();
                        zzk = pweVar;
                        j5fVar = pweVar;
                    }
                }
                return j5fVar;
            case 6:
                return (byte) 1;
            default:
                p4d.b();
            case 7:
                return null;
        }
    }
}
