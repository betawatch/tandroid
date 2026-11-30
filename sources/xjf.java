// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class xjf extends aof {
    private static final xjf zzb;
    private int zzd;
    private int zze;
    private iof zzf;
    private iof zzg;
    private int zzh;

    static {
        xjf xjfVar = new xjf();
        zzb = xjfVar;
        aof.e(xjf.class, xjfVar);
    }

    public xjf() {
        wpf wpfVar = wpf.d;
        this.zzf = wpfVar;
        this.zzg = wpfVar;
    }

    @Override // aof
    public final Object h(int i, aof aofVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new xpf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001᠌\u0000\u0002\u001b\u0003\u001b\u0004င\u0001", new Object[]{"zzd", "zze", jnf.x, "zzf", dif.class, "zzg", dif.class, "zzh"});
        }
        if (i2 == 3) {
            return new xjf();
        }
        if (i2 == 4) {
            return new bif(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
