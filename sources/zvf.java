// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class zvf extends h7g {
    private static final zvf zzb;
    private int zzd;
    private uyf zze;
    private boolean zzf;
    private long zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private g2g zzm;
    private int zzn;
    private int zzo;
    private boolean zzp;
    private int zzq;
    private int zzr;
    private boolean zzs;

    static {
        zvf zvfVar = new zvf();
        zzb = zvfVar;
        h7g.e(zvf.class, zvfVar);
    }

    public static yvf l() {
        return (yvf) zzb.j();
    }

    public static yvf m(zvf zvfVar) {
        g7g j = zzb.j();
        h7g h7gVar = j.a;
        if (!h7gVar.equals(zvfVar)) {
            if (!j.b.g()) {
                h7g h7gVar2 = (h7g) h7gVar.h(4, null);
                c9g.c.a(h7gVar2.getClass()).c(h7gVar2, j.b);
                j.b = h7gVar2;
            }
            h7g h7gVar3 = j.b;
            c9g.c.a(h7gVar3.getClass()).c(h7gVar3, zvfVar);
        }
        return (yvf) j;
    }

    public static zvf n() {
        return zzb;
    }

    public static /* synthetic */ void o(zvf zvfVar, uyf uyfVar) {
        zvfVar.zze = uyfVar;
        zvfVar.zzd |= 1;
    }

    public static /* synthetic */ void p(zvf zvfVar, boolean z) {
        zvfVar.zzd |= 2;
        zvfVar.zzf = z;
    }

    public static /* synthetic */ void q(zvf zvfVar, long j) {
        zvfVar.zzd |= 4;
        zvfVar.zzg = j;
    }

    public static /* synthetic */ void r(zvf zvfVar, int i) {
        zvfVar.zzd |= 64;
        zvfVar.zzk = i;
    }

    public static /* synthetic */ void s(zvf zvfVar, int i) {
        zvfVar.zzd |= 128;
        zvfVar.zzl = i;
    }

    public static /* synthetic */ void t(zvf zvfVar, int i) {
        zvfVar.zzd |= 1024;
        zvfVar.zzo = i;
    }

    public static /* synthetic */ void u(zvf zvfVar, boolean z) {
        zvfVar.zzd |= 2048;
        zvfVar.zzp = z;
    }

    public static /* synthetic */ void v(zvf zvfVar, int i) {
        zvfVar.zzd |= TLObject.FLAG_12;
        zvfVar.zzq = i;
    }

    public static /* synthetic */ void w(zvf zvfVar, int i) {
        zvfVar.zzd |= TLObject.FLAG_13;
        zvfVar.zzr = i;
    }

    public static /* synthetic */ void x(zvf zvfVar, boolean z) {
        zvfVar.zzd |= TLObject.FLAG_14;
        zvfVar.zzs = z;
    }

    @Override // h7g
    public final Object h(int i, h7g h7gVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new e9g(zzb, "\u0001\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဇ\u0001\u0003စ\u0002\u0004ဆ\u0003\u0005᠌\u0004\u0006᠌\u0005\u0007င\u0006\bင\u0007\tဉ\b\n᠌\t\u000bင\n\fဇ\u000b\rင\f\u000eင\r\u000fဇ\u000e", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", cyf.n, "zzj", wuf.n, "zzk", "zzl", "zzm", "zzn", vrf.s, "zzo", "zzp", "zzq", "zzr", "zzs"});
        }
        if (i2 == 3) {
            return new zvf();
        }
        if (i2 == 4) {
            return new yvf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
