// default package

import java.util.LinkedList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y31 implements dy3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ y31(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // dy3
    public final void a(j7b j7bVar, boolean z, float f, float f2) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                rt0 rt0Var = (rt0) obj;
                ((a41) obj2).setInOutOffset(0.0f);
                if (!z) {
                    rt0Var.run();
                    break;
                }
                break;
            case 1:
                d42 d42Var = (d42) obj2;
                us0 us0Var = (us0) obj;
                if (d42Var.C2 == j7bVar) {
                    d42Var.K1.D(1.0f);
                    d42Var.L1.D(1.0f);
                    d42Var.K1.u();
                    d42Var.L1.u();
                    d42Var.d.invalidate();
                    us0Var.run();
                    break;
                }
                break;
            case 2:
                w42 w42Var = (w42) obj2;
                Runnable runnable = (Runnable) obj;
                if (j7bVar == w42Var.K) {
                    w42Var.K = null;
                    if (runnable != null) {
                        runnable.run();
                    }
                    Runnable runnable2 = w42Var.I;
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                    float f3 = w42Var.h;
                    if (f3 != -1.0f) {
                        boolean z2 = w42Var.s;
                        w42Var.s = true;
                        w42Var.setOffsetY(f3);
                        w42Var.h = -1.0f;
                        w42Var.s = z2;
                    }
                    w42Var.n = -2.1474836E9f;
                    break;
                }
                break;
            case 3:
                ((s55) obj2).b(0.0f);
                ((cp4) obj).run();
                break;
            case 4:
                me8 me8Var = (me8) obj2;
                rt7 rt7Var = (rt7) obj;
                LinkedList linkedList = me8Var.b0;
                me8Var.a0 = null;
                rt7Var.A = null;
                rt7Var.A();
                if (!z) {
                    rt7Var.f = 1.0f;
                    rt7Var.A();
                    if (!linkedList.isEmpty()) {
                        ((Runnable) linkedList.poll()).run();
                        me8Var.c0.poll();
                        break;
                    }
                }
                break;
            case 5:
                xoa xoaVar = (xoa) obj2;
                j7b j7bVar2 = (j7b) obj;
                if (!z) {
                    xoaVar.A.remove(j7bVar2);
                    j7bVar.d();
                    break;
                }
                break;
            default:
                oz1 oz1Var = (oz1) obj2;
                j7b j7bVar3 = (j7b) obj;
                if (!z) {
                    oz1Var.A.remove(j7bVar3);
                    j7bVar.d();
                    break;
                } else {
                    oz1Var.getClass();
                    break;
                }
        }
    }
}
