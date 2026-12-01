// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class yjf extends cpf {
    private static final yjf zzb;
    private int zzd;
    private kpf zze;
    private kpf zzf;
    private nkf zzg;

    static {
        yjf yjfVar = new yjf();
        zzb = yjfVar;
        cpf.e(yjf.class, yjfVar);
    }

    public yjf() {
        yqf yqfVar = yqf.d;
        this.zze = yqfVar;
        this.zzf = yqfVar;
    }

    @Override // cpf
    public final Object h(int i, cpf cpfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new zqf(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001\u001b\u0002\u001b\u0003ဉ\u0000", new Object[]{"zzd", "zze", wkf.class, "zzf", kgf.class, "zzg"});
        }
        if (i2 == 3) {
            return new yjf();
        }
        if (i2 == 4) {
            return new djf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
