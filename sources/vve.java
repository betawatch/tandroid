// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class vve extends mce {
    private static final vve zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";
    private String zzg = "";
    private int zzh;
    private long zzi;
    private long zzj;
    private boolean zzk;
    private int zzl;
    private int zzm;
    private long zzn;

    static {
        vve vveVar = new vve();
        zzb = vveVar;
        mce.k(vve.class, vveVar);
    }

    public static /* synthetic */ void n(vve vveVar, int i) {
        vveVar.zzd |= 128;
        vveVar.zzl = i;
    }

    public static /* synthetic */ void o(vve vveVar, int i) {
        vveVar.zzd |= 256;
        vveVar.zzm = i;
    }

    public static /* synthetic */ void p(vve vveVar, int i) {
        vveVar.zzd |= 8;
        vveVar.zzh = i;
    }

    public static /* synthetic */ void q(vve vveVar, long j) {
        vveVar.zzd |= 16;
        vveVar.zzi = j;
    }

    public static /* synthetic */ void r(vve vveVar, long j) {
        vveVar.zzd |= 32;
        vveVar.zzj = j;
    }

    public static /* synthetic */ void s(vve vveVar) {
        vveVar.zzd |= 512;
        vveVar.zzn = 772604006L;
    }

    public static /* synthetic */ void t(vve vveVar, String str) {
        str.getClass();
        vveVar.zzd |= 4;
        vveVar.zzg = str;
    }

    public static /* synthetic */ void u(vve vveVar) {
        vveVar.zzd |= 64;
        vveVar.zzk = false;
    }

    public static /* synthetic */ void v(vve vveVar) {
        vveVar.zzd |= 1;
        vveVar.zze = "8.0.0";
    }

    public static /* synthetic */ void w(vve vveVar, String str) {
        vveVar.zzd |= 2;
        vveVar.zzf = str;
    }

    public static kve x() {
        return (kve) zzb.f();
    }

    @Override // mce
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ele(zzb, "\u0004\n\u0000\u0001\u0001\n\n\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0002\u0003င\u0003\u0004ဂ\u0004\u0005ဈ\u0001\u0006ဂ\u0005\u0007ဇ\u0006\bင\u0007\tင\b\nဂ\t", new Object[]{"zzd", "zze", "zzg", "zzh", "zzi", "zzf", "zzj", "zzk", "zzl", "zzm", "zzn"});
        }
        if (i2 == 3) {
            return new vve();
        }
        if (i2 == 4) {
            return new kve(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
