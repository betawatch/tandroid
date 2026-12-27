// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ykh extends zoh {
    private static final ykh zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private hph zzg;
    private hph zzh;
    private int zzi;

    static {
        ykh ykhVar = new ykh();
        zzb = ykhVar;
        zoh.e(ykh.class, ykhVar);
    }

    public ykh() {
        vqh vqhVar = vqh.d;
        this.zzg = vqhVar;
        this.zzh = vqhVar;
    }

    @Override // zoh
    public final Object h(int i, zoh zohVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new wqh(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003\u001b\u0004\u001b\u0005᠌\u0002", new Object[]{"zzd", "zze", vt7.x, "zzf", jgg.x, "zzg", mgh.class, "zzh", mgh.class, "zzi", vt7.n});
        }
        if (i2 == 3) {
            return new ykh();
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
