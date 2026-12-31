// default package

import android.app.Activity;
import com.android.billingclient.api.Purchase;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class wi implements te, f39, vj0 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ wi(wj0 wj0Var, Activity activity, l5 l5Var, h7c h7cVar, List list, ctg ctgVar) {
        this.a = (byte) 1;
        this.c = wj0Var;
        this.d = activity;
        this.b = l5Var;
        this.e = h7cVar;
        this.f = list;
        this.h = ctgVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0045, code lost:
    
        continue;
     */
    @Override // f39
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(zj0 zj0Var, List list) {
        wj0 wj0Var = (wj0) this.c;
        Activity activity = (Activity) this.d;
        l5 l5Var = (l5) this.b;
        h7c h7cVar = (h7c) this.e;
        List list2 = (List) this.f;
        ctg ctgVar = (ctg) this.h;
        if (zj0Var.a != 0) {
            StringBuilder sb = new StringBuilder("BillingController.launchBillingFlow, checked consumables: ");
            sb.append(zj0Var.a);
            sb.append(" ");
            dd8.q(zj0Var.c, sb);
            wj0Var.l(activity, l5Var, h7cVar, list2, ctgVar, false);
            return;
        }
        qe4.b("BillingController.launchBillingFlow, checked consumables: OK");
        vb7 vb7Var = new vb7((Object) wj0Var, (Object) activity, (Object) l5Var, (Object) h7cVar, (Object) list2, (Object) ctgVar, (byte) 2);
        AtomicInteger atomicInteger = new AtomicInteger(0);
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Purchase purchase = (Purchase) it.next();
            if (purchase.c.optBoolean("acknowledged", true)) {
                Iterator it2 = list2.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        String str = ((xj0) it2.next()).a.c;
                        if (purchase.c().contains(str)) {
                            atomicInteger.incrementAndGet();
                            qe4.b("BillingController.launchBillingFlow, consuming " + purchase.b());
                            oj0 oj0Var = wj0Var.d;
                            String b = purchase.b();
                            if (b == null) {
                                qf6.j("Purchase token must be set");
                                return;
                            } else {
                                xt2 xt2Var = new xt2();
                                xt2Var.b = b;
                                oj0Var.a(xt2Var, new si(purchase, arrayList, str, atomicInteger, vb7Var));
                            }
                        }
                    }
                }
            } else {
                atomicInteger.incrementAndGet();
                g1 a = zj0.a();
                a.a = 0;
                wj0Var.m(a.a(), Collections.singletonList(purchase), new ft6((Object) arrayList, (Object) atomicInteger, (Object) vb7Var, (byte) 17));
            }
        }
        if (atomicInteger.get() == 0) {
            vb7Var.run();
        }
    }

    @Override // vj0
    public final void d(zj0 zj0Var, List list) {
        byte b = this.a;
        Object obj = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        Object obj5 = this.b;
        Object obj6 = this.c;
        switch (b) {
            case 2:
                l7c l7cVar = (l7c) obj6;
                l7cVar.currency = ((zt8) list.get(0)).a().c;
                l7cVar.amount = (long) (Math.pow(10.0d, wj0.h().g(((qpc) obj5).currency)) * (r0.b / 1000000.0d));
                pge pgeVar = new pge();
                pgeVar.purpose = l7cVar;
                ((ConnectionsManager) obj4).sendRequest(pgeVar, new bp0(obj3, (Object) list, (Object) zj0Var, obj2, obj, (Object) l7cVar, (byte) 0));
                break;
            default:
                k7c k7cVar = (k7c) obj6;
                k7cVar.currency = ((zt8) list.get(0)).a().c;
                k7cVar.amount = (long) (Math.pow(10.0d, wj0.h().g(((qpc) obj5).currency)) * (r0.b / 1000000.0d));
                pge pgeVar2 = new pge();
                pgeVar2.purpose = k7cVar;
                ((ConnectionsManager) obj4).sendRequest(pgeVar2, new bp0(obj3, (Object) list, (Object) zj0Var, obj2, obj, (Object) k7cVar, (byte) 1));
                break;
        }
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        Object obj = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        Object obj5 = this.b;
        Object obj6 = this.c;
        byte b2 = 0;
        switch (b) {
            case 0:
                s8d s8dVar = (s8d) obj6;
                l5 l5Var = (l5) obj5;
                wu1 wu1Var = (wu1) obj4;
                iqb iqbVar = (iqb) obj3;
                z77 z77Var = (z77) obj2;
                bh2[] bh2VarArr = (bh2[]) obj;
                if (s8dVar != null) {
                    wi7 c0 = wi7.c0(l5Var.a);
                    c0.a.b(new zg7(c0, wu1Var.a(), s8dVar.id, (byte) 3));
                } else {
                    wi7 c02 = wi7.c0(l5Var.a);
                    c02.a.b(new zg7(c02, wu1Var.a(), -iqbVar.id, (byte) 3));
                }
                y4e y4eVar = new y4e();
                y4eVar.msg_id = z77Var.j1();
                y4eVar.delete_message = true;
                y4eVar.delete_history = true;
                if (bh2VarArr[0].b()) {
                    y4eVar.report_spam = true;
                    if (wu1Var.getParentActivity() != null) {
                        wu1Var.o6();
                        UndoView undoView = wu1Var.R3;
                        if (undoView != null) {
                            undoView.j(74, 0L, null);
                        }
                    }
                }
                ConnectionsManager.getInstance(l5Var.a).sendRequest(y4eVar, new hg(l5Var, b2));
                break;
            default:
                uv5 uv5Var = (uv5) obj6;
                x68 x68Var = (x68) uv5Var.b;
                x68Var.c0[0].setText((String) obj5);
                x68Var.c0[1].setText((String) obj4);
                x68Var.c0[2].setText((String) obj3);
                x68Var.Y1(true, true);
                uv5Var.c((sr7) obj2, (nw3) obj);
                break;
        }
    }

    public /* synthetic */ wi(s8d s8dVar, l5 l5Var, wu1 wu1Var, iqb iqbVar, z77 z77Var, bh2[] bh2VarArr, wue wueVar) {
        this.a = (byte) 0;
        this.c = s8dVar;
        this.b = l5Var;
        this.d = wu1Var;
        this.e = iqbVar;
        this.f = z77Var;
        this.h = bh2VarArr;
    }

    public /* synthetic */ wi(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }
}
