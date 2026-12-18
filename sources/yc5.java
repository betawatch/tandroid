// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yc5 implements vvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ yc5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e2  */
    @Override // vvc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        yl3 yl3Var;
        qn3 qn3Var;
        e eVar;
        aw5 parentLayout;
        byte b = this.a;
        Object obj5 = this.c;
        Object obj6 = this.b;
        switch (b) {
            case 0:
                c cVar = (c) obj6;
                eed eedVar = (eed) obj5;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) obj;
                pd5 pd5Var = (pd5) obj2;
                byte[] bArr = (byte[]) obj3;
                String str = (String) obj4;
                if (sendtransfer != null && pd5Var != null && bArr != null) {
                    c.S("prepare disable backup: transfer ready, initing storage with new secret phrase!");
                    md5 md5Var = new md5();
                    md5Var.c = bArr;
                    md5Var.b = pd5Var.b();
                    md5Var.a = sendtransfer;
                    cVar.c.q(ztc.h(cVar.a).e(), bArr, pd5Var, new py1(cVar, md5Var, eedVar));
                    break;
                } else {
                    c.m("prepare disable backup, failed to prepare transfer: ".concat(str == null ? "NULL_ERROR" : str));
                    if (str == null) {
                        str = "NULL_ERROR";
                    }
                    eedVar.a(null, str);
                    break;
                }
            case 1:
                xl8 xl8Var = (xl8) obj6;
                qtb qtbVar = (qtb) obj5;
                Long l = (Long) obj;
                Runnable runnable = (Runnable) obj2;
                Boolean bool = (Boolean) obj3;
                Long l2 = (Long) obj4;
                kub kubVar = xl8Var.n0;
                if (!bool.booleanValue()) {
                    long currentTimeMillis = System.currentTimeMillis();
                    u40 u40Var = xl8Var.q2;
                    if (u40Var == null || ((jub) u40Var.c) != null) {
                        jub jubVar = (jub) u40Var.c;
                        jubVar.firstFrameRendered = false;
                        u40Var.a = false;
                        jubVar.setOnReadyListener(new jk8(runnable, currentTimeMillis, null == true ? 1 : 0));
                        ((bub) xl8Var.u1).g(false);
                        ei9 ei9Var = xl8Var.d0;
                        if (ei9Var != null) {
                            ei9Var.setAnimation(xl8Var.b1.u);
                        }
                        if (xl8Var.v2 > 0 && l.longValue() > xl8Var.v2 - 1400) {
                            l = 0L;
                        }
                        xl8Var.I0(l.longValue(), true);
                        xl8Var.x3 = false;
                        cm.g3(runnable, 400L);
                        if (bool.booleanValue()) {
                            xl8Var.W0(false);
                            break;
                        }
                    } else {
                        ((bub) xl8Var.u1).g(false);
                        xl8Var.setActive(true);
                        xl8Var.x3 = false;
                        xl8Var.M0 = new zw2(runnable, (byte) 4);
                        if (bool.booleanValue()) {
                            xl8Var.W0(false);
                        }
                        cm.g3(runnable, 400L);
                        break;
                    }
                } else {
                    e eVar2 = kubVar.f;
                    if (eVar2 != null && (parentLayout = eVar2.getParentLayout()) != null) {
                        List fragmentStack = parentLayout.getFragmentStack();
                        ArrayList arrayList = new ArrayList();
                        for (int size = fragmentStack.size() - 1; size >= 0; size--) {
                            e eVar3 = (e) fragmentStack.get(size);
                            if (eVar3 instanceof bp3) {
                                bp3 bp3Var = (bp3) eVar3;
                                bp3Var.n3();
                                qn3 qn3Var2 = bp3Var.I0;
                                yl3 e = qn3Var2 != null ? qn3Var2.e(l2.longValue()) : null;
                                for (int i = 0; i < arrayList.size(); i++) {
                                    ((ActionBarLayout) parentLayout).b0((e) arrayList.get(i), false);
                                }
                                yl3Var = e;
                                qn3Var = qn3Var2;
                                eVar = kubVar.f;
                                if (eVar != null) {
                                    eVar.clearSheets();
                                }
                                kubVar.z();
                                xl8Var.x3 = false;
                                if (qn3Var != null || !qn3Var.k(l2.longValue())) {
                                    qtbVar.Y(mtb.c(yl3Var));
                                    cm.g3(runnable, 400L);
                                    break;
                                } else {
                                    qn3Var.f0.add(new uf8((Object) yl3Var, (Object) qn3Var, (Object) l2, (Object) qtbVar, (Object) runnable, (byte) 4));
                                    break;
                                }
                            } else {
                                arrayList.add(eVar3);
                            }
                        }
                    }
                    yl3Var = null;
                    qn3Var = null;
                    eVar = kubVar.f;
                    if (eVar != null) {
                    }
                    kubVar.z();
                    xl8Var.x3 = false;
                    if (qn3Var != null) {
                    }
                    qtbVar.Y(mtb.c(yl3Var));
                    cm.g3(runnable, 400L);
                }
                break;
            default:
                yza yzaVar = (yza) obj6;
                e59 e59Var = (e59) obj5;
                ArrayList arrayList2 = (ArrayList) obj;
                int i2 = yzaVar.d;
                ep7.s1(i2).k4((ArrayList) obj2, true);
                ep7.s1(i2).d4((ArrayList) obj3, true);
                rm.g(i2).d((ArrayList) obj4);
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    ug7 ug7Var = (ug7) arrayList2.get(i3);
                    if (ug7Var.E2() && ug7Var.k.reactions != null) {
                        ug7Var.T2 = true;
                    }
                    ug7Var.R5(yzaVar.x, true);
                    yzaVar.n.add(ug7Var);
                }
                yzaVar.G(true);
                cm.g3(e59Var, 540L);
                break;
        }
    }
}
