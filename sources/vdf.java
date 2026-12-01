// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class vdf extends dpf {
    private static final vdf zzb;
    private int zzd;
    private qgf zze;
    private boolean zzf;
    private long zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private ckf zzm;
    private int zzn;
    private int zzo;
    private boolean zzp;
    private int zzq;
    private int zzr;
    private boolean zzs;

    static {
        vdf vdfVar = new vdf();
        zzb = vdfVar;
        dpf.e(vdf.class, vdfVar);
    }

    public static udf l() {
        return (udf) zzb.j();
    }

    public static udf m(vdf vdfVar) {
        cpf j = zzb.j();
        dpf dpfVar = j.a;
        if (!dpfVar.equals(vdfVar)) {
            if (!j.b.g()) {
                dpf dpfVar2 = (dpf) dpfVar.h(4, null);
                yqf.c.a(dpfVar2.getClass()).c(dpfVar2, j.b);
                j.b = dpfVar2;
            }
            dpf dpfVar3 = j.b;
            yqf.c.a(dpfVar3.getClass()).c(dpfVar3, vdfVar);
        }
        return (udf) j;
    }

    public static vdf n() {
        return zzb;
    }

    public static /* synthetic */ void o(vdf vdfVar, qgf qgfVar) {
        vdfVar.zze = qgfVar;
        vdfVar.zzd |= 1;
    }

    public static /* synthetic */ void p(vdf vdfVar, boolean z) {
        vdfVar.zzd |= 2;
        vdfVar.zzf = z;
    }

    public static /* synthetic */ void q(vdf vdfVar, long j) {
        vdfVar.zzd |= 4;
        vdfVar.zzg = j;
    }

    public static /* synthetic */ void r(vdf vdfVar, int i) {
        vdfVar.zzd |= 64;
        vdfVar.zzk = i;
    }

    public static /* synthetic */ void s(vdf vdfVar, int i) {
        vdfVar.zzd |= 128;
        vdfVar.zzl = i;
    }

    public static /* synthetic */ void t(vdf vdfVar, int i) {
        vdfVar.zzd |= 1024;
        vdfVar.zzo = i;
    }

    public static /* synthetic */ void u(vdf vdfVar, boolean z) {
        vdfVar.zzd |= 2048;
        vdfVar.zzp = z;
    }

    public static /* synthetic */ void v(vdf vdfVar, int i) {
        vdfVar.zzd |= TLObject.FLAG_12;
        vdfVar.zzq = i;
    }

    public static /* synthetic */ void w(vdf vdfVar, int i) {
        vdfVar.zzd |= TLObject.FLAG_13;
        vdfVar.zzr = i;
    }

    public static /* synthetic */ void x(vdf vdfVar, boolean z) {
        vdfVar.zzd |= TLObject.FLAG_14;
        vdfVar.zzs = z;
    }

    @Override // dpf
    public final Object h(int i, dpf dpfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new arf(zzb, "\u0001\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဇ\u0001\u0003စ\u0002\u0004ဆ\u0003\u0005᠌\u0004\u0006᠌\u0005\u0007င\u0006\bင\u0007\tဉ\b\n᠌\t\u000bင\n\fဇ\u000b\rင\f\u000eင\r\u000fဇ\u000e", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", r9f.n, "zzj", nge.f, "zzk", "zzl", "zzm", "zzn", dk7.r, "zzo", "zzp", "zzq", "zzr", "zzs"});
        }
        if (i2 == 3) {
            return new vdf();
        }
        if (i2 == 4) {
            return new udf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
