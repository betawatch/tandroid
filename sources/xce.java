// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class xce extends vye {
    private static final xce zzg;
    private static volatile l7f zzh;
    private int zzc;
    private ade zzd;
    private cde zze;
    private s0f zzf = c8f.d;

    static {
        xce xceVar = new xce();
        zzg = xceVar;
        vye.g(xce.class, xceVar);
    }

    public static wce l() {
        return (wce) ((rye) zzg.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, l7f] */
    @Override // vye
    public final Object d(int i) {
        l7f l7fVar;
        switch (ude.a[i - 1]) {
            case 1:
                return new xce();
            case 2:
                return new wce(zzg);
            case 3:
                return new a8f(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", qce.class});
            case 4:
                return zzg;
            case 5:
                l7f l7fVar2 = zzh;
                if (l7fVar2 != null) {
                    return l7fVar2;
                }
                synchronized (xce.class) {
                    l7f l7fVar3 = zzh;
                    l7fVar = l7fVar3;
                    if (l7fVar3 == null) {
                        ?? qyeVar = new qye();
                        zzh = qyeVar;
                        l7fVar = qyeVar;
                    }
                }
                return l7fVar;
            case 6:
                return (byte) 1;
            default:
                h7d.b();
            case 7:
                return null;
        }
    }

    public final void j(ade adeVar) {
        this.zzd = adeVar;
        this.zzc |= 1;
    }

    public final void k(ArrayList arrayList) {
        s0f s0fVar = this.zzf;
        if (!s0fVar.zza()) {
            int size = s0fVar.size();
            this.zzf = s0fVar.zza(size == 0 ? 10 : size << 1);
        }
        yoe.a(arrayList, this.zzf);
    }
}
