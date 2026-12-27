// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class vkh extends zoh {
    private static final vkh zzb;
    private int zzd;
    private int zze;
    private hph zzf;
    private hph zzg;
    private int zzh;

    static {
        vkh vkhVar = new vkh();
        zzb = vkhVar;
        zoh.e(vkh.class, vkhVar);
    }

    public vkh() {
        vqh vqhVar = vqh.d;
        this.zzf = vqhVar;
        this.zzg = vqhVar;
    }

    @Override // zoh
    public final Object h(int i, zoh zohVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new wqh(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001᠌\u0000\u0002\u001b\u0003\u001b\u0004င\u0001", new Object[]{"zzd", "zze", yn2.y, "zzf", bjh.class, "zzg", bjh.class, "zzh"});
        }
        if (i2 == 3) {
            return new vkh();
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
