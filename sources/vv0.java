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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.web.BotWebViewContainer$BotWebViewProxy;
import org.telegram.ui.web.BotWebViewContainer$WebViewProxy;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class vv0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ vv0(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r4v11, types: [android.media.MediaMetadataRetriever] */
    /* JADX WARN: Type inference failed for: r4v12, types: [android.media.MediaMetadataRetriever] */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v31 */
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
        xfb xfbVar = xfb.b;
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
                    sw0 sw0Var = botWebViewContainer$BotWebViewProxy.a;
                    if (sw0Var != null) {
                        boolean z3 = sw0.U0;
                        sw0Var.C(botWebViewContainer$BotWebViewProxy, sw0Var.d(), str3, str4);
                        return;
                    }
                    return;
                } catch (Exception e) {
                    xc4.g(e, true);
                    return;
                }
            case 1:
                String str5 = (String) obj3;
                String str6 = (String) obj2;
                sw0 sw0Var2 = ((BotWebViewContainer$WebViewProxy) obj4).a;
                if (sw0Var2 != null) {
                    boolean z4 = sw0.U0;
                    if (sw0Var2.s0 || sw0Var2.c == null) {
                        return;
                    }
                    if (sw0Var2.K0 != null && !TextUtils.equals(sw0Var2.getOriginHost(), sw0Var2.K0)) {
                        sw0Var2.e("onWebEventReceived ignore " + str5);
                        return;
                    }
                    sw0Var2.e("onWebEventReceived " + str5 + " " + str6);
                    str5.getClass();
                    switch (str5) {
                        case "actionBarColor":
                        case "navigationBarColor":
                            try {
                                JSONArray b2 = y8i.b(str6);
                                boolean equals = TextUtils.equals(str5, "actionBarColor");
                                int argb = Color.argb((int) Math.round(b2.optDouble(3, 1.0d) * 255.0d), (int) Math.round(b2.optDouble(0)), (int) Math.round(b2.optDouble(1)), (int) Math.round(b2.optDouble(2)));
                                ow0 ow0Var = sw0Var2.a;
                                if (ow0Var != null) {
                                    if (equals) {
                                        ow0Var.s = true;
                                        ow0Var.x = argb;
                                    } else {
                                        ow0Var.w = true;
                                        ow0Var.y = argb;
                                    }
                                    int i2 = ow0.c0;
                                    ow0Var.e();
                                }
                                sw0Var2.c.o0(argb, equals);
                                return;
                            } catch (Exception unused) {
                                return;
                            }
                        case "oauth_request":
                            sw0Var2.e("oauth_request " + str6);
                            if (sw0Var2.a != null) {
                                String originHost = sw0Var2.getOriginHost();
                                if (TextUtils.isEmpty(originHost)) {
                                    return;
                                }
                                try {
                                    String optString = y8i.c(str6).optString("url");
                                    sw0Var2.v("oauth_supported", sw0.x(1, "version"));
                                    if (TextUtils.isEmpty(optString)) {
                                        return;
                                    }
                                    lee leeVar = new lee();
                                    leeVar.url = optString;
                                    leeVar.flags |= 4;
                                    leeVar.in_app_origin = originHost;
                                    ConnectionsManager.getInstance(sw0Var2.Q).sendRequest(leeVar, new cv0((Object) sw0Var2, (Object) leeVar, (Object) optString, (Object) originHost, (byte) 1), 2);
                                    return;
                                } catch (Exception e2) {
                                    xc4.g(e2, true);
                                    return;
                                }
                            }
                            return;
                        case "siteName":
                            sw0Var2.e("siteName " + str6);
                            ow0 ow0Var2 = sw0Var2.a;
                            if (ow0Var2 != null) {
                                ow0Var2.r = str6;
                                ow0Var2.e();
                                return;
                            }
                            return;
                        case "allowScroll":
                            try {
                                JSONArray b3 = y8i.b(str6);
                                z = b3.optBoolean(0, true);
                                try {
                                    z2 = b3.optBoolean(1, true);
                                } catch (Exception unused2) {
                                }
                            } catch (Exception unused3) {
                                z = true;
                            }
                            if (sw0Var2.getParent() instanceof y12) {
                                y12 y12Var = (y12) sw0Var2.getParent();
                                y12Var.S = z;
                                y12Var.T = z2;
                                return;
                            }
                            return;
                        default:
                            return;
                    }
                }
                return;
            case 2:
                bvb bvbVar = (bvb) obj2;
                boolean b4 = dja.b(xfbVar, (TLObject) obj3);
                xx0 xx0Var = (xx0) ((mi4) obj4).e;
                if (!b4) {
                    new d41(xx0Var.u0, xx0Var.J).Z(bvbVar).k(true);
                    return;
                }
                qx0 qx0Var = xx0Var.H;
                qx0Var.getClass();
                qx0Var.v("emoji_status_access_requested", sw0.x("cancelled", "status"));
                return;
            case 3:
                ((e) obj3).presentFragment((ku1) obj2);
                ((yy0) obj4).c = false;
                return;
            case 4:
                yy0 yy0Var = (yy0) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                xy0 xy0Var = (xy0) obj2;
                while (i < arrayList.size()) {
                    if (((vy0) arrayList.get(i)).a == xy0Var) {
                        arrayList.remove(i);
                        i--;
                    }
                    i++;
                }
                yy0Var.invalidate();
                return;
            case 5:
                z01 z01Var = (z01) obj4;
                p01 p01Var = (p01) obj3;
                x01 x01Var = (x01) obj2;
                if (z01Var.d.get(Long.valueOf(p01Var.a)) == p01Var && p01Var.k.get(x01Var.a) == x01Var && x01Var.i == null && z01Var.c == 2) {
                    z01Var.r(p01Var, x01Var);
                    return;
                }
                return;
            case 6:
                g51 g51Var = (g51) obj4;
                bvb bvbVar2 = (bvb) obj3;
                TLObject tLObject = (TLObject) obj2;
                if (bvbVar2 != null) {
                    g51Var.f.b(false);
                    d41.c0(bvbVar2);
                    return;
                } else if (dja.b(xfb.a, tLObject)) {
                    g51Var.f.b(false);
                    dja.u(null, 2131743230, d41.b0(g51Var), null);
                    return;
                } else {
                    if (g51Var.I != null) {
                        g51Var.getMessagesController().i3(g51Var.getUserConfig().f(), 0, true, null);
                    }
                    g51Var.finishFragment();
                    return;
                }
            case 7:
                r51 r51Var = (r51) obj4;
                cib cibVar = (cib) obj2;
                ArrayList arrayList2 = r51Var.b;
                if (!dja.b(xfbVar, (TLObject) obj3)) {
                    xc4.g(new RuntimeException("Unexpected response from server!"), true);
                    return;
                }
                if (arrayList2.contains(cibVar)) {
                    arrayList2.remove(cibVar);
                    jq7.f(r51Var.a).k(128, new Object[0]);
                }
                r51Var.f();
                return;
            case 8:
                r51 r51Var2 = (r51) obj4;
                gwd gwdVar = new gwd();
                gwdVar.slug = (String) obj3;
                ConnectionsManager.getInstance(r51Var2.a).sendRequest(gwdVar, new ym(r51Var2, (cib) obj2, (byte) 8));
                return;
            case 9:
                b81 b81Var = (b81) obj4;
                ArrayList arrayList3 = (ArrayList) obj3;
                bf bfVar = (bf) obj2;
                while (i < arrayList3.size()) {
                    ((e81) arrayList3.get(i)).a.delete();
                    i++;
                }
                pm.h3(new k11(b81Var, bfVar, c));
                return;
            case 10:
                d81 d81Var = (d81) obj4;
                Pair pair = (Pair) obj3;
                xjf xjfVar = (xjf) obj2;
                HashMap hashMap = d81Var.c;
                if (hashMap == null) {
                    hashMap = new HashMap();
                    d81Var.c = hashMap;
                }
                ArrayList arrayList4 = (ArrayList) hashMap.get(pair);
                if (arrayList4 == null) {
                    HashMap hashMap2 = d81Var.c;
                    arrayList4 = new ArrayList();
                    hashMap2.put(pair, arrayList4);
                }
                arrayList4.add(xjfVar);
                return;
            case 11:
                y81 y81Var = (y81) obj4;
                e81 e81Var = (e81) obj3;
                gsb gsbVar = (gsb) obj2;
                String str7 = "";
                try {
                    try {
                        try {
                            mediaMetadataRetriever = new MediaMetadataRetriever();
                            try {
                                try {
                                    Uri fromFile = Uri.fromFile(e81Var.a);
                                    context = y81Var.getContext();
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
                    xc4.g(e, true);
                    obj = str;
                    context2 = r42;
                    if (r42 != 0) {
                        r42.release();
                        obj = str;
                        context2 = r42;
                    }
                    pm.h3(new ib7((Object) y81Var, (Object) e81Var, (Object) gsbVar, obj, (Object) str7, (byte) 11));
                    return;
                }
                pm.h3(new ib7((Object) y81Var, (Object) e81Var, (Object) gsbVar, obj, (Object) str7, (byte) 11));
                return;
            case 12:
                ((h91) ((l31) obj4).c).y.finishFragment();
                ((ku1) obj3).w8(((i91) obj2).h);
                return;
            case 13:
                ((fa1) obj4).m0((bvb) obj3, (TLObject) obj2);
                return;
            case 14:
                pm.g(((String[]) obj4)[0]);
                new d41(((ny0) obj3).H, (ave) obj2).i(md6.M0(2131748557, null)).j();
                return;
            case 15:
                ((sf1) obj4).p0((bf) obj3, (w8d) obj2);
                return;
            case 16:
                ((pg1) obj4).c1((bvb) obj3, (TLObject) obj2);
                return;
            case 17:
                opb opbVar = (opb) obj3;
                pm.g(opbVar.url);
                d41.b0((gh1) obj4).I(R.raw.copy, md6.M0(2131754318, null), pm.X2(md6.a0(null, null, 2131754319, fc.R0(opbVar.commission_permille), hif.r((w8d) obj2)))).j();
                return;
            case 18:
                ((gh1) obj4).N0((TLObject) obj3, (bf) obj2);
                return;
            case 19:
                TLObject tLObject2 = (TLObject) obj3;
                dve dveVar = (dve) obj2;
                HashMap hashMap3 = ((ki1) obj4).x;
                if (!(tLObject2 instanceof qbd)) {
                    dveVar.f = true;
                    return;
                }
                mbd mbdVar = (mbd) tLObject2;
                String t = sc4.t(null, mbdVar.document);
                if (hashMap3.containsKey(t)) {
                    return;
                }
                hashMap3.put(t, dveVar);
                sc4.I(dveVar.I).a0(mbdVar.document, mbdVar, 1, 1);
                return;
            case 20:
                xi1 xi1Var = (xi1) obj4;
                TLObject tLObject3 = (TLObject) obj2;
                if (((bvb) obj3) == null) {
                    xi1Var.g0 = ((zmd) tLObject3).invites.get(0);
                }
                xi1Var.f0 = false;
                s66 s66Var = xi1Var.T;
                cvb cvbVar = xi1Var.g0;
                s66Var.setLink(cvbVar != null ? cvbVar.link : null);
                return;
            case 21:
                ((tza) obj4).showDialog(zj1.J((ave) obj2, (Activity) obj3, false));
                return;
            case 22:
                zj1 zj1Var = (zj1) obj4;
                TLObject tLObject4 = (TLObject) obj3;
                Activity activity = (Activity) obj2;
                if (tLObject4 instanceof vrd) {
                    i4h.u(activity, ((vrd) tLObject4).url);
                }
                pm.i3(new fj1(zj1Var, (byte) 6), 1000L);
                return;
            case 23:
                ((ku1) obj4).ca((w8d) obj3, (xtb) obj2);
                return;
            case 24:
                n57 n57Var = (n57) obj3;
                CharacterStyle characterStyle = (CharacterStyle) obj2;
                gz1 gz1Var = ((ku1) obj4).g4;
                if (gz1Var != null) {
                    if (characterStyle instanceof gff) {
                        url = "@";
                    } else if ((characterStyle instanceof URLSpan) && !(characterStyle instanceof zo4)) {
                        url = ((URLSpan) characterStyle).getURL();
                    }
                    gz1Var.b(n57Var, url);
                    return;
                }
                return;
            case 25:
                pm.h3(new qi1((jv0) obj2, ((ku1) obj4).getMessagesStorage().k0(((ppb) obj3).user_id), (byte) 9));
                return;
            case 26:
                ku1 ku1Var = (ku1) obj4;
                g1d g1dVar = (g1d) obj3;
                sk.Q(ku1Var.getParentActivity(), g1dVar != null ? g1dVar.schedule_date : 0L, new eg((Object) ku1Var, (Object) g1dVar, obj2, (byte) 13), ku1Var.getResourceProvider(), 0).K();
                return;
            case 27:
                ((ku1) obj4).B8((wk) obj3, (Runnable) obj2);
                return;
            case 28:
                ((ku1) obj4).x9((TLObject) obj3, (w8d) obj2);
                return;
            default:
                ((fu9) obj3).dismiss();
                ((ku1) obj4).presentFragment(ProfileActivity.m3(((w8d) obj2).id));
                return;
        }
    }
}
