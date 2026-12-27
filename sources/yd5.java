// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yd5 implements bge {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ yd5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e2  */
    @Override // bge
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        vm3 vm3Var;
        no3 no3Var;
        e eVar;
        ww5 parentLayout;
        byte b = this.a;
        Object obj5 = this.c;
        Object obj6 = this.b;
        switch (b) {
            case 0:
                c cVar = (c) obj6;
                mye myeVar = (mye) obj5;
                bjd bjdVar = (bjd) obj;
                qe5 qe5Var = (qe5) obj2;
                byte[] bArr = (byte[]) obj3;
                String str = (String) obj4;
                if (bjdVar != null && qe5Var != null && bArr != null) {
                    c.V("prepare disable backup: transfer ready, initing storage with new secret phrase!");
                    ne5 ne5Var = new ne5();
                    ne5Var.c = bArr;
                    ne5Var.b = qe5Var.b();
                    ne5Var.a = bjdVar;
                    cVar.c.q(aee.h(cVar.a).e(), bArr, qe5Var, new de5(cVar, ne5Var, myeVar));
                    break;
                } else {
                    c.o("prepare disable backup, failed to prepare transfer: ".concat(str == null ? "NULL_ERROR" : str));
                    if (str == null) {
                        str = "NULL_ERROR";
                    }
                    myeVar.a(null, str);
                    break;
                }
            case 1:
                fm8 fm8Var = (fm8) obj6;
                nub nubVar = (nub) obj5;
                Long l = (Long) obj;
                Runnable runnable = (Runnable) obj2;
                Boolean bool = (Boolean) obj3;
                Long l2 = (Long) obj4;
                gvb gvbVar = fm8Var.n0;
                if (!bool.booleanValue()) {
                    long currentTimeMillis = System.currentTimeMillis();
                    s50 s50Var = fm8Var.q2;
                    if (s50Var == null || ((fvb) s50Var.c) != null) {
                        fvb fvbVar = (fvb) s50Var.c;
                        fvbVar.firstFrameRendered = false;
                        s50Var.a = false;
                        fvbVar.setOnReadyListener(new rk8(runnable, currentTimeMillis, null == true ? 1 : 0));
                        ((xub) fm8Var.u1).g(false);
                        ti9 ti9Var = fm8Var.d0;
                        if (ti9Var != null) {
                            ti9Var.setAnimation(fm8Var.b1.u);
                        }
                        if (fm8Var.v2 > 0 && l.longValue() > fm8Var.v2 - 1400) {
                            l = 0L;
                        }
                        fm8Var.I0(l.longValue(), true);
                        fm8Var.x3 = false;
                        an.i3(runnable, 400L);
                        if (bool.booleanValue()) {
                            fm8Var.W0(false);
                            break;
                        }
                    } else {
                        ((xub) fm8Var.u1).g(false);
                        fm8Var.setActive(true);
                        fm8Var.x3 = false;
                        fm8Var.M0 = new sx2(runnable, (byte) 4);
                        if (bool.booleanValue()) {
                            fm8Var.W0(false);
                        }
                        an.i3(runnable, 400L);
                        break;
                    }
                } else {
                    e eVar2 = gvbVar.f;
                    if (eVar2 != null && (parentLayout = eVar2.getParentLayout()) != null) {
                        List fragmentStack = parentLayout.getFragmentStack();
                        ArrayList arrayList = new ArrayList();
                        for (int size = fragmentStack.size() - 1; size >= 0; size--) {
                            e eVar3 = (e) fragmentStack.get(size);
                            if (eVar3 instanceof yp3) {
                                yp3 yp3Var = (yp3) eVar3;
                                yp3Var.n3();
                                no3 no3Var2 = yp3Var.I0;
                                vm3 e = no3Var2 != null ? no3Var2.e(l2.longValue()) : null;
                                for (int i = 0; i < arrayList.size(); i++) {
                                    ((ActionBarLayout) parentLayout).c0((e) arrayList.get(i), false);
                                }
                                vm3Var = e;
                                no3Var = no3Var2;
                                eVar = gvbVar.f;
                                if (eVar != null) {
                                    eVar.clearSheets();
                                }
                                gvbVar.z();
                                fm8Var.x3 = false;
                                if (no3Var != null || !no3Var.k(l2.longValue())) {
                                    nubVar.Y(iub.c(vm3Var));
                                    an.i3(runnable, 400L);
                                    break;
                                } else {
                                    no3Var.f0.add(new cs7(vm3Var, no3Var, l2, nubVar, runnable, (byte) 7));
                                    break;
                                }
                            } else {
                                arrayList.add(eVar3);
                            }
                        }
                    }
                    vm3Var = null;
                    no3Var = null;
                    eVar = gvbVar.f;
                    if (eVar != null) {
                    }
                    gvbVar.z();
                    fm8Var.x3 = false;
                    if (no3Var != null) {
                    }
                    nubVar.Y(iub.c(vm3Var));
                    an.i3(runnable, 400L);
                }
                break;
            default:
                f0b f0bVar = (f0b) obj6;
                q79 q79Var = (q79) obj5;
                ArrayList arrayList2 = (ArrayList) obj;
                int i2 = f0bVar.d;
                wp7.w1(i2).q4((ArrayList) obj2, true);
                wp7.w1(i2).j4((ArrayList) obj3, true);
                pn.g(i2).d((ArrayList) obj4);
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    hh7 hh7Var = (hh7) arrayList2.get(i3);
                    if (hh7Var.J2() && hh7Var.k.reactions != null) {
                        hh7Var.V2 = true;
                    }
                    hh7Var.Y5(f0bVar.x, true);
                    f0bVar.n.add(hh7Var);
                }
                f0bVar.G(true);
                an.i3(q79Var, 540L);
                break;
        }
    }
}
