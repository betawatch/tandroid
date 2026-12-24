// default package

import java.util.LinkedList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y41 implements lz3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ y41(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // lz3
    public final void a(g9b g9bVar, boolean z, float f, float f2) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                qu0 qu0Var = (qu0) obj;
                ((a51) obj2).setInOutOffset(0.0f);
                if (!z) {
                    qu0Var.run();
                    break;
                }
                break;
            case 1:
                a52 a52Var = (a52) obj2;
                ut0 ut0Var = (ut0) obj;
                if (a52Var.C2 == g9bVar) {
                    a52Var.K1.E(1.0f);
                    a52Var.L1.E(1.0f);
                    a52Var.K1.u();
                    a52Var.L1.u();
                    a52Var.d.invalidate();
                    ut0Var.run();
                    break;
                }
                break;
            case 2:
                t52 t52Var = (t52) obj2;
                Runnable runnable = (Runnable) obj;
                if (g9bVar == t52Var.K) {
                    t52Var.K = null;
                    if (runnable != null) {
                        runnable.run();
                    }
                    Runnable runnable2 = t52Var.I;
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                    float f3 = t52Var.h;
                    if (f3 != -1.0f) {
                        boolean z2 = t52Var.s;
                        t52Var.s = true;
                        t52Var.setOffsetY(f3);
                        t52Var.h = -1.0f;
                        t52Var.s = z2;
                    }
                    t52Var.n = -2.1474836E9f;
                    break;
                }
                break;
            case 3:
                ((z65) obj2).b(0.0f);
                ((dp4) obj).run();
                break;
            case 4:
                ag8 ag8Var = (ag8) obj2;
                dv7 dv7Var = (dv7) obj;
                LinkedList linkedList = ag8Var.b0;
                ag8Var.a0 = null;
                dv7Var.A = null;
                dv7Var.A();
                if (!z) {
                    dv7Var.f = 1.0f;
                    dv7Var.A();
                    if (!linkedList.isEmpty()) {
                        ((Runnable) linkedList.poll()).run();
                        ag8Var.c0.poll();
                        break;
                    }
                }
                break;
            case 5:
                oqa oqaVar = (oqa) obj2;
                g9b g9bVar2 = (g9b) obj;
                if (!z) {
                    oqaVar.A.remove(g9bVar2);
                    g9bVar.d();
                    break;
                }
                break;
            default:
                m02 m02Var = (m02) obj2;
                g9b g9bVar3 = (g9b) obj;
                if (!z) {
                    m02Var.A.remove(g9bVar3);
                    g9bVar.d();
                    break;
                } else {
                    m02Var.getClass();
                    break;
                }
        }
    }
}
