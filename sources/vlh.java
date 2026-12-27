// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class vlh extends oqh {
    private static final vlh zzb;
    private int zzd;
    private String zze = "";
    private wqh zzf;
    private wqh zzg;
    private boolean zzh;

    static {
        vlh vlhVar = new vlh();
        zzb = vlhVar;
        oqh.e(vlh.class, vlhVar);
    }

    public vlh() {
        ksh kshVar = ksh.d;
        this.zzf = kshVar;
        this.zzg = kshVar;
    }

    @Override // oqh
    public final Object h(int i, oqh oqhVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new lsh(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဈ\u0000\u0002\u001b\u0003\u001b\u0004ဇ\u0001", new Object[]{"zzd", "zze", "zzf", xih.class, "zzg", aih.class, "zzh"});
        }
        if (i2 == 3) {
            return new vlh();
        }
        if (i2 == 4) {
            return new okh(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
