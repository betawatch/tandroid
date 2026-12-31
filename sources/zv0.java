// default package

import android.app.Activity;
import android.content.Context;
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
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.web.BotWebViewContainer$BotWebViewProxy;
import org.telegram.ui.web.BotWebViewContainer$WebViewProxy;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class zv0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ zv0(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v4, types: [android.media.MediaMetadataRetriever] */
    /* JADX WARN: Type inference failed for: r4v5, types: [android.media.MediaMetadataRetriever] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        String str;
        Throwable th;
        ?? r4;
        MediaMetadataRetriever mediaMetadataRetriever;
        String str2;
        Context context;
        byte b = this.a;
        flb flbVar = flb.b;
        Object obj = 7;
        char c = 7;
        Context context2 = null;
        r4 = null;
        String url = null;
        ?? r42 = 0;
        boolean z2 = true;
        int i = 0;
        Object obj2 = this.c;
        Object obj3 = this.b;
        Object obj4 = this.d;
        switch (b) {
            case 0:
                BotWebViewContainer$BotWebViewProxy botWebViewContainer$BotWebViewProxy = (BotWebViewContainer$BotWebViewProxy) obj4;
                String str3 = (String) obj3;
                String str4 = (String) obj2;
                try {
                    ww0 ww0Var = botWebViewContainer$BotWebViewProxy.a;
                    if (ww0Var != null) {
                        boolean z3 = ww0.U0;
                        ww0Var.C(botWebViewContainer$BotWebViewProxy, ww0Var.d(), str3, str4);
                        return;
                    }
                    return;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            case 1:
                String str5 = (String) obj3;
                String str6 = (String) obj2;
                ww0 ww0Var2 = ((BotWebViewContainer$WebViewProxy) obj4).a;
                if (ww0Var2 != null) {
                    boolean z4 = ww0.U0;
                    if (ww0Var2.s0 || ww0Var2.c == null) {
                        return;
                    }
                    if (ww0Var2.K0 != null && !TextUtils.equals(ww0Var2.getOriginHost(), ww0Var2.K0)) {
                        ww0Var2.e("onWebEventReceived ignore " + str5);
                        return;
                    }
                    ww0Var2.e("onWebEventReceived " + str5 + " " + str6);
                    str5.getClass();
                    switch (str5) {
                        case "actionBarColor":
                        case "navigationBarColor":
                            try {
                                JSONArray b2 = l8i.b(str6);
                                boolean equals = TextUtils.equals(str5, "actionBarColor");
                                int argb = Color.argb((int) Math.round(b2.optDouble(3, 1.0d) * 255.0d), (int) Math.round(b2.optDouble(0)), (int) Math.round(b2.optDouble(1)), (int) Math.round(b2.optDouble(2)));
                                sw0 sw0Var = ww0Var2.a;
                                if (sw0Var != null) {
                                    if (equals) {
                                        sw0Var.s = true;
                                        sw0Var.x = argb;
                                    } else {
                                        sw0Var.w = true;
                                        sw0Var.y = argb;
                                    }
                                    int i2 = sw0.c0;
                                    sw0Var.e();
                                }
                                ww0Var2.c.J(argb, equals);
                                return;
                            } catch (Exception unused) {
                                return;
                            }
                        case "oauth_request":
                            ww0Var2.e("oauth_request " + str6);
                            if (ww0Var2.a != null) {
                                String originHost = ww0Var2.getOriginHost();
                                if (TextUtils.isEmpty(originHost)) {
                                    return;
                                }
                                try {
                                    String optString = l8i.c(str6).optString("url");
                                    ww0Var2.v("oauth_supported", ww0.x(1, "version"));
                                    if (TextUtils.isEmpty(optString)) {
                                        return;
                                    }
                                    fee feeVar = new fee();
                                    feeVar.url = optString;
                                    int i3 = feeVar.flags;
                                    feeVar.in_app_origin = originHost;
                                    feeVar.flags = i3 | 12;
                                    ConnectionsManager.getInstance(ww0Var2.Q).sendRequest(feeVar, new gv0((Object) ww0Var2, (Object) feeVar, (Object) optString, (Object) originHost, (byte) 1), 2);
                                    return;
                                } catch (Exception e2) {
                                    qe4.g(e2, true);
                                    return;
                                }
                            }
                            return;
                        case "siteName":
                            ww0Var2.e("siteName " + str6);
                            sw0 sw0Var2 = ww0Var2.a;
                            if (sw0Var2 != null) {
                                sw0Var2.r = str6;
                                sw0Var2.e();
                                return;
                            }
                            return;
                        case "allowScroll":
                            try {
                                JSONArray b3 = l8i.b(str6);
                                z = b3.optBoolean(0, true);
                                try {
                                    z2 = b3.optBoolean(1, true);
                                } catch (Exception unused2) {
                                }
                            } catch (Exception unused3) {
                                z = true;
                            }
                            if (ww0Var2.getParent() instanceof l22) {
                                l22 l22Var = (l22) ww0Var2.getParent();
                                l22Var.S = z;
                                l22Var.T = z2;
                                return;
                            }
                            return;
                        default:
                            return;
                    }
                }
                return;
            case 2:
                jxb jxbVar = (jxb) obj2;
                boolean d = loa.d(flbVar, (TLObject) obj3);
                cy0 cy0Var = ((xx0) obj4).d;
                if (!d) {
                    new j41(cy0Var.u0, cy0Var.J).Z(jxbVar).k(true);
                    return;
                }
                ux0 ux0Var = cy0Var.H;
                ux0Var.getClass();
                ux0Var.v("emoji_status_access_requested", ww0.x("cancelled", "status"));
                return;
            case 3:
                ((e) obj3).presentFragment((wu1) obj2);
                ((dz0) obj4).c = false;
                return;
            case 4:
                dz0 dz0Var = (dz0) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                cz0 cz0Var = (cz0) obj2;
                while (i < arrayList.size()) {
                    if (((az0) arrayList.get(i)).a == cz0Var) {
                        arrayList.remove(i);
                        i--;
                    }
                    i++;
                }
                dz0Var.invalidate();
                return;
            case 5:
                e11 e11Var = (e11) obj4;
                u01 u01Var = (u01) obj3;
                c11 c11Var = (c11) obj2;
                if (e11Var.d.get(Long.valueOf(u01Var.a)) == u01Var && u01Var.k.get(c11Var.a) == c11Var && c11Var.i == null && e11Var.c == 2) {
                    e11Var.r(u01Var, c11Var);
                    return;
                }
                return;
            case 6:
                m51 m51Var = (m51) obj4;
                jxb jxbVar2 = (jxb) obj3;
                TLObject tLObject = (TLObject) obj2;
                if (jxbVar2 != null) {
                    m51Var.f.b(false);
                    j41.c0(jxbVar2);
                    return;
                } else if (loa.d(flb.a, tLObject)) {
                    m51Var.f.b(false);
                    loa.v(null, 2131743292, j41.b0(m51Var), null);
                    return;
                } else {
                    if (m51Var.I != null) {
                        m51Var.getMessagesController().i3(m51Var.getUserConfig().f(), 0, true, null);
                    }
                    m51Var.finishFragment();
                    return;
                }
            case 7:
                x51 x51Var = (x51) obj4;
                lnb lnbVar = (lnb) obj2;
                ArrayList arrayList2 = x51Var.b;
                if (!loa.d(flbVar, (TLObject) obj3)) {
                    qe4.g(new RuntimeException("Unexpected response from server!"), true);
                    return;
                }
                if (arrayList2.contains(lnbVar)) {
                    arrayList2.remove(lnbVar);
                    ws7.f(x51Var.a).k(128, new Object[0]);
                }
                x51Var.f();
                return;
            case 8:
                x51 x51Var2 = (x51) obj4;
                bwd bwdVar = new bwd();
                bwdVar.slug = (String) obj3;
                ConnectionsManager.getInstance(x51Var2.a).sendRequest(bwdVar, new ym(x51Var2, (lnb) obj2, (byte) 8));
                return;
            case 9:
                h81 h81Var = (h81) obj4;
                ArrayList arrayList3 = (ArrayList) obj3;
                bf bfVar = (bf) obj2;
                while (i < arrayList3.size()) {
                    ((k81) arrayList3.get(i)).a.delete();
                    i++;
                }
                pm.h3(new p11(h81Var, bfVar, c));
                return;
            case 10:
                j81 j81Var = (j81) obj4;
                Pair pair = (Pair) obj3;
                yjf yjfVar = (yjf) obj2;
                HashMap hashMap = j81Var.c;
                if (hashMap == null) {
                    hashMap = new HashMap();
                    j81Var.c = hashMap;
                }
                ArrayList arrayList4 = (ArrayList) hashMap.get(pair);
                if (arrayList4 == null) {
                    HashMap hashMap2 = j81Var.c;
                    arrayList4 = new ArrayList();
                    hashMap2.put(pair, arrayList4);
                }
                arrayList4.add(yjfVar);
                return;
            case 11:
                e91 e91Var = (e91) obj4;
                k81 k81Var = (k81) obj3;
                TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) obj2;
                String str7 = "";
                try {
                    try {
                        try {
                            mediaMetadataRetriever = new MediaMetadataRetriever();
                            try {
                                try {
                                    Uri fromFile = Uri.fromFile(k81Var.a);
                                    context = e91Var.getContext();
                                    mediaMetadataRetriever.setDataSource(context, fromFile);
                                    str2 = mediaMetadataRetriever.extractMetadata(7);
                                } catch (Throwable th2) {
                                    th = th2;
                                    r4 = mediaMetadataRetriever;
                                    if (r4 == 0) {
                                        throw th;
                                    }
                                    try {
                                        r4.release();
                                        throw th;
                                    } catch (Throwable unused4) {
                                        throw th;
                                    }
                                }
                            } catch (Exception e3) {
                                e = e3;
                                str2 = "";
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            r4 = context2;
                        }
                    } catch (Exception e4) {
                        e = e4;
                        str = "";
                    }
                } catch (Throwable unused5) {
                }
                try {
                    str7 = mediaMetadataRetriever.extractMetadata(2);
                    mediaMetadataRetriever.release();
                    obj = str2;
                    context2 = context;
                } catch (Exception e5) {
                    e = e5;
                    r42 = mediaMetadataRetriever;
                    str = str2;
                    qe4.g(e, true);
                    obj = str;
                    context2 = r42;
                    if (r42 != 0) {
                        r42.release();
                        obj = str;
                        context2 = r42;
                    }
                    pm.h3(new vd7((Object) e91Var, (Object) k81Var, (Object) tL_documentAttributeAudio, obj, (Object) str7, (byte) 11));
                    return;
                }
                pm.h3(new vd7((Object) e91Var, (Object) k81Var, (Object) tL_documentAttributeAudio, obj, (Object) str7, (byte) 11));
                return;
            case 12:
                ((n91) ((r31) obj4).c).y.finishFragment();
                ((wu1) obj3).w8(((o91) obj2).h);
                return;
            case 13:
                ((la1) obj4).n0((jxb) obj3, (TLObject) obj2);
                return;
            case 14:
                pm.g(((String[]) obj4)[0]);
                new j41(((sy0) obj3).H, (wue) obj2).i(rf6.M0(2131748557, null)).j();
                return;
            case 15:
                ((yf1) obj4).p0((bf) obj3, (s8d) obj2);
                return;
            case 16:
                ((vg1) obj4).c1((jxb) obj3, (TLObject) obj2);
                return;
            case 17:
                iub iubVar = (iub) obj3;
                pm.g(iubVar.url);
                j41.b0((mh1) obj4).I(R.raw.copy, rf6.M0(2131754318, null), pm.X2(rf6.a0(null, null, 2131754319, fc.R0(iubVar.commission_permille), iif.r((s8d) obj2)))).j();
                return;
            case 18:
                ((mh1) obj4).N0((TLObject) obj3, (bf) obj2);
                return;
            case 19:
                TLObject tLObject2 = (TLObject) obj3;
                zue zueVar = (zue) obj2;
                HashMap hashMap3 = ((ri1) obj4).x;
                if (!(tLObject2 instanceof mbd)) {
                    zueVar.f = true;
                    return;
                }
                ibd ibdVar = (ibd) tLObject2;
                String t = le4.t(null, ibdVar.document);
                if (hashMap3.containsKey(t)) {
                    return;
                }
                hashMap3.put(t, zueVar);
                le4.I(zueVar.I).a0(ibdVar.document, ibdVar, 1, 1);
                return;
            case 20:
                ej1 ej1Var = (ej1) obj4;
                TLObject tLObject3 = (TLObject) obj2;
                if (((jxb) obj3) == null) {
                    ej1Var.g0 = ((umd) tLObject3).invites.get(0);
                }
                ej1Var.f0 = false;
                w86 w86Var = ej1Var.T;
                kxb kxbVar = ej1Var.g0;
                w86Var.setLink(kxbVar != null ? kxbVar.link : null);
                return;
            case 21:
                ((t4b) obj4).showDialog(gk1.J((wue) obj2, (Activity) obj3, false));
                return;
            case 22:
                gk1 gk1Var = (gk1) obj4;
                TLObject tLObject4 = (TLObject) obj3;
                Activity activity = (Activity) obj2;
                if (tLObject4 instanceof qrd) {
                    j4h.u(activity, ((qrd) tLObject4).url);
                }
                pm.i3(new mj1(gk1Var, (byte) 6), 1000L);
                return;
            case 23:
                ((wu1) obj4).ca((s8d) obj3, (rwb) obj2);
                return;
            case 24:
                z77 z77Var = (z77) obj3;
                CharacterStyle characterStyle = (CharacterStyle) obj2;
                tz1 tz1Var = ((wu1) obj4).g4;
                if (tz1Var != null) {
                    if (characterStyle instanceof hff) {
                        url = "@";
                    } else if ((characterStyle instanceof URLSpan) && !(characterStyle instanceof tq4)) {
                        url = ((URLSpan) characterStyle).getURL();
                    }
                    tz1Var.b(z77Var, url);
                    return;
                }
                return;
            case 25:
                pm.h3(new xi1((nv0) obj2, ((wu1) obj4).getMessagesStorage().k0(((jub) obj3).user_id), (byte) 9));
                return;
            case 26:
                wu1 wu1Var = (wu1) obj4;
                b1d b1dVar = (b1d) obj3;
                sk.Q(wu1Var.getParentActivity(), b1dVar != null ? b1dVar.schedule_date : 0L, new cg((Object) wu1Var, (Object) b1dVar, obj2, (byte) 13), wu1Var.getResourceProvider(), 0).u();
                return;
            case 27:
                ((wu1) obj4).B8((wk) obj3, (Runnable) obj2);
                return;
            case 28:
                ((wu1) obj4).x9((TLObject) obj3, (s8d) obj2);
                return;
            default:
                ((ny9) obj3).dismiss();
                ((wu1) obj4).presentFragment(ProfileActivity.m3(((s8d) obj2).id));
                return;
        }
    }
}
