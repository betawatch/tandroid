// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class xjh extends zoh {
    private static final xjh zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        xjh xjhVar = new xjh();
        zzb = xjhVar;
        zoh.e(xjh.class, xjhVar);
    }

    @Override // zoh
    public final Object h(int i, zoh zohVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            jgg jggVar = jgg.s;
            return new wqh(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zzd", "zze", jggVar, "zzf", jggVar});
        }
        if (i2 == 3) {
            return new xjh();
        }
        if (i2 == 4) {
            return new zih(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
