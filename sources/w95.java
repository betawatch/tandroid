// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w95 implements a8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ w95(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e2  */
    @Override // a8f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        yj3 yj3Var;
        ql3 ql3Var;
        e eVar;
        jr5 parentLayout;
        byte b = this.a;
        Object obj5 = this.c;
        Object obj6 = this.b;
        switch (b) {
            case 0:
                c cVar = (c) obj6;
                nqf nqfVar = (nqf) obj5;
                fce fceVar = (fce) obj;
                oa5 oa5Var = (oa5) obj2;
                byte[] bArr = (byte[]) obj3;
                String str = (String) obj4;
                if (fceVar != null && oa5Var != null && bArr != null) {
                    c.V("prepare disable backup: transfer ready, initing storage with new secret phrase!");
                    la5 la5Var = new la5();
                    la5Var.c = bArr;
                    la5Var.b = oa5Var.b();
                    la5Var.a = fceVar;
                    cVar.c.q(b6f.h(cVar.a).e(), bArr, oa5Var, new aa5(cVar, la5Var, nqfVar));
                    break;
                } else {
                    c.o("prepare disable backup, failed to prepare transfer: ".concat(str == null ? "NULL_ERROR" : str));
                    if (str == null) {
                        str = "NULL_ERROR";
                    }
                    nqfVar.a(null, str);
                    break;
                }
            case 1:
                bf8 bf8Var = (bf8) obj6;
                xjb xjbVar = (xjb) obj5;
                Long l = (Long) obj;
                Runnable runnable = (Runnable) obj2;
                Boolean bool = (Boolean) obj3;
                Long l2 = (Long) obj4;
                qkb qkbVar = bf8Var.n0;
                if (!bool.booleanValue()) {
                    long currentTimeMillis = System.currentTimeMillis();
                    d50 d50Var = bf8Var.q2;
                    if (d50Var == null || ((pkb) d50Var.c) != null) {
                        pkb pkbVar = (pkb) d50Var.c;
                        pkbVar.firstFrameRendered = false;
                        d50Var.a = false;
                        pkbVar.setOnReadyListener(new od8(runnable, currentTimeMillis, null == true ? 1 : 0));
                        ((hkb) bf8Var.u1).g(false);
                        sa9 sa9Var = bf8Var.d0;
                        if (sa9Var != null) {
                            sa9Var.setAnimation(bf8Var.b1.u);
                        }
                        if (bf8Var.v2 > 0 && l.longValue() > bf8Var.v2 - 1400) {
                            l = 0L;
                        }
                        bf8Var.I0(l.longValue(), true);
                        bf8Var.x3 = false;
                        nm.i3(runnable, 400L);
                        if (bool.booleanValue()) {
                            bf8Var.W0(false);
                            break;
                        }
                    } else {
                        ((hkb) bf8Var.u1).g(false);
                        bf8Var.setActive(true);
                        bf8Var.x3 = false;
                        bf8Var.M0 = new av2(runnable, (byte) 4);
                        if (bool.booleanValue()) {
                            bf8Var.W0(false);
                        }
                        nm.i3(runnable, 400L);
                        break;
                    }
                } else {
                    e eVar2 = qkbVar.f;
                    if (eVar2 != null && (parentLayout = eVar2.getParentLayout()) != null) {
                        List fragmentStack = parentLayout.getFragmentStack();
                        ArrayList arrayList = new ArrayList();
                        for (int size = fragmentStack.size() - 1; size >= 0; size--) {
                            e eVar3 = (e) fragmentStack.get(size);
                            if (eVar3 instanceof zm3) {
                                zm3 zm3Var = (zm3) eVar3;
                                zm3Var.n3();
                                ql3 ql3Var2 = zm3Var.I0;
                                yj3 e = ql3Var2 != null ? ql3Var2.e(l2.longValue()) : null;
                                for (int i = 0; i < arrayList.size(); i++) {
                                    ((ActionBarLayout) parentLayout).c0((e) arrayList.get(i), false);
                                }
                                yj3Var = e;
                                ql3Var = ql3Var2;
                                eVar = qkbVar.f;
                                if (eVar != null) {
                                    eVar.clearSheets();
                                }
                                qkbVar.z();
                                bf8Var.x3 = false;
                                if (ql3Var != null || !ql3Var.k(l2.longValue())) {
                                    xjbVar.Y(sjb.c(yj3Var));
                                    nm.i3(runnable, 400L);
                                    break;
                                } else {
                                    ql3Var.f0.add(new ml7(yj3Var, ql3Var, l2, xjbVar, runnable, (byte) 7));
                                    break;
                                }
                            } else {
                                arrayList.add(eVar3);
                            }
                        }
                    }
                    yj3Var = null;
                    ql3Var = null;
                    eVar = qkbVar.f;
                    if (eVar != null) {
                    }
                    qkbVar.z();
                    bf8Var.x3 = false;
                    if (ql3Var != null) {
                    }
                    xjbVar.Y(sjb.c(yj3Var));
                    nm.i3(runnable, 400L);
                }
                break;
            default:
                hqa hqaVar = (hqa) obj6;
                wz8 wz8Var = (wz8) obj5;
                ArrayList arrayList2 = (ArrayList) obj;
                int i2 = hqaVar.d;
                gj7.w1(i2).q4((ArrayList) obj2, true);
                gj7.w1(i2).j4((ArrayList) obj3, true);
                cn.g(i2).d((ArrayList) obj4);
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    xa7 xa7Var = (xa7) arrayList2.get(i3);
                    if (xa7Var.K2() && xa7Var.k.reactions != null) {
                        xa7Var.V2 = true;
                    }
                    xa7Var.Z5(hqaVar.x, true);
                    hqaVar.n.add(xa7Var);
                }
                hqaVar.G(true);
                nm.i3(wz8Var, 540L);
                break;
        }
    }
}
