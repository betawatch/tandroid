// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class zeh extends zoh {
    private static final zeh zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        zeh zehVar = new zeh();
        zzb = zehVar;
        zoh.e(zeh.class, zehVar);
    }

    public static xeh l() {
        return (xeh) zzb.j();
    }

    public static /* synthetic */ void m(zeh zehVar, int i) {
        zehVar.zzd |= 2;
        zehVar.zzf = i;
    }

    public static /* synthetic */ void n(zeh zehVar, int i) {
        zehVar.zze = i - 1;
        zehVar.zzd |= 1;
    }

    @Override // zoh
    public final Object h(int i, zoh zohVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new wqh(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001", new Object[]{"zzd", "zze", gph.y, "zzf"});
        }
        if (i2 == 3) {
            return new zeh();
        }
        if (i2 == 4) {
            return new xeh(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
