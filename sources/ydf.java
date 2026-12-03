// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ydf extends cqf {
    private static final gqf zzb = new snd();
    private static final ydf zzd;
    private int zze;
    private ref zzf;
    private mjf zzg;
    private kqf zzh = yrf.d;
    private fqf zzi = dqf.d;

    static {
        ydf ydfVar = new ydf();
        zzd = ydfVar;
        cqf.e(ydf.class, ydfVar);
    }

    public static vdf l() {
        return (vdf) zzd.j();
    }

    public static /* synthetic */ void m(ydf ydfVar, ref refVar) {
        ydfVar.zzf = refVar;
        ydfVar.zze |= 1;
    }

    public static void n(ydf ydfVar, ArrayList arrayList) {
        kqf kqfVar = ydfVar.zzi;
        if (!((sof) kqfVar).a) {
            int size = kqfVar.size();
            int i = size == 0 ? 10 : size << 1;
            dqf dqfVar = (dqf) kqfVar;
            if (i < dqfVar.c) {
                yf8.d();
                return;
            }
            ydfVar.zzi = new dqf(Arrays.copyOf(dqfVar.b, i), dqfVar.c, true);
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList.get(i2);
            i2++;
            ((dqf) ydfVar.zzi).zzh(((scf) obj).a);
        }
    }

    @Override // cqf
    public final Object h(int i, cqf cqfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new zrf(zzd, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b\u0004ࠞ", new Object[]{"zze", "zzf", "zzg", "zzh", gjf.class, "zzi", qaf.E});
        }
        if (i2 == 3) {
            return new ydf();
        }
        if (i2 == 4) {
            return new vdf(zzd);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }
}
