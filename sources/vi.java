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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class vi implements te, wz8, uj0 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ vi(vj0 vj0Var, Activity activity, l5 l5Var, r5c r5cVar, List list, vsg vsgVar) {
        this.a = (byte) 1;
        this.c = vj0Var;
        this.d = activity;
        this.b = l5Var;
        this.e = r5cVar;
        this.f = list;
        this.h = vsgVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0045, code lost:
    
        continue;
     */
    @Override // wz8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(yj0 yj0Var, List list) {
        vj0 vj0Var = (vj0) this.c;
        Activity activity = (Activity) this.d;
        l5 l5Var = (l5) this.b;
        r5c r5cVar = (r5c) this.e;
        List list2 = (List) this.f;
        vsg vsgVar = (vsg) this.h;
        if (yj0Var.a != 0) {
            StringBuilder sb = new StringBuilder("BillingController.launchBillingFlow, checked consumables: ");
            sb.append(yj0Var.a);
            sb.append(" ");
            s98.q(yj0Var.c, sb);
            vj0Var.l(activity, l5Var, r5cVar, list2, vsgVar, false);
            return;
        }
        xc4.b("BillingController.launchBillingFlow, checked consumables: OK");
        h97 h97Var = new h97((Object) vj0Var, (Object) activity, (Object) l5Var, (Object) r5cVar, (Object) list2, (Object) vsgVar, (byte) 2);
        AtomicInteger atomicInteger = new AtomicInteger(0);
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Purchase purchase = (Purchase) it.next();
            if (purchase.c.optBoolean("acknowledged", true)) {
                Iterator it2 = list2.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        String str = ((wj0) it2.next()).a.c;
                        if (purchase.c().contains(str)) {
                            atomicInteger.incrementAndGet();
                            xc4.b("BillingController.launchBillingFlow, consuming " + purchase.b());
                            nj0 nj0Var = vj0Var.d;
                            String b = purchase.b();
                            if (b == null) {
                                ld6.l("Purchase token must be set");
                                return;
                            } else {
                                at2 at2Var = new at2();
                                at2Var.a = b;
                                nj0Var.a(at2Var, new ti(purchase, arrayList, str, atomicInteger, h97Var));
                            }
                        }
                    }
                }
            } else {
                atomicInteger.incrementAndGet();
                g1 a = yj0.a();
                a.a = 0;
                vj0Var.m(a.a(), Collections.singletonList(purchase), new ar6((Object) arrayList, (Object) atomicInteger, (Object) h97Var, (byte) 17));
            }
        }
        if (atomicInteger.get() == 0) {
            h97Var.run();
        }
    }

    @Override // uj0
    public final void d(yj0 yj0Var, List list) {
        byte b = this.a;
        Object obj = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        Object obj5 = this.b;
        Object obj6 = this.c;
        switch (b) {
            case 2:
                v5c v5cVar = (v5c) obj6;
                v5cVar.currency = ((wq8) list.get(0)).a().c;
                v5cVar.amount = (long) (Math.pow(10.0d, vj0.h().g(((zoc) obj5).currency)) * (r0.b / 1000000.0d));
                xge xgeVar = new xge();
                xgeVar.purpose = v5cVar;
                ((ConnectionsManager) obj4).sendRequest(xgeVar, new yo0(obj3, (Object) list, (Object) yj0Var, obj2, obj, (Object) v5cVar, (byte) 0));
                break;
            default:
                u5c u5cVar = (u5c) obj6;
                u5cVar.currency = ((wq8) list.get(0)).a().c;
                u5cVar.amount = (long) (Math.pow(10.0d, vj0.h().g(((zoc) obj5).currency)) * (r0.b / 1000000.0d));
                xge xgeVar2 = new xge();
                xgeVar2.purpose = u5cVar;
                ((ConnectionsManager) obj4).sendRequest(xgeVar2, new yo0(obj3, (Object) list, (Object) yj0Var, obj2, obj, (Object) u5cVar, (byte) 1));
                break;
        }
    }

    @Override // te
    public final void r(bf bfVar, int i) {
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
                w8d w8dVar = (w8d) obj6;
                l5 l5Var = (l5) obj5;
                ku1 ku1Var = (ku1) obj4;
                jlb jlbVar = (jlb) obj3;
                n57 n57Var = (n57) obj2;
                gg2[] gg2VarArr = (gg2[]) obj;
                if (w8dVar != null) {
                    hg7 c0 = hg7.c0(l5Var.a);
                    c0.a.b(new ke7(c0, ku1Var.a(), w8dVar.id, (byte) 3));
                } else {
                    hg7 c02 = hg7.c0(l5Var.a);
                    c02.a.b(new ke7(c02, ku1Var.a(), -jlbVar.id, (byte) 3));
                }
                d5e d5eVar = new d5e();
                d5eVar.msg_id = n57Var.j1();
                d5eVar.delete_message = true;
                d5eVar.delete_history = true;
                if (gg2VarArr[0].b()) {
                    d5eVar.report_spam = true;
                    if (ku1Var.getParentActivity() != null) {
                        ku1Var.o6();
                        UndoView undoView = ku1Var.R3;
                        if (undoView != null) {
                            undoView.j(74, 0L, null);
                        }
                    }
                }
                ConnectionsManager.getInstance(l5Var.a).sendRequest(d5eVar, new jg(l5Var, b2));
                break;
            default:
                kn5 kn5Var = (kn5) obj6;
                i48 i48Var = (i48) kn5Var.b;
                i48Var.c0[0].setText((String) obj5);
                i48Var.c0[1].setText((String) obj4);
                i48Var.c0[2].setText((String) obj3);
                i48Var.Y1(true, true);
                kn5Var.c((xp7) obj2, (u38) obj);
                break;
        }
    }

    public /* synthetic */ vi(w8d w8dVar, l5 l5Var, ku1 ku1Var, jlb jlbVar, n57 n57Var, gg2[] gg2VarArr, ave aveVar) {
        this.a = (byte) 0;
        this.c = w8dVar;
        this.b = l5Var;
        this.d = ku1Var;
        this.e = jlbVar;
        this.f = n57Var;
        this.h = gg2VarArr;
    }

    public /* synthetic */ vi(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }
}
