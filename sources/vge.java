// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class vge extends d3f {
    private static final vge zzl;
    private static volatile tbf zzm;
    private int zzc;
    private boolean zze;
    private int zzf;
    private long zzg;
    private long zzh;
    private long zzi;
    private boolean zzk;
    private String zzd = "";
    private String zzj = "";

    static {
        vge vgeVar = new vge();
        zzl = vgeVar;
        d3f.g(vge.class, vgeVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, tbf] */
    @Override // d3f
    public final Object d(int i) {
        tbf tbfVar;
        switch (cie.a[i - 1]) {
            case 1:
                return new vge();
            case 2:
                return new qge(zzl);
            case 3:
                return new icf(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003ဌ\u0002\u0004ဂ\u0003\u0005ဂ\u0004\u0006ဂ\u0005\u0007ဈ\u0006\bဇ\u0007", new Object[]{"zzc", "zzd", "zze", "zzf", sie.b, "zzg", "zzh", "zzi", "zzj", "zzk"});
            case 4:
                return zzl;
            case 5:
                tbf tbfVar2 = zzm;
                if (tbfVar2 != null) {
                    return tbfVar2;
                }
                synchronized (vge.class) {
                    tbf tbfVar3 = zzm;
                    tbfVar = tbfVar3;
                    if (tbfVar3 == null) {
                        ?? y2fVar = new y2f();
                        zzm = y2fVar;
                        tbfVar = y2fVar;
                    }
                }
                return tbfVar;
            case 6:
                return (byte) 1;
            default:
                xad.b();
            case 7:
                return null;
        }
    }
}
