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
import org.telegram.ui.web.BotWebViewContainer$BotWebViewProxy;
import org.telegram.ui.web.BotWebViewContainer$WebViewProxy;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class xv0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ xv0(km1 km1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
        this.a = (byte) 24;
        this.d = km1Var;
        this.c = tL_premiumGiftOption;
        this.b = str;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x03d3, code lost:
    
        if (r8.equals("allowScroll") == false) goto L183;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        String str;
        String str2;
        MediaMetadataRetriever mediaMetadataRetriever;
        String extractMetadata;
        byte b = this.a;
        byte b2 = 4;
        MediaMetadataRetriever mediaMetadataRetriever2 = null;
        r4 = null;
        String url = null;
        mediaMetadataRetriever2 = null;
        boolean z2 = true;
        int i = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                BotWebViewContainer$BotWebViewProxy botWebViewContainer$BotWebViewProxy = (BotWebViewContainer$BotWebViewProxy) obj3;
                String str3 = (String) obj2;
                String str4 = (String) obj;
                try {
                    uw0 uw0Var = botWebViewContainer$BotWebViewProxy.a;
                    if (uw0Var != null) {
                        boolean z3 = uw0.R0;
                        uw0Var.C(botWebViewContainer$BotWebViewProxy, uw0Var.d(), str3, str4);
                        return;
                    }
                    return;
                } catch (Exception e) {
                    if4.g(e, true);
                    return;
                }
            case 1:
                String str5 = (String) obj2;
                String str6 = (String) obj;
                uw0 uw0Var2 = ((BotWebViewContainer$WebViewProxy) obj3).a;
                if (uw0Var2 != null) {
                    boolean z4 = uw0.R0;
                    if (uw0Var2.p0 || uw0Var2.c == null) {
                        return;
                    }
                    if (uw0Var2.H0 != null && !TextUtils.equals(uw0Var2.getOriginHost(), uw0Var2.H0)) {
                        uw0Var2.e("onWebEventReceived ignore " + str5);
                        return;
                    }
                    uw0Var2.e("onWebEventReceived " + str5 + " " + str6);
                    str5.getClass();
                    switch (str5.hashCode()) {
                        case -1695046810:
                            if (str5.equals("actionBarColor")) {
                                b2 = 0;
                                break;
                            }
                            b2 = -1;
                            break;
                        case -462720700:
                            if (str5.equals("navigationBarColor")) {
                                b2 = 1;
                                break;
                            }
                            b2 = -1;
                            break;
                        case 479731943:
                            if (str5.equals("oauth_request")) {
                                b2 = 2;
                                break;
                            }
                            b2 = -1;
                            break;
                        case 675009138:
                            if (str5.equals("siteName")) {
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
                                JSONArray jSONArray = new JSONArray(str6);
                                boolean equals = TextUtils.equals(str5, "actionBarColor");
                                int argb = Color.argb((int) Math.round(jSONArray.optDouble(3, 1.0d) * 255.0d), (int) Math.round(jSONArray.optDouble(0)), (int) Math.round(jSONArray.optDouble(1)), (int) Math.round(jSONArray.optDouble(2)));
                                qw0 qw0Var = uw0Var2.a;
                                if (qw0Var != null) {
                                    if (equals) {
                                        qw0Var.s = true;
                                        qw0Var.x = argb;
                                    } else {
                                        qw0Var.w = true;
                                        qw0Var.y = argb;
                                    }
                                    int i2 = qw0.W;
                                    qw0Var.e();
                                }
                                uw0Var2.c.o(argb, equals);
                                return;
                            } catch (Exception unused) {
                                return;
                            }
                        case 2:
                            uw0Var2.e("oauth_request " + str6);
                            if (uw0Var2.a != null) {
                                String originHost = uw0Var2.getOriginHost();
                                if (TextUtils.isEmpty(originHost)) {
                                    return;
                                }
                                try {
                                    String optString = new JSONObject(str6).optString("url");
                                    uw0Var2.v("oauth_supported", uw0.x(1, "version"));
                                    if (TextUtils.isEmpty(optString)) {
                                        return;
                                    }
                                    TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = new TLRPC.TL_messages_requestUrlAuth();
                                    tL_messages_requestUrlAuth.url = optString;
                                    int i3 = tL_messages_requestUrlAuth.flags;
                                    tL_messages_requestUrlAuth.in_app_origin = originHost;
                                    tL_messages_requestUrlAuth.flags = i3 | 12;
                                    ConnectionsManager.getInstance(uw0Var2.N).sendRequest(tL_messages_requestUrlAuth, new ev0((Object) uw0Var2, (Object) tL_messages_requestUrlAuth, (Object) optString, (Object) originHost, (byte) 1), 2);
                                    return;
                                } catch (Exception e2) {
                                    if4.g(e2, true);
                                    return;
                                }
                            }
                            return;
                        case 3:
                            uw0Var2.e("siteName " + str6);
                            qw0 qw0Var2 = uw0Var2.a;
                            if (qw0Var2 != null) {
                                qw0Var2.r = str6;
                                qw0Var2.e();
                                return;
                            }
                            return;
                        case 4:
                            try {
                                JSONArray jSONArray2 = new JSONArray(str6);
                                z = jSONArray2.optBoolean(0, true);
                                try {
                                    z2 = jSONArray2.optBoolean(1, true);
                                } catch (Exception unused2) {
                                }
                            } catch (Exception unused3) {
                                z = true;
                            }
                            if (uw0Var2.getParent() instanceof v32) {
                                v32 v32Var = (v32) uw0Var2.getParent();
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
            case 2:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                boolean z5 = ((TLObject) obj2) instanceof TLRPC.TL_boolTrue;
                ay0 ay0Var = ((vx0) obj3).d;
                if (!z5) {
                    new h41(ay0Var.r0, ay0Var.G).Z(tL_error).k(true);
                    return;
                }
                sx0 sx0Var = ay0Var.E;
                sx0Var.getClass();
                sx0Var.v("emoji_status_access_requested", uw0.x("cancelled", "status"));
                return;
            case 3:
                ((e) obj2).presentFragment((gw1) obj);
                ((cz0) obj3).c = false;
                return;
            case 4:
                cz0 cz0Var = (cz0) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                bz0 bz0Var = (bz0) obj;
                while (i < arrayList.size()) {
                    if (((zy0) arrayList.get(i)).a == bz0Var) {
                        arrayList.remove(i);
                        i--;
                    }
                    i++;
                }
                cz0Var.invalidate();
                return;
            case 5:
                b11 b11Var = (b11) obj3;
                r01 r01Var = (r01) obj2;
                z01 z01Var = (z01) obj;
                if (b11Var.d.get(Long.valueOf(r01Var.a)) == r01Var && r01Var.k.get(z01Var.a) == z01Var && z01Var.i == null && b11Var.c == 2) {
                    b11Var.r(r01Var, z01Var);
                    return;
                }
                return;
            case 6:
                k51 k51Var = (k51) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                TLObject tLObject = (TLObject) obj;
                if (tL_error2 != null) {
                    k51Var.f.b(false);
                    h41.e0(tL_error2);
                    return;
                } else if (tLObject instanceof TLRPC.TL_boolFalse) {
                    k51Var.f.b(false);
                    pvb.x(null, 2131743476, h41.b0(k51Var), null);
                    return;
                } else {
                    if (k51Var.F != null) {
                        k51Var.getMessagesController().f3(k51Var.getUserConfig().f(), 0, true, null);
                    }
                    k51Var.finishFragment();
                    return;
                }
            case 7:
                v51 v51Var = (v51) obj3;
                TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) obj;
                ArrayList arrayList2 = v51Var.b;
                if (!(((TLObject) obj2) instanceof TLRPC.TL_boolTrue)) {
                    if4.g(new RuntimeException("Unexpected response from server!"), true);
                    return;
                }
                if (arrayList2.contains(tL_businessChatLink)) {
                    arrayList2.remove(tL_businessChatLink);
                    yt7.f(v51Var.a).k(128, new Object[0]);
                }
                v51Var.f();
                return;
            case 8:
                v51 v51Var2 = (v51) obj3;
                TL_account.deleteBusinessChatLink deletebusinesschatlink = new TL_account.deleteBusinessChatLink();
                deletebusinesschatlink.slug = (String) obj2;
                ConnectionsManager.getInstance(v51Var2.a).sendRequest(deletebusinesschatlink, new dm(v51Var2, (TL_account.TL_businessChatLink) obj, (byte) 8));
                return;
            case 9:
                d81 d81Var = (d81) obj3;
                ArrayList arrayList3 = (ArrayList) obj2;
                wd wdVar = (wd) obj;
                while (i < arrayList3.size()) {
                    ((g81) arrayList3.get(i)).a.delete();
                    i++;
                }
                ul.e3(new d41(d81Var, wdVar, b2));
                return;
            case 10:
                f81 f81Var = (f81) obj3;
                Pair pair = (Pair) obj2;
                mkc mkcVar = (mkc) obj;
                HashMap hashMap = f81Var.c;
                if (hashMap == null) {
                    hashMap = new HashMap();
                    f81Var.c = hashMap;
                }
                ArrayList arrayList4 = (ArrayList) hashMap.get(pair);
                if (arrayList4 == null) {
                    HashMap hashMap2 = f81Var.c;
                    arrayList4 = new ArrayList();
                    hashMap2.put(pair, arrayList4);
                }
                arrayList4.add(mkcVar);
                return;
            case 11:
                a91 a91Var = (a91) obj3;
                g81 g81Var = (g81) obj2;
                TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) obj;
                String str7 = "";
                try {
                    try {
                        mediaMetadataRetriever = new MediaMetadataRetriever();
                    } catch (Throwable th) {
                        th = th;
                    }
                    try {
                        try {
                            mediaMetadataRetriever.setDataSource(a91Var.getContext(), Uri.fromFile(g81Var.a));
                            extractMetadata = mediaMetadataRetriever.extractMetadata(7);
                        } catch (Exception e3) {
                            e = e3;
                            str = "";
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
                    str = "";
                }
                try {
                    str7 = mediaMetadataRetriever.extractMetadata(2);
                    try {
                        mediaMetadataRetriever.release();
                    } catch (Throwable unused5) {
                    }
                    str2 = extractMetadata;
                } catch (Exception e5) {
                    e = e5;
                    str = extractMetadata;
                    mediaMetadataRetriever2 = mediaMetadataRetriever;
                    if4.g(e, true);
                    if (mediaMetadataRetriever2 != null) {
                        try {
                            mediaMetadataRetriever2.release();
                        } catch (Throwable unused6) {
                        }
                    }
                    str2 = str;
                    ul.e3(new cf7((Object) a91Var, (Object) g81Var, (Object) tL_documentAttributeAudio, (Object) str2, (Object) str7, (byte) 11));
                    return;
                }
                ul.e3(new cf7((Object) a91Var, (Object) g81Var, (Object) tL_documentAttributeAudio, (Object) str2, (Object) str7, (byte) 11));
                return;
            case 12:
                ((k91) obj3).b.y.finishFragment();
                ((gw1) obj2).l8(((n91) obj).h);
                return;
            case 13:
                ((oa1) obj3).g0((TLObject) obj, (TLRPC.TL_error) obj2);
                return;
            case 14:
                ul.g(((String[]) obj3)[0]);
                new h41(((qy0) obj2).E, (nvb) obj).i(fg6.M0(2131748665, null)).j();
                return;
            case 15:
                ((cg1) obj3).i0((wd) obj2, (TLRPC.User) obj);
                return;
            case 16:
                ((dh1) obj3).U0((TLObject) obj, (TLRPC.TL_error) obj2);
                return;
            case 17:
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj2;
                ul.g(connectedbotstarref.url);
                h41.b0((uh1) obj3).I(R.raw.copy, fg6.M0(2131754318, null), ul.U2(fg6.a0(null, null, 2131754319, ec.J0(connectedbotstarref.commission_permille), ijc.r((TLRPC.User) obj)))).j();
                return;
            case 18:
                ((uh1) obj3).F0((TLObject) obj2, (wd) obj);
                return;
            case 19:
                TLObject tLObject2 = (TLObject) obj2;
                rvb rvbVar = (rvb) obj;
                HashMap hashMap3 = ((bj1) obj3).x;
                if (!(tLObject2 instanceof TLRPC.TL_wallPaper)) {
                    rvbVar.f = true;
                    return;
                }
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) tLObject2;
                String s = df4.s(null, wallPaper.document);
                if (hashMap3.containsKey(s)) {
                    return;
                }
                hashMap3.put(s, rvbVar);
                df4.H(rvbVar.F).Z(wallPaper.document, wallPaper, 1, 1);
                return;
            case 20:
                nj1 nj1Var = (nj1) obj3;
                TLObject tLObject3 = (TLObject) obj;
                if (((TLRPC.TL_error) obj2) == null) {
                    nj1Var.e0 = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvites) tLObject3).invites.get(0);
                }
                nj1Var.d0 = false;
                w96 w96Var = nj1Var.R;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = nj1Var.e0;
                w96Var.setLink(tL_chatInviteExported != null ? tL_chatInviteExported.link : null);
                return;
            case 21:
                ((l9b) obj3).showDialog(pk1.J((nvb) obj, (Activity) obj2, false));
                return;
            case 22:
                pk1 pk1Var = (pk1) obj3;
                TLObject tLObject4 = (TLObject) obj2;
                Activity activity = (Activity) obj;
                if (tLObject4 instanceof TLRPC.TL_payments_starsRevenueAdsAccountUrl) {
                    q11.u(activity, ((TLRPC.TL_payments_starsRevenueAdsAccountUrl) tLObject4).url);
                }
                ul.f3(new uj1(pk1Var, b2), 1000L);
                return;
            case 23:
                km1 km1Var = (km1) obj3;
                wyc.L0(km1Var.getContext(), km1Var.H, (TL_wallet.walletTransaction) obj2, null, null, null, (dm1) obj, km1Var.g1);
                return;
            case 24:
                km1 km1Var2 = (km1) obj3;
                km1Var2.f1.e0(km1Var2, (TLRPC.TL_premiumGiftOption) obj, (String) obj2);
                return;
            case 25:
                ((gw1) obj3).R9((TLRPC.User) obj2, (TLRPC.EmojiStatus) obj);
                return;
            case 26:
                k97 k97Var = (k97) obj2;
                CharacterStyle characterStyle = (CharacterStyle) obj;
                y02 y02Var = ((gw1) obj3).c4;
                if (y02Var != null) {
                    if (characterStyle instanceof fgc) {
                        url = "@";
                    } else if ((characterStyle instanceof URLSpan) && !(characterStyle instanceof rr4)) {
                        url = ((URLSpan) characterStyle).getURL();
                    }
                    y02Var.b(k97Var, url);
                    return;
                }
                return;
            case 27:
                ul.e3(new qk1((lv0) obj, ((gw1) obj3).getMessagesStorage().i0(((TLRPC.TL_contact) obj2).user_id), (byte) 6));
                return;
            case 28:
                gw1 gw1Var = (gw1) obj3;
                TLRPC.SuggestedPost suggestedPost = (TLRPC.SuggestedPost) obj2;
                xj.Q(gw1Var.getParentActivity(), suggestedPost != null ? suggestedPost.schedule_date : 0L, new we((Object) gw1Var, (Object) suggestedPost, obj, (byte) 13), gw1Var.getResourceProvider(), 0).P0();
                return;
            default:
                ((gw1) obj3).q8((ck) obj2, (Runnable) obj);
                return;
        }
    }

    public /* synthetic */ xv0(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }
}
