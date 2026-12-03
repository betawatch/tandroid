// default package

import java.util.LinkedList;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w21 implements su3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ w21(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // su3
    public final void a(nva nvaVar, boolean z, float f, float f2) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ts0 ts0Var = (ts0) obj;
                ((y21) obj2).setInOutOffset(0.0f);
                if (!z) {
                    ts0Var.run();
                    break;
                }
                break;
            case 1:
                x22 x22Var = (x22) obj2;
                tr0 tr0Var = (tr0) obj;
                if (x22Var.z2 == nvaVar) {
                    x22Var.H1.C(1.0f);
                    x22Var.I1.C(1.0f);
                    x22Var.H1.t();
                    x22Var.I1.t();
                    x22Var.d.invalidate();
                    tr0Var.run();
                    break;
                }
                break;
            case 2:
                r32 r32Var = (r32) obj2;
                Runnable runnable = (Runnable) obj;
                if (nvaVar == r32Var.H) {
                    r32Var.H = null;
                    if (runnable != null) {
                        runnable.run();
                    }
                    Runnable runnable2 = r32Var.F;
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                    float f3 = r32Var.h;
                    if (f3 != -1.0f) {
                        boolean z2 = r32Var.s;
                        r32Var.s = true;
                        r32Var.setOffsetY(f3);
                        r32Var.h = -1.0f;
                        r32Var.s = z2;
                    }
                    r32Var.n = -2.1474836E9f;
                    break;
                }
                break;
            case 3:
                ((jz4) obj2).b(0.0f);
                ((vl4) obj).run();
                break;
            case 4:
                e48 e48Var = (e48) obj2;
                nl7 nl7Var = (nl7) obj;
                LinkedList linkedList = e48Var.V;
                e48Var.U = null;
                nl7Var.A = null;
                nl7Var.z();
                if (!z) {
                    nl7Var.f = 1.0f;
                    nl7Var.z();
                    if (!linkedList.isEmpty()) {
                        ((Runnable) linkedList.poll()).run();
                        e48Var.W.poll();
                        break;
                    }
                }
                break;
            case 5:
                nda ndaVar = (nda) obj2;
                nva nvaVar2 = (nva) obj;
                if (!z) {
                    ndaVar.z.remove(nvaVar2);
                    nvaVar.d();
                    break;
                }
                break;
            default:
                ly1 ly1Var = (ly1) obj2;
                nva nvaVar3 = (nva) obj;
                if (!z) {
                    ly1Var.z.remove(nvaVar3);
                    nvaVar.d();
                    break;
                } else {
                    ly1Var.getClass();
                    break;
                }
        }
    }
}
