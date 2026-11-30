// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class wbf extends aof {
    private static final eof zzb = new pld();
    private static final wbf zzd;
    private int zze;
    private pcf zzf;
    private khf zzg;
    private iof zzh = wpf.d;
    private dof zzi = bof.d;

    static {
        wbf wbfVar = new wbf();
        zzd = wbfVar;
        aof.e(wbf.class, wbfVar);
    }

    public static tbf l() {
        return (tbf) zzd.j();
    }

    public static /* synthetic */ void m(wbf wbfVar, pcf pcfVar) {
        wbfVar.zzf = pcfVar;
        wbfVar.zze |= 1;
    }

    public static void n(wbf wbfVar, ArrayList arrayList) {
        iof iofVar = wbfVar.zzi;
        if (!((qmf) iofVar).a) {
            int size = iofVar.size();
            int i = size == 0 ? 10 : size << 1;
            bof bofVar = (bof) iofVar;
            if (i < bofVar.c) {
                vd8.d();
                return;
            }
            wbfVar.zzi = new bof(Arrays.copyOf(bofVar.b, i), bofVar.c, true);
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList.get(i2);
            i2++;
            ((bof) wbfVar.zzi).zzh(((qaf) obj).a);
        }
    }

    @Override // aof
    public final Object h(int i, aof aofVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new xpf(zzd, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b\u0004ࠞ", new Object[]{"zze", "zzf", "zzg", "zzh", ehf.class, "zzi", o8f.E});
        }
        if (i2 == 3) {
            return new wbf();
        }
        if (i2 == 4) {
            return new tbf(zzd);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }
}
