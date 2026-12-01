// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class vif extends cpf {
    private static final vif zzb;
    private int zzd;
    private long zze;
    private ipf zzf;
    private ipf zzg;

    static {
        vif vifVar = new vif();
        zzb = vifVar;
        cpf.e(vif.class, vifVar);
    }

    public vif() {
        gqf gqfVar = gqf.d;
        this.zzf = gqfVar;
        this.zzg = gqfVar;
    }

    @Override // cpf
    public final Object h(int i, cpf cpfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new zqf(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001စ\u0000\u0002\u0017\u0003\u0017", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new vif();
        }
        if (i2 == 4) {
            return new dje(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
