// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class zbg extends sxg {
    private static final zbg zzj;
    private static volatile i6h zzk;
    private int zzc;
    private long zze;
    private fbg zzf;
    private sbg zzh;
    private hbg zzi;
    private String zzd = "";
    private String zzg = "";

    static {
        zbg zbgVar = new zbg();
        zzj = zbgVar;
        sxg.g(zbg.class, zbgVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [i6h, java.lang.Object] */
    @Override // sxg
    public final Object d(int i) {
        i6h i6hVar;
        switch (scg.a[i - 1]) {
            case 1:
                return new zbg();
            case 2:
                return new gbg(zzj);
            case 3:
                return new x6h(zzj, "\u0001\u0006\u0000\u0001\u0001\u0011\u0006\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001\u0003ဉ\u0002\u0006ဈ\u0003\u0010ဉ\u0004\u0011ဉ\u0005", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                i6h i6hVar2 = zzk;
                if (i6hVar2 != null) {
                    return i6hVar2;
                }
                synchronized (zbg.class) {
                    i6h i6hVar3 = zzk;
                    i6hVar = i6hVar3;
                    if (i6hVar3 == null) {
                        ?? nxgVar = new nxg();
                        zzk = nxgVar;
                        i6hVar = nxgVar;
                    }
                }
                return i6hVar;
            case 6:
                return (byte) 1;
            default:
                j9f.a();
            case 7:
                return null;
        }
    }
}
