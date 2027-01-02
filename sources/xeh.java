// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class xeh extends p0i {
    private static final xeh zzj;
    private static volatile g9i zzk;
    private int zzc;
    private long zze;
    private deh zzf;
    private qeh zzh;
    private feh zzi;
    private String zzd = "";
    private String zzg = "";

    static {
        xeh xehVar = new xeh();
        zzj = xehVar;
        p0i.g(xeh.class, xehVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [g9i, java.lang.Object] */
    @Override // p0i
    public final Object d(int i) {
        g9i g9iVar;
        switch (qfh.a[i - 1]) {
            case 1:
                return new xeh();
            case 2:
                return new eeh(zzj);
            case 3:
                return new v9i(zzj, "\u0001\u0006\u0000\u0001\u0001\u0011\u0006\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001\u0003ဉ\u0002\u0006ဈ\u0003\u0010ဉ\u0004\u0011ဉ\u0005", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                g9i g9iVar2 = zzk;
                if (g9iVar2 != null) {
                    return g9iVar2;
                }
                synchronized (xeh.class) {
                    g9i g9iVar3 = zzk;
                    g9iVar = g9iVar3;
                    if (g9iVar3 == null) {
                        ?? k0iVar = new k0i();
                        zzk = k0iVar;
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
