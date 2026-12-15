// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class yjf extends puf {
    private static final yjf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;

    static {
        yjf yjfVar = new yjf();
        zzb = yjfVar;
        puf.e(yjf.class, yjfVar);
    }

    public static wjf l() {
        return (wjf) zzb.j();
    }

    public static /* synthetic */ void m(yjf yjfVar, int i) {
        yjfVar.zzd |= 2;
        yjfVar.zzf = i;
    }

    public static /* synthetic */ void n(yjf yjfVar, int i) {
        yjfVar.zzd |= 4;
        yjfVar.zzg = i;
    }

    public static /* synthetic */ void o(yjf yjfVar, int i) {
        yjfVar.zzd |= 8;
        yjfVar.zzh = i;
    }

    public static /* synthetic */ void p(yjf yjfVar, int i) {
        yjfVar.zzd |= 16;
        yjfVar.zzi = i;
    }

    public static /* synthetic */ void q(yjf yjfVar, int i) {
        yjfVar.zze = i - 1;
        yjfVar.zzd |= 1;
    }

    @Override // puf
    public final Object h(int i, puf pufVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new mwf(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004", new Object[]{"zzd", "zze", wuf.y, "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new yjf();
        }
        if (i2 == 4) {
            return new wjf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
