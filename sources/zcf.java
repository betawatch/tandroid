// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class zcf extends dpf {
    private static final hpf zzb = new tmd();
    private static final zcf zzd;
    private int zze;
    private sdf zzf;
    private nif zzg;
    private lpf zzh = zqf.d;
    private gpf zzi = epf.d;

    static {
        zcf zcfVar = new zcf();
        zzd = zcfVar;
        dpf.e(zcf.class, zcfVar);
    }

    public static wcf l() {
        return (wcf) zzd.j();
    }

    public static /* synthetic */ void m(zcf zcfVar, sdf sdfVar) {
        zcfVar.zzf = sdfVar;
        zcfVar.zze |= 1;
    }

    public static void n(zcf zcfVar, ArrayList arrayList) {
        List list = zcfVar.zzi;
        if (!((tnf) list).a) {
            int size = list.size();
            int i = size == 0 ? 10 : size << 1;
            epf epfVar = (epf) list;
            if (i < epfVar.c) {
                af8.d();
                return;
            }
            zcfVar.zzi = new epf(Arrays.copyOf(epfVar.b, i), epfVar.c, true);
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList.get(i2);
            i2++;
            ((epf) zcfVar.zzi).zzh(((tbf) obj).a);
        }
    }

    @Override // dpf
    public final Object h(int i, dpf dpfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new arf(zzd, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b\u0004ࠞ", new Object[]{"zze", "zzf", "zzg", "zzh", hif.class, "zzi", r9f.E});
        }
        if (i2 == 3) {
            return new zcf();
        }
        if (i2 == 4) {
            return new wcf(zzd);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }
}
