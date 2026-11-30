// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONArray;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x55 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Serializable c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;

    public /* synthetic */ x55(cs1 cs1Var, boolean[] zArr, String str, LinearLayout linearLayout, ArrayList arrayList, String str2, y8c y8cVar, m8 m8Var, ArrayList arrayList2) {
        this.a = (byte) 4;
        this.b = cs1Var;
        this.h = zArr;
        this.c = str;
        this.e = linearLayout;
        this.d = arrayList;
        this.n = str2;
        this.r = y8cVar;
        this.s = m8Var;
        this.f = arrayList2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        String F0;
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.s;
        Object obj3 = this.r;
        Object obj4 = this.n;
        Object obj5 = this.d;
        Object obj6 = this.e;
        Object obj7 = this.c;
        Object obj8 = this.h;
        Object obj9 = this.b;
        switch (b) {
            case 0:
                a75 a75Var = (a75) obj9;
                u45 u45Var = (u45) obj8;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj6;
                String str2 = (String) obj7;
                byte[] bArr = (byte[]) obj5;
                JSONArray jSONArray = (JSONArray) obj4;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) obj3;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) obj2;
                af2 af2Var = (af2) obj;
                a75Var.getClass();
                try {
                    hl.d3(new ib7((Object) a75Var, str2, (Object) bArr, (Object) a75.s(u45Var, tonconnectsession, str2, bArr, jSONArray, tL_urlAuthResultRequest.domain, null, tonconnectchallenge, a75Var.f.getCurrentTime()), (Object) af2Var, (Object) tonconnectsession, (byte) 14));
                    break;
                } catch (Exception e) {
                    af2Var.a(null, a75.h("prepare OAuth connect", e));
                    return;
                }
            case 1:
                final a75 a75Var2 = (a75) obj9;
                final String str3 = (String) obj7;
                final byte[] bArr2 = (byte[]) obj5;
                final TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj6;
                String str4 = ((x65) obj2).a;
                final af2 af2Var2 = (af2) obj;
                final u45 u45Var2 = (u45) obj8;
                final JSONArray jSONArray2 = (JSONArray) obj4;
                final TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest2 = (TLRPC.TL_urlAuthResultRequest) obj3;
                c cVar = a75Var2.b;
                if (!TextUtils.equals(str3, cVar.y()) || !Arrays.equals(bArr2, cVar.E()) || ((str = tonconnectsession2.client_id) != null && !str4.equalsIgnoreCase(str))) {
                    af2Var2.a(null, "Wallet or TON Connect session changed. Open the request again.");
                    break;
                } else {
                    TL_wallet.tonConnectRegisterKey tonconnectregisterkey = new TL_wallet.tonConnectRegisterKey();
                    tonconnectregisterkey.session_id = tonconnectsession2.id;
                    tonconnectregisterkey.client_id = str4;
                    a75Var2.f.sendRequestTyped(tonconnectregisterkey, new ic((byte) 0), new ggc() { // from class: w55
                        @Override // ggc
                        public final void a(Object obj10, Object obj11) {
                            a75 a75Var3 = a75.this;
                            af2 af2Var3 = af2Var2;
                            u45 u45Var3 = u45Var2;
                            TL_wallet.tonConnectSession tonconnectsession3 = tonconnectsession2;
                            String str5 = str3;
                            byte[] bArr3 = bArr2;
                            JSONArray jSONArray3 = jSONArray2;
                            TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest3 = tL_urlAuthResultRequest2;
                            TL_wallet.tonConnectChallenge tonconnectchallenge2 = (TL_wallet.tonConnectChallenge) obj10;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj11;
                            a75Var3.getClass();
                            if (tL_error != null || tonconnectchallenge2 == null) {
                                af2Var3.a(null, a75.z(tL_error, "registerKey"));
                            } else {
                                Utilities.e.c(new x55(a75Var3, u45Var3, tonconnectsession3, str5, bArr3, jSONArray3, tL_urlAuthResultRequest3, tonconnectchallenge2, af2Var3, (byte) 0));
                            }
                        }
                    });
                    break;
                }
                break;
            case 2:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj9;
                ArrayList arrayList = (ArrayList) obj5;
                ArrayList arrayList2 = (ArrayList) obj4;
                ArrayList arrayList3 = (ArrayList) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                ArrayList arrayList5 = (ArrayList) obj;
                notificationsCustomSettingsActivity.getMessagesController().j4((ArrayList) obj8, true);
                notificationsCustomSettingsActivity.getMessagesController().c4((ArrayList) obj6, true);
                notificationsCustomSettingsActivity.getMessagesController().g4((ArrayList) obj7);
                int i = notificationsCustomSettingsActivity.s;
                if (i == 1) {
                    notificationsCustomSettingsActivity.x = arrayList;
                } else if (i == 0) {
                    notificationsCustomSettingsActivity.x = arrayList2;
                } else if (i == 3) {
                    notificationsCustomSettingsActivity.x = arrayList3;
                    notificationsCustomSettingsActivity.w = arrayList4;
                } else {
                    notificationsCustomSettingsActivity.x = arrayList5;
                }
                notificationsCustomSettingsActivity.p0(true);
                break;
            case 3:
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest3 = (TLRPC.TL_urlAuthResultRequest) obj3;
                nx0 nx0Var = (nx0) obj9;
                nx0[] nx0VarArr = (nx0[]) obj8;
                Context context = (Context) obj6;
                int[] iArr = (int[]) obj7;
                trb trbVar = (trb) obj5;
                boolean[] zArr = (boolean[]) obj4;
                TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr = (TL_wallet.inputTonConnectOauthSession[]) obj2;
                te teVar = (te) obj;
                if (!tL_urlAuthResultRequest3.request_wallet) {
                    xt7.a = nx0Var;
                    nx0Var.show();
                    break;
                } else {
                    wn7 D = a75.D(context, iArr[0], null, tL_urlAuthResultRequest3, trbVar, new o65(nx0VarArr, zArr, inputtonconnectoauthsessionArr, tL_urlAuthResultRequest3, nx0Var, teVar, (byte) 5), new co7(nx0VarArr, zArr, (byte) 15));
                    nx0VarArr[0] = D;
                    xt7.a = D;
                    break;
                }
            default:
                final cs1 cs1Var = (cs1) obj9;
                boolean[] zArr2 = (boolean[]) obj8;
                String str5 = (String) obj7;
                LinearLayout linearLayout = (LinearLayout) obj6;
                ArrayList arrayList6 = (ArrayList) obj5;
                String str6 = (String) obj4;
                final y8c y8cVar = (y8c) obj3;
                final m8 m8Var = (m8) obj2;
                ArrayList arrayList7 = (ArrayList) obj;
                if (!zArr2[0]) {
                    if (str5 != null && (F0 = p7c.F0(p7c.K0(str5, null, null))) != null) {
                        a8 a8Var = new a8(2, cs1Var.d, cs1Var.getContext(), false, false);
                        a8Var.setChecked(true);
                        a8Var.setText(F0);
                        linearLayout.addView(a8Var);
                    }
                    int size = arrayList6.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj10 = arrayList6.get(i2);
                        i2++;
                        r8c r8cVar = (r8c) obj10;
                        final String str7 = r8cVar.a;
                        if (!TextUtils.equals(str7, str6)) {
                            a8 a8Var2 = new a8(2, cs1Var.d, cs1Var.getContext(), false, false);
                            boolean z = str5 != null && str5.equals(str7);
                            a8Var2.setChecked(z);
                            a8Var2.setText(r8cVar.b);
                            if (!z) {
                                final byte b2 = 0;
                                a8Var2.setOnClickListener(new View.OnClickListener() { // from class: a8c
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view) {
                                        byte b3 = b2;
                                        m8 m8Var2 = m8Var;
                                        String str8 = str7;
                                        y8c y8cVar2 = y8cVar;
                                        cs1 cs1Var2 = cs1Var;
                                        switch (b3) {
                                            case 0:
                                                y8cVar2.I(cs1Var2.b, str8);
                                                m8Var2.d(true);
                                                cs1Var2.b();
                                                break;
                                            default:
                                                y8cVar2.I(cs1Var2.b, str8);
                                                m8Var2.d(true);
                                                cs1Var2.b();
                                                break;
                                        }
                                    }
                                });
                            }
                            linearLayout.addView(a8Var2);
                        }
                    }
                    linearLayout.addView(new j8(cs1Var.getContext(), cs1Var.d), rwe.o(-1, 8));
                    int size2 = arrayList7.size();
                    int i3 = 0;
                    while (i3 < size2) {
                        Object obj11 = arrayList7.get(i3);
                        i3++;
                        r8c r8cVar2 = (r8c) obj11;
                        final String str8 = r8cVar2.a;
                        if (!TextUtils.equals(str8, str6)) {
                            boolean z2 = str5 != null && str5.equals(str8);
                            a8 a8Var3 = new a8(2, cs1Var.d, cs1Var.getContext(), false, false);
                            a8Var3.setChecked(z2);
                            a8Var3.setText(r8cVar2.b);
                            if (!z2) {
                                final byte b3 = 1;
                                a8Var3.setOnClickListener(new View.OnClickListener() { // from class: a8c
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view) {
                                        byte b32 = b3;
                                        m8 m8Var2 = m8Var;
                                        String str82 = str8;
                                        y8c y8cVar2 = y8cVar;
                                        cs1 cs1Var2 = cs1Var;
                                        switch (b32) {
                                            case 0:
                                                y8cVar2.I(cs1Var2.b, str82);
                                                m8Var2.d(true);
                                                cs1Var2.b();
                                                break;
                                            default:
                                                y8cVar2.I(cs1Var2.b, str82);
                                                m8Var2.d(true);
                                                cs1Var2.b();
                                                break;
                                        }
                                    }
                                });
                            }
                            linearLayout.addView(a8Var3);
                        }
                    }
                    zArr2[0] = true;
                    break;
                }
                break;
        }
    }

    public /* synthetic */ x55(a75 a75Var, String str, byte[] bArr, TL_wallet.tonConnectSession tonconnectsession, x65 x65Var, af2 af2Var, u45 u45Var, JSONArray jSONArray, TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest) {
        this.a = (byte) 1;
        this.b = a75Var;
        this.c = str;
        this.d = bArr;
        this.e = tonconnectsession;
        this.s = x65Var;
        this.f = af2Var;
        this.h = u45Var;
        this.n = jSONArray;
        this.r = tL_urlAuthResultRequest;
    }

    public /* synthetic */ x55(Object obj, Object obj2, Object obj3, Serializable serializable, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, byte b) {
        this.a = b;
        this.b = obj;
        this.h = obj2;
        this.e = obj3;
        this.c = serializable;
        this.d = obj4;
        this.n = obj5;
        this.r = obj6;
        this.s = obj7;
        this.f = obj8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ x55(TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest, nx0 nx0Var, nx0[] nx0VarArr, Context context, int[] iArr, trb trbVar, boolean[] zArr, TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr, te teVar) {
        this.a = (byte) 3;
        this.r = tL_urlAuthResultRequest;
        this.b = nx0Var;
        this.h = nx0VarArr;
        this.e = context;
        this.c = iArr;
        this.d = trbVar;
        this.n = zArr;
        this.s = inputtonconnectoauthsessionArr;
        this.f = teVar;
    }
}
