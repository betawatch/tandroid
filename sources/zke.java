// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class zke extends q6f {
    private static final zke zzh;
    private static volatile gff zzi;
    private int zzc;
    private gke zzd;
    private int zze;
    private qke zzf;
    private fke zzg;

    static {
        zke zkeVar = new zke();
        zzh = zkeVar;
        q6f.g(zke.class, zkeVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [gff, java.lang.Object] */
    @Override // q6f
    public final Object d(int i) {
        gff gffVar;
        switch (ple.a[i - 1]) {
            case 1:
                return new zke();
            case 2:
                return new dke(zzh);
            case 3:
                return new vff(zzh, "\u0001\u0004\u0000\u0001\u0001\u0011\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002င\u0001\u0010ဉ\u0002\u0011ဉ\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                gff gffVar2 = zzi;
                if (gffVar2 != null) {
                    return gffVar2;
                }
                synchronized (zke.class) {
                    gff gffVar3 = zzi;
                    gffVar = gffVar3;
                    if (gffVar3 == null) {
                        ?? l6fVar = new l6f();
                        zzi = l6fVar;
                        gffVar = l6fVar;
                    }
                }
                return gffVar;
            case 6:
                return (byte) 1;
            default:
                hed.b();
            case 7:
                return null;
        }
    }
}
