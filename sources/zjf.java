// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class zjf extends nuf {
    private static final zjf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private boolean zzh;

    static {
        zjf zjfVar = new zjf();
        zzb = zjfVar;
        nuf.e(zjf.class, zjfVar);
    }

    public static yjf l() {
        return (yjf) zzb.j();
    }

    public static /* synthetic */ void m(zjf zjfVar, int i) {
        zjfVar.zzd |= 2;
        zjfVar.zzf = i;
    }

    public static /* synthetic */ void n(zjf zjfVar, int i) {
        zjfVar.zzd |= 4;
        zjfVar.zzg = i;
    }

    public static /* synthetic */ void o(zjf zjfVar, boolean z) {
        zjfVar.zzd |= 8;
        zjfVar.zzh = z;
    }

    public static /* synthetic */ void p(zjf zjfVar, int i) {
        zjfVar.zze = i - 1;
        zjfVar.zzd |= 1;
    }

    @Override // nuf
    public final Object h(int i, nuf nufVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new kwf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004ဇ\u0003", new Object[]{"zzd", "zze", bm2.x, "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new zjf();
        }
        if (i2 == 4) {
            return new yjf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
