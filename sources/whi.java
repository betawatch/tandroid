// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class whi extends tri {
    private static final whi zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        whi whiVar = new whi();
        zzb = whiVar;
        tri.e(whi.class, whiVar);
    }

    public static uhi l() {
        return (uhi) zzb.j();
    }

    public static /* synthetic */ void m(whi whiVar, int i) {
        whiVar.zzd |= 2;
        whiVar.zzf = i;
    }

    public static /* synthetic */ void n(whi whiVar, int i) {
        whiVar.zze = i - 1;
        whiVar.zzd |= 1;
    }

    @Override // tri
    public final Object h(int i, tri triVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new qti(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001", new Object[]{"zzd", "zze", asi.y, "zzf"});
        }
        if (i2 == 3) {
            return new whi();
        }
        if (i2 == 4) {
            return new uhi(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
