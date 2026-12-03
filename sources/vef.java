// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class vef extends dqf {
    private static final vef zzb;
    private int zzd;
    private qhf zze;
    private boolean zzf;
    private long zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private clf zzm;
    private int zzn;
    private int zzo;
    private boolean zzp;
    private int zzq;
    private int zzr;
    private boolean zzs;

    static {
        vef vefVar = new vef();
        zzb = vefVar;
        dqf.e(vef.class, vefVar);
    }

    public static uef l() {
        return (uef) zzb.j();
    }

    public static uef m(vef vefVar) {
        cqf j = zzb.j();
        dqf dqfVar = j.a;
        if (!dqfVar.equals(vefVar)) {
            if (!j.b.g()) {
                dqf dqfVar2 = (dqf) dqfVar.h(4, null);
                yrf.c.a(dqfVar2.getClass()).c(dqfVar2, j.b);
                j.b = dqfVar2;
            }
            dqf dqfVar3 = j.b;
            yrf.c.a(dqfVar3.getClass()).c(dqfVar3, vefVar);
        }
        return (uef) j;
    }

    public static vef n() {
        return zzb;
    }

    public static /* synthetic */ void o(vef vefVar, qhf qhfVar) {
        vefVar.zze = qhfVar;
        vefVar.zzd |= 1;
    }

    public static /* synthetic */ void p(vef vefVar, boolean z) {
        vefVar.zzd |= 2;
        vefVar.zzf = z;
    }

    public static /* synthetic */ void q(vef vefVar, long j) {
        vefVar.zzd |= 4;
        vefVar.zzg = j;
    }

    public static /* synthetic */ void r(vef vefVar, int i) {
        vefVar.zzd |= 64;
        vefVar.zzk = i;
    }

    public static /* synthetic */ void s(vef vefVar, int i) {
        vefVar.zzd |= 128;
        vefVar.zzl = i;
    }

    public static /* synthetic */ void t(vef vefVar, int i) {
        vefVar.zzd |= 1024;
        vefVar.zzo = i;
    }

    public static /* synthetic */ void u(vef vefVar, boolean z) {
        vefVar.zzd |= 2048;
        vefVar.zzp = z;
    }

    public static /* synthetic */ void v(vef vefVar, int i) {
        vefVar.zzd |= TLObject.FLAG_12;
        vefVar.zzq = i;
    }

    public static /* synthetic */ void w(vef vefVar, int i) {
        vefVar.zzd |= TLObject.FLAG_13;
        vefVar.zzr = i;
    }

    public static /* synthetic */ void x(vef vefVar, boolean z) {
        vefVar.zzd |= TLObject.FLAG_14;
        vefVar.zzs = z;
    }

    @Override // dqf
    public final Object h(int i, dqf dqfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new asf(zzb, "\u0001\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဇ\u0001\u0003စ\u0002\u0004ဆ\u0003\u0005᠌\u0004\u0006᠌\u0005\u0007င\u0006\bင\u0007\tဉ\b\n᠌\t\u000bင\n\fဇ\u000b\rင\f\u000eင\r\u000fဇ\u000e", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", raf.n, "zzj", lhe.f, "zzk", "zzl", "zzm", "zzn", xk7.r, "zzo", "zzp", "zzq", "zzr", "zzs"});
        }
        if (i2 == 3) {
            return new vef();
        }
        if (i2 == 4) {
            return new uef(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
