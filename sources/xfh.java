// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class xfh extends oqh {
    private static final xfh zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;

    static {
        xfh xfhVar = new xfh();
        zzb = xfhVar;
        oqh.e(xfh.class, xfhVar);
    }

    public static vfh l() {
        return (vfh) zzb.j();
    }

    public static /* synthetic */ void m(xfh xfhVar, int i) {
        xfhVar.zzd |= 2;
        xfhVar.zzf = i;
    }

    public static /* synthetic */ void n(xfh xfhVar, int i) {
        xfhVar.zzd |= 4;
        xfhVar.zzg = i;
    }

    public static /* synthetic */ void o(xfh xfhVar, int i) {
        xfhVar.zzd |= 8;
        xfhVar.zzh = i;
    }

    public static /* synthetic */ void p(xfh xfhVar, int i) {
        xfhVar.zzd |= 16;
        xfhVar.zzi = i;
    }

    public static /* synthetic */ void q(xfh xfhVar, int i) {
        xfhVar.zze = i - 1;
        xfhVar.zzd |= 1;
    }

    @Override // oqh
    public final Object h(int i, oqh oqhVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new lsh(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004", new Object[]{"zzd", "zze", sr5.w, "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new xfh();
        }
        if (i2 == 4) {
            return new vfh(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
