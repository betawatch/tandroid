// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class vdf extends aof {
    private static final vdf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;

    static {
        vdf vdfVar = new vdf();
        zzb = vdfVar;
        aof.e(vdf.class, vdfVar);
    }

    public static tdf l() {
        return (tdf) zzb.j();
    }

    public static /* synthetic */ void m(vdf vdfVar, int i) {
        vdfVar.zzd |= 2;
        vdfVar.zzf = i;
    }

    public static /* synthetic */ void n(vdf vdfVar, int i) {
        vdfVar.zzd |= 4;
        vdfVar.zzg = i;
    }

    public static /* synthetic */ void o(vdf vdfVar, int i) {
        vdfVar.zzd |= 8;
        vdfVar.zzh = i;
    }

    public static /* synthetic */ void p(vdf vdfVar, int i) {
        vdfVar.zze = i - 1;
        vdfVar.zzd |= 1;
    }

    @Override // aof
    public final Object h(int i, aof aofVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new xpf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003", new Object[]{"zzd", "zze", sh5.x, "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new vdf();
        }
        if (i2 == 4) {
            return new tdf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
