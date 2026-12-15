// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class wif extends nuf {
    private static final wif zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private int zzg;
    private boolean zzh;
    private vuf zzi;
    private vuf zzj;
    private String zzk;

    static {
        wif wifVar = new wif();
        zzb = wifVar;
        nuf.e(wif.class, wifVar);
    }

    public wif() {
        jwf jwfVar = jwf.d;
        this.zzi = jwfVar;
        this.zzj = jwfVar;
        this.zzk = "";
    }

    @Override // nuf
    public final Object h(int i, nuf nufVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new kwf(zzb, "\u0001\u0007\u0000\u0001\u0001\t\u0007\u0000\u0002\u0000\u0001᠌\u0000\u0002ဇ\u0001\u0003᠌\u0002\u0004ဇ\u0003\u0007\u001b\b\u001b\tဈ\u0004", new Object[]{"zzd", "zze", in7.h, "zzf", "zzg", bm2.r, "zzh", "zzi", pof.class, "zzj", pof.class, "zzk"});
        }
        if (i2 == 3) {
            return new wif();
        }
        if (i2 == 4) {
            return new noe(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
