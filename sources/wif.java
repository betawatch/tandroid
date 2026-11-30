// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class wif extends aof {
    private static final wif zzb;
    private int zzd;
    private iof zze;
    private iof zzf;
    private ljf zzg;

    static {
        wif wifVar = new wif();
        zzb = wifVar;
        aof.e(wif.class, wifVar);
    }

    public wif() {
        wpf wpfVar = wpf.d;
        this.zze = wpfVar;
        this.zzf = wpfVar;
    }

    @Override // aof
    public final Object h(int i, aof aofVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new xpf(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001\u001b\u0002\u001b\u0003ဉ\u0000", new Object[]{"zzd", "zze", ujf.class, "zzf", iff.class, "zzg"});
        }
        if (i2 == 3) {
            return new wif();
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
