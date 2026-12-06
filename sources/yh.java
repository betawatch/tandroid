// default package

import android.app.Activity;
import com.android.billingclient.api.Purchase;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class yh implements td, j59, fj0 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ yh(gj0 gj0Var, Activity activity, k5 k5Var, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, ij0 ij0Var) {
        this.a = (byte) 1;
        this.c = gj0Var;
        this.d = activity;
        this.b = k5Var;
        this.e = inputStorePaymentPurpose;
        this.f = list;
        this.h = ij0Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0045, code lost:
    
        continue;
     */
    @Override // j59
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(kj0 kj0Var, List list) {
        gj0 gj0Var = (gj0) this.c;
        Activity activity = (Activity) this.d;
        k5 k5Var = (k5) this.b;
        TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose = (TLRPC.InputStorePaymentPurpose) this.e;
        List list2 = (List) this.f;
        ij0 ij0Var = (ij0) this.h;
        if (kj0Var.a != 0) {
            StringBuilder sb = new StringBuilder("BillingController.launchBillingFlow, checked consumables: ");
            sb.append(kj0Var.a);
            sb.append(" ");
            to9.s(kj0Var.c, sb);
            gj0Var.l(activity, k5Var, inputStorePaymentPurpose, list2, ij0Var, false);
            return;
        }
        if4.b("BillingController.launchBillingFlow, checked consumables: OK");
        ge7 ge7Var = new ge7((Object) gj0Var, (Object) activity, (Object) k5Var, (Object) inputStorePaymentPurpose, (Object) list2, (Object) ij0Var, (byte) 2);
        AtomicInteger atomicInteger = new AtomicInteger(0);
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Purchase purchase = (Purchase) it.next();
            if (purchase.c.optBoolean("acknowledged", true)) {
                Iterator it2 = list2.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        String str = ((hj0) it2.next()).a.c;
                        if (purchase.c().contains(str)) {
                            atomicInteger.incrementAndGet();
                            if4.b("BillingController.launchBillingFlow, consuming " + purchase.b());
                            yi0 yi0Var = gj0Var.d;
                            String b = purchase.b();
                            if (b == null) {
                                eg6.i("Purchase token must be set");
                                return;
                            } else {
                                mv2 mv2Var = new mv2();
                                mv2Var.a = b;
                                yi0Var.a(mv2Var, new lh(purchase, arrayList, str, atomicInteger, ge7Var));
                            }
                        }
                    }
                }
            } else {
                atomicInteger.incrementAndGet();
                h1 a = kj0.a();
                a.a = 0;
                gj0Var.m(a.a(), Collections.singletonList(purchase), new rw6((Object) arrayList, (Object) atomicInteger, (Object) ge7Var, (byte) 17));
            }
        }
        if (atomicInteger.get() == 0) {
            ge7Var.run();
        }
    }

    @Override // fj0
    public final void g(kj0 kj0Var, List list) {
        byte b = this.a;
        Object obj = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        Object obj5 = this.b;
        Object obj6 = this.c;
        switch (b) {
            case 2:
                TLRPC.TL_inputStorePaymentPremiumGiftCode tL_inputStorePaymentPremiumGiftCode = (TLRPC.TL_inputStorePaymentPremiumGiftCode) obj6;
                tL_inputStorePaymentPremiumGiftCode.currency = ((sv8) list.get(0)).a().c;
                tL_inputStorePaymentPremiumGiftCode.amount = (long) (Math.pow(10.0d, gj0.h().g(((TLRPC.TL_premiumGiftCodeOption) obj5).currency)) * (r0.b / 1000000.0d));
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = new TLRPC.TL_payments_canPurchaseStore();
                tL_payments_canPurchaseStore.purpose = tL_inputStorePaymentPremiumGiftCode;
                ((ConnectionsManager) obj4).sendRequest(tL_payments_canPurchaseStore, new po0(obj3, (Object) list, (Object) kj0Var, obj2, obj, (Object) tL_inputStorePaymentPremiumGiftCode, (byte) 1));
                break;
            default:
                TLRPC.TL_inputStorePaymentPremiumGiveaway tL_inputStorePaymentPremiumGiveaway = (TLRPC.TL_inputStorePaymentPremiumGiveaway) obj6;
                tL_inputStorePaymentPremiumGiveaway.currency = ((sv8) list.get(0)).a().c;
                tL_inputStorePaymentPremiumGiveaway.amount = (long) (Math.pow(10.0d, gj0.h().g(((TLRPC.TL_premiumGiftCodeOption) obj5).currency)) * (r0.b / 1000000.0d));
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore2 = new TLRPC.TL_payments_canPurchaseStore();
                tL_payments_canPurchaseStore2.purpose = tL_inputStorePaymentPremiumGiveaway;
                ((ConnectionsManager) obj4).sendRequest(tL_payments_canPurchaseStore2, new po0(obj3, (Object) list, (Object) kj0Var, obj2, obj, (Object) tL_inputStorePaymentPremiumGiveaway, (byte) 0));
                break;
        }
    }

    @Override // td
    public final void r(wd wdVar, int i) {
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
                TLRPC.User user = (TLRPC.User) obj6;
                k5 k5Var = (k5) obj5;
                gw1 gw1Var = (gw1) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                k97 k97Var = (k97) obj2;
                ni2[] ni2VarArr = (ni2[]) obj;
                if (user != null) {
                    gk7 a0 = gk7.a0(k5Var.a);
                    a0.a.b(new xi7(a0, gw1Var.a(), user.id, (byte) 3));
                } else {
                    gk7 a02 = gk7.a0(k5Var.a);
                    a02.a.b(new xi7(a02, gw1Var.a(), -chat.id, (byte) 3));
                }
                TLRPC.TL_contacts_blockFromReplies tL_contacts_blockFromReplies = new TLRPC.TL_contacts_blockFromReplies();
                tL_contacts_blockFromReplies.msg_id = k97Var.f1();
                tL_contacts_blockFromReplies.delete_message = true;
                tL_contacts_blockFromReplies.delete_history = true;
                if (ni2VarArr[0].b()) {
                    tL_contacts_blockFromReplies.report_spam = true;
                    if (gw1Var.getParentActivity() != null) {
                        gw1Var.i6();
                        UndoView undoView = gw1Var.N3;
                        if (undoView != null) {
                            undoView.j(74, 0L, null);
                        }
                    }
                }
                ConnectionsManager.getInstance(k5Var.a).sendRequest(tL_contacts_blockFromReplies, new nf(k5Var, b2));
                break;
            default:
                c78 c78Var = (c78) obj6;
                r78 r78Var = c78Var.a;
                r78Var.Z[0].setText((String) obj5);
                r78Var.Z[1].setText((String) obj4);
                r78Var.Z[2].setText((String) obj3);
                r78Var.Q1(true, true);
                c78Var.c((k58) obj2, (et4) obj);
                break;
        }
    }

    public /* synthetic */ yh(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }

    public /* synthetic */ yh(TLRPC.User user, k5 k5Var, gw1 gw1Var, TLRPC.Chat chat, k97 k97Var, ni2[] ni2VarArr, nvb nvbVar) {
        this.a = (byte) 0;
        this.c = user;
        this.b = k5Var;
        this.d = gw1Var;
        this.e = chat;
        this.f = k97Var;
        this.h = ni2VarArr;
    }
}
