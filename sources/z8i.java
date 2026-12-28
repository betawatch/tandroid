// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class z8i extends vgi {
    private static final z8i zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private ygi zzg;
    private ygi zzh;
    private dhi zzi;
    private dhi zzj;
    private int zzk;

    static {
        z8i z8iVar = new z8i();
        zzb = z8iVar;
        vgi.e(z8i.class, z8iVar);
    }

    public z8i() {
        wgi wgiVar = wgi.d;
        this.zzg = wgiVar;
        this.zzh = wgiVar;
        rii riiVar = rii.d;
        this.zzi = riiVar;
        this.zzj = riiVar;
    }

    @Override // vgi
    public final Object h(int i, vgi vgiVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new sii(zzb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0004\u0000\u0001င\u0000\u0002᠌\u0001\u0003\u0016\u0004\u0016\u0005\u001a\u0006\u001a\u0007᠌\u0002", new Object[]{"zzd", "zze", "zzf", egi.s, "zzg", "zzh", "zzi", "zzj", "zzk", gn7.n});
        }
        if (i2 == 3) {
            return new z8i();
        }
        if (i2 == 4) {
            return new xah(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
