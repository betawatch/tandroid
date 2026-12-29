// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class xfi extends pki {
    private static final xfi zzb;
    private int zzd;
    private String zze = "";
    private xki zzf;
    private xki zzg;
    private boolean zzh;

    static {
        xfi xfiVar = new xfi();
        zzb = xfiVar;
        pki.e(xfi.class, xfiVar);
    }

    public xfi() {
        lmi lmiVar = lmi.d;
        this.zzf = lmiVar;
        this.zzg = lmiVar;
    }

    @Override // pki
    public final Object h(int i, pki pkiVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new mmi(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဈ\u0000\u0002\u001b\u0003\u001b\u0004ဇ\u0001", new Object[]{"zzd", "zze", "zzf", yci.class, "zzg", cci.class, "zzh"});
        }
        if (i2 == 3) {
            return new xfi();
        }
        if (i2 == 4) {
            return new pei(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
