// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class wjf extends nuf {
    private static final wjf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;

    static {
        wjf wjfVar = new wjf();
        zzb = wjfVar;
        nuf.e(wjf.class, wjfVar);
    }

    public static ujf l() {
        return (ujf) zzb.j();
    }

    public static /* synthetic */ void m(wjf wjfVar, int i) {
        wjfVar.zzd |= 2;
        wjfVar.zzf = i;
    }

    public static /* synthetic */ void n(wjf wjfVar, int i) {
        wjfVar.zzd |= 4;
        wjfVar.zzg = i;
    }

    public static /* synthetic */ void o(wjf wjfVar, int i) {
        wjfVar.zzd |= 8;
        wjfVar.zzh = i;
    }

    public static /* synthetic */ void p(wjf wjfVar, int i) {
        wjfVar.zzd |= 16;
        wjfVar.zzi = i;
    }

    public static /* synthetic */ void q(wjf wjfVar, int i) {
        wjfVar.zze = i - 1;
        wjfVar.zzd |= 1;
    }

    @Override // nuf
    public final Object h(int i, nuf nufVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new kwf(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004", new Object[]{"zzd", "zze", uuf.y, "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new wjf();
        }
        if (i2 == 4) {
            return new ujf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
