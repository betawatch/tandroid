// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zd5 implements nhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ zd5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e2  */
    @Override // nhe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        wm3 wm3Var;
        oo3 oo3Var;
        e eVar;
        yw5 parentLayout;
        byte b = this.a;
        Object obj5 = this.c;
        Object obj6 = this.b;
        switch (b) {
            case 0:
                c cVar = (c) obj6;
                a0f a0fVar = (a0f) obj5;
                lkd lkdVar = (lkd) obj;
                re5 re5Var = (re5) obj2;
                byte[] bArr = (byte[]) obj3;
                String str = (String) obj4;
                if (lkdVar != null && re5Var != null && bArr != null) {
                    c.V("prepare disable backup: transfer ready, initing storage with new secret phrase!");
                    oe5 oe5Var = new oe5();
                    oe5Var.c = bArr;
                    oe5Var.b = re5Var.b();
                    oe5Var.a = lkdVar;
                    cVar.c.q(mfe.h(cVar.a).e(), bArr, re5Var, new ee5(cVar, oe5Var, a0fVar));
                    break;
                } else {
                    c.o("prepare disable backup, failed to prepare transfer: ".concat(str == null ? "NULL_ERROR" : str));
                    if (str == null) {
                        str = "NULL_ERROR";
                    }
                    a0fVar.a(null, str);
                    break;
                }
            case 1:
                fn8 fn8Var = (fn8) obj6;
                lvb lvbVar = (lvb) obj5;
                Long l = (Long) obj;
                Runnable runnable = (Runnable) obj2;
                Boolean bool = (Boolean) obj3;
                Long l2 = (Long) obj4;
                ewb ewbVar = fn8Var.n0;
                if (!bool.booleanValue()) {
                    long currentTimeMillis = System.currentTimeMillis();
                    s50 s50Var = fn8Var.q2;
                    if (s50Var == null || ((dwb) s50Var.c) != null) {
                        dwb dwbVar = (dwb) s50Var.c;
                        dwbVar.firstFrameRendered = false;
                        s50Var.a = false;
                        dwbVar.setOnReadyListener(new rl8(runnable, currentTimeMillis, null == true ? 1 : 0));
                        ((vvb) fn8Var.u1).g(false);
                        tj9 tj9Var = fn8Var.d0;
                        if (tj9Var != null) {
                            tj9Var.setAnimation(fn8Var.b1.u);
                        }
                        if (fn8Var.v2 > 0 && l.longValue() > fn8Var.v2 - 1400) {
                            l = 0L;
                        }
                        fn8Var.I0(l.longValue(), true);
                        fn8Var.x3 = false;
                        an.i3(runnable, 400L);
                        if (bool.booleanValue()) {
                            fn8Var.W0(false);
                            break;
                        }
                    } else {
                        ((vvb) fn8Var.u1).g(false);
                        fn8Var.setActive(true);
                        fn8Var.x3 = false;
                        fn8Var.M0 = new tx2(runnable, (byte) 4);
                        if (bool.booleanValue()) {
                            fn8Var.W0(false);
                        }
                        an.i3(runnable, 400L);
                        break;
                    }
                } else {
                    e eVar2 = ewbVar.f;
                    if (eVar2 != null && (parentLayout = eVar2.getParentLayout()) != null) {
                        List fragmentStack = parentLayout.getFragmentStack();
                        ArrayList arrayList = new ArrayList();
                        for (int size = fragmentStack.size() - 1; size >= 0; size--) {
                            e eVar3 = (e) fragmentStack.get(size);
                            if (eVar3 instanceof zp3) {
                                zp3 zp3Var = (zp3) eVar3;
                                zp3Var.n3();
                                oo3 oo3Var2 = zp3Var.I0;
                                wm3 e = oo3Var2 != null ? oo3Var2.e(l2.longValue()) : null;
                                for (int i = 0; i < arrayList.size(); i++) {
                                    ((ActionBarLayout) parentLayout).c0((e) arrayList.get(i), false);
                                }
                                wm3Var = e;
                                oo3Var = oo3Var2;
                                eVar = ewbVar.f;
                                if (eVar != null) {
                                    eVar.clearSheets();
                                }
                                ewbVar.z();
                                fn8Var.x3 = false;
                                if (oo3Var != null || !oo3Var.k(l2.longValue())) {
                                    lvbVar.Y(hvb.c(wm3Var));
                                    an.i3(runnable, 400L);
                                    break;
                                } else {
                                    oo3Var.f0.add(new qs7(wm3Var, oo3Var, l2, lvbVar, runnable, (byte) 7));
                                    break;
                                }
                            } else {
                                arrayList.add(eVar3);
                            }
                        }
                    }
                    wm3Var = null;
                    oo3Var = null;
                    eVar = ewbVar.f;
                    if (eVar != null) {
                    }
                    ewbVar.z();
                    fn8Var.x3 = false;
                    if (oo3Var != null) {
                    }
                    lvbVar.Y(hvb.c(wm3Var));
                    an.i3(runnable, 400L);
                }
                break;
            default:
                e1b e1bVar = (e1b) obj6;
                p89 p89Var = (p89) obj5;
                ArrayList arrayList2 = (ArrayList) obj;
                int i2 = e1bVar.d;
                kq7.w1(i2).q4((ArrayList) obj2, true);
                kq7.w1(i2).j4((ArrayList) obj3, true);
                pn.g(i2).d((ArrayList) obj4);
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    vh7 vh7Var = (vh7) arrayList2.get(i3);
                    if (vh7Var.J2() && vh7Var.k.reactions != null) {
                        vh7Var.V2 = true;
                    }
                    vh7Var.Y5(e1bVar.x, true);
                    e1bVar.n.add(vh7Var);
                }
                e1bVar.G(true);
                an.i3(p89Var, 540L);
                break;
        }
    }
}
