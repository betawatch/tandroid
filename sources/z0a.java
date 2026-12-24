// default package

import j$.util.Objects;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class z0a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e1a b;

    public /* synthetic */ z0a(e1a e1aVar, byte b) {
        this.a = b;
        this.b = e1aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e1a e1aVar = this.b;
        switch (b) {
            case 0:
                e1aVar.Q = null;
                e1aVar.J();
                break;
            default:
                boolean z = e1aVar.w;
                if (!z) {
                    k2a k2aVar = e1aVar.O;
                    if (k2aVar == null) {
                        e1aVar.P = false;
                        if (!z && k2aVar == null) {
                            byte b2 = 3;
                            if (!e1aVar.G) {
                                e1aVar.G = true;
                                bm.g3(new ch6(e1aVar, b2));
                            }
                            k2a k2aVar2 = new k2a(e1aVar.e, e1aVar.f, e1aVar.k(), new c1a(e1aVar));
                            e1aVar.O = k2aVar2;
                            j2a j2aVar = e1aVar.U;
                            d1a d1aVar = j2aVar != null ? new d1a(e1aVar, j2aVar) : null;
                            e1aVar.V = d1aVar;
                            k2aVar2.l(d1aVar, null);
                            k2a k2aVar3 = e1aVar.O;
                            float f = e1aVar.H;
                            k2aVar3.getClass();
                            k2aVar3.b.post(new gu(k2aVar3, f, (byte) 5));
                            e1aVar.O.k(a.o());
                            k2a k2aVar4 = e1aVar.O;
                            k2aVar4.getClass();
                            k2aVar4.b.post(new b1a(k2aVar4, b2));
                            break;
                        }
                    } else if (e1aVar.P) {
                        e1aVar.P = false;
                        d11 d11Var = k2aVar.e;
                        Objects.requireNonNull(d11Var);
                        k2aVar.b.post(new m01(d11Var, (byte) 7));
                        break;
                    }
                }
                break;
        }
    }
}
