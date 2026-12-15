// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class vge extends t2f {
    private static final vge zzg;
    private static volatile jbf zzh;
    private int zzc;
    private yge zzd;
    private ahe zze;
    private q4f zzf = acf.d;

    static {
        vge vgeVar = new vge();
        zzg = vgeVar;
        t2f.g(vge.class, vgeVar);
    }

    public static uge l() {
        return (uge) ((p2f) zzg.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, jbf] */
    @Override // t2f
    public final Object d(int i) {
        jbf jbfVar;
        switch (she.a[i - 1]) {
            case 1:
                return new vge();
            case 2:
                return new uge(zzg);
            case 3:
                return new ybf(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", oge.class});
            case 4:
                return zzg;
            case 5:
                jbf jbfVar2 = zzh;
                if (jbfVar2 != null) {
                    return jbfVar2;
                }
                synchronized (vge.class) {
                    jbf jbfVar3 = zzh;
                    jbfVar = jbfVar3;
                    if (jbfVar3 == null) {
                        ?? o2fVar = new o2f();
                        zzh = o2fVar;
                        jbfVar = o2fVar;
                    }
                }
                return jbfVar;
            case 6:
                return (byte) 1;
            default:
                oad.b();
            case 7:
                return null;
        }
    }

    public final void j(yge ygeVar) {
        this.zzd = ygeVar;
        this.zzc |= 1;
    }

    public final void k(ArrayList arrayList) {
        q4f q4fVar = this.zzf;
        if (!q4fVar.zza()) {
            int size = q4fVar.size();
            this.zzf = q4fVar.zza(size == 0 ? 10 : size << 1);
        }
        wse.a(arrayList, this.zzf);
    }
}
