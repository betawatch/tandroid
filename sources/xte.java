// default package

import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class xte extends bgf {
    private static final xte zzl;
    private static volatile qof zzm;
    private int zzc;
    private String zzd = "";
    private String zze = "";
    private yhf zzf;
    private int zzg;
    private String zzh;
    private long zzi;
    private long zzj;
    private yhf zzk;

    static {
        xte xteVar = new xte();
        zzl = xteVar;
        bgf.g(xte.class, xteVar);
    }

    public xte() {
        hpf hpfVar = hpf.d;
        this.zzf = hpfVar;
        this.zzh = "";
        this.zzk = hpfVar;
    }

    public static wte m() {
        return (wte) ((xff) zzl.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, qof] */
    @Override // bgf
    public final Object d(int i) {
        qof qofVar;
        switch (bve.a[i - 1]) {
            case 1:
                return new xte();
            case 2:
                return new wte(zzl);
            case 3:
                return new fpf(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0002\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003\u001a\u0004ဌ\u0002\u0005ဈ\u0003\u0006ဂ\u0004\u0007ဂ\u0005\b\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", rve.c, "zzh", "zzi", "zzj", "zzk", lue.class});
            case 4:
                return zzl;
            case 5:
                qof qofVar2 = zzm;
                if (qofVar2 != null) {
                    return qofVar2;
                }
                synchronized (xte.class) {
                    qof qofVar3 = zzm;
                    qofVar = qofVar3;
                    if (qofVar3 == null) {
                        ?? wffVar = new wff();
                        zzm = wffVar;
                        qofVar = wffVar;
                    }
                }
                return qofVar;
            case 6:
                return (byte) 1;
            default:
                uod.b();
            case 7:
                return null;
        }
    }

    public final void j(long j) {
        this.zzc |= 16;
        this.zzi = j;
    }

    public final void k(List list) {
        yhf yhfVar = this.zzk;
        if (!yhfVar.zza()) {
            int size = yhfVar.size();
            this.zzk = yhfVar.zza(size == 0 ? 10 : size << 1);
        }
        e6f.a(list, this.zzk);
    }

    public final void l(String str) {
        str.getClass();
        this.zzc |= 1;
        this.zzd = str;
    }

    public final void n(long j) {
        this.zzc |= 32;
        this.zzj = j;
    }
}
