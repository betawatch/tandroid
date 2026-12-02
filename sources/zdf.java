// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class zdf extends dqf {
    private static final hqf zzb = new tnd();
    private static final zdf zzd;
    private int zze;
    private sef zzf;
    private njf zzg;
    private lqf zzh = zrf.d;
    private gqf zzi = eqf.d;

    static {
        zdf zdfVar = new zdf();
        zzd = zdfVar;
        dqf.e(zdf.class, zdfVar);
    }

    public static wdf l() {
        return (wdf) zzd.j();
    }

    public static /* synthetic */ void m(zdf zdfVar, sef sefVar) {
        zdfVar.zzf = sefVar;
        zdfVar.zze |= 1;
    }

    public static void n(zdf zdfVar, ArrayList arrayList) {
        lqf lqfVar = zdfVar.zzi;
        if (!((tof) lqfVar).a) {
            int size = lqfVar.size();
            int i = size == 0 ? 10 : size << 1;
            eqf eqfVar = (eqf) lqfVar;
            if (i < eqfVar.c) {
                zf8.d();
                return;
            }
            zdfVar.zzi = new eqf(Arrays.copyOf(eqfVar.b, i), eqfVar.c, true);
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList.get(i2);
            i2++;
            ((eqf) zdfVar.zzi).zzh(((tcf) obj).a);
        }
    }

    @Override // dqf
    public final Object h(int i, dqf dqfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new asf(zzd, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b\u0004ࠞ", new Object[]{"zze", "zzf", "zzg", "zzh", hjf.class, "zzi", raf.E});
        }
        if (i2 == 3) {
            return new zdf();
        }
        if (i2 == 4) {
            return new wdf(zzd);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }
}
