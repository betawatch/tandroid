// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class zeh extends p0i {
    private static final zeh zzf;
    private static volatile g9i zzg;
    private int zzc;
    private int zzd;
    private int zze;

    static {
        zeh zehVar = new zeh();
        zzf = zehVar;
        p0i.g(zeh.class, zehVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [g9i, java.lang.Object] */
    @Override // p0i
    public final Object d(int i) {
        g9i g9iVar;
        switch (qfh.a[i - 1]) {
            case 1:
                return new zeh();
            case 2:
                return new eeh(zzf);
            case 3:
                return new v9i(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                g9i g9iVar2 = zzg;
                if (g9iVar2 != null) {
                    return g9iVar2;
                }
                synchronized (zeh.class) {
                    g9i g9iVar3 = zzg;
                    g9iVar = g9iVar3;
                    if (g9iVar3 == null) {
                        ?? k0iVar = new k0i();
                        zzg = k0iVar;
                        g9iVar = k0iVar;
                    }
                }
                return g9iVar;
            case 6:
                return (byte) 1;
            default:
                tag.b();
            case 7:
                return null;
        }
    }
}
