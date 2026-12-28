// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class yai extends vgi {
    private static final yai zzb;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        yai yaiVar = new yai();
        zzb = yaiVar;
        vgi.e(yai.class, yaiVar);
    }

    @Override // vgi
    public final Object h(int i, vgi vgiVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new sii(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new yai();
        }
        if (i2 == 4) {
            return new wai(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
