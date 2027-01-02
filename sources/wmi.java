// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class wmi extends tri {
    private static final wmi zzb;
    private int zzd;
    private iji zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private long zzj;
    private bsi zzk = pti.d;

    static {
        wmi wmiVar = new wmi();
        zzb = wmiVar;
        tri.e(wmi.class, wmiVar);
    }

    @Override // tri
    public final Object h(int i, tri triVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new qti(zzb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0001\u0000\u0001ဉ\u0000\u0002᠌\u0001\u0003᠌\u0002\u0004᠌\u0003\u0005᠌\u0004\u0006ဂ\u0005\u0007\u001b", new Object[]{"zzd", "zze", "zzf", kfi.w, "zzg", kci.x, "zzh", qh7.r, "zzi", cj2.n, "zzj", "zzk", iji.class});
        }
        if (i2 == 3) {
            return new wmi();
        }
        if (i2 == 4) {
            return new vli(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
