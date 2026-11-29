// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class zhf extends umf {
    private static final zhf zzb;
    private int zzd;
    private long zze;
    private long zzf;
    private cnf zzg = qof.d;

    static {
        zhf zhfVar = new zhf();
        zzb = zhfVar;
        umf.e(zhf.class, zhfVar);
    }

    @Override // umf
    public final Object h(int i, umf umfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new rof(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဂ\u0000\u0002ဂ\u0001\u0003\u001b", new Object[]{"zzd", "zze", "zzf", "zzg", cif.class});
        }
        if (i2 == 3) {
            return new zhf();
        }
        if (i2 == 4) {
            return new vgf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
