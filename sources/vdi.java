// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class vdi extends pki {
    private static final vdi zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private byte zzh = 2;

    static {
        vdi vdiVar = new vdi();
        zzb = vdiVar;
        pki.e(vdi.class, vdiVar);
    }

    @Override // pki
    public final Object h(int i, pki pkiVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzh);
        }
        if (i2 == 2) {
            return new mmi(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0001\u0001ᴌ\u0000\u0002င\u0001\u0003᠌\u0002", new Object[]{"zzd", "zze", ach.r, "zzf", "zzg", fm5.H});
        }
        if (i2 == 3) {
            return new vdi();
        }
        if (i2 == 4) {
            return new reh(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzh = pkiVar == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
