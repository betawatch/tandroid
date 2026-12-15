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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.web.BotWebViewContainer$WebViewProxy;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xw0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ xw0(gw1 gw1Var, t06 t06Var, String str) {
        this.a = (byte) 28;
        this.b = gw1Var;
        this.d = t06Var;
        this.c = str;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x03e3, code lost:
    
        if (r8.equals("allowScroll") == false) goto L185;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        String str;
        Throwable th;
        String str2;
        MediaMetadataRetriever mediaMetadataRetriever;
        byte b = this.a;
        byte b2 = 4;
        byte b3 = 5;
        MediaMetadataRetriever mediaMetadataRetriever2 = null;
        r4 = null;
        String url = null;
        mediaMetadataRetriever2 = null;
        boolean z2 = true;
        int i = 0;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                String str3 = (String) obj2;
                String str4 = (String) obj;
                zw0 zw0Var = ((BotWebViewContainer$WebViewProxy) obj3).a;
                if (zw0Var != null) {
                    boolean z3 = zw0.R0;
                    if (zw0Var.p0 || zw0Var.c == null) {
                        return;
                    }
                    if (zw0Var.H0 != null && !TextUtils.equals(zw0Var.getOriginHost(), zw0Var.H0)) {
                        zw0Var.e("onWebEventReceived ignore " + str3);
                        return;
                    }
                    zw0Var.e("onWebEventReceived " + str3 + " " + str4);
                    str3.getClass();
                    switch (str3.hashCode()) {
                        case -1695046810:
                            if (str3.equals("actionBarColor")) {
                                b2 = 0;
                                break;
                            }
                            b2 = -1;
                            break;
                        case -462720700:
                            if (str3.equals("navigationBarColor")) {
                                b2 = 1;
                                break;
                            }
                            b2 = -1;
                            break;
                        case 479731943:
                            if (str3.equals("oauth_request")) {
                                b2 = 2;
                                break;
                            }
                            b2 = -1;
                            break;
                        case 675009138:
                            if (str3.equals("siteName")) {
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
                                JSONArray jSONArray = new JSONArray(str4);
                                boolean equals = TextUtils.equals(str3, "actionBarColor");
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
                            zw0Var.e("oauth_request " + str4);
                            if (zw0Var.a != null) {
                                String originHost = zw0Var.getOriginHost();
                                if (TextUtils.isEmpty(originHost)) {
                                    return;
                                }
                                try {
                                    String optString = new JSONObject(str4).optString("url");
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
                                    cg4.g(e, true);
                                    return;
                                }
                            }
                            return;
                        case 3:
                            zw0Var.e("siteName " + str4);
                            uw0 uw0Var2 = zw0Var.a;
                            if (uw0Var2 != null) {
                                uw0Var2.r = str4;
                                uw0Var2.e();
                                return;
                            }
                            return;
                        case 4:
                            try {
                                JSONArray jSONArray2 = new JSONArray(str4);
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
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                boolean z4 = ((TLObject) obj2) instanceof TLRPC.TL_boolTrue;
                fy0 fy0Var = ((ay0) obj3).d;
                if (!z4) {
                    new m41(fy0Var.r0, fy0Var.G).Z(tL_error).k(true);
                    return;
                }
                xx0 xx0Var = fy0Var.E;
                xx0Var.getClass();
                xx0Var.v("emoji_status_access_requested", zw0.x("cancelled", "status"));
                return;
            case 2:
                ((e) obj2).presentFragment((gw1) obj);
                ((hz0) obj3).c = false;
                return;
            case 3:
                hz0 hz0Var = (hz0) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                gz0 gz0Var = (gz0) obj;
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
                g11 g11Var = (g11) obj3;
                w01 w01Var = (w01) obj2;
                e11 e11Var = (e11) obj;
                if (g11Var.d.get(Long.valueOf(w01Var.a)) == w01Var && w01Var.k.get(e11Var.a) == e11Var && e11Var.i == null && g11Var.c == 2) {
                    g11Var.r(w01Var, e11Var);
                    return;
                }
                return;
            case 5:
                p51 p51Var = (p51) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                TLObject tLObject = (TLObject) obj;
                if (tL_error2 != null) {
                    p51Var.f.b(false);
                    m41.e0(tL_error2);
                    return;
                } else if (tLObject instanceof TLRPC.TL_boolFalse) {
                    p51Var.f.b(false);
                    l4c.x(null, 2131743437, m41.b0(p51Var), null);
                    return;
                } else {
                    if (p51Var.F != null) {
                        p51Var.getMessagesController().f3(p51Var.getUserConfig().f(), 0, true, null);
                    }
                    p51Var.finishFragment();
                    return;
                }
            case 6:
                a61 a61Var = (a61) obj3;
                TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) obj;
                ArrayList arrayList2 = a61Var.b;
                if (!(((TLObject) obj2) instanceof TLRPC.TL_boolTrue)) {
                    cg4.g(new RuntimeException("Unexpected response from server!"), true);
                    return;
                }
                if (arrayList2.contains(tL_businessChatLink)) {
                    arrayList2.remove(tL_businessChatLink);
                    sv7.f(a61Var.a).k(128, new Object[0]);
                }
                a61Var.f();
                return;
            case 7:
                a61 a61Var2 = (a61) obj3;
                TL_account.deleteBusinessChatLink deletebusinesschatlink = new TL_account.deleteBusinessChatLink();
                deletebusinesschatlink.slug = (String) obj2;
                ConnectionsManager.getInstance(a61Var2.a).sendRequest(deletebusinesschatlink, new km(a61Var2, (TL_account.TL_businessChatLink) obj, (byte) 8));
                return;
            case 8:
                l81 l81Var = (l81) obj3;
                ArrayList arrayList3 = (ArrayList) obj2;
                de deVar = (de) obj;
                while (i < arrayList3.size()) {
                    ((o81) arrayList3.get(i)).a.delete();
                    i++;
                }
                bm.f3(new i41(l81Var, deVar, b3));
                return;
            case 9:
                n81 n81Var = (n81) obj3;
                Pair pair = (Pair) obj2;
                zmc zmcVar = (zmc) obj;
                HashMap hashMap = n81Var.c;
                if (hashMap == null) {
                    hashMap = new HashMap();
                    n81Var.c = hashMap;
                }
                ArrayList arrayList4 = (ArrayList) hashMap.get(pair);
                if (arrayList4 == null) {
                    HashMap hashMap2 = n81Var.c;
                    arrayList4 = new ArrayList();
                    hashMap2.put(pair, arrayList4);
                }
                arrayList4.add(zmcVar);
                return;
            case 10:
                j91 j91Var = (j91) obj3;
                o81 o81Var = (o81) obj2;
                TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) obj;
                String str5 = "";
                try {
                    try {
                        mediaMetadataRetriever = new MediaMetadataRetriever();
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    try {
                        try {
                            mediaMetadataRetriever.setDataSource(j91Var.getContext(), Uri.fromFile(o81Var.a));
                            str2 = mediaMetadataRetriever.extractMetadata(7);
                        } catch (Exception e2) {
                            e = e2;
                            str = "";
                        }
                        try {
                            str5 = mediaMetadataRetriever.extractMetadata(2);
                            try {
                                mediaMetadataRetriever.release();
                            } catch (Throwable unused4) {
                            }
                        } catch (Exception e3) {
                            e = e3;
                            str = str2;
                            mediaMetadataRetriever2 = mediaMetadataRetriever;
                            cg4.g(e, true);
                            if (mediaMetadataRetriever2 != null) {
                                try {
                                    mediaMetadataRetriever2.release();
                                } catch (Throwable unused5) {
                                }
                            }
                            str2 = str;
                            bm.f3(new wg7((Object) j91Var, (Object) o81Var, (Object) tL_documentAttributeAudio, (Object) str2, (Object) str5, (byte) 11));
                            return;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        mediaMetadataRetriever2 = mediaMetadataRetriever;
                        if (mediaMetadataRetriever2 == null) {
                            throw th;
                        }
                        try {
                            mediaMetadataRetriever2.release();
                            throw th;
                        } catch (Throwable unused6) {
                            throw th;
                        }
                    }
                } catch (Exception e4) {
                    e = e4;
                    str = "";
                }
                bm.f3(new wg7((Object) j91Var, (Object) o81Var, (Object) tL_documentAttributeAudio, (Object) str2, (Object) str5, (byte) 11));
                return;
            case 11:
                ((t91) obj3).b.y.finishFragment();
                ((gw1) obj2).i8(((w91) obj).h);
                return;
            case 12:
                ((wa1) obj3).h0((TLObject) obj, (TLRPC.TL_error) obj2);
                return;
            case 13:
                bm.g(((String[]) obj3)[0]);
                new m41(((vy0) obj2).E, (ayb) obj).i(ii6.M0(2131748639, null)).j();
                return;
            case 14:
                ((ig1) obj3).j0((de) obj2, (TLRPC.User) obj);
                return;
            case 15:
                ((ih1) obj3).V0((TLObject) obj, (TLRPC.TL_error) obj2);
                return;
            case 16:
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj2;
                bm.g(connectedbotstarref.url);
                m41.b0((zh1) obj3).I(R.raw.copy, ii6.M0(2131754318, null), bm.V2(ii6.a0(null, null, 2131754319, fc.K0(connectedbotstarref.commission_permille), tlc.r((TLRPC.User) obj)))).j();
                return;
            case 17:
                ((zh1) obj3).G0((TLObject) obj2, (de) obj);
                return;
            case 18:
                TLObject tLObject2 = (TLObject) obj2;
                dyb dybVar = (dyb) obj;
                HashMap hashMap3 = ((gj1) obj3).x;
                if (!(tLObject2 instanceof TLRPC.TL_wallPaper)) {
                    dybVar.f = true;
                    return;
                }
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) tLObject2;
                String s = xf4.s(null, wallPaper.document);
                if (hashMap3.containsKey(s)) {
                    return;
                }
                hashMap3.put(s, dybVar);
                xf4.H(dybVar.F).Z(wallPaper.document, wallPaper, 1, 1);
                return;
            case 19:
                sj1 sj1Var = (sj1) obj3;
                TLObject tLObject3 = (TLObject) obj;
                if (((TLRPC.TL_error) obj2) == null) {
                    sj1Var.d0 = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvites) tLObject3).invites.get(0);
                }
                sj1Var.c0 = false;
                ac6 ac6Var = sj1Var.Q;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = sj1Var.d0;
                ac6Var.setLink(tL_chatInviteExported != null ? tL_chatInviteExported.link : null);
                return;
            case 20:
                ((tbb) obj3).showDialog(vk1.J((ayb) obj, (Activity) obj2, false));
                return;
            case 21:
                vk1 vk1Var = (vk1) obj3;
                TLObject tLObject4 = (TLObject) obj2;
                Activity activity = (Activity) obj;
                if (tLObject4 instanceof TLRPC.TL_payments_starsRevenueAdsAccountUrl) {
                    v11.u(activity, ((TLRPC.TL_payments_starsRevenueAdsAccountUrl) tLObject4).url);
                }
                bm.g3(new zj1(vk1Var, b2), 1000L);
                return;
            case 22:
                ((gw1) obj3).O9((TLRPC.User) obj2, (TLRPC.EmojiStatus) obj);
                return;
            case 23:
                bb7 bb7Var = (bb7) obj2;
                CharacterStyle characterStyle = (CharacterStyle) obj;
                z02 z02Var = ((gw1) obj3).c4;
                if (z02Var != null) {
                    if (characterStyle instanceof pic) {
                        url = "@";
                    } else if ((characterStyle instanceof URLSpan) && !(characterStyle instanceof ls4)) {
                        url = ((URLSpan) characterStyle).getURL();
                    }
                    z02Var.b(bb7Var, url);
                    return;
                }
                return;
            case 24:
                bm.f3(new hk1((qv0) obj, ((gw1) obj3).getMessagesStorage().i0(((TLRPC.TL_contact) obj2).user_id), b3));
                return;
            case 25:
                gw1 gw1Var = (gw1) obj3;
                TLRPC.SuggestedPost suggestedPost = (TLRPC.SuggestedPost) obj2;
                dk.Q(gw1Var.getParentActivity(), suggestedPost != null ? suggestedPost.schedule_date : 0L, new cf((Object) gw1Var, (Object) suggestedPost, obj, (byte) 13), gw1Var.getResourceProvider(), 0).O2();
                return;
            case 26:
                ((gw1) obj3).n8((ik) obj2, (Runnable) obj);
                return;
            case 27:
                ((k3a) obj2).dismiss();
                ((gw1) obj3).presentFragment(ProfileActivity.b3(((TLRPC.User) obj).id));
                return;
            case 28:
                gw1 gw1Var2 = (gw1) obj3;
                ((t06) obj).v();
                fs7 fs7Var = new fs7(gw1Var2, gw1Var2.getParentActivity());
                fs7Var.C0((String) obj2, false);
                fs7Var.show();
                return;
            default:
                ((gw1) obj3).j9((TLObject) obj2, (TLRPC.User) obj);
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
