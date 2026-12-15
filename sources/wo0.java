// default package

import android.app.Activity;
import android.text.TextUtils;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.UserInfoActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wo0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ wo0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, byte b) {
        this.a = b;
        this.b = obj;
        this.h = obj2;
        this.c = obj3;
        this.d = obj4;
        this.e = obj5;
        this.n = obj6;
        this.f = obj7;
        this.r = obj8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        String str;
        byte b = this.a;
        byte b2 = 3;
        byte b3 = 2;
        byte b4 = 7;
        char c = 1;
        char c2 = 1;
        char c3 = 1;
        char c4 = 1;
        boolean z = false;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        Object obj = this.r;
        Object obj2 = this.f;
        Object obj3 = this.n;
        Object obj4 = this.e;
        Object obj5 = this.d;
        Object obj6 = this.c;
        Object obj7 = this.b;
        Object obj8 = this.h;
        switch (b) {
            case 0:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj7;
                cp0 cp0Var = (cp0) obj8;
                TLObject tLObject = (TLObject) obj6;
                List list = (List) obj5;
                qj0 qj0Var = (qj0) obj4;
                cp0 cp0Var2 = (cp0) obj3;
                e eVar = (e) obj2;
                TLRPC.TL_inputStorePaymentPremiumGiveaway tL_inputStorePaymentPremiumGiveaway = (TLRPC.TL_inputStorePaymentPremiumGiveaway) obj;
                if (tL_error == null) {
                    if (tLObject != null) {
                        mj0.h().c(((sx8) list.get(0)).c, new ld0(qj0Var, cp0Var2, b3));
                        mj0.h().h = new no0(cp0Var, c == true ? 1 : 0);
                        mj0 h = mj0.h();
                        Activity parentActivity = eVar.getParentActivity();
                        k5 a = k5.a(glc.t0);
                        v37 v37Var = new v37(b4, (boolean) (objArr == true ? 1 : 0));
                        v37Var.T((sx8) list.get(0));
                        h.k(parentActivity, a, tL_inputStorePaymentPremiumGiveaway, Collections.singletonList(v37Var.h()));
                        break;
                    }
                } else {
                    cp0Var.a(tL_error);
                    break;
                }
                break;
            case 1:
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj7;
                zmc zmcVar = (zmc) obj8;
                TLObject tLObject2 = (TLObject) obj6;
                List list2 = (List) obj5;
                qj0 qj0Var2 = (qj0) obj4;
                zmc zmcVar2 = (zmc) obj3;
                e eVar2 = (e) obj2;
                TLRPC.TL_inputStorePaymentPremiumGiftCode tL_inputStorePaymentPremiumGiftCode = (TLRPC.TL_inputStorePaymentPremiumGiftCode) obj;
                if (tL_error2 == null) {
                    if (tLObject2 != null) {
                        mj0.h().c(((sx8) list2.get(0)).c, new ld0(qj0Var2, zmcVar2, c2 == true ? 1 : 0));
                        mj0.h().h = new so0(zmcVar, b3);
                        mj0 h2 = mj0.h();
                        Activity parentActivity2 = eVar2.getParentActivity();
                        k5 a2 = k5.a(glc.t0);
                        v37 v37Var2 = new v37(b4, (boolean) (objArr2 == true ? 1 : 0));
                        v37Var2.T((sx8) list2.get(0));
                        h2.k(parentActivity2, a2, tL_inputStorePaymentPremiumGiftCode, Collections.singletonList(v37Var2.h()));
                        break;
                    }
                } else {
                    zmcVar.a(tL_error2);
                    break;
                }
                break;
            case 2:
                String[] strArr = (String[]) obj7;
                HorizontalScrollView horizontalScrollView = (HorizontalScrollView) obj8;
                o61 o61Var = (o61) obj6;
                boolean[] zArr = (boolean[]) obj5;
                c cVar = (c) obj4;
                ImageView imageView = (ImageView) obj3;
                ayb aybVar = (ayb) obj2;
                int[] iArr = (int[]) obj;
                if (!TextUtils.isEmpty(strArr[0].trim())) {
                    boolean z2 = zArr[0];
                    String str2 = strArr[0];
                    cVar.a(str2, new f92(str2, strArr, imageView, aybVar, z2, iArr, o61Var, horizontalScrollView, zArr));
                    break;
                } else {
                    horizontalScrollView.setVisibility(8);
                    o61Var.setEnabled(false);
                    break;
                }
            case 3:
                fb5 fb5Var = (fb5) obj7;
                ab5 ab5Var = (ab5) obj8;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj6;
                String str3 = (String) obj5;
                byte[] bArr = (byte[]) obj4;
                String str4 = ((cb5) obj3).a;
                m85 m85Var = (m85) obj2;
                z85 z85Var = (z85) obj;
                if (!fb5Var.c(ab5Var, tonconnectsession, str3, bArr) || ((str = ab5Var.e.client_id) != null && !str4.equalsIgnoreCase(str))) {
                    m85Var.a("Wallet or TON Connect session changed. Open the request again.");
                    break;
                } else {
                    TL_wallet.tonConnectRegisterKey tonconnectregisterkey = new TL_wallet.tonConnectRegisterKey();
                    tonconnectregisterkey.session_id = tonconnectsession.id;
                    tonconnectregisterkey.client_id = str4;
                    fb5Var.f.sendRequestTyped(tonconnectregisterkey, new tc(objArr3 == true ? 1 : 0), new ea5(fb5Var, m85Var, z85Var, tonconnectsession, str3, bArr, ab5Var));
                    break;
                }
                break;
            case 4:
                fb5 fb5Var2 = (fb5) obj7;
                z85 z85Var2 = (z85) obj8;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj6;
                String str5 = (String) obj5;
                byte[] bArr2 = (byte[]) obj4;
                ab5 ab5Var2 = (ab5) obj3;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) obj2;
                m85 m85Var2 = (m85) obj;
                fb5Var2.getClass();
                try {
                    bm.f3(new fh7((Object) fb5Var2, (Object) ab5Var2, (Object) tonconnectsession2, (Object) str5, (Object) bArr2, (Object) fb5.r(z85Var2, tonconnectsession2, str5, bArr2, ab5Var2.a, ab5Var2.b, ab5Var2.d, tonconnectchallenge, fb5Var2.f.getCurrentTime()), (Object) m85Var2, (byte) 9));
                    break;
                } catch (Exception e) {
                    bm.f3(new da5(m85Var2, fb5.h("prepare connect challenge", e), c3 == true ? 1 : 0));
                    return;
                }
            case 5:
                fb5 fb5Var3 = (fb5) obj7;
                z85 z85Var3 = (z85) obj8;
                TL_wallet.tonConnectSession tonconnectsession3 = (TL_wallet.tonConnectSession) obj6;
                String str6 = (String) obj5;
                byte[] bArr3 = (byte[]) obj4;
                JSONArray jSONArray = (JSONArray) obj3;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) obj2;
                xg2 xg2Var = (xg2) obj;
                fb5Var3.getClass();
                try {
                    bm.f3(new ca5(fb5Var3, str6, bArr3, tonconnectsession3, fb5.s(z85Var3, tonconnectsession3, str6, bArr3, jSONArray, tL_urlAuthResultRequest.domain, null, null, fb5Var3.f.getCurrentTime()), xg2Var, z85Var3, jSONArray, tL_urlAuthResultRequest));
                    break;
                } catch (Exception e2) {
                    xg2Var.a(null, fb5.h("prepare OAuth identity", e2));
                    return;
                }
            case 6:
                String str7 = (String) obj5;
                fb5 fb5Var4 = ((c) obj8).g;
                pc6 pc6Var = new pc6((vc6) obj7, (String) obj, c4 == true ? 1 : 0);
                fb5Var4.getClass();
                TL_wallet.tonConnectCreateSession tonconnectcreatesession = new TL_wallet.tonConnectCreateSession();
                tonconnectcreatesession.dapp_client_id = (String) obj6;
                tonconnectcreatesession.manifest_url = str7;
                fb5Var4.f.sendRequestTyped(tonconnectcreatesession, new tc(objArr4 == true ? 1 : 0), new fa5((Object) fb5Var4, (Object) pc6Var, obj4, (Object) str7, obj3, obj2, (byte) 0));
                break;
            case 7:
                qx7 notificationsController = ((am7) obj7).getNotificationsController();
                Collection values = ((HashMap) obj).values();
                notificationsController.getMessagesController().k4((ArrayList) obj4, true);
                notificationsController.getMessagesController().d4((ArrayList) obj3, true);
                notificationsController.getMessagesController().h4((ArrayList) obj2);
                qx7.l0.b(new m25((Object) notificationsController, obj6, obj8, obj5, (Object) values, (byte) 29));
                break;
            case 8:
                cu7 cu7Var = (cu7) obj8;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj7;
                TLObject tLObject3 = (TLObject) obj6;
                TLObject tLObject4 = (TLObject) obj5;
                xn1 xn1Var = (xn1) obj4;
                String str8 = (String) obj3;
                ConnectionsManager connectionsManager = (ConnectionsManager) obj2;
                hu1 hu1Var = (hu1) obj;
                cu7Var.getClass();
                boolean z3 = tL_error3 != null && "USERNAME_PURCHASE_AVAILABLE".equals(tL_error3.text);
                if (tLObject3 == null && (tL_error3 != null || !(tLObject4 instanceof TLRPC.TL_boolTrue))) {
                    TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                    tL_contacts_resolveUsername.username = str8;
                    hu1Var.b = new rv2(connectionsManager, connectionsManager.sendRequest(tL_contacts_resolveUsername, new ik1((Object) cu7Var, (Object) xn1Var, z3, (byte) 12)), (byte) 3);
                    hu1Var.d();
                    break;
                } else {
                    xn1Var.a(tLObject3, Boolean.valueOf(z3));
                    break;
                }
            case 9:
                TLObject tLObject5 = (TLObject) obj6;
                sx8 sx8Var = (sx8) obj8;
                qj0 qj0Var3 = (qj0) obj4;
                zz4 zz4Var = (zz4) obj3;
                Activity activity = (Activity) obj2;
                TLRPC.TL_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift = (TLRPC.TL_inputStorePaymentStarsGift) obj;
                List list3 = (List) obj5;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj7;
                if (!(tLObject5 instanceof TLRPC.TL_boolTrue)) {
                    boolean z4 = tLObject5 instanceof TLRPC.TL_boolFalse;
                    Boolean bool = Boolean.FALSE;
                    if (!z4) {
                        zz4Var.a(bool, tL_error4 != null ? tL_error4.text : "SERVER_ERROR");
                        break;
                    } else {
                        zz4Var.a(bool, "PURCHASE_FORBIDDEN");
                        break;
                    }
                } else {
                    mj0.h().c(sx8Var.c, new ld0(qj0Var3, zz4Var, (byte) 4));
                    mj0.h().h = new t5b(zz4Var, b3);
                    mj0 h3 = mj0.h();
                    k5 a3 = k5.a(glc.t0);
                    v37 v37Var3 = new v37(b4, (boolean) (objArr5 == true ? 1 : 0));
                    v37Var3.T((sx8) list3.get(0));
                    h3.k(activity, a3, tL_inputStorePaymentStarsGift, Collections.singletonList(v37Var3.h()));
                    break;
                }
            case 10:
                TLObject tLObject6 = (TLObject) obj6;
                sx8 sx8Var2 = (sx8) obj8;
                qj0 qj0Var4 = (qj0) obj4;
                xg2 xg2Var2 = (xg2) obj3;
                Activity activity2 = (Activity) obj2;
                TLRPC.TL_inputStorePaymentStarsGiveaway tL_inputStorePaymentStarsGiveaway = (TLRPC.TL_inputStorePaymentStarsGiveaway) obj;
                List list4 = (List) obj5;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj7;
                if (!(tLObject6 instanceof TLRPC.TL_boolTrue)) {
                    boolean z5 = tLObject6 instanceof TLRPC.TL_boolFalse;
                    Boolean bool2 = Boolean.FALSE;
                    if (!z5) {
                        xg2Var2.a(bool2, tL_error5 != null ? tL_error5.text : "SERVER_ERROR");
                        break;
                    } else {
                        xg2Var2.a(bool2, "PURCHASE_FORBIDDEN");
                        break;
                    }
                } else {
                    mj0.h().c(sx8Var2.c, new ld0(qj0Var4, xg2Var2, (byte) 5));
                    mj0.h().h = new y5b(xg2Var2, b2);
                    mj0 h4 = mj0.h();
                    k5 a4 = k5.a(glc.t0);
                    v37 v37Var4 = new v37(b4, z);
                    v37Var4.T((sx8) list4.get(0));
                    h4.k(activity2, a4, tL_inputStorePaymentStarsGiveaway, Collections.singletonList(v37Var4.h()));
                    break;
                }
            default:
                ((UserInfoActivity) obj8).h0((TLRPC.TL_error) obj7, (TLObject) obj6, (TL_account.TL_birthday) obj5, (TLRPC.UserFull) obj4, (TLObject) obj3, (int[]) obj2, (ArrayList) obj);
                break;
        }
    }

    public /* synthetic */ wo0(Object obj, TLRPC.TL_error tL_error, TLObject tLObject, TLObject tLObject2, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.h = obj;
        this.b = tL_error;
        this.c = tLObject;
        this.d = tLObject2;
        this.e = obj2;
        this.n = obj3;
        this.f = obj4;
        this.r = obj5;
    }

    public /* synthetic */ wo0(TLObject tLObject, sx8 sx8Var, qj0 qj0Var, smc smcVar, Activity activity, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.c = tLObject;
        this.h = sx8Var;
        this.e = qj0Var;
        this.n = smcVar;
        this.f = activity;
        this.r = inputStorePaymentPurpose;
        this.d = list;
        this.b = tL_error;
    }
}
