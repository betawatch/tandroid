// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class zfi extends asi {
    private static final esi zzb = new yof(5);
    private static final zfi zzd;
    private int zze;
    private qgi zzf;
    private lli zzg;
    private isi zzh = wti.d;
    private dsi zzi = bsi.d;

    static {
        zfi zfiVar = new zfi();
        zzd = zfiVar;
        asi.e(zfi.class, zfiVar);
    }

    public static wfi l() {
        return (wfi) zzd.j();
    }

    public static /* synthetic */ void m(zfi zfiVar, qgi qgiVar) {
        zfiVar.zzf = qgiVar;
        zfiVar.zze |= 1;
    }

    public static void n(zfi zfiVar, ArrayList arrayList) {
        List list = zfiVar.zzi;
        if (!((qqi) list).a) {
            int size = list.size();
            int i = size == 0 ? 10 : size << 1;
            bsi bsiVar = (bsi) list;
            if (i < bsiVar.c) {
                h58.d();
                return;
            }
            zfiVar.zzi = new bsi(Arrays.copyOf(bsiVar.b, i), bsiVar.c, true);
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList.get(i2);
            i2++;
            ((bsi) zfiVar.zzi).zzh(((sei) obj).a);
        }
    }

    @Override // asi
    public final Object h(int i, asi asiVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new xti(zzd, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b\u0004ࠞ", new Object[]{"zze", "zzf", "zzg", "zzh", fli.class, "zzi", wii.H});
        }
        if (i2 == 3) {
            return new zfi();
        }
        if (i2 == 4) {
            return new wfi(zzd);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }
}
