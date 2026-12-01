// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class xbe extends wxe {
    private static final xbe zzg;
    private static volatile l6f zzh;
    private int zzc;
    private ace zzd;
    private cce zze;
    private tze zzf = c7f.d;

    static {
        xbe xbeVar = new xbe();
        zzg = xbeVar;
        wxe.g(xbe.class, xbeVar);
    }

    public static wbe l() {
        return (wbe) ((sxe) zzg.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, l6f] */
    @Override // wxe
    public final Object d(int i) {
        l6f l6fVar;
        switch (uce.a[i - 1]) {
            case 1:
                return new xbe();
            case 2:
                return new wbe(zzg);
            case 3:
                return new a7f(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", qbe.class});
            case 4:
                return zzg;
            case 5:
                l6f l6fVar2 = zzh;
                if (l6fVar2 != null) {
                    return l6fVar2;
                }
                synchronized (xbe.class) {
                    l6f l6fVar3 = zzh;
                    l6fVar = l6fVar3;
                    if (l6fVar3 == null) {
                        ?? rxeVar = new rxe();
                        zzh = rxeVar;
                        l6fVar = rxeVar;
                    }
                }
                return l6fVar;
            case 6:
                return (byte) 1;
            default:
                s5d.b();
            case 7:
                return null;
        }
    }

    public final void j(ace aceVar) {
        this.zzd = aceVar;
        this.zzc |= 1;
    }

    public final void k(ArrayList arrayList) {
        tze tzeVar = this.zzf;
        if (!tzeVar.zza()) {
            int size = tzeVar.size();
            this.zzf = tzeVar.zza(size == 0 ? 10 : size << 1);
        }
        yne.a(arrayList, this.zzf);
    }
}
