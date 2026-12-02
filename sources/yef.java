// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class yef extends dpf {
    private static final yef zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;

    static {
        yef yefVar = new yef();
        zzb = yefVar;
        dpf.e(yef.class, yefVar);
    }

    public static wef l() {
        return (wef) zzb.j();
    }

    public static /* synthetic */ void m(yef yefVar, int i) {
        yefVar.zzd |= 2;
        yefVar.zzf = i;
    }

    public static /* synthetic */ void n(yef yefVar, int i) {
        yefVar.zzd |= 4;
        yefVar.zzg = i;
    }

    public static /* synthetic */ void o(yef yefVar, int i) {
        yefVar.zzd |= 8;
        yefVar.zzh = i;
    }

    public static /* synthetic */ void p(yef yefVar, int i) {
        yefVar.zze = i - 1;
        yefVar.zzd |= 1;
    }

    @Override // dpf
    public final Object h(int i, dpf dpfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new arf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003", new Object[]{"zzd", "zze", pi5.x, "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new yef();
        }
        if (i2 == 4) {
            return new wef(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
