// default package

import java.util.List;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class yge extends d3f {
    private static final yge zzl;
    private static volatile tbf zzm;
    private int zzc;
    private String zzd = "";
    private String zze = "";
    private a5f zzf;
    private int zzg;
    private String zzh;
    private long zzi;
    private long zzj;
    private a5f zzk;

    static {
        yge ygeVar = new yge();
        zzl = ygeVar;
        d3f.g(yge.class, ygeVar);
    }

    public yge() {
        kcf kcfVar = kcf.d;
        this.zzf = kcfVar;
        this.zzh = "";
        this.zzk = kcfVar;
    }

    public static xge m() {
        return (xge) ((z2f) zzl.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, tbf] */
    @Override // d3f
    public final Object d(int i) {
        tbf tbfVar;
        switch (cie.a[i - 1]) {
            case 1:
                return new yge();
            case 2:
                return new xge(zzl);
            case 3:
                return new icf(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0002\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003\u001a\u0004ဌ\u0002\u0005ဈ\u0003\u0006ဂ\u0004\u0007ဂ\u0005\b\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", sie.c, "zzh", "zzi", "zzj", "zzk", mhe.class});
            case 4:
                return zzl;
            case 5:
                tbf tbfVar2 = zzm;
                if (tbfVar2 != null) {
                    return tbfVar2;
                }
                synchronized (yge.class) {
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

    public final void j(long j) {
        this.zzc |= 16;
        this.zzi = j;
    }

    public final void k(List list) {
        a5f a5fVar = this.zzk;
        if (!a5fVar.zza()) {
            int size = a5fVar.size();
            this.zzk = a5fVar.zza(size == 0 ? 10 : size << 1);
        }
        gte.a(list, this.zzk);
    }

    public final void l(String str) {
        str.getClass();
        this.zzc |= 1;
        this.zzd = str;
    }

    public final void n(long j) {
        this.zzc |= 32;
        this.zzj = j;
    }
}
