// default package

import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class wee extends a1f {
    private static final wee zzl;
    private static volatile q9f zzm;
    private int zzc;
    private String zzd = "";
    private String zze = "";
    private x2f zzf;
    private int zzg;
    private String zzh;
    private long zzi;
    private long zzj;
    private x2f zzk;

    static {
        wee weeVar = new wee();
        zzl = weeVar;
        a1f.g(wee.class, weeVar);
    }

    public wee() {
        haf hafVar = haf.d;
        this.zzf = hafVar;
        this.zzh = "";
        this.zzk = hafVar;
    }

    public static vee m() {
        return (vee) ((w0f) zzl.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, q9f] */
    @Override // a1f
    public final Object d(int i) {
        q9f q9fVar;
        switch (age.a[i - 1]) {
            case 1:
                return new wee();
            case 2:
                return new vee(zzl);
            case 3:
                return new faf(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0002\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003\u001a\u0004ဌ\u0002\u0005ဈ\u0003\u0006ဂ\u0004\u0007ဂ\u0005\b\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", qge.c, "zzh", "zzi", "zzj", "zzk", kfe.class});
            case 4:
                return zzl;
            case 5:
                q9f q9fVar2 = zzm;
                if (q9fVar2 != null) {
                    return q9fVar2;
                }
                synchronized (wee.class) {
                    q9f q9fVar3 = zzm;
                    q9fVar = q9fVar3;
                    if (q9fVar3 == null) {
                        ?? v0fVar = new v0f();
                        zzm = v0fVar;
                        q9fVar = v0fVar;
                    }
                }
                return q9fVar;
            case 6:
                return (byte) 1;
            default:
                t8d.b();
            case 7:
                return null;
        }
    }

    public final void j(long j) {
        this.zzc |= 16;
        this.zzi = j;
    }

    public final void k(List list) {
        x2f x2fVar = this.zzk;
        if (!x2fVar.zza()) {
            int size = x2fVar.size();
            this.zzk = x2fVar.zza(size == 0 ? 10 : size << 1);
        }
        dre.a(list, this.zzk);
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
