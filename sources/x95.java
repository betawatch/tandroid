// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class x95 implements rbf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ x95(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e2  */
    @Override // rbf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        zj3 zj3Var;
        rl3 rl3Var;
        e eVar;
        lr5 parentLayout;
        byte b = this.a;
        Object obj5 = this.c;
        Object obj6 = this.b;
        switch (b) {
            case 0:
                c cVar = (c) obj6;
                guf gufVar = (guf) obj5;
                bfe bfeVar = (bfe) obj;
                pa5 pa5Var = (pa5) obj2;
                byte[] bArr = (byte[]) obj3;
                String str = (String) obj4;
                if (bfeVar != null && pa5Var != null && bArr != null) {
                    c.V("prepare disable backup: transfer ready, initing storage with new secret phrase!");
                    ma5 ma5Var = new ma5();
                    ma5Var.c = bArr;
                    ma5Var.b = pa5Var.b();
                    ma5Var.a = bfeVar;
                    cVar.c.q(t9f.h(cVar.a).e(), bArr, pa5Var, new ca5(cVar, ma5Var, gufVar));
                    break;
                } else {
                    c.o("prepare disable backup, failed to prepare transfer: ".concat(str == null ? "NULL_ERROR" : str));
                    if (str == null) {
                        str = "NULL_ERROR";
                    }
                    gufVar.a(null, str);
                    break;
                }
            case 1:
                tg8 tg8Var = (tg8) obj6;
                rlb rlbVar = (rlb) obj5;
                Long l = (Long) obj;
                Runnable runnable = (Runnable) obj2;
                Boolean bool = (Boolean) obj3;
                Long l2 = (Long) obj4;
                lmb lmbVar = tg8Var.n0;
                if (!bool.booleanValue()) {
                    long currentTimeMillis = System.currentTimeMillis();
                    d50 d50Var = tg8Var.q2;
                    if (d50Var == null || ((kmb) d50Var.c) != null) {
                        kmb kmbVar = (kmb) d50Var.c;
                        kmbVar.firstFrameRendered = false;
                        d50Var.a = false;
                        kmbVar.setOnReadyListener(new gf8(runnable, currentTimeMillis, null == true ? 1 : 0));
                        ((cmb) tg8Var.u1).g(false);
                        lc9 lc9Var = tg8Var.d0;
                        if (lc9Var != null) {
                            lc9Var.setAnimation(tg8Var.b1.u);
                        }
                        if (tg8Var.v2 > 0 && l.longValue() > tg8Var.v2 - 1400) {
                            l = 0L;
                        }
                        tg8Var.I0(l.longValue(), true);
                        tg8Var.x3 = false;
                        nm.i3(runnable, 400L);
                        if (bool.booleanValue()) {
                            tg8Var.W0(false);
                            break;
                        }
                    } else {
                        ((cmb) tg8Var.u1).g(false);
                        tg8Var.setActive(true);
                        tg8Var.x3 = false;
                        tg8Var.M0 = new bv2(runnable, (byte) 4);
                        if (bool.booleanValue()) {
                            tg8Var.W0(false);
                        }
                        nm.i3(runnable, 400L);
                        break;
                    }
                } else {
                    e eVar2 = lmbVar.f;
                    if (eVar2 != null && (parentLayout = eVar2.getParentLayout()) != null) {
                        List fragmentStack = parentLayout.getFragmentStack();
                        ArrayList arrayList = new ArrayList();
                        for (int size = fragmentStack.size() - 1; size >= 0; size--) {
                            e eVar3 = (e) fragmentStack.get(size);
                            if (eVar3 instanceof an3) {
                                an3 an3Var = (an3) eVar3;
                                an3Var.n3();
                                rl3 rl3Var2 = an3Var.I0;
                                zj3 e = rl3Var2 != null ? rl3Var2.e(l2.longValue()) : null;
                                for (int i = 0; i < arrayList.size(); i++) {
                                    ((ActionBarLayout) parentLayout).c0((e) arrayList.get(i), false);
                                }
                                zj3Var = e;
                                rl3Var = rl3Var2;
                                eVar = lmbVar.f;
                                if (eVar != null) {
                                    eVar.clearSheets();
                                }
                                lmbVar.z();
                                tg8Var.x3 = false;
                                if (rl3Var != null || !rl3Var.k(l2.longValue())) {
                                    rlbVar.Y(nlb.c(zj3Var));
                                    nm.i3(runnable, 400L);
                                    break;
                                } else {
                                    rl3Var.f0.add(new rm7(zj3Var, rl3Var, l2, rlbVar, runnable, (byte) 7));
                                    break;
                                }
                            } else {
                                arrayList.add(eVar3);
                            }
                        }
                    }
                    zj3Var = null;
                    rl3Var = null;
                    eVar = lmbVar.f;
                    if (eVar != null) {
                    }
                    lmbVar.z();
                    tg8Var.x3 = false;
                    if (rl3Var != null) {
                    }
                    rlbVar.Y(nlb.c(zj3Var));
                    nm.i3(runnable, 400L);
                }
                break;
            default:
                asa asaVar = (asa) obj6;
                n19 n19Var = (n19) obj5;
                ArrayList arrayList2 = (ArrayList) obj;
                int i2 = asaVar.d;
                mk7.w1(i2).o4((ArrayList) obj2, true);
                mk7.w1(i2).h4((ArrayList) obj3, true);
                cn.g(i2).d((ArrayList) obj4);
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    dc7 dc7Var = (dc7) arrayList2.get(i3);
                    if (dc7Var.L2() && dc7Var.k.reactions != null) {
                        dc7Var.W2 = true;
                    }
                    dc7Var.a6(asaVar.x, true);
                    asaVar.n.add(dc7Var);
                }
                asaVar.G(true);
                nm.i3(n19Var, 540L);
                break;
        }
    }
}
