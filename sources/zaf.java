// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class zaf extends imf {
    private static final zaf zzb;
    private int zzd;
    private vdf zze;
    private boolean zzf;
    private long zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private hhf zzm;
    private int zzn;
    private int zzo;
    private boolean zzp;
    private int zzq;
    private int zzr;
    private boolean zzs;

    static {
        zaf zafVar = new zaf();
        zzb = zafVar;
        imf.e(zaf.class, zafVar);
    }

    public static yaf l() {
        return (yaf) zzb.j();
    }

    public static yaf m(zaf zafVar) {
        hmf j = zzb.j();
        imf imfVar = j.a;
        if (!imfVar.equals(zafVar)) {
            if (!j.b.g()) {
                imf imfVar2 = (imf) imfVar.h(4, null);
                dof.c.a(imfVar2.getClass()).c(imfVar2, j.b);
                j.b = imfVar2;
            }
            imf imfVar3 = j.b;
            dof.c.a(imfVar3.getClass()).c(imfVar3, zafVar);
        }
        return (yaf) j;
    }

    public static zaf n() {
        return zzb;
    }

    public static /* synthetic */ void o(zaf zafVar, vdf vdfVar) {
        zafVar.zze = vdfVar;
        zafVar.zzd |= 1;
    }

    public static /* synthetic */ void p(zaf zafVar, boolean z) {
        zafVar.zzd |= 2;
        zafVar.zzf = z;
    }

    public static /* synthetic */ void q(zaf zafVar, long j) {
        zafVar.zzd |= 4;
        zafVar.zzg = j;
    }

    public static /* synthetic */ void r(zaf zafVar, int i) {
        zafVar.zzd |= 64;
        zafVar.zzk = i;
    }

    public static /* synthetic */ void s(zaf zafVar, int i) {
        zafVar.zzd |= 128;
        zafVar.zzl = i;
    }

    public static /* synthetic */ void t(zaf zafVar, int i) {
        zafVar.zzd |= 1024;
        zafVar.zzo = i;
    }

    public static /* synthetic */ void u(zaf zafVar, boolean z) {
        zafVar.zzd |= 2048;
        zafVar.zzp = z;
    }

    public static /* synthetic */ void v(zaf zafVar, int i) {
        zafVar.zzd |= TLObject.FLAG_12;
        zafVar.zzq = i;
    }

    public static /* synthetic */ void w(zaf zafVar, int i) {
        zafVar.zzd |= TLObject.FLAG_13;
        zafVar.zzr = i;
    }

    public static /* synthetic */ void x(zaf zafVar, boolean z) {
        zafVar.zzd |= TLObject.FLAG_14;
        zafVar.zzs = z;
    }

    @Override // imf
    public final Object h(int i, imf imfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new fof(zzb, "\u0001\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဇ\u0001\u0003စ\u0002\u0004ဆ\u0003\u0005᠌\u0004\u0006᠌\u0005\u0007င\u0006\bင\u0007\tဉ\b\n᠌\t\u000bင\n\fဇ\u000b\rင\f\u000eင\r\u000fဇ\u000e", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", w6f.n, "zzj", pde.f, "zzk", "zzl", "zzm", "zzn", zh7.r, "zzo", "zzp", "zzq", "zzr", "zzs"});
        }
        if (i2 == 3) {
            return new zaf();
        }
        if (i2 == 4) {
            return new yaf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
