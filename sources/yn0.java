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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yn0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ yn0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, byte b) {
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
                eo0 eo0Var = (eo0) obj8;
                TLObject tLObject = (TLObject) obj6;
                List list = (List) obj5;
                ri0 ri0Var = (ri0) obj4;
                eo0 eo0Var2 = (eo0) obj3;
                e eVar = (e) obj2;
                TLRPC.TL_inputStorePaymentPremiumGiveaway tL_inputStorePaymentPremiumGiveaway = (TLRPC.TL_inputStorePaymentPremiumGiveaway) obj;
                if (tL_error == null) {
                    if (tLObject != null) {
                        ni0.h().c(((pt8) list.get(0)).c, new mc0(ri0Var, eo0Var2, b3));
                        ni0.h().h = new pn0(eo0Var, c == true ? 1 : 0);
                        ni0 h = ni0.h();
                        Activity parentActivity = eVar.getParentActivity();
                        k5 a = k5.a(dgc.t0);
                        t07 t07Var = new t07(b4, (boolean) (objArr == true ? 1 : 0));
                        t07Var.V((pt8) list.get(0));
                        h.k(parentActivity, a, tL_inputStorePaymentPremiumGiveaway, Collections.singletonList(t07Var.u()));
                        break;
                    }
                } else {
                    eo0Var.a(tL_error);
                    break;
                }
                break;
            case 1:
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj7;
                vhc vhcVar = (vhc) obj8;
                TLObject tLObject2 = (TLObject) obj6;
                List list2 = (List) obj5;
                ri0 ri0Var2 = (ri0) obj4;
                vhc vhcVar2 = (vhc) obj3;
                e eVar2 = (e) obj2;
                TLRPC.TL_inputStorePaymentPremiumGiftCode tL_inputStorePaymentPremiumGiftCode = (TLRPC.TL_inputStorePaymentPremiumGiftCode) obj;
                if (tL_error2 == null) {
                    if (tLObject2 != null) {
                        ni0.h().c(((pt8) list2.get(0)).c, new mc0(ri0Var2, vhcVar2, c2 == true ? 1 : 0));
                        ni0.h().h = new un0(vhcVar, b3);
                        ni0 h2 = ni0.h();
                        Activity parentActivity2 = eVar2.getParentActivity();
                        k5 a2 = k5.a(dgc.t0);
                        t07 t07Var2 = new t07(b4, (boolean) (objArr2 == true ? 1 : 0));
                        t07Var2.V((pt8) list2.get(0));
                        h2.k(parentActivity2, a2, tL_inputStorePaymentPremiumGiftCode, Collections.singletonList(t07Var2.u()));
                        break;
                    }
                } else {
                    vhcVar.a(tL_error2);
                    break;
                }
                break;
            case 2:
                String[] strArr = (String[]) obj7;
                HorizontalScrollView horizontalScrollView = (HorizontalScrollView) obj8;
                o51 o51Var = (o51) obj6;
                boolean[] zArr = (boolean[]) obj5;
                c cVar = (c) obj4;
                ImageView imageView = (ImageView) obj3;
                atb atbVar = (atb) obj2;
                int[] iArr = (int[]) obj;
                if (!TextUtils.isEmpty(strArr[0].trim())) {
                    boolean z2 = zArr[0];
                    String str2 = strArr[0];
                    cVar.a(str2, new l82(str2, strArr, imageView, atbVar, z2, iArr, o51Var, horizontalScrollView, zArr));
                    break;
                } else {
                    horizontalScrollView.setVisibility(8);
                    o51Var.setEnabled(false);
                    break;
                }
            case 3:
                x75 x75Var = (x75) obj7;
                s75 s75Var = (s75) obj8;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj6;
                String str3 = (String) obj5;
                byte[] bArr = (byte[]) obj4;
                String str4 = ((u75) obj3).a;
                z55 z55Var = (z55) obj2;
                r55 r55Var = (r55) obj;
                if (!x75Var.c(s75Var, tonconnectsession, str3, bArr) || ((str = s75Var.e.client_id) != null && !str4.equalsIgnoreCase(str))) {
                    z55Var.a("Wallet or TON Connect session changed. Open the request again.");
                    break;
                } else {
                    TL_wallet.tonConnectRegisterKey tonconnectregisterkey = new TL_wallet.tonConnectRegisterKey();
                    tonconnectregisterkey.session_id = tonconnectsession.id;
                    tonconnectregisterkey.client_id = str4;
                    x75Var.f.sendRequestTyped(tonconnectregisterkey, new hc(objArr3 == true ? 1 : 0), new w65(x75Var, z55Var, r55Var, tonconnectsession, str3, bArr, s75Var));
                    break;
                }
                break;
            case 4:
                x75 x75Var2 = (x75) obj7;
                r55 r55Var2 = (r55) obj8;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj6;
                String str5 = (String) obj5;
                byte[] bArr2 = (byte[]) obj4;
                s75 s75Var2 = (s75) obj3;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) obj2;
                z55 z55Var2 = (z55) obj;
                x75Var2.getClass();
                try {
                    gl.d3(new ce7((Object) x75Var2, (Object) s75Var2, (Object) tonconnectsession2, (Object) str5, (Object) bArr2, (Object) x75.r(r55Var2, tonconnectsession2, str5, bArr2, s75Var2.a, s75Var2.b, s75Var2.d, tonconnectchallenge, x75Var2.f.getCurrentTime()), (Object) z55Var2, (byte) 9));
                    break;
                } catch (Exception e) {
                    gl.d3(new v65(z55Var2, x75.h("prepare connect challenge", e), (byte) 1));
                    return;
                }
            case 5:
                x75 x75Var3 = (x75) obj7;
                r55 r55Var3 = (r55) obj8;
                TL_wallet.tonConnectSession tonconnectsession3 = (TL_wallet.tonConnectSession) obj6;
                String str6 = (String) obj5;
                byte[] bArr3 = (byte[]) obj4;
                JSONArray jSONArray = (JSONArray) obj3;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) obj2;
                tf2 tf2Var = (tf2) obj;
                x75Var3.getClass();
                try {
                    gl.d3(new u65(x75Var3, str6, bArr3, tonconnectsession3, x75.s(r55Var3, tonconnectsession3, str6, bArr3, jSONArray, tL_urlAuthResultRequest.domain, null, null, x75Var3.f.getCurrentTime()), tf2Var, r55Var3, jSONArray, tL_urlAuthResultRequest));
                    break;
                } catch (Exception e2) {
                    tf2Var.a(null, x75.h("prepare OAuth identity", e2));
                    return;
                }
            case 6:
                String str7 = (String) obj5;
                x75 x75Var4 = ((c) obj8).g;
                a96 a96Var = new a96((i96) obj7, (String) obj, c3 == true ? 1 : 0);
                x75Var4.getClass();
                TL_wallet.tonConnectCreateSession tonconnectcreatesession = new TL_wallet.tonConnectCreateSession();
                tonconnectcreatesession.dapp_client_id = (String) obj6;
                tonconnectcreatesession.manifest_url = str7;
                x75Var4.f.sendRequestTyped(tonconnectcreatesession, new hc(objArr4 == true ? 1 : 0), new x65((Object) x75Var4, (Object) a96Var, obj4, (Object) str7, obj3, obj2, (byte) 0));
                break;
            case 7:
                pt7 notificationsController = ((vi7) obj7).getNotificationsController();
                Collection values = ((HashMap) obj).values();
                notificationsController.getMessagesController().j4((ArrayList) obj4, true);
                notificationsController.getMessagesController().c4((ArrayList) obj3, true);
                notificationsController.getMessagesController().g4((ArrayList) obj2);
                pt7.l0.c(new jt7(notificationsController, (ArrayList) obj6, (fl6) obj8, (ArrayList) obj5, values));
                break;
            case 8:
                qq7 qq7Var = (qq7) obj8;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj7;
                TLObject tLObject3 = (TLObject) obj6;
                TLObject tLObject4 = (TLObject) obj5;
                dn1 dn1Var = (dn1) obj4;
                String str8 = (String) obj3;
                ConnectionsManager connectionsManager = (ConnectionsManager) obj2;
                pt1 pt1Var = (pt1) obj;
                qq7Var.getClass();
                boolean z3 = tL_error3 != null && "USERNAME_PURCHASE_AVAILABLE".equals(tL_error3.text);
                if (tLObject3 == null && (tL_error3 != null || !(tLObject4 instanceof TLRPC.TL_boolTrue))) {
                    TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                    tL_contacts_resolveUsername.username = str8;
                    pt1Var.b = new du2(connectionsManager, connectionsManager.sendRequest(tL_contacts_resolveUsername, new jj1((Object) qq7Var, (Object) dn1Var, z3, (byte) 10)), (byte) 3);
                    pt1Var.d();
                    break;
                } else {
                    dn1Var.a(tLObject3, Boolean.valueOf(z3));
                    break;
                }
            case 9:
                TLObject tLObject5 = (TLObject) obj6;
                pt8 pt8Var = (pt8) obj8;
                ri0 ri0Var3 = (ri0) obj4;
                wx4 wx4Var = (wx4) obj3;
                Activity activity = (Activity) obj2;
                TLRPC.TL_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift = (TLRPC.TL_inputStorePaymentStarsGift) obj;
                List list3 = (List) obj5;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj7;
                if (!(tLObject5 instanceof TLRPC.TL_boolTrue)) {
                    boolean z4 = tLObject5 instanceof TLRPC.TL_boolFalse;
                    Boolean bool = Boolean.FALSE;
                    if (!z4) {
                        wx4Var.a(bool, tL_error4 != null ? tL_error4.text : "SERVER_ERROR");
                        break;
                    } else {
                        wx4Var.a(bool, "PURCHASE_FORBIDDEN");
                        break;
                    }
                } else {
                    ni0.h().c(pt8Var.c, new mc0(ri0Var3, wx4Var, (byte) 4));
                    ni0.h().h = new x0b(wx4Var, b3);
                    ni0 h3 = ni0.h();
                    k5 a3 = k5.a(dgc.t0);
                    t07 t07Var3 = new t07(b4, (boolean) (objArr5 == true ? 1 : 0));
                    t07Var3.V((pt8) list3.get(0));
                    h3.k(activity, a3, tL_inputStorePaymentStarsGift, Collections.singletonList(t07Var3.u()));
                    break;
                }
            case 10:
                TLObject tLObject6 = (TLObject) obj6;
                pt8 pt8Var2 = (pt8) obj8;
                ri0 ri0Var4 = (ri0) obj4;
                tf2 tf2Var2 = (tf2) obj3;
                Activity activity2 = (Activity) obj2;
                TLRPC.TL_inputStorePaymentStarsGiveaway tL_inputStorePaymentStarsGiveaway = (TLRPC.TL_inputStorePaymentStarsGiveaway) obj;
                List list4 = (List) obj5;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj7;
                if (!(tLObject6 instanceof TLRPC.TL_boolTrue)) {
                    boolean z5 = tLObject6 instanceof TLRPC.TL_boolFalse;
                    Boolean bool2 = Boolean.FALSE;
                    if (!z5) {
                        tf2Var2.a(bool2, tL_error5 != null ? tL_error5.text : "SERVER_ERROR");
                        break;
                    } else {
                        tf2Var2.a(bool2, "PURCHASE_FORBIDDEN");
                        break;
                    }
                } else {
                    ni0.h().c(pt8Var2.c, new mc0(ri0Var4, tf2Var2, (byte) 5));
                    ni0.h().h = new c1b(tf2Var2, b2);
                    ni0 h4 = ni0.h();
                    k5 a4 = k5.a(dgc.t0);
                    t07 t07Var4 = new t07(b4, z);
                    t07Var4.V((pt8) list4.get(0));
                    h4.k(activity2, a4, tL_inputStorePaymentStarsGiveaway, Collections.singletonList(t07Var4.u()));
                    break;
                }
            default:
                ((UserInfoActivity) obj8).g0((TLRPC.TL_error) obj7, (TLObject) obj6, (TL_account.TL_birthday) obj5, (TLRPC.UserFull) obj4, (TLObject) obj3, (int[]) obj2, (ArrayList) obj);
                break;
        }
    }

    public /* synthetic */ yn0(Object obj, TLRPC.TL_error tL_error, TLObject tLObject, TLObject tLObject2, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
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

    public /* synthetic */ yn0(TLObject tLObject, pt8 pt8Var, ri0 ri0Var, ohc ohcVar, Activity activity, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.c = tLObject;
        this.h = pt8Var;
        this.e = ri0Var;
        this.n = ohcVar;
        this.f = activity;
        this.r = inputStorePaymentPurpose;
        this.d = list;
        this.b = tL_error;
    }
}
