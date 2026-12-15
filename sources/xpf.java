// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class xpf extends buf {
    private static final xpf zzb;
    private int zzd;
    private int zze;
    private juf zzf;
    private juf zzg;
    private int zzh;

    static {
        xpf xpfVar = new xpf();
        zzb = xpfVar;
        buf.e(xpf.class, xpfVar);
    }

    public xpf() {
        xvf xvfVar = xvf.d;
        this.zzf = xvfVar;
        this.zzg = xvfVar;
    }

    @Override // buf
    public final Object h(int i, buf bufVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new yvf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001᠌\u0000\u0002\u001b\u0003\u001b\u0004င\u0001", new Object[]{"zzd", "zze", ktf.x, "zzf", dof.class, "zzg", dof.class, "zzh"});
        }
        if (i2 == 3) {
            return new xpf();
        }
        if (i2 == 4) {
            return new bof(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
