// default package

import java.util.HashMap;
import org.telegram.messenger.support.LongSparseIntArray;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class z7b implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t8b b;

    public /* synthetic */ z7b(t8b t8bVar, byte b) {
        this.a = b;
        this.b = t8bVar;
    }

    @Override // yjf
    public final void a(Object obj) {
        byte b = this.a;
        t8b t8bVar = this.b;
        switch (b) {
            case 0:
                l8b l8bVar = (l8b) obj;
                HashMap hashMap = t8bVar.H;
                byte b2 = l8bVar.e;
                int i = l8bVar.f;
                long j = l8bVar.d;
                if (b2 == 0 && i > 0) {
                    HashMap hashMap2 = (HashMap) hashMap.get(Long.valueOf(j));
                    if (hashMap2 != null) {
                        hashMap2.remove(Integer.valueOf(i));
                        if (hashMap2.isEmpty()) {
                            hashMap.remove(Long.valueOf(j));
                            break;
                        }
                    }
                } else {
                    HashMap hashMap3 = t8bVar.G[b2];
                    if (hashMap3 != null) {
                        hashMap3.remove(Long.valueOf(j));
                        break;
                    }
                }
                break;
            case 1:
                t8bVar.f = (LongSparseIntArray) obj;
                break;
            default:
                dtd dtdVar = (dtd) obj;
                t8bVar.n = false;
                if (dtdVar == null) {
                    t8bVar.p();
                    t8bVar.V();
                    break;
                } else {
                    t8bVar.a0(dtdVar, false, true, false);
                    t8bVar.S(false);
                    t8bVar.S(true);
                    break;
                }
        }
    }
}
