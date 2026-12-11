// default package

import android.app.Activity;
import android.graphics.Color;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.text.style.URLSpan;
import android.util.Pair;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.web.BotWebViewContainer$WebViewProxy;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class xw0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ xw0(mm1 mm1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
        this.a = (byte) 23;
        this.b = mm1Var;
        this.d = tL_premiumGiftOption;
        this.c = str;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x03e4, code lost:
    
        if (r9.equals("allowScroll") == false) goto L182;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v9 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        MediaMetadataRetriever mediaMetadataRetriever;
        String str;
        byte b = this.a;
        byte b2 = 4;
        Object obj = 7;
        char c = 7;
        MediaMetadataRetriever mediaMetadataRetriever2 = null;
        r5 = null;
        String url = null;
        mediaMetadataRetriever2 = null;
        boolean z2 = true;
        int i = 0;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                String str2 = (String) obj3;
                String str3 = (String) obj2;
                zw0 zw0Var = ((BotWebViewContainer$WebViewProxy) obj4).a;
                if (zw0Var != null) {
                    boolean z3 = zw0.R0;
                    if (zw0Var.p0 || zw0Var.c == null) {
                        return;
                    }
                    if (zw0Var.H0 != null && !TextUtils.equals(zw0Var.getOriginHost(), zw0Var.H0)) {
                        zw0Var.e("onWebEventReceived ignore " + str2);
                        return;
                    }
                    zw0Var.e("onWebEventReceived " + str2 + " " + str3);
                    str2.getClass();
                    switch (str2.hashCode()) {
                        case -1695046810:
                            if (str2.equals("actionBarColor")) {
                                b2 = 0;
                                break;
                            }
                            b2 = -1;
                            break;
                        case -462720700:
                            if (str2.equals("navigationBarColor")) {
                                b2 = 1;
                                break;
                            }
                            b2 = -1;
                            break;
                        case 479731943:
                            if (str2.equals("oauth_request")) {
                                b2 = 2;
                                break;
                            }
                            b2 = -1;
                            break;
                        case 675009138:
                            if (str2.equals("siteName")) {
                                b2 = 3;
                                break;
                            }
                            b2 = -1;
                            break;
                        case 997530486:
                            break;
                        default:
                            b2 = -1;
                            break;
                    }
                    switch (b2) {
                        case 0:
                        case 1:
                            try {
                                JSONArray jSONArray = new JSONArray(str3);
                                boolean equals = TextUtils.equals(str2, "actionBarColor");
                                int argb = Color.argb((int) Math.round(jSONArray.optDouble(3, 1.0d) * 255.0d), (int) Math.round(jSONArray.optDouble(0)), (int) Math.round(jSONArray.optDouble(1)), (int) Math.round(jSONArray.optDouble(2)));
                                uw0 uw0Var = zw0Var.a;
                                if (uw0Var != null) {
                                    if (equals) {
                                        uw0Var.s = true;
                                        uw0Var.x = argb;
                                    } else {
                                        uw0Var.w = true;
                                        uw0Var.y = argb;
                                    }
                                    int i2 = uw0.W;
                                    uw0Var.e();
                                }
                                zw0Var.c.o(argb, equals);
                                return;
                            } catch (Exception unused) {
                                return;
                            }
                        case 2:
                            zw0Var.e("oauth_request " + str3);
                            if (zw0Var.a != null) {
                                String originHost = zw0Var.getOriginHost();
                                if (TextUtils.isEmpty(originHost)) {
                                    return;
                                }
                                try {
                                    String optString = new JSONObject(str3).optString("url");
                                    zw0Var.v("oauth_supported", zw0.x(1, "version"));
                                    if (TextUtils.isEmpty(optString)) {
                                        return;
                                    }
                                    TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = new TLRPC.TL_messages_requestUrlAuth();
                                    tL_messages_requestUrlAuth.url = optString;
                                    int i3 = tL_messages_requestUrlAuth.flags;
                                    tL_messages_requestUrlAuth.in_app_origin = originHost;
                                    tL_messages_requestUrlAuth.flags = i3 | 12;
                                    ConnectionsManager.getInstance(zw0Var.N).sendRequest(tL_messages_requestUrlAuth, new jv0((Object) zw0Var, (Object) tL_messages_requestUrlAuth, (Object) optString, (Object) originHost, (byte) 1), 2);
                                    return;
                                } catch (Exception e) {
                                    lf4.g(e, true);
                                    return;
                                }
                            }
                            return;
                        case 3:
                            zw0Var.e("siteName " + str3);
                            uw0 uw0Var2 = zw0Var.a;
                            if (uw0Var2 != null) {
                                uw0Var2.r = str3;
                                uw0Var2.e();
                                return;
                            }
                            return;
                        case 4:
                            try {
                                JSONArray jSONArray2 = new JSONArray(str3);
                                z = jSONArray2.optBoolean(0, true);
                                try {
                                    z2 = jSONArray2.optBoolean(1, true);
                                } catch (Exception unused2) {
                                }
                            } catch (Exception unused3) {
                                z = true;
                            }
                            if (zw0Var.getParent() instanceof v32) {
                                v32 v32Var = (v32) zw0Var.getParent();
                                v32Var.P = z;
                                v32Var.Q = z2;
                                return;
                            }
                            return;
                        default:
                            return;
                    }
                }
                return;
            case 1:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                boolean z4 = ((TLObject) obj3) instanceof TLRPC.TL_boolTrue;
                fy0 fy0Var = ((ay0) obj4).d;
                if (!z4) {
                    new m41(fy0Var.r0, fy0Var.G).Z(tL_error).k(true);
                    return;
                }
                xx0 xx0Var = fy0Var.E;
                xx0Var.getClass();
                xx0Var.v("emoji_status_access_requested", zw0.x("cancelled", "status"));
                return;
            case 2:
                ((e) obj3).presentFragment((hw1) obj2);
                ((hz0) obj4).c = false;
                return;
            case 3:
                hz0 hz0Var = (hz0) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                gz0 gz0Var = (gz0) obj2;
                while (i < arrayList.size()) {
                    if (((ez0) arrayList.get(i)).a == gz0Var) {
                        arrayList.remove(i);
                        i--;
                    }
                    i++;
                }
                hz0Var.invalidate();
                return;
            case 4:
                g11 g11Var = (g11) obj4;
                w01 w01Var = (w01) obj3;
                e11 e11Var = (e11) obj2;
                if (g11Var.d.get(Long.valueOf(w01Var.a)) == w01Var && w01Var.k.get(e11Var.a) == e11Var && e11Var.i == null && g11Var.c == 2) {
                    g11Var.r(w01Var, e11Var);
                    return;
                }
                return;
            case 5:
                p51 p51Var = (p51) obj4;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj3;
                TLObject tLObject = (TLObject) obj2;
                if (tL_error2 != null) {
                    p51Var.f.b(false);
                    m41.e0(tL_error2);
                    return;
                } else if (tLObject instanceof TLRPC.TL_boolFalse) {
                    p51Var.f.b(false);
                    gwb.x(null, 2131743453, m41.b0(p51Var), null);
                    return;
                } else {
                    if (p51Var.F != null) {
                        p51Var.getMessagesController().f3(p51Var.getUserConfig().f(), 0, true, null);
                    }
                    p51Var.finishFragment();
                    return;
                }
            case 6:
                a61 a61Var = (a61) obj4;
                TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) obj2;
                ArrayList arrayList2 = a61Var.b;
                if (!(((TLObject) obj3) instanceof TLRPC.TL_boolTrue)) {
                    lf4.g(new RuntimeException("Unexpected response from server!"), true);
                    return;
                }
                if (arrayList2.contains(tL_businessChatLink)) {
                    arrayList2.remove(tL_businessChatLink);
                    ru7.f(a61Var.a).k(128, new Object[0]);
                }
                a61Var.f();
                return;
            case 7:
                a61 a61Var2 = (a61) obj4;
                TL_account.deleteBusinessChatLink deletebusinesschatlink = new TL_account.deleteBusinessChatLink();
                deletebusinesschatlink.slug = (String) obj3;
                ConnectionsManager.getInstance(a61Var2.a).sendRequest(deletebusinesschatlink, new jm(a61Var2, (TL_account.TL_businessChatLink) obj2, (byte) 8));
                return;
            case 8:
                i81 i81Var = (i81) obj4;
                ArrayList arrayList3 = (ArrayList) obj3;
                ce ceVar = (ce) obj2;
                while (i < arrayList3.size()) {
                    ((l81) arrayList3.get(i)).a.delete();
                    i++;
                }
                am.f3(new i41(i81Var, ceVar, (byte) 5));
                return;
            case 9:
                k81 k81Var = (k81) obj4;
                Pair pair = (Pair) obj3;
                xkc xkcVar = (xkc) obj2;
                HashMap hashMap = k81Var.c;
                if (hashMap == null) {
                    hashMap = new HashMap();
                    k81Var.c = hashMap;
                }
                ArrayList arrayList4 = (ArrayList) hashMap.get(pair);
                if (arrayList4 == null) {
                    HashMap hashMap2 = k81Var.c;
                    arrayList4 = new ArrayList();
                    hashMap2.put(pair, arrayList4);
                }
                arrayList4.add(xkcVar);
                return;
            case 10:
                g91 g91Var = (g91) obj4;
                l81 l81Var = (l81) obj3;
                TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) obj2;
                String str4 = "";
                try {
                    try {
                        try {
                            mediaMetadataRetriever = new MediaMetadataRetriever();
                        } catch (Throwable th) {
                            th = th;
                        }
                        try {
                            try {
                                mediaMetadataRetriever.setDataSource(g91Var.getContext(), Uri.fromFile(l81Var.a));
                                str = mediaMetadataRetriever.extractMetadata(7);
                            } catch (Exception e2) {
                                e = e2;
                                str = "";
                            }
                            try {
                                str4 = mediaMetadataRetriever.extractMetadata(2);
                                mediaMetadataRetriever.release();
                                obj = str;
                            } catch (Exception e3) {
                                e = e3;
                                mediaMetadataRetriever2 = mediaMetadataRetriever;
                                obj = str;
                                lf4.g(e, true);
                                if (mediaMetadataRetriever2 != null) {
                                    mediaMetadataRetriever2.release();
                                    obj = obj;
                                }
                                am.f3(new vf7((Object) g91Var, (Object) l81Var, (Object) tL_documentAttributeAudio, obj, (Object) str4, (byte) 11));
                                return;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            mediaMetadataRetriever2 = mediaMetadataRetriever;
                            if (mediaMetadataRetriever2 != null) {
                                try {
                                    mediaMetadataRetriever2.release();
                                } catch (Throwable unused4) {
                                }
                            }
                            throw th;
                        }
                    } catch (Exception e4) {
                        e = e4;
                        obj = "";
                    }
                } catch (Throwable unused5) {
                }
                am.f3(new vf7((Object) g91Var, (Object) l81Var, (Object) tL_documentAttributeAudio, obj, (Object) str4, (byte) 11));
                return;
            case 11:
                ((q91) obj4).b.y.finishFragment();
                ((hw1) obj3).m8(((t91) obj2).h);
                return;
            case 12:
                ((ta1) obj4).h0((TLObject) obj2, (TLRPC.TL_error) obj3);
                return;
            case 13:
                am.g(((String[]) obj4)[0]);
                new m41(((vy0) obj3).E, (ewb) obj2).i(jh6.M0(2131748648, null)).j();
                return;
            case 14:
                ((eg1) obj4).j0((ce) obj3, (TLRPC.User) obj2);
                return;
            case 15:
                ((fh1) obj4).V0((TLObject) obj2, (TLRPC.TL_error) obj3);
                return;
            case 16:
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj3;
                am.g(connectedbotstarref.url);
                m41.b0((wh1) obj4).I(R.raw.copy, jh6.M0(2131754318, null), am.V2(jh6.a0(null, null, 2131754319, ec.K0(connectedbotstarref.commission_permille), rjc.r((TLRPC.User) obj2)))).j();
                return;
            case 17:
                ((wh1) obj4).G0((TLObject) obj3, (ce) obj2);
                return;
            case 18:
                TLObject tLObject2 = (TLObject) obj3;
                iwb iwbVar = (iwb) obj2;
                HashMap hashMap3 = ((dj1) obj4).x;
                if (!(tLObject2 instanceof TLRPC.TL_wallPaper)) {
                    iwbVar.f = true;
                    return;
                }
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) tLObject2;
                String s = gf4.s(null, wallPaper.document);
                if (hashMap3.containsKey(s)) {
                    return;
                }
                hashMap3.put(s, iwbVar);
                gf4.H(iwbVar.F).Z(wallPaper.document, wallPaper, 1, 1);
                return;
            case 19:
                pj1 pj1Var = (pj1) obj4;
                TLObject tLObject3 = (TLObject) obj2;
                if (((TLRPC.TL_error) obj3) == null) {
                    pj1Var.d0 = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvites) tLObject3).invites.get(0);
                }
                pj1Var.c0 = false;
                bb6 bb6Var = pj1Var.Q;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = pj1Var.d0;
                bb6Var.setLink(tL_chatInviteExported != null ? tL_chatInviteExported.link : null);
                return;
            case 20:
                ((cab) obj4).showDialog(sk1.J((ewb) obj2, (Activity) obj3, false));
                return;
            case 21:
                sk1 sk1Var = (sk1) obj4;
                TLObject tLObject4 = (TLObject) obj3;
                Activity activity = (Activity) obj2;
                if (tLObject4 instanceof TLRPC.TL_payments_starsRevenueAdsAccountUrl) {
                    v11.u(activity, ((TLRPC.TL_payments_starsRevenueAdsAccountUrl) tLObject4).url);
                }
                am.g3(new wj1(sk1Var, b2), 1000L);
                return;
            case 22:
                mm1 mm1Var = (mm1) obj4;
                hzc.M0(mm1Var.getContext(), mm1Var.H, (TL_wallet.walletTransaction) obj3, null, null, null, (fm1) obj2, mm1Var.g1);
                return;
            case 23:
                mm1 mm1Var2 = (mm1) obj4;
                mm1Var2.f1.a0(mm1Var2, (TLRPC.TL_premiumGiftOption) obj2, (String) obj3);
                return;
            case 24:
                ((hw1) obj4).S9((TLRPC.User) obj3, (TLRPC.EmojiStatus) obj2);
                return;
            case 25:
                ca7 ca7Var = (ca7) obj3;
                CharacterStyle characterStyle = (CharacterStyle) obj2;
                z02 z02Var = ((hw1) obj4).c4;
                if (z02Var != null) {
                    if (characterStyle instanceof ngc) {
                        url = "@";
                    } else if ((characterStyle instanceof URLSpan) && !(characterStyle instanceof vr4)) {
                        url = ((URLSpan) characterStyle).getURL();
                    }
                    z02Var.b(ca7Var, url);
                    return;
                }
                return;
            case 26:
                am.f3(new ek1((qv0) obj2, ((hw1) obj4).getMessagesStorage().i0(((TLRPC.TL_contact) obj3).user_id), c));
                return;
            case 27:
                hw1 hw1Var = (hw1) obj4;
                TLRPC.SuggestedPost suggestedPost = (TLRPC.SuggestedPost) obj3;
                ck.Q(hw1Var.getParentActivity(), suggestedPost != null ? suggestedPost.schedule_date : 0L, new bf((Object) hw1Var, (Object) suggestedPost, obj2, (byte) 13), hw1Var.getResourceProvider(), 0).U0();
                return;
            case 28:
                ((hw1) obj4).r8((hk) obj3, (Runnable) obj2);
                return;
            default:
                ((a2a) obj3).dismiss();
                ((hw1) obj4).presentFragment(ProfileActivity.b3(((TLRPC.User) obj2).id));
                return;
        }
    }

    public /* synthetic */ xw0(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
