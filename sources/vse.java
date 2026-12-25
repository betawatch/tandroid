// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class vse extends sef {
    private static final vse zzg;
    private static volatile hnf zzh;
    private int zzc;
    private yse zzd;
    private ate zze;
    private pgf zzf = ynf.d;

    static {
        vse vseVar = new vse();
        zzg = vseVar;
        sef.g(vse.class, vseVar);
    }

    public static use l() {
        return (use) ((oef) zzg.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [hnf, java.lang.Object] */
    @Override // sef
    public final Object d(int i) {
        hnf hnfVar;
        switch (ste.a[i - 1]) {
            case 1:
                return new vse();
            case 2:
                return new use(zzg);
            case 3:
                return new wnf(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", ose.class});
            case 4:
                return zzg;
            case 5:
                hnf hnfVar2 = zzh;
                if (hnfVar2 != null) {
                    return hnfVar2;
                }
                synchronized (vse.class) {
                    hnf hnfVar3 = zzh;
                    hnfVar = hnfVar3;
                    if (hnfVar3 == null) {
                        ?? nefVar = new nef();
                        zzh = nefVar;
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

    public final void j(yse yseVar) {
        this.zzd = yseVar;
        this.zzc |= 1;
    }

    public final void k(ArrayList arrayList) {
        pgf pgfVar = this.zzf;
        if (!pgfVar.zza()) {
            int size = pgfVar.size();
            this.zzf = pgfVar.zza(size == 0 ? 10 : size << 1);
        }
        v4f.a(arrayList, this.zzf);
    }
}
