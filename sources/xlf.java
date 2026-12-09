// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class xlf extends qsf {
    private static final xlf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private byte zzh = 2;

    static {
        xlf xlfVar = new xlf();
        zzb = xlfVar;
        qsf.e(xlf.class, xlfVar);
    }

    @Override // qsf
    public final Object h(int i, qsf qsfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzh);
        }
        if (i2 == 2) {
            return new nuf(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0001\u0001ᴌ\u0000\u0002င\u0001\u0003᠌\u0002", new Object[]{"zzd", "zze", dl5.s, "zzf", "zzg", xsf.F});
        }
        if (i2 == 3) {
            return new xlf();
        }
        if (i2 == 4) {
            return new qme(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzh = qsfVar == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
