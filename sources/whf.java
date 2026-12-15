// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class whf extends buf {
    private static final fuf zzb = new rrd();
    private static final whf zzd;
    private int zze;
    private pif zzf;
    private knf zzg;
    private juf zzh = xvf.d;
    private euf zzi = cuf.d;

    static {
        whf whfVar = new whf();
        zzd = whfVar;
        buf.e(whf.class, whfVar);
    }

    public static thf l() {
        return (thf) zzd.j();
    }

    public static /* synthetic */ void m(whf whfVar, pif pifVar) {
        whfVar.zzf = pifVar;
        whfVar.zze |= 1;
    }

    public static void n(whf whfVar, ArrayList arrayList) {
        List list = whfVar.zzi;
        if (!((rsf) list).a) {
            int size = list.size();
            int i = size == 0 ? 10 : size << 1;
            cuf cufVar = (cuf) list;
            if (i < cufVar.c) {
                fd8.h();
                return;
            }
            whfVar.zzi = new cuf(Arrays.copyOf(cufVar.b, i), cufVar.c, true);
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList.get(i2);
            i2++;
            ((cuf) whfVar.zzi).zzh(((qgf) obj).a);
        }
    }

    @Override // buf
    public final Object h(int i, buf bufVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new yvf(zzd, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b\u0004ࠞ", new Object[]{"zze", "zzf", "zzg", "zzh", enf.class, "zzi", oef.E});
        }
        if (i2 == 3) {
            return new whf();
        }
        if (i2 == 4) {
            return new thf(zzd);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }
}
