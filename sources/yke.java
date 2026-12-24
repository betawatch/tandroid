// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class yke extends q6f {
    private static final yke zzf;
    private static volatile gff zzg;
    private int zzc;
    private int zzd;
    private int zze;

    static {
        yke ykeVar = new yke();
        zzf = ykeVar;
        q6f.g(yke.class, ykeVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [gff, java.lang.Object] */
    @Override // q6f
    public final Object d(int i) {
        gff gffVar;
        switch (ple.a[i - 1]) {
            case 1:
                return new yke();
            case 2:
                return new dke(zzf);
            case 3:
                return new vff(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                gff gffVar2 = zzg;
                if (gffVar2 != null) {
                    return gffVar2;
                }
                synchronized (yke.class) {
                    gff gffVar3 = zzg;
                    gffVar = gffVar3;
                    if (gffVar3 == null) {
                        ?? l6fVar = new l6f();
                        zzg = l6fVar;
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
