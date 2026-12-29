// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class z8i extends pki {
    private static final z8i zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private int zzg;
    private boolean zzh;
    private xki zzi;
    private xki zzj;
    private String zzk;

    static {
        z8i z8iVar = new z8i();
        zzb = z8iVar;
        pki.e(z8i.class, z8iVar);
    }

    public z8i() {
        lmi lmiVar = lmi.d;
        this.zzi = lmiVar;
        this.zzj = lmiVar;
        this.zzk = "";
    }

    @Override // pki
    public final Object h(int i, pki pkiVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new mmi(zzb, "\u0001\u0007\u0000\u0001\u0001\t\u0007\u0000\u0002\u0000\u0001᠌\u0000\u0002ဇ\u0001\u0003᠌\u0002\u0004ဇ\u0003\u0007\u001b\b\u001b\tဈ\u0004", new Object[]{"zzd", "zze", d5i.n, "zzf", "zzg", lo7.n, "zzh", "zzi", rei.class, "zzj", rei.class, "zzk"});
        }
        if (i2 == 3) {
            return new z8i();
        }
        if (i2 == 4) {
            return new reh(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
