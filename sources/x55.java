// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x55 implements nic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ x55(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e2  */
    @Override // nic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        ni3 ni3Var;
        hk3 hk3Var;
        e eVar;
        so5 parentLayout;
        byte b = this.a;
        Object obj5 = this.c;
        Object obj6 = this.b;
        switch (b) {
            case 0:
                c cVar = (c) obj6;
                jzc jzcVar = (jzc) obj5;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) obj;
                n65 n65Var = (n65) obj2;
                byte[] bArr = (byte[]) obj3;
                String str = (String) obj4;
                if (sendtransfer != null && n65Var != null && bArr != null) {
                    c.S("prepare disable backup: transfer ready, initing storage with new secret phrase!");
                    k65 k65Var = new k65();
                    k65Var.c = bArr;
                    k65Var.b = n65Var.b();
                    k65Var.a = sendtransfer;
                    cVar.c.q(ygc.h(cVar.a).e(), bArr, n65Var, new uy1(cVar, k65Var, jzcVar));
                    break;
                } else {
                    c.m("prepare disable backup, failed to prepare transfer: ".concat(str == null ? "NULL_ERROR" : str));
                    if (str == null) {
                        str = "NULL_ERROR";
                    }
                    jzcVar.a(null, str);
                    break;
                }
            case 1:
                ob8 ob8Var = (ob8) obj6;
                ohb ohbVar = (ohb) obj5;
                Long l = (Long) obj;
                Runnable runnable = (Runnable) obj2;
                Boolean bool = (Boolean) obj3;
                Long l2 = (Long) obj4;
                hib hibVar = ob8Var.D0;
                if (!bool.booleanValue()) {
                    long currentTimeMillis = System.currentTimeMillis();
                    a40 a40Var = ob8Var.G2;
                    if (a40Var == null || ((gib) a40Var.c) != null) {
                        gib gibVar = (gib) a40Var.c;
                        gibVar.firstFrameRendered = false;
                        a40Var.a = false;
                        gibVar.setOnReadyListener(new z98(runnable, currentTimeMillis, null == true ? 1 : 0));
                        ((yhb) ob8Var.K1).g(false);
                        o79 o79Var = ob8Var.t0;
                        if (o79Var != null) {
                            o79Var.setAnimation(ob8Var.r1.u);
                        }
                        if (ob8Var.L2 > 0 && l.longValue() > ob8Var.L2 - 1400) {
                            l = 0L;
                        }
                        ob8Var.Q0(l.longValue(), true);
                        ob8Var.N3 = false;
                        pl.f3(runnable, 400L);
                        if (bool.booleanValue()) {
                            ob8Var.e1(false);
                            break;
                        }
                    } else {
                        ((yhb) ob8Var.K1).g(false);
                        ob8Var.setActive(true);
                        ob8Var.N3 = false;
                        ob8Var.c1 = new av2(runnable, (byte) 4);
                        if (bool.booleanValue()) {
                            ob8Var.e1(false);
                        }
                        pl.f3(runnable, 400L);
                        break;
                    }
                } else {
                    e eVar2 = hibVar.f;
                    if (eVar2 != null && (parentLayout = eVar2.getParentLayout()) != null) {
                        List fragmentStack = parentLayout.getFragmentStack();
                        ArrayList arrayList = new ArrayList();
                        for (int size = fragmentStack.size() - 1; size >= 0; size--) {
                            e eVar3 = (e) fragmentStack.get(size);
                            if (eVar3 instanceof sl3) {
                                sl3 sl3Var = (sl3) eVar3;
                                sl3Var.g3();
                                hk3 hk3Var2 = sl3Var.F0;
                                ni3 e = hk3Var2 != null ? hk3Var2.e(l2.longValue()) : null;
                                for (int i = 0; i < arrayList.size(); i++) {
                                    ((ActionBarLayout) parentLayout).c0((e) arrayList.get(i), false);
                                }
                                ni3Var = e;
                                hk3Var = hk3Var2;
                                eVar = hibVar.f;
                                if (eVar != null) {
                                    eVar.clearSheets();
                                }
                                hibVar.z();
                                ob8Var.N3 = false;
                                if (hk3Var != null || !hk3Var.k(l2.longValue())) {
                                    ohbVar.Y(jhb.c(ni3Var));
                                    pl.f3(runnable, 400L);
                                    break;
                                } else {
                                    hk3Var.c0.add(new zt7(ni3Var, hk3Var, l2, ohbVar, runnable, (byte) 5));
                                    break;
                                }
                            } else {
                                arrayList.add(eVar3);
                            }
                        }
                    }
                    ni3Var = null;
                    hk3Var = null;
                    eVar = hibVar.f;
                    if (eVar != null) {
                    }
                    hibVar.z();
                    ob8Var.N3 = false;
                    if (hk3Var != null) {
                    }
                    ohbVar.Y(jhb.c(ni3Var));
                    pl.f3(runnable, 400L);
                }
                break;
            default:
                goa goaVar = (goa) obj6;
                q49 q49Var = (q49) obj5;
                ArrayList arrayList2 = (ArrayList) obj;
                int i2 = goaVar.d;
                ah7.s1(i2).k4((ArrayList) obj2, true);
                ah7.s1(i2).d4((ArrayList) obj3, true);
                em.g(i2).d((ArrayList) obj4);
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    u87 u87Var = (u87) arrayList2.get(i3);
                    if (u87Var.A2() && u87Var.k.reactions != null) {
                        u87Var.S2 = true;
                    }
                    u87Var.L5(goaVar.x, true);
                    goaVar.n.add(u87Var);
                }
                goaVar.G(true);
                pl.f3(q49Var, 540L);
                break;
        }
    }
}
