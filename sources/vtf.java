// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class vtf extends y5g {
    private static final c6g zzb = new bvd((byte) 4);
    private static final vtf zzd;
    private int zze;
    private nuf zzf;
    private izf zzg;
    private g6g zzh = u7g.d;
    private b6g zzi = z5g.d;

    static {
        vtf vtfVar = new vtf();
        zzd = vtfVar;
        y5g.e(vtf.class, vtfVar);
    }

    public static stf l() {
        return (stf) zzd.j();
    }

    public static /* synthetic */ void m(vtf vtfVar, nuf nufVar) {
        vtfVar.zzf = nufVar;
        vtfVar.zze |= 1;
    }

    public static void n(vtf vtfVar, ArrayList arrayList) {
        List list = vtfVar.zzi;
        if (!((o4g) list).a) {
            int size = list.size();
            int i = size == 0 ? 10 : size << 1;
            z5g z5gVar = (z5g) list;
            if (i < z5gVar.c) {
                qe8.d();
                return;
            }
            vtfVar.zzi = new z5g(Arrays.copyOf(z5gVar.b, i), z5gVar.c, true);
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList.get(i2);
            i2++;
            ((z5g) vtfVar.zzi).zzh(((osf) obj).a);
        }
    }

    @Override // y5g
    public final Object h(int i, y5g y5gVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new v7g(zzd, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b\u0004ࠞ", new Object[]{"zze", "zzf", "zzg", "zzh", czf.class, "zzi", twf.H});
        }
        if (i2 == 3) {
            return new vtf();
        }
        if (i2 == 4) {
            return new stf(zzd);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }
}
