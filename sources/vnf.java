// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class vnf extends puf {
    private static final vnf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private byte zzh = 2;

    static {
        vnf vnfVar = new vnf();
        zzb = vnfVar;
        puf.e(vnf.class, vnfVar);
    }

    @Override // puf
    public final Object h(int i, puf pufVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzh);
        }
        if (i2 == 2) {
            return new mwf(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0001\u0001ᴌ\u0000\u0002င\u0001\u0003᠌\u0002", new Object[]{"zzd", "zze", cm5.s, "zzf", "zzg", wuf.F});
        }
        if (i2 == 3) {
            return new vnf();
        }
        if (i2 == 4) {
            return new poe(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzh = pufVar == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
