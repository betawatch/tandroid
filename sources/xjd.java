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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class xjd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ xjd(Object obj, Object obj2, byte b) {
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
        qs7 qs7Var = (qs7) this.b;
        dnd dndVar = (dnd) this.c;
        long j = dndVar.c;
        int i = dndVar.d;
        ArrayList arrayList2 = new ArrayList();
        SQLiteCursor sQLiteCursor2 = null;
        r11 = null;
        r11 = null;
        SQLiteCursor sQLiteCursor3 = null;
        SQLiteCursor sQLiteCursor4 = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabase = qs7Var.b;
                Locale locale = Locale.US;
                SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT local FROM widget_state WHERE uid = " + j + " AND mid = " + i, new Object[0]);
                try {
                    if (queryFinalized.next() && !queryFinalized.isNull(0)) {
                        sQLiteCursor3 = queryFinalized.stringValue(0);
                    }
                    queryFinalized.dispose();
                    SQLiteCursor queryFinalized2 = qs7Var.b.queryFinalized("SELECT width, height, anchor FROM widget_heights WHERE uid = " + j + " AND mid = " + i + " ORDER BY date DESC", new Object[0]);
                    while (queryFinalized2.next()) {
                        try {
                            arrayList2.add(new int[]{queryFinalized2.intValue(0), queryFinalized2.intValue(1), queryFinalized2.intValue(2)});
                        } catch (Exception e) {
                            SQLiteCursor sQLiteCursor5 = sQLiteCursor3;
                            sQLiteCursor4 = queryFinalized2;
                            e = e;
                            sQLiteCursor = sQLiteCursor5;
                            qs7Var.p(e, true);
                            if (sQLiteCursor4 != null) {
                                sQLiteCursor4.dispose();
                            }
                            sQLiteCursor2 = sQLiteCursor;
                            Object[] objArr = {sQLiteCursor2, arrayList2};
                            arrayList = (ArrayList) objArr[1];
                            if (!arrayList.isEmpty()) {
                            }
                            cn.g3(new xjd(dndVar, objArr, (byte) 10));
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
            end k = gnd.k(dndVar.a());
            synchronized (k) {
                if (k.a.isEmpty()) {
                    for (int i2 = 0; i2 < arrayList.size() && i2 < 4; i2++) {
                        k.a.add((int[]) arrayList.get(i2));
                    }
                }
            }
        }
        cn.g3(new xjd(dndVar, objArr2, (byte) 10));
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
        np1 np1Var;
        InputStream inputStream;
        String str;
        StringBuilder sb;
        TL_bots.TL_botProfileWidget tL_botProfileWidget;
        mnd mndVar;
        rnd rndVar;
        mnd mndVar2;
        e T;
        mnd mndVar3;
        byte b = 2;
        TLRPC.WebPage webPage2 = null;
        r5 = null;
        r5 = null;
        View view = null;
        switch (this.a) {
            case 0:
                akd akdVar = (akd) this.b;
                String str2 = (String) this.c;
                cq7 messagesController = akdVar.getMessagesController();
                messagesController.getClass();
                TLMethod_account_toggleWebBrowserSettingsException tLMethod_account_toggleWebBrowserSettingsException = new TLMethod_account_toggleWebBrowserSettingsException();
                tLMethod_account_toggleWebBrowserSettingsException.url = str2;
                tLMethod_account_toggleWebBrowserSettingsException.delete = true;
                messagesController.getConnectionsManager().sendRequestTyped(tLMethod_account_toggleWebBrowserSettingsException, new il7(messagesController, b));
                akdVar.a.j3.O(true);
                return;
            case 1:
                hkd hkdVar = (hkd) this.b;
                TLObject tLObject = (TLObject) this.c;
                int i = hkdVar.a;
                hkdVar.g = true;
                if (tLObject instanceof TLRPC.TL_messages_webPage) {
                    TLRPC.TL_messages_webPage tL_messages_webPage = (TLRPC.TL_messages_webPage) tLObject;
                    cq7.w1(i).p4(tL_messages_webPage.users, false);
                    cq7.w1(i).i4(tL_messages_webPage.chats, false);
                    webPage = tL_messages_webPage.webpage;
                    hkdVar.h = webPage;
                } else {
                    if (tLObject instanceof TLRPC.TL_webPage) {
                        webPage = (TLRPC.TL_webPage) tLObject;
                        if (webPage.cached_page instanceof TL_iv.TL_page) {
                            hkdVar.h = webPage;
                        }
                    }
                    hkdVar.h = null;
                    webPage = null;
                }
                if (webPage == null || webPage.cached_page != null) {
                    webPage2 = webPage;
                } else {
                    hkdVar.h = null;
                }
                if (!xwa.r0 && webPage2 != null && (np1Var = hkdVar.l) != null) {
                    np1Var.run();
                }
                hkdVar.c();
                return;
            case 2:
                ((hkd) this.b).m.remove((l9d) this.c);
                return;
            case 3:
                final ald aldVar = (ald) this.b;
                aldVar.e.b.evaluateJavascript((String) this.c, new ValueCallback() { // from class: zkd
                    @Override // android.webkit.ValueCallback
                    public final void onReceiveValue(Object obj) {
                        String str3 = (String) obj;
                        ald aldVar2 = ald.this;
                        String[] strArr = aldVar2.c;
                        strArr[0] = strArr[0].replace(aldVar2.d, "/signature/".concat(str3.substring(1, str3.length() - 1)));
                        aldVar2.b.countDown();
                    }
                });
                return;
            case 4:
                kld kldVar = (kld) this.b;
                jld jldVar = (jld) this.c;
                kldVar.getClass();
                byte[] bArr = new byte[65536];
                try {
                    inputStream = jldVar.b.getInputStream();
                } catch (Exception unused) {
                    kldVar.d(jldVar, true);
                    return;
                }
                while (true) {
                    synchronized (kldVar.a) {
                        while (!kldVar.u && kldVar.m.get(Integer.valueOf(jldVar.a)) == jldVar && (!kldVar.t || !jldVar.e || jldVar.c == 0)) {
                            kldVar.a.wait();
                        }
                        if (!kldVar.u && kldVar.m.get(Integer.valueOf(jldVar.a)) == jldVar) {
                            int read = inputStream.read(bArr, 0, (int) Math.min(65536L, jldVar.c));
                            if (read < 0) {
                                kldVar.d(jldVar, true);
                                return;
                            }
                            if (read != 0) {
                                byte[] bArr2 = new byte[read];
                                System.arraycopy(bArr, 0, bArr2, 0, read);
                                synchronized (kldVar.a) {
                                    if (!kldVar.u && kldVar.m.get(Integer.valueOf(jldVar.a)) == jldVar && kldVar.t) {
                                        jldVar.c -= read;
                                        kldVar.n(2, jldVar.a, bArr2);
                                    }
                                }
                            }
                        }
                        kldVar.d(jldVar, true);
                        return;
                    }
                }
                return;
            case 5:
                kld kldVar2 = (kld) this.b;
                String str3 = (String) this.c;
                kldVar2.getClass();
                try {
                    byte[] decode = Base64.decode(str3.substring(14), 2);
                    if (decode.length < 8 || decode.length > 1048584) {
                        kldVar2.h();
                    } else {
                        kldVar2.m(decode);
                    }
                    return;
                } catch (IllegalArgumentException e) {
                    rk4.g(e, true);
                    kldVar2.h();
                    return;
                }
            case 6:
                ((kld) this.b).m((byte[]) this.c);
                return;
            case 7:
                cmd cmdVar = (cmd) this.b;
                String str4 = (String) this.c;
                dmd dmdVar = cmdVar.a;
                Activity parentActivity = dmdVar.getParentActivity();
                qh7 qh7Var = dmdVar.n;
                if (parentActivity != null) {
                    if (e41.a) {
                        rk4.b(str4);
                    }
                    str4.getClass();
                    if (str4.equals("share_game")) {
                        qh7Var.k.with_my_score = false;
                    } else if (str4.equals("share_score")) {
                        qh7Var.k.with_my_score = true;
                    }
                    dmdVar.showDialog(jwa.C0(dmdVar.getParentActivity(), qh7Var, null, false, dmdVar.h));
                    return;
                }
                return;
            case 8:
                dnd dndVar = (dnd) this.b;
                TLRPC.TL_messageMediaWidget tL_messageMediaWidget = (TLRPC.TL_messageMediaWidget) this.c;
                dndVar.t = tL_messageMediaWidget;
                dndVar.s = tL_messageMediaWidget.public_data_hash;
                gnd.a(dndVar, gnd.C(tL_messageMediaWidget.chat_data), gnd.C(tL_messageMediaWidget.public_data));
                return;
            case 9:
                a();
                return;
            case 10:
                dnd dndVar2 = (dnd) this.b;
                String str5 = (String) ((Object[]) this.c)[0];
                HashMap hashMap = gnd.c;
                dndVar2.B = true;
                String a = dndVar2.a();
                if (str5 != null && !hashMap.containsKey(a)) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("local", new JSONObject(str5));
                        hashMap.put(a, jSONObject);
                    } catch (Exception e2) {
                        rk4.g(e2, true);
                    }
                }
                mnd mndVar4 = dndVar2.v;
                if (mndVar4 != null) {
                    JSONObject jSONObject2 = (JSONObject) hashMap.get(a);
                    try {
                        str = uo6.D0().y.toLanguageTag();
                    } catch (Exception unused2) {
                        str = null;
                    }
                    String jSONObject3 = jSONObject2 != null ? jSONObject2.toString() : null;
                    mndVar4.s = str;
                    mndVar4.t = jSONObject3;
                }
                y2a y2aVar = dndVar2.w;
                if (y2aVar != null && (mndVar4 == null || mndVar4.h <= 0)) {
                    y2aVar.q0("cached heights read");
                }
                if (dndVar2.C) {
                    dndVar2.C = false;
                    if (dndVar2.z > 0 && mndVar4 != null) {
                        gnd.A(dndVar2);
                    }
                }
                gnd.o();
                return;
            case 11:
                TLObject tLObject2 = (TLObject) this.b;
                fnd fndVar = (fnd) this.c;
                ConcurrentHashMap concurrentHashMap = gnd.a;
                TLRPC.messages_WidgetPublicData messages_widgetpublicdata = tLObject2 instanceof TLRPC.messages_WidgetPublicData ? (TLRPC.messages_WidgetPublicData) tLObject2 : null;
                fndVar.f = 0;
                long j = fndVar.b;
                int i2 = fndVar.a;
                long j2 = fndVar.c;
                HashMap hashMap2 = gnd.k;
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
                if (hashMap2.get(sb.toString()) == fndVar) {
                    if (messages_widgetpublicdata != null) {
                        int i3 = messages_widgetpublicdata.period;
                        fndVar.e = i3 <= 0 ? 30 : Math.max(5, Math.min(3600, i3));
                        if (messages_widgetpublicdata instanceof TLRPC.TL_messages_widgetPublicData) {
                            TLRPC.TL_messages_widgetPublicData tL_messages_widgetPublicData = (TLRPC.TL_messages_widgetPublicData) messages_widgetpublicdata;
                            long j3 = tL_messages_widgetPublicData.hash;
                            fndVar.d = j3;
                            String str6 = tL_messages_widgetPublicData.data;
                            if (j2 != 0) {
                                String C = gnd.C(str6);
                                for (dnd dndVar3 : concurrentHashMap.values()) {
                                    if (dndVar3.o && dndVar3.b == i2 && dndVar3.n == j2) {
                                        dndVar3.s = j3;
                                        gnd.a(dndVar3, dndVar3.q, C);
                                    }
                                }
                                TLRPC.UserFull c2 = cq7.w1(i2).c2(j2);
                                if (c2 != null && (tL_botProfileWidget = c2.bot_profile_widget) != null) {
                                    tL_botProfileWidget.public_data = str6;
                                    tL_botProfileWidget.public_data_hash = j3;
                                }
                            } else {
                                String C2 = gnd.C(str6);
                                for (dnd dndVar4 : concurrentHashMap.values()) {
                                    if (dndVar4.b == i2 && dndVar4.l == j && !dndVar4.k && (!TextUtils.equals(dndVar4.r, C2) || dndVar4.s != j3)) {
                                        dndVar4.s = j3;
                                        gnd.a(dndVar4, dndVar4.q, C2);
                                        TLRPC.TL_messageMediaWidget tL_messageMediaWidget2 = dndVar4.t;
                                        if (tL_messageMediaWidget2 != null) {
                                            tL_messageMediaWidget2.public_data_hash = j3;
                                        }
                                        long j4 = j3;
                                        qs7 a0 = qs7.a0(i2);
                                        a0.a.b(new qg2(a0, dndVar4.d, dndVar4.c, str6 == null ? "" : str6, j4, (String) null));
                                        j3 = j4;
                                    }
                                }
                            }
                        }
                    }
                    cn.h3(fndVar.g, fndVar.e * 1000);
                    return;
                }
                return;
            case 12:
                ((x) this.b).r((jnd) this.c, "did not make a session in 15000 ms");
                return;
            case 13:
                z zVar = (z) this.b;
                String str7 = (String) this.c;
                if (zVar.A || (mndVar = zVar.R) == null || (rndVar = mndVar.g) == null) {
                    return;
                }
                if (rndVar.F || (rndVar.w && rndVar.E)) {
                    rndVar.a.setCursor(str7);
                    return;
                }
                return;
            case 14:
                z zVar2 = (z) this.b;
                JSONObject jSONObject4 = (JSONObject) this.c;
                if (zVar2.A || (mndVar2 = zVar2.R) == null || mndVar2.d == null) {
                    return;
                }
                dnd g = gnd.g(mndVar2);
                String optString = jSONObject4.optString("kind");
                if (!"openLink".equals(optString) && !"openTelegramLink".equals(optString)) {
                    if ("haptic".equals(optString)) {
                        if (g != null && g.z != 0) {
                            y2a y2aVar2 = g.y;
                            if (y2aVar2 != null) {
                                view = y2aVar2.b0;
                            } else {
                                nu0 nu0Var = g.p;
                                if (nu0Var != null) {
                                    view = nu0Var.h;
                                }
                            }
                        }
                        if (view != null) {
                            String optString2 = jSONObject4.optString("haptic");
                            view.performHapticFeedback("selection".equals(optString2) ? (byte) 4 : "notification".equals(optString2) ? (byte) 16 : (byte) 3);
                            return;
                        }
                        return;
                    }
                    return;
                }
                String optString3 = jSONObject4.optString("url");
                boolean equals = "openTelegramLink".equals(optString);
                if (TextUtils.isEmpty(optString3) || gnd.i || (T = LaunchActivity.T()) == null || T.getParentActivity() == null) {
                    return;
                }
                Activity parentActivity2 = T.getParentActivity();
                if (equals) {
                    k31.u(parentActivity2, optString3);
                    return;
                }
                gnd.i = true;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, T.getResourceProvider(), parentActivity2);
                alertDialog$Builder.a.V = uo6.M0(2131742218, null);
                alertDialog$Builder.a.X = uo6.a0(null, null, 2131742219, optString3);
                alertDialog$Builder.j(uo6.M0(2131747382, null), new jfd(parentActivity2, optString3, r9));
                alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                ef efVar = alertDialog$Builder.a;
                efVar.setOnDismissListener(new h5((byte) 7));
                if (T.showDialog(efVar) == null) {
                    gnd.i = false;
                    return;
                }
                return;
            default:
                z zVar3 = (z) this.b;
                zVar3.U = ((Exception) this.c).toString();
                if (zVar3.A || (mndVar3 = zVar3.R) == null) {
                    return;
                }
                mndVar3.g(zVar3.U);
                return;
        }
    }
}
