// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class zse extends sef {
    private static final zse zzj;
    private static volatile hnf zzk;
    private int zzc;
    private long zze;
    private fse zzf;
    private sse zzh;
    private hse zzi;
    private String zzd = "";
    private String zzg = "";

    static {
        zse zseVar = new zse();
        zzj = zseVar;
        sef.g(zse.class, zseVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [hnf, java.lang.Object] */
    @Override // sef
    public final Object d(int i) {
        hnf hnfVar;
        switch (ste.a[i - 1]) {
            case 1:
                return new zse();
            case 2:
                return new gse(zzj);
            case 3:
                return new wnf(zzj, "\u0001\u0006\u0000\u0001\u0001\u0011\u0006\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001\u0003ဉ\u0002\u0006ဈ\u0003\u0010ဉ\u0004\u0011ဉ\u0005", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                hnf hnfVar2 = zzk;
                if (hnfVar2 != null) {
                    return hnfVar2;
                }
                synchronized (zse.class) {
                    hnf hnfVar3 = zzk;
                    hnfVar = hnfVar3;
                    if (hnfVar3 == null) {
                        ?? nefVar = new nef();
                        zzk = nefVar;
                        hnfVar = nefVar;
                    }
                }
                return hnfVar;
            case 6:
                return (byte) 1;
            default:
                pod.b();
            case 7:
                return null;
        }
    }
}
