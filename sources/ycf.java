// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ycf extends cpf {
    private static final gpf zzb = new smd();
    private static final ycf zzd;
    private int zze;
    private rdf zzf;
    private mif zzg;
    private kpf zzh = yqf.d;
    private fpf zzi = dpf.d;

    static {
        ycf ycfVar = new ycf();
        zzd = ycfVar;
        cpf.e(ycf.class, ycfVar);
    }

    public static vcf l() {
        return (vcf) zzd.j();
    }

    public static /* synthetic */ void m(ycf ycfVar, rdf rdfVar) {
        ycfVar.zzf = rdfVar;
        ycfVar.zze |= 1;
    }

    public static void n(ycf ycfVar, ArrayList arrayList) {
        kpf kpfVar = ycfVar.zzi;
        if (!((snf) kpfVar).a) {
            int size = kpfVar.size();
            int i = size == 0 ? 10 : size << 1;
            dpf dpfVar = (dpf) kpfVar;
            if (i < dpfVar.c) {
                ze8.d();
                return;
            }
            ycfVar.zzi = new dpf(Arrays.copyOf(dpfVar.b, i), dpfVar.c, true);
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList.get(i2);
            i2++;
            ((dpf) ycfVar.zzi).zzh(((sbf) obj).a);
        }
    }

    @Override // cpf
    public final Object h(int i, cpf cpfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new zqf(zzd, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b\u0004ࠞ", new Object[]{"zze", "zzf", "zzg", "zzh", gif.class, "zzi", q9f.E});
        }
        if (i2 == 3) {
            return new ycf();
        }
        if (i2 == 4) {
            return new vcf(zzd);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }
}
