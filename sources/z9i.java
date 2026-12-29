// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class z9i extends pki {
    private static final z9i zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;

    static {
        z9i z9iVar = new z9i();
        zzb = z9iVar;
        pki.e(z9i.class, z9iVar);
    }

    public static x9i l() {
        return (x9i) zzb.j();
    }

    public static /* synthetic */ void m(z9i z9iVar, int i) {
        z9iVar.zzd |= 2;
        z9iVar.zzf = i;
    }

    public static /* synthetic */ void n(z9i z9iVar, int i) {
        z9iVar.zzd |= 4;
        z9iVar.zzg = i;
    }

    public static /* synthetic */ void o(z9i z9iVar, int i) {
        z9iVar.zzd |= 8;
        z9iVar.zzh = i;
    }

    public static /* synthetic */ void p(z9i z9iVar, int i) {
        z9iVar.zzd |= 16;
        z9iVar.zzi = i;
    }

    public static /* synthetic */ void q(z9i z9iVar, int i) {
        z9iVar.zze = i - 1;
        z9iVar.zzd |= 1;
    }

    @Override // pki
    public final Object h(int i, pki pkiVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new mmi(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004", new Object[]{"zzd", "zze", fm5.x, "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new z9i();
        }
        if (i2 == 4) {
            return new x9i(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
