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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.utils.twidget.x;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class w6d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ w6d(TLObject tLObject, r9d r9dVar) {
        this.a = (byte) 11;
        this.c = tLObject;
        this.b = r9dVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        SQLiteCursor sQLiteCursor;
        ArrayList arrayList;
        ml7 ml7Var = (ml7) this.b;
        p9d p9dVar = (p9d) this.c;
        long j = p9dVar.c;
        int i = p9dVar.d;
        ArrayList arrayList2 = new ArrayList();
        SQLiteCursor sQLiteCursor2 = null;
        r11 = null;
        r11 = null;
        SQLiteCursor sQLiteCursor3 = null;
        SQLiteCursor sQLiteCursor4 = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabase = ml7Var.b;
                Locale locale = Locale.US;
                SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT local FROM widget_state WHERE uid = " + j + " AND mid = " + i, new Object[0]);
                try {
                    if (queryFinalized.next() && !queryFinalized.isNull(0)) {
                        sQLiteCursor3 = queryFinalized.stringValue(0);
                    }
                    queryFinalized.dispose();
                    SQLiteCursor queryFinalized2 = ml7Var.b.queryFinalized("SELECT width, height, anchor FROM widget_heights WHERE uid = " + j + " AND mid = " + i + " ORDER BY date DESC", new Object[0]);
                    while (queryFinalized2.next()) {
                        try {
                            arrayList2.add(new int[]{queryFinalized2.intValue(0), queryFinalized2.intValue(1), queryFinalized2.intValue(2)});
                        } catch (Exception e) {
                            SQLiteCursor sQLiteCursor5 = sQLiteCursor3;
                            sQLiteCursor4 = queryFinalized2;
                            e = e;
                            sQLiteCursor = sQLiteCursor5;
                            ml7Var.p(e, true);
                            if (sQLiteCursor4 != null) {
                                sQLiteCursor4.dispose();
                            }
                            sQLiteCursor2 = sQLiteCursor;
                            Object[] objArr = {sQLiteCursor2, arrayList2};
                            arrayList = (ArrayList) objArr[1];
                            if (!arrayList.isEmpty()) {
                            }
                            bm.f3(new w6d(p9dVar, objArr, (byte) 10));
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
            q9d k = s9d.k(p9dVar.a());
            synchronized (k) {
                if (k.a.isEmpty()) {
                    for (int i2 = 0; i2 < arrayList.size() && i2 < 4; i2++) {
                        k.a.add((int[]) arrayList.get(i2));
                    }
                }
            }
        }
        bm.f3(new w6d(p9dVar, objArr2, (byte) 10));
    }

    /* JADX WARN: Code restructure failed: missing block: B:296:?, code lost:
    
        return;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        TLRPC.WebPage webPage;
        ao1 ao1Var;
        InputStream inputStream;
        String str;
        StringBuilder sb;
        TL_bots.TL_botProfileWidget tL_botProfileWidget;
        y9d y9dVar;
        dad dadVar;
        y9d y9dVar2;
        e S;
        y9d y9dVar3;
        TLRPC.WebPage webPage2 = null;
        r5 = null;
        r5 = null;
        View view = null;
        switch (this.a) {
            case 0:
                x6d x6dVar = (x6d) this.b;
                TLObject tLObject = (TLObject) this.c;
                int i = x6dVar.a;
                x6dVar.g = true;
                if (tLObject instanceof TLRPC.TL_messages_webPage) {
                    TLRPC.TL_messages_webPage tL_messages_webPage = (TLRPC.TL_messages_webPage) tLObject;
                    xi7.s1(i).k4(tL_messages_webPage.users, false);
                    xi7.s1(i).d4(tL_messages_webPage.chats, false);
                    webPage = tL_messages_webPage.webpage;
                    x6dVar.h = webPage;
                } else {
                    if (tLObject instanceof TLRPC.TL_webPage) {
                        webPage = (TLRPC.TL_webPage) tLObject;
                        if (webPage.cached_page instanceof TL_iv.TL_page) {
                            x6dVar.h = webPage;
                        }
                    }
                    x6dVar.h = null;
                    webPage = null;
                }
                if (webPage == null || webPage.cached_page != null) {
                    webPage2 = webPage;
                } else {
                    x6dVar.h = null;
                }
                if (!bna.s0 && webPage2 != null && (ao1Var = x6dVar.l) != null) {
                    ao1Var.run();
                }
                x6dVar.c();
                return;
            case 1:
                ((x6d) this.b).m.remove((gwc) this.c);
                return;
            case 2:
                final o7d o7dVar = (o7d) this.b;
                o7dVar.e.b.evaluateJavascript((String) this.c, new ValueCallback() { // from class: n7d
                    @Override // android.webkit.ValueCallback
                    public final void onReceiveValue(Object obj) {
                        String str2 = (String) obj;
                        o7d o7dVar2 = o7d.this;
                        String[] strArr = o7dVar2.c;
                        strArr[0] = strArr[0].replace(o7dVar2.d, "/signature/".concat(str2.substring(1, str2.length() - 1)));
                        o7dVar2.b.countDown();
                    }
                });
                return;
            case 3:
                x7d x7dVar = (x7d) this.b;
                w7d w7dVar = (w7d) this.c;
                x7dVar.getClass();
                byte[] bArr = new byte[65536];
                try {
                    inputStream = w7dVar.b.getInputStream();
                } catch (Exception unused) {
                    x7dVar.d(w7dVar, true);
                    return;
                }
                while (true) {
                    synchronized (x7dVar.a) {
                        while (!x7dVar.u && x7dVar.m.get(Integer.valueOf(w7dVar.a)) == w7dVar && (!x7dVar.t || !w7dVar.e || w7dVar.c == 0)) {
                            x7dVar.a.wait();
                        }
                        if (!x7dVar.u && x7dVar.m.get(Integer.valueOf(w7dVar.a)) == w7dVar) {
                            int read = inputStream.read(bArr, 0, (int) Math.min(65536L, w7dVar.c));
                            if (read < 0) {
                                x7dVar.d(w7dVar, true);
                                return;
                            }
                            if (read != 0) {
                                byte[] bArr2 = new byte[read];
                                System.arraycopy(bArr, 0, bArr2, 0, read);
                                synchronized (x7dVar.a) {
                                    if (!x7dVar.u && x7dVar.m.get(Integer.valueOf(w7dVar.a)) == w7dVar && x7dVar.t) {
                                        w7dVar.c -= read;
                                        x7dVar.n(2, w7dVar.a, bArr2);
                                    }
                                }
                            }
                        }
                        x7dVar.d(w7dVar, true);
                        return;
                    }
                }
                return;
            case 4:
                x7d x7dVar2 = (x7d) this.b;
                String str2 = (String) this.c;
                x7dVar2.getClass();
                try {
                    byte[] decode = Base64.decode(str2.substring(14), 2);
                    if (decode.length < 8 || decode.length > 1048584) {
                        x7dVar2.h();
                    } else {
                        x7dVar2.m(decode);
                    }
                    return;
                } catch (IllegalArgumentException e) {
                    mf4.g(e, true);
                    x7dVar2.h();
                    return;
                }
            case 5:
                ((x7d) this.b).m((byte[]) this.c);
                return;
            case 6:
                p8d p8dVar = (p8d) this.b;
                String str3 = (String) this.c;
                q8d q8dVar = p8dVar.a;
                Activity parentActivity = q8dVar.getParentActivity();
                pa7 pa7Var = q8dVar.n;
                if (parentActivity != null) {
                    if (o21.a) {
                        mf4.b(str3);
                    }
                    str3.getClass();
                    if (str3.equals("share_game")) {
                        pa7Var.k.with_my_score = false;
                    } else if (str3.equals("share_score")) {
                        pa7Var.k.with_my_score = true;
                    }
                    q8dVar.showDialog(nma.B0(q8dVar.getParentActivity(), pa7Var, null, false, q8dVar.h));
                    return;
                }
                return;
            case 7:
                p9d p9dVar = (p9d) this.b;
                TLRPC.TL_messageMediaWidget tL_messageMediaWidget = (TLRPC.TL_messageMediaWidget) this.c;
                p9dVar.t = tL_messageMediaWidget;
                p9dVar.s = tL_messageMediaWidget.public_data_hash;
                s9d.a(p9dVar, s9d.D(tL_messageMediaWidget.chat_data), s9d.D(tL_messageMediaWidget.public_data));
                return;
            case 8:
                ((go3) this.b).a(null, (TLRPC.TL_error) this.c);
                return;
            case 9:
                a();
                return;
            case 10:
                p9d p9dVar2 = (p9d) this.b;
                String str4 = (String) ((Object[]) this.c)[0];
                HashMap hashMap = s9d.c;
                p9dVar2.B = true;
                String a = p9dVar2.a();
                if (str4 != null && !hashMap.containsKey(a)) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("local", new JSONObject(str4));
                        hashMap.put(a, jSONObject);
                    } catch (Exception e2) {
                        mf4.g(e2, true);
                    }
                }
                y9d y9dVar4 = p9dVar2.v;
                if (y9dVar4 != null) {
                    JSONObject jSONObject2 = (JSONObject) hashMap.get(a);
                    try {
                        str = kh6.D0().y.toLanguageTag();
                    } catch (Exception unused2) {
                        str = null;
                    }
                    String jSONObject3 = jSONObject2 != null ? jSONObject2.toString() : null;
                    y9dVar4.s = str;
                    y9dVar4.t = jSONObject3;
                }
                iu9 iu9Var = p9dVar2.w;
                if (iu9Var != null && (y9dVar4 == null || y9dVar4.h <= 0)) {
                    iu9Var.q0("cached heights read");
                }
                if (p9dVar2.C) {
                    p9dVar2.C = false;
                    if (p9dVar2.z > 0 && y9dVar4 != null) {
                        s9d.B(p9dVar2);
                    }
                }
                s9d.o();
                return;
            case 11:
                TLObject tLObject2 = (TLObject) this.c;
                r9d r9dVar = (r9d) this.b;
                ConcurrentHashMap concurrentHashMap = s9d.a;
                TLRPC.messages_WidgetPublicData messages_widgetpublicdata = tLObject2 instanceof TLRPC.messages_WidgetPublicData ? (TLRPC.messages_WidgetPublicData) tLObject2 : null;
                r9dVar.f = 0;
                long j = r9dVar.b;
                int i2 = r9dVar.a;
                long j2 = r9dVar.c;
                HashMap hashMap2 = s9d.l;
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
                if (hashMap2.get(sb.toString()) == r9dVar) {
                    if (messages_widgetpublicdata != null) {
                        int i3 = messages_widgetpublicdata.period;
                        r9dVar.e = i3 <= 0 ? 30 : Math.max(5, Math.min(3600, i3));
                        if (messages_widgetpublicdata instanceof TLRPC.TL_messages_widgetPublicData) {
                            TLRPC.TL_messages_widgetPublicData tL_messages_widgetPublicData = (TLRPC.TL_messages_widgetPublicData) messages_widgetpublicdata;
                            long j3 = tL_messages_widgetPublicData.hash;
                            r9dVar.d = j3;
                            String str5 = tL_messages_widgetPublicData.data;
                            if (j2 != 0) {
                                String D = s9d.D(str5);
                                for (p9d p9dVar3 : concurrentHashMap.values()) {
                                    if (p9dVar3.o && p9dVar3.b == i2 && p9dVar3.n == j2) {
                                        p9dVar3.s = j3;
                                        s9d.a(p9dVar3, p9dVar3.q, D);
                                    }
                                }
                                TLRPC.UserFull Y1 = xi7.s1(i2).Y1(j2);
                                if (Y1 != null && (tL_botProfileWidget = Y1.bot_profile_widget) != null) {
                                    tL_botProfileWidget.public_data = str5;
                                    tL_botProfileWidget.public_data_hash = j3;
                                }
                            } else {
                                String D2 = s9d.D(str5);
                                for (p9d p9dVar4 : concurrentHashMap.values()) {
                                    if (p9dVar4.b == i2 && p9dVar4.l == j && !p9dVar4.k && (!TextUtils.equals(p9dVar4.r, D2) || p9dVar4.s != j3)) {
                                        p9dVar4.s = j3;
                                        s9d.a(p9dVar4, p9dVar4.q, D2);
                                        TLRPC.TL_messageMediaWidget tL_messageMediaWidget2 = p9dVar4.t;
                                        if (tL_messageMediaWidget2 != null) {
                                            tL_messageMediaWidget2.public_data_hash = j3;
                                        }
                                        long j4 = j3;
                                        ml7 a0 = ml7.a0(i2);
                                        a0.a.b(new he2(a0, p9dVar4.d, p9dVar4.c, str5 == null ? "" : str5, j4, (String) null));
                                        j3 = j4;
                                    }
                                }
                            }
                        }
                    }
                    bm.g3(r9dVar.g, r9dVar.e * 1000);
                    return;
                }
                return;
            case 12:
                ((x) this.b).r((v9d) this.c, "did not make a session in 15000 ms");
                return;
            case 13:
                z zVar = (z) this.b;
                String str6 = (String) this.c;
                if (zVar.A || (y9dVar = zVar.R) == null || (dadVar = y9dVar.g) == null) {
                    return;
                }
                if (dadVar.F || (dadVar.w && dadVar.E)) {
                    dadVar.a.setCursor(str6);
                    return;
                }
                return;
            case 14:
                z zVar2 = (z) this.b;
                JSONObject jSONObject4 = (JSONObject) this.c;
                if (zVar2.A || (y9dVar2 = zVar2.R) == null || y9dVar2.d == null) {
                    return;
                }
                p9d g = s9d.g(y9dVar2);
                String optString = jSONObject4.optString("kind");
                if (!"openLink".equals(optString) && !"openTelegramLink".equals(optString)) {
                    if ("haptic".equals(optString)) {
                        if (g != null && g.z != 0) {
                            iu9 iu9Var2 = g.y;
                            if (iu9Var2 != null) {
                                view = iu9Var2.Y;
                            } else {
                                at0 at0Var = g.p;
                                if (at0Var != null) {
                                    view = at0Var.h;
                                }
                            }
                        }
                        if (view != null) {
                            String optString2 = jSONObject4.optString("haptic");
                            view.performHapticFeedback("selection".equals(optString2) ? 4 : "notification".equals(optString2) ? 16 : 3);
                            return;
                        }
                        return;
                    }
                    return;
                }
                String optString3 = jSONObject4.optString("url");
                boolean equals = "openTelegramLink".equals(optString);
                if (TextUtils.isEmpty(optString3) || s9d.i || (S = LaunchActivity.S()) == null || S.getParentActivity() == null) {
                    return;
                }
                Activity parentActivity2 = S.getParentActivity();
                if (equals) {
                    v11.u(parentActivity2, optString3);
                    return;
                }
                s9d.i = true;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, S.getResourceProvider(), parentActivity2);
                alertDialog$Builder.a.S = kh6.M0(2131742363, null);
                alertDialog$Builder.a.U = kh6.a0(null, null, 2131742364, optString3);
                alertDialog$Builder.j(kh6.M0(2131747483, null), new v7a(parentActivity2, optString3, (byte) 28));
                alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                de deVar = alertDialog$Builder.a;
                deVar.setOnDismissListener(new h5((byte) 7));
                if (S.showDialog(deVar) == null) {
                    s9d.i = false;
                    return;
                }
                return;
            default:
                z zVar3 = (z) this.b;
                zVar3.U = ((Exception) this.c).toString();
                if (zVar3.A || (y9dVar3 = zVar3.R) == null) {
                    return;
                }
                y9dVar3.g(zVar3.U);
                return;
        }
    }

    public /* synthetic */ w6d(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
