// default package

import j$.util.Objects;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class z7a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e8a b;

    public /* synthetic */ z7a(e8a e8aVar, byte b) {
        this.a = b;
        this.b = e8aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e8a e8aVar = this.b;
        switch (b) {
            case 0:
                e8aVar.T = null;
                e8aVar.J();
                break;
            default:
                boolean z = e8aVar.w;
                if (!z) {
                    l9a l9aVar = e8aVar.R;
                    if (l9aVar == null) {
                        e8aVar.S = false;
                        if (!z && l9aVar == null) {
                            byte b2 = 3;
                            if (!e8aVar.J) {
                                e8aVar.J = true;
                                an.h3(new wm6(e8aVar, b2));
                            }
                            l9a l9aVar2 = new l9a(e8aVar.e, e8aVar.f, e8aVar.k(), new c8a(e8aVar));
                            e8aVar.R = l9aVar2;
                            k9a k9aVar = e8aVar.X;
                            d8a d8aVar = k9aVar != null ? new d8a(e8aVar, k9aVar) : null;
                            e8aVar.Y = d8aVar;
                            l9aVar2.l(d8aVar, null);
                            l9a l9aVar3 = e8aVar.R;
                            float f = e8aVar.K;
                            l9aVar3.getClass();
                            l9aVar3.b.post(new gv(l9aVar3, f, (byte) 6));
                            e8aVar.R.k(a.o());
                            l9a l9aVar4 = e8aVar.R;
                            l9aVar4.getClass();
                            l9aVar4.b.post(new b8a(l9aVar4, b2));
                            break;
                        }
                    } else if (e8aVar.S) {
                        e8aVar.S = false;
                        q21 q21Var = l9aVar.e;
                        Objects.requireNonNull(q21Var);
                        l9aVar.b.post(new z11(q21Var, (byte) 7));
                        break;
                    }
                }
                break;
        }
    }
}
