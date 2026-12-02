// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class yff extends dqf {
    private static final yff zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;

    static {
        yff yffVar = new yff();
        zzb = yffVar;
        dqf.e(yff.class, yffVar);
    }

    public static wff l() {
        return (wff) zzb.j();
    }

    public static /* synthetic */ void m(yff yffVar, int i) {
        yffVar.zzd |= 2;
        yffVar.zzf = i;
    }

    public static /* synthetic */ void n(yff yffVar, int i) {
        yffVar.zzd |= 4;
        yffVar.zzg = i;
    }

    public static /* synthetic */ void o(yff yffVar, int i) {
        yffVar.zzd |= 8;
        yffVar.zzh = i;
    }

    public static /* synthetic */ void p(yff yffVar, int i) {
        yffVar.zze = i - 1;
        yffVar.zzd |= 1;
    }

    @Override // dqf
    public final Object h(int i, dqf dqfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new asf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003", new Object[]{"zzd", "zze", kj5.x, "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new yff();
        }
        if (i2 == 4) {
            return new wff(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
