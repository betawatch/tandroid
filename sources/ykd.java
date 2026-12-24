// default package

import android.app.Activity;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import android.webkit.ValueCallback;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import org.json.JSONObject;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tlgen.TLMethod_account_toggleWebBrowserSettingsException;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.utils.twidget.x;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ykd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ykd(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        SQLiteCursor sQLiteCursor;
        ArrayList arrayList;
        et7 et7Var = (et7) this.b;
        lod lodVar = (lod) this.c;
        long j = lodVar.c;
        int i = lodVar.d;
        ArrayList arrayList2 = new ArrayList();
        SQLiteCursor sQLiteCursor2 = null;
        r11 = null;
        r11 = null;
        SQLiteCursor sQLiteCursor3 = null;
        SQLiteCursor sQLiteCursor4 = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabase = et7Var.b;
                Locale locale = Locale.US;
                SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT local FROM widget_state WHERE uid = " + j + " AND mid = " + i, new Object[0]);
                try {
                    if (queryFinalized.next() && !queryFinalized.isNull(0)) {
                        sQLiteCursor3 = queryFinalized.stringValue(0);
                    }
                    queryFinalized.dispose();
                    SQLiteCursor queryFinalized2 = et7Var.b.queryFinalized("SELECT width, height, anchor FROM widget_heights WHERE uid = " + j + " AND mid = " + i + " ORDER BY date DESC", new Object[0]);
                    while (queryFinalized2.next()) {
                        try {
                            arrayList2.add(new int[]{queryFinalized2.intValue(0), queryFinalized2.intValue(1), queryFinalized2.intValue(2)});
                        } catch (Exception e) {
                            SQLiteCursor sQLiteCursor5 = sQLiteCursor3;
                            sQLiteCursor4 = queryFinalized2;
                            e = e;
                            sQLiteCursor = sQLiteCursor5;
                            et7Var.p(e, true);
                            if (sQLiteCursor4 != null) {
                                sQLiteCursor4.dispose();
                            }
                            sQLiteCursor2 = sQLiteCursor;
                            Object[] objArr = {sQLiteCursor2, arrayList2};
                            arrayList = (ArrayList) objArr[1];
                            if (!arrayList.isEmpty()) {
                            }
                            cn.g3(new ykd(lodVar, objArr, (byte) 12));
                        } catch (Throwable th) {
                            th = th;
                            sQLiteCursor2 = queryFinalized2;
                            if (sQLiteCursor2 != null) {
                                sQLiteCursor2.dispose();
                            }
                            throw th;
                        }
                    }
                    queryFinalized2.dispose();
                    sQLiteCursor2 = sQLiteCursor3;
                } catch (Exception e2) {
                    e = e2;
                    sQLiteCursor = sQLiteCursor3;
                    sQLiteCursor4 = queryFinalized;
                } catch (Throwable th2) {
                    th = th2;
                    sQLiteCursor2 = queryFinalized;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e3) {
            e = e3;
            sQLiteCursor = null;
        }
        Object[] objArr2 = {sQLiteCursor2, arrayList2};
        arrayList = (ArrayList) objArr2[1];
        if (!arrayList.isEmpty()) {
            mod k = ood.k(lodVar.a());
            synchronized (k) {
                if (k.a.isEmpty()) {
                    for (int i2 = 0; i2 < arrayList.size() && i2 < 4; i2++) {
                        k.a.add((int[]) arrayList.get(i2));
                    }
                }
            }
        }
        cn.g3(new ykd(lodVar, objArr2, (byte) 12));
    }

    /* JADX WARN: Code restructure failed: missing block: B:293:?, code lost:
    
        return;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        TLRPC.WebPage webPage;
        pp1 pp1Var;
        InputStream inputStream;
        String str;
        StringBuilder sb;
        TL_bots.TL_botProfileWidget tL_botProfileWidget;
        wod wodVar;
        bpd bpdVar;
        wod wodVar2;
        e T;
        wod wodVar3;
        byte b = 2;
        TLRPC.WebPage webPage2 = null;
        r5 = null;
        r5 = null;
        View view = null;
        switch (this.a) {
            case 0:
                ((vv) this.b).j0.a((Integer) this.c);
                return;
            case 1:
                c8 c8Var = (c8) this.b;
                c8Var.setEnabled(((qld) this.c).b() != null);
                c8Var.animate().alpha(c8Var.isEnabled() ? 1.0f : 0.5f);
                return;
            case 2:
                jld jldVar = (jld) this.b;
                String str2 = (String) this.c;
                pq7 messagesController = jldVar.getMessagesController();
                messagesController.getClass();
                TLMethod_account_toggleWebBrowserSettingsException tLMethod_account_toggleWebBrowserSettingsException = new TLMethod_account_toggleWebBrowserSettingsException();
                tLMethod_account_toggleWebBrowserSettingsException.url = str2;
                tLMethod_account_toggleWebBrowserSettingsException.delete = true;
                messagesController.getConnectionsManager().sendRequestTyped(tLMethod_account_toggleWebBrowserSettingsException, new yl7(messagesController, b));
                jldVar.a.j3.O(true);
                return;
            case 3:
                qld qldVar = (qld) this.b;
                TLObject tLObject = (TLObject) this.c;
                int i = qldVar.a;
                qldVar.g = true;
                if (tLObject instanceof TLRPC.TL_messages_webPage) {
                    TLRPC.TL_messages_webPage tL_messages_webPage = (TLRPC.TL_messages_webPage) tLObject;
                    pq7.v1(i).o4(tL_messages_webPage.users, false);
                    pq7.v1(i).h4(tL_messages_webPage.chats, false);
                    webPage = tL_messages_webPage.webpage;
                    qldVar.h = webPage;
                } else {
                    if (tLObject instanceof TLRPC.TL_webPage) {
                        webPage = (TLRPC.TL_webPage) tLObject;
                        if (webPage.cached_page instanceof TL_iv.TL_page) {
                            qldVar.h = webPage;
                        }
                    }
                    qldVar.h = null;
                    webPage = null;
                }
                if (webPage == null || webPage.cached_page != null) {
                    webPage2 = webPage;
                } else {
                    qldVar.h = null;
                }
                if (!yxa.r0 && webPage2 != null && (pp1Var = qldVar.l) != null) {
                    pp1Var.run();
                }
                qldVar.c();
                return;
            case 4:
                ((qld) this.b).m.remove((ykd) this.c);
                return;
            case 5:
                final jmd jmdVar = (jmd) this.b;
                jmdVar.e.b.evaluateJavascript((String) this.c, new ValueCallback() { // from class: imd
                    @Override // android.webkit.ValueCallback
                    public final void onReceiveValue(Object obj) {
                        String str3 = (String) obj;
                        jmd jmdVar2 = jmd.this;
                        String[] strArr = jmdVar2.c;
                        strArr[0] = strArr[0].replace(jmdVar2.d, "/signature/".concat(str3.substring(1, str3.length() - 1)));
                        jmdVar2.b.countDown();
                    }
                });
                return;
            case 6:
                smd smdVar = (smd) this.b;
                rmd rmdVar = (rmd) this.c;
                smdVar.getClass();
                byte[] bArr = new byte[65536];
                try {
                    inputStream = rmdVar.b.getInputStream();
                } catch (Exception unused) {
                    smdVar.d(rmdVar, true);
                    return;
                }
                while (true) {
                    synchronized (smdVar.a) {
                        while (!smdVar.u && smdVar.m.get(Integer.valueOf(rmdVar.a)) == rmdVar && (!smdVar.t || !rmdVar.e || rmdVar.c == 0)) {
                            smdVar.a.wait();
                        }
                        if (!smdVar.u && smdVar.m.get(Integer.valueOf(rmdVar.a)) == rmdVar) {
                            int read = inputStream.read(bArr, 0, (int) Math.min(65536L, rmdVar.c));
                            if (read < 0) {
                                smdVar.d(rmdVar, true);
                                return;
                            }
                            if (read != 0) {
                                byte[] bArr2 = new byte[read];
                                System.arraycopy(bArr, 0, bArr2, 0, read);
                                synchronized (smdVar.a) {
                                    if (!smdVar.u && smdVar.m.get(Integer.valueOf(rmdVar.a)) == rmdVar && smdVar.t) {
                                        rmdVar.c -= read;
                                        smdVar.n(2, rmdVar.a, bArr2);
                                    }
                                }
                            }
                        }
                        smdVar.d(rmdVar, true);
                        return;
                    }
                }
                return;
            case 7:
                smd smdVar2 = (smd) this.b;
                String str3 = (String) this.c;
                smdVar2.getClass();
                try {
                    byte[] decode = Base64.decode(str3.substring(14), 2);
                    if (decode.length < 8 || decode.length > 1048584) {
                        smdVar2.h();
                    } else {
                        smdVar2.m(decode);
                    }
                    return;
                } catch (IllegalArgumentException e) {
                    tk4.g(e, true);
                    smdVar2.h();
                    return;
                }
            case 8:
                ((smd) this.b).m((byte[]) this.c);
                return;
            case 9:
                knd kndVar = (knd) this.b;
                String str4 = (String) this.c;
                lnd lndVar = kndVar.a;
                Activity parentActivity = lndVar.getParentActivity();
                fi7 fi7Var = lndVar.n;
                if (parentActivity != null) {
                    if (g41.a) {
                        tk4.b(str4);
                    }
                    str4.getClass();
                    if (str4.equals("share_game")) {
                        fi7Var.k.with_my_score = false;
                    } else if (str4.equals("share_score")) {
                        fi7Var.k.with_my_score = true;
                    }
                    lndVar.showDialog(jxa.C0(lndVar.getParentActivity(), fi7Var, null, false, lndVar.h));
                    return;
                }
                return;
            case 10:
                lod lodVar = (lod) this.b;
                TLRPC.TL_messageMediaWidget tL_messageMediaWidget = (TLRPC.TL_messageMediaWidget) this.c;
                lodVar.t = tL_messageMediaWidget;
                lodVar.s = tL_messageMediaWidget.public_data_hash;
                ood.a(lodVar, ood.C(tL_messageMediaWidget.chat_data), ood.C(tL_messageMediaWidget.public_data));
                return;
            case 11:
                a();
                return;
            case 12:
                lod lodVar2 = (lod) this.b;
                String str5 = (String) ((Object[]) this.c)[0];
                HashMap hashMap = ood.c;
                lodVar2.B = true;
                String a = lodVar2.a();
                if (str5 != null && !hashMap.containsKey(a)) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("local", new JSONObject(str5));
                        hashMap.put(a, jSONObject);
                    } catch (Exception e2) {
                        tk4.g(e2, true);
                    }
                }
                wod wodVar4 = lodVar2.v;
                if (wodVar4 != null) {
                    JSONObject jSONObject2 = (JSONObject) hashMap.get(a);
                    try {
                        str = xo6.D0().y.toLanguageTag();
                    } catch (Exception unused2) {
                        str = null;
                    }
                    String jSONObject3 = jSONObject2 != null ? jSONObject2.toString() : null;
                    wodVar4.s = str;
                    wodVar4.t = jSONObject3;
                }
                z3a z3aVar = lodVar2.w;
                if (z3aVar != null && (wodVar4 == null || wodVar4.h <= 0)) {
                    z3aVar.q0("cached heights read");
                }
                if (lodVar2.C) {
                    lodVar2.C = false;
                    if (lodVar2.z > 0 && wodVar4 != null) {
                        ood.A(lodVar2);
                    }
                }
                ood.o();
                return;
            case 13:
                TLObject tLObject2 = (TLObject) this.b;
                nod nodVar = (nod) this.c;
                ConcurrentHashMap concurrentHashMap = ood.a;
                TLRPC.messages_WidgetPublicData messages_widgetpublicdata = tLObject2 instanceof TLRPC.messages_WidgetPublicData ? (TLRPC.messages_WidgetPublicData) tLObject2 : null;
                nodVar.f = 0;
                long j = nodVar.b;
                int i2 = nodVar.a;
                long j2 = nodVar.c;
                HashMap hashMap2 = ood.k;
                if (j2 != 0) {
                    sb = new StringBuilder();
                    sb.append(i2);
                    sb.append("/bot");
                    sb.append(j2);
                } else {
                    sb = new StringBuilder();
                    sb.append(i2);
                    sb.append("/");
                    sb.append(j);
                }
                if (hashMap2.get(sb.toString()) == nodVar) {
                    if (messages_widgetpublicdata != null) {
                        int i3 = messages_widgetpublicdata.period;
                        nodVar.e = i3 <= 0 ? 30 : Math.max(5, Math.min(3600, i3));
                        if (messages_widgetpublicdata instanceof TLRPC.TL_messages_widgetPublicData) {
                            TLRPC.TL_messages_widgetPublicData tL_messages_widgetPublicData = (TLRPC.TL_messages_widgetPublicData) messages_widgetpublicdata;
                            long j3 = tL_messages_widgetPublicData.hash;
                            nodVar.d = j3;
                            String str6 = tL_messages_widgetPublicData.data;
                            if (j2 != 0) {
                                String C = ood.C(str6);
                                for (lod lodVar3 : concurrentHashMap.values()) {
                                    if (lodVar3.o && lodVar3.b == i2 && lodVar3.n == j2) {
                                        lodVar3.s = j3;
                                        ood.a(lodVar3, lodVar3.q, C);
                                    }
                                }
                                TLRPC.UserFull b2 = pq7.v1(i2).b2(j2);
                                if (b2 != null && (tL_botProfileWidget = b2.bot_profile_widget) != null) {
                                    tL_botProfileWidget.public_data = str6;
                                    tL_botProfileWidget.public_data_hash = j3;
                                }
                            } else {
                                String C2 = ood.C(str6);
                                for (lod lodVar4 : concurrentHashMap.values()) {
                                    if (lodVar4.b == i2 && lodVar4.l == j && !lodVar4.k && (!TextUtils.equals(lodVar4.r, C2) || lodVar4.s != j3)) {
                                        lodVar4.s = j3;
                                        ood.a(lodVar4, lodVar4.q, C2);
                                        TLRPC.TL_messageMediaWidget tL_messageMediaWidget2 = lodVar4.t;
                                        if (tL_messageMediaWidget2 != null) {
                                            tL_messageMediaWidget2.public_data_hash = j3;
                                        }
                                        long j4 = j3;
                                        et7 a0 = et7.a0(i2);
                                        a0.a.b(new sg2(a0, lodVar4.d, lodVar4.c, str6 == null ? "" : str6, j4, (String) null));
                                        j3 = j4;
                                    }
                                }
                            }
                        }
                    }
                    cn.h3(nodVar.g, nodVar.e * 1000);
                    return;
                }
                return;
            case 14:
                ((x) this.b).r((sod) this.c, "did not make a session in 15000 ms");
                return;
            case 15:
                z zVar = (z) this.b;
                String str7 = (String) this.c;
                if (zVar.A || (wodVar = zVar.R) == null || (bpdVar = wodVar.g) == null) {
                    return;
                }
                if (bpdVar.F || (bpdVar.w && bpdVar.E)) {
                    bpdVar.a.setCursor(str7);
                    return;
                }
                return;
            case 16:
                z zVar2 = (z) this.b;
                JSONObject jSONObject4 = (JSONObject) this.c;
                if (zVar2.A || (wodVar2 = zVar2.R) == null || wodVar2.d == null) {
                    return;
                }
                lod g = ood.g(wodVar2);
                String optString = jSONObject4.optString("kind");
                byte b3 = 3;
                if (!"openLink".equals(optString) && !"openTelegramLink".equals(optString)) {
                    if ("haptic".equals(optString)) {
                        if (g != null && g.z != 0) {
                            z3a z3aVar2 = g.y;
                            if (z3aVar2 != null) {
                                view = z3aVar2.b0;
                            } else {
                                ou0 ou0Var = g.p;
                                if (ou0Var != null) {
                                    view = ou0Var.h;
                                }
                            }
                        }
                        if (view != null) {
                            String optString2 = jSONObject4.optString("haptic");
                            if ("selection".equals(optString2)) {
                                b3 = 4;
                            } else if ("notification".equals(optString2)) {
                                b3 = 16;
                            }
                            view.performHapticFeedback(b3);
                            return;
                        }
                        return;
                    }
                    return;
                }
                String optString3 = jSONObject4.optString("url");
                boolean equals = "openTelegramLink".equals(optString);
                if (TextUtils.isEmpty(optString3) || ood.i || (T = LaunchActivity.T()) == null || T.getParentActivity() == null) {
                    return;
                }
                Activity parentActivity2 = T.getParentActivity();
                if (equals) {
                    m31.u(parentActivity2, optString3);
                    return;
                }
                ood.i = true;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, T.getResourceProvider(), parentActivity2);
                alertDialog$Builder.a.V = xo6.M0(2131742215, null);
                alertDialog$Builder.a.X = xo6.a0(null, null, 2131742216, optString3);
                alertDialog$Builder.j(xo6.M0(2131747379, null), new sgd(parentActivity2, optString3, b3));
                alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                ef efVar = alertDialog$Builder.a;
                efVar.setOnDismissListener(new h5((byte) 7));
                if (T.showDialog(efVar) == null) {
                    ood.i = false;
                    return;
                }
                return;
            default:
                z zVar3 = (z) this.b;
                zVar3.U = ((Exception) this.c).toString();
                if (zVar3.A || (wodVar3 = zVar3.R) == null) {
                    return;
                }
                wodVar3.g(zVar3.U);
                return;
        }
    }
}
