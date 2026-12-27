// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class vch extends zoh {
    private static final dph zzb = new bef((byte) 4);
    private static final vch zzd;
    private int zze;
    private ndh zzf;
    private iih zzg;
    private hph zzh = vqh.d;
    private cph zzi = aph.d;

    static {
        vch vchVar = new vch();
        zzd = vchVar;
        zoh.e(vch.class, vchVar);
    }

    public static sch l() {
        return (sch) zzd.j();
    }

    public static /* synthetic */ void m(vch vchVar, ndh ndhVar) {
        vchVar.zzf = ndhVar;
        vchVar.zze |= 1;
    }

    public static void n(vch vchVar, ArrayList arrayList) {
        hph hphVar = vchVar.zzi;
        if (!((onh) hphVar).a) {
            int size = hphVar.size();
            int i = size == 0 ? 10 : size << 1;
            aph aphVar = (aph) hphVar;
            if (i < aphVar.c) {
                le8.d();
                return;
            }
            vchVar.zzi = new aph(Arrays.copyOf(aphVar.b, i), aphVar.c, true);
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList.get(i2);
            i2++;
            ((aph) vchVar.zzi).zzh(((pbh) obj).a);
        }
    }

    @Override // zoh
    public final Object h(int i, zoh zohVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new wqh(zzd, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b\u0004ࠞ", new Object[]{"zze", "zzf", "zzg", "zzh", cih.class, "zzi", tfh.H});
        }
        if (i2 == 3) {
            return new vch();
        }
        if (i2 == 4) {
            return new sch(zzd);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }
}
