// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w55 implements nic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ w55(Object obj, Object obj2, byte b) {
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
        mi3 mi3Var;
        gk3 gk3Var;
        e eVar;
        ro5 parentLayout;
        byte b = this.a;
        Object obj5 = this.c;
        Object obj6 = this.b;
        switch (b) {
            case 0:
                c cVar = (c) obj6;
                jzc jzcVar = (jzc) obj5;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) obj;
                m65 m65Var = (m65) obj2;
                byte[] bArr = (byte[]) obj3;
                String str = (String) obj4;
                if (sendtransfer != null && m65Var != null && bArr != null) {
                    c.S("prepare disable backup: transfer ready, initing storage with new secret phrase!");
                    j65 j65Var = new j65();
                    j65Var.c = bArr;
                    j65Var.b = m65Var.b();
                    j65Var.a = sendtransfer;
                    cVar.c.q(ygc.h(cVar.a).e(), bArr, m65Var, new ty1(cVar, j65Var, jzcVar));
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
                    z30 z30Var = ob8Var.G2;
                    if (z30Var == null || ((gib) z30Var.c) != null) {
                        gib gibVar = (gib) z30Var.c;
                        gibVar.firstFrameRendered = false;
                        z30Var.a = false;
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
                        ol.e3(runnable, 400L);
                        if (bool.booleanValue()) {
                            ob8Var.e1(false);
                            break;
                        }
                    } else {
                        ((yhb) ob8Var.K1).g(false);
                        ob8Var.setActive(true);
                        ob8Var.N3 = false;
                        ob8Var.c1 = new zu2(runnable, (byte) 4);
                        if (bool.booleanValue()) {
                            ob8Var.e1(false);
                        }
                        ol.e3(runnable, 400L);
                        break;
                    }
                } else {
                    e eVar2 = hibVar.f;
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
                                eVar = hibVar.f;
                                if (eVar != null) {
                                    eVar.clearSheets();
                                }
                                hibVar.z();
                                ob8Var.N3 = false;
                                if (gk3Var != null || !gk3Var.k(l2.longValue())) {
                                    ohbVar.Y(jhb.c(mi3Var));
                                    ol.e3(runnable, 400L);
                                    break;
                                } else {
                                    gk3Var.c0.add(new zt7(mi3Var, gk3Var, l2, ohbVar, runnable, (byte) 5));
                                    break;
                                }
                            } else {
                                arrayList.add(eVar3);
                            }
                        }
                    }
                    mi3Var = null;
                    gk3Var = null;
                    eVar = hibVar.f;
                    if (eVar != null) {
                    }
                    hibVar.z();
                    ob8Var.N3 = false;
                    if (gk3Var != null) {
                    }
                    ohbVar.Y(jhb.c(mi3Var));
                    ol.e3(runnable, 400L);
                }
                break;
            default:
                goa goaVar = (goa) obj6;
                q49 q49Var = (q49) obj5;
                ArrayList arrayList2 = (ArrayList) obj;
                int i2 = goaVar.d;
                zg7.s1(i2).i4((ArrayList) obj2, true);
                zg7.s1(i2).b4((ArrayList) obj3, true);
                dm.g(i2).d((ArrayList) obj4);
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    t87 t87Var = (t87) arrayList2.get(i3);
                    if (t87Var.z2() && t87Var.k.reactions != null) {
                        t87Var.S2 = true;
                    }
                    t87Var.K5(goaVar.x, true);
                    goaVar.n.add(t87Var);
                }
                goaVar.G(true);
                ol.e3(q49Var, 540L);
                break;
        }
    }
}
