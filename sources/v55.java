// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v55 implements mic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ v55(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e2  */
    @Override // mic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        mi3 mi3Var;
        gk3 gk3Var;
        e eVar;
        qo5 parentLayout;
        byte b = this.a;
        Object obj5 = this.c;
        Object obj6 = this.b;
        switch (b) {
            case 0:
                c cVar = (c) obj6;
                izc izcVar = (izc) obj5;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) obj;
                l65 l65Var = (l65) obj2;
                byte[] bArr = (byte[]) obj3;
                String str = (String) obj4;
                if (sendtransfer != null && l65Var != null && bArr != null) {
                    c.S("prepare disable backup: transfer ready, initing storage with new secret phrase!");
                    i65 i65Var = new i65();
                    i65Var.c = bArr;
                    i65Var.b = l65Var.b();
                    i65Var.a = sendtransfer;
                    cVar.c.q(xgc.h(cVar.a).e(), bArr, l65Var, new ty1(cVar, i65Var, izcVar));
                    break;
                } else {
                    c.m("prepare disable backup, failed to prepare transfer: ".concat(str == null ? "NULL_ERROR" : str));
                    if (str == null) {
                        str = "NULL_ERROR";
                    }
                    izcVar.a(null, str);
                    break;
                }
            case 1:
                nb8 nb8Var = (nb8) obj6;
                nhb nhbVar = (nhb) obj5;
                Long l = (Long) obj;
                Runnable runnable = (Runnable) obj2;
                Boolean bool = (Boolean) obj3;
                Long l2 = (Long) obj4;
                gib gibVar = nb8Var.D0;
                if (!bool.booleanValue()) {
                    long currentTimeMillis = System.currentTimeMillis();
                    z30 z30Var = nb8Var.G2;
                    if (z30Var == null || ((fib) z30Var.c) != null) {
                        fib fibVar = (fib) z30Var.c;
                        fibVar.firstFrameRendered = false;
                        z30Var.a = false;
                        fibVar.setOnReadyListener(new y98(runnable, currentTimeMillis, null == true ? 1 : 0));
                        ((xhb) nb8Var.K1).g(false);
                        n79 n79Var = nb8Var.t0;
                        if (n79Var != null) {
                            n79Var.setAnimation(nb8Var.r1.u);
                        }
                        if (nb8Var.L2 > 0 && l.longValue() > nb8Var.L2 - 1400) {
                            l = 0L;
                        }
                        nb8Var.Q0(l.longValue(), true);
                        nb8Var.N3 = false;
                        ol.e3(runnable, 400L);
                        if (bool.booleanValue()) {
                            nb8Var.e1(false);
                            break;
                        }
                    } else {
                        ((xhb) nb8Var.K1).g(false);
                        nb8Var.setActive(true);
                        nb8Var.N3 = false;
                        nb8Var.c1 = new zu2(runnable, (byte) 4);
                        if (bool.booleanValue()) {
                            nb8Var.e1(false);
                        }
                        ol.e3(runnable, 400L);
                        break;
                    }
                } else {
                    e eVar2 = gibVar.f;
                    if (eVar2 != null && (parentLayout = eVar2.getParentLayout()) != null) {
                        List fragmentStack = parentLayout.getFragmentStack();
                        ArrayList arrayList = new ArrayList();
                        for (int size = fragmentStack.size() - 1; size >= 0; size--) {
                            e eVar3 = (e) fragmentStack.get(size);
                            if (eVar3 instanceof rl3) {
                                rl3 rl3Var = (rl3) eVar3;
                                rl3Var.g3();
                                gk3 gk3Var2 = rl3Var.F0;
                                mi3 e = gk3Var2 != null ? gk3Var2.e(l2.longValue()) : null;
                                for (int i = 0; i < arrayList.size(); i++) {
                                    ((ActionBarLayout) parentLayout).c0((e) arrayList.get(i), false);
                                }
                                mi3Var = e;
                                gk3Var = gk3Var2;
                                eVar = gibVar.f;
                                if (eVar != null) {
                                    eVar.clearSheets();
                                }
                                gibVar.z();
                                nb8Var.N3 = false;
                                if (gk3Var != null || !gk3Var.k(l2.longValue())) {
                                    nhbVar.Y(ihb.c(mi3Var));
                                    ol.e3(runnable, 400L);
                                    break;
                                } else {
                                    gk3Var.c0.add(new yt7(mi3Var, gk3Var, l2, nhbVar, runnable, (byte) 5));
                                    break;
                                }
                            } else {
                                arrayList.add(eVar3);
                            }
                        }
                    }
                    mi3Var = null;
                    gk3Var = null;
                    eVar = gibVar.f;
                    if (eVar != null) {
                    }
                    gibVar.z();
                    nb8Var.N3 = false;
                    if (gk3Var != null) {
                    }
                    nhbVar.Y(ihb.c(mi3Var));
                    ol.e3(runnable, 400L);
                }
                break;
            default:
                foa foaVar = (foa) obj6;
                p49 p49Var = (p49) obj5;
                ArrayList arrayList2 = (ArrayList) obj;
                int i2 = foaVar.d;
                yg7.s1(i2).i4((ArrayList) obj2, true);
                yg7.s1(i2).b4((ArrayList) obj3, true);
                dm.g(i2).d((ArrayList) obj4);
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    s87 s87Var = (s87) arrayList2.get(i3);
                    if (s87Var.z2() && s87Var.k.reactions != null) {
                        s87Var.S2 = true;
                    }
                    s87Var.K5(foaVar.x, true);
                    foaVar.n.add(s87Var);
                }
                foaVar.G(true);
                ol.e3(p49Var, 540L);
                break;
        }
    }
}
