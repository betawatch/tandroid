// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class wce extends uye {
    private static final wce zzg;
    private static volatile k7f zzh;
    private int zzc;
    private zce zzd;
    private bde zze;
    private r0f zzf = b8f.d;

    static {
        wce wceVar = new wce();
        zzg = wceVar;
        uye.g(wce.class, wceVar);
    }

    public static vce l() {
        return (vce) ((qye) zzg.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, k7f] */
    @Override // uye
    public final Object d(int i) {
        k7f k7fVar;
        switch (tde.a[i - 1]) {
            case 1:
                return new wce();
            case 2:
                return new vce(zzg);
            case 3:
                return new z7f(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", pce.class});
            case 4:
                return zzg;
            case 5:
                k7f k7fVar2 = zzh;
                if (k7fVar2 != null) {
                    return k7fVar2;
                }
                synchronized (wce.class) {
                    k7f k7fVar3 = zzh;
                    k7fVar = k7fVar3;
                    if (k7fVar3 == null) {
                        ?? pyeVar = new pye();
                        zzh = pyeVar;
                        k7fVar = pyeVar;
                    }
                }
                return k7fVar;
            case 6:
                return (byte) 1;
            default:
                h7d.b();
            case 7:
                return null;
        }
    }

    public final void j(zce zceVar) {
        this.zzd = zceVar;
        this.zzc |= 1;
    }

    public final void k(ArrayList arrayList) {
        r0f r0fVar = this.zzf;
        if (!r0fVar.zza()) {
            int size = r0fVar.size();
            this.zzf = r0fVar.zza(size == 0 ? 10 : size << 1);
        }
        xoe.a(arrayList, this.zzf);
    }
}
