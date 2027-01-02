// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class vni extends tri {
    private static final vni zzb;
    private int zzd;
    private int zze;
    private long zzf;
    private long zzg;

    static {
        vni vniVar = new vni();
        zzb = vniVar;
        tri.e(vni.class, vniVar);
    }

    @Override // tri
    public final Object h(int i, tri triVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new qti(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002ဂ\u0001\u0003ဂ\u0002", new Object[]{"zzd", "zze", kfi.y, "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new vni();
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
