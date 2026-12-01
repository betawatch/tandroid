// default package

import android.app.Activity;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.ValueCallback;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import org.json.JSONObject;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.WallpapersListActivity;
import org.telegram.utils.twidget.x;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xzc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ xzc(Object obj, Object obj2, byte b) {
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
        vi7 vi7Var = (vi7) this.b;
        z5d z5dVar = (z5d) this.c;
        long j = z5dVar.c;
        int i = z5dVar.d;
        ArrayList arrayList2 = new ArrayList();
        SQLiteCursor sQLiteCursor2 = null;
        r11 = null;
        r11 = null;
        SQLiteCursor sQLiteCursor3 = null;
        SQLiteCursor sQLiteCursor4 = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabase = vi7Var.b;
                Locale locale = Locale.US;
                SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT local FROM widget_state WHERE uid = " + j + " AND mid = " + i, new Object[0]);
                try {
                    if (queryFinalized.next() && !queryFinalized.isNull(0)) {
                        sQLiteCursor3 = queryFinalized.stringValue(0);
                    }
                    queryFinalized.dispose();
                    SQLiteCursor queryFinalized2 = vi7Var.b.queryFinalized("SELECT width, height, anchor FROM widget_heights WHERE uid = " + j + " AND mid = " + i + " ORDER BY date DESC", new Object[0]);
                    while (queryFinalized2.next()) {
                        try {
                            arrayList2.add(new int[]{queryFinalized2.intValue(0), queryFinalized2.intValue(1), queryFinalized2.intValue(2)});
                        } catch (Exception e) {
                            SQLiteCursor sQLiteCursor5 = sQLiteCursor3;
                            sQLiteCursor4 = queryFinalized2;
                            e = e;
                            sQLiteCursor = sQLiteCursor5;
                            vi7Var.p(e, true);
                            if (sQLiteCursor4 != null) {
                                sQLiteCursor4.dispose();
                            }
                            sQLiteCursor2 = sQLiteCursor;
                            Object[] objArr = {sQLiteCursor2, arrayList2};
                            arrayList = (ArrayList) objArr[1];
                            if (!arrayList.isEmpty()) {
                            }
                            gl.d3(new xzc(z5dVar, objArr, (byte) 18));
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
            a6d k = d6d.k(z5dVar.a());
            synchronized (k) {
                if (k.a.isEmpty()) {
                    for (int i2 = 0; i2 < arrayList.size() && i2 < 4; i2++) {
                        k.a.add((int[]) arrayList.get(i2));
                    }
                }
            }
        }
        gl.d3(new xzc(z5dVar, objArr2, (byte) 18));
    }

    /* JADX WARN: Code restructure failed: missing block: B:296:?, code lost:
    
        return;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        int i2;
        TLRPC.WebPage webPage;
        cn1 cn1Var;
        InputStream inputStream;
        String str;
        StringBuilder sb;
        TL_bots.TL_botProfileWidget tL_botProfileWidget;
        j6d j6dVar;
        o6d o6dVar;
        j6d j6dVar2;
        e S;
        j6d j6dVar3;
        byte b = 2;
        TLRPC.WebPage webPage2 = null;
        r5 = null;
        r5 = null;
        View view = null;
        switch (this.a) {
            case 0:
                ((ViewGroup) this.c).removeView(((a0d) this.b).h);
                return;
            case 1:
                m1d m1dVar = (m1d) this.b;
                int[] iArr = (int[]) this.c;
                int i3 = iArr[0] - 1;
                iArr[0] = i3;
                if (i3 == 0) {
                    m1dVar.a.D0(true);
                    return;
                }
                return;
            case 2:
                s1d s1dVar = (s1d) this.b;
                String str2 = (String) this.c;
                s1dVar.d.clear();
                s1dVar.e.clear();
                s1dVar.f = true;
                s1dVar.F(str2, "", true);
                s1dVar.h = str2;
                s1dVar.f();
                s1dVar.E = null;
                return;
            case 3:
                s1d s1dVar2 = (s1d) this.b;
                TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) ((TLObject) this.c);
                WallpapersListActivity wallpapersListActivity = s1dVar2.F;
                i = ((e) wallpapersListActivity).currentAccount;
                fg7.s1(i).j4(tL_contacts_resolvedPeer.users, false);
                i2 = ((e) wallpapersListActivity).currentAccount;
                fg7.s1(i2).c4(tL_contacts_resolvedPeer.chats, false);
                wallpapersListActivity.getMessagesStorage().n1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                String str3 = s1dVar2.y;
                s1dVar2.y = null;
                s1dVar2.F(str3, "", false);
                return;
            case 4:
                int[] iArr2 = (int[]) this.b;
                ConnectionsManager connectionsManager = (ConnectionsManager) this.c;
                int i4 = iArr2[0];
                if (i4 != 0) {
                    connectionsManager.cancelRequest(i4, true);
                    iArr2[0] = 0;
                    return;
                }
                return;
            case 5:
                ((vt) this.b).g0.a((Integer) this.c);
                return;
            case 6:
                a8 a8Var = (a8) this.b;
                a8Var.setEnabled(((h3d) this.c).b() != null);
                a8Var.animate().alpha(a8Var.isEnabled() ? 1.0f : 0.5f);
                return;
            case 7:
                a3d a3dVar = (a3d) this.b;
                String str4 = (String) this.c;
                fg7 messagesController = a3dVar.getMessagesController();
                messagesController.getClass();
                TL_account.toggleWebBrowserSettingsException togglewebbrowsersettingsexception = new TL_account.toggleWebBrowserSettingsException();
                togglewebbrowsersettingsexception.url = str4;
                togglewebbrowsersettingsexception.delete = true;
                messagesController.getConnectionsManager().sendRequestTyped(togglewebbrowsersettingsexception, new pb7(messagesController, b));
                a3dVar.a.g3.O(true);
                return;
            case 8:
                h3d h3dVar = (h3d) this.b;
                TLObject tLObject = (TLObject) this.c;
                int i5 = h3dVar.a;
                h3dVar.g = true;
                if (tLObject instanceof TLRPC.TL_messages_webPage) {
                    TLRPC.TL_messages_webPage tL_messages_webPage = (TLRPC.TL_messages_webPage) tLObject;
                    fg7.s1(i5).j4(tL_messages_webPage.users, false);
                    fg7.s1(i5).c4(tL_messages_webPage.chats, false);
                    webPage = tL_messages_webPage.webpage;
                    h3dVar.h = webPage;
                } else {
                    if (tLObject instanceof TLRPC.TL_webPage) {
                        webPage = (TLRPC.TL_webPage) tLObject;
                        if (webPage.cached_page instanceof TL_iv.TL_page) {
                            h3dVar.h = webPage;
                        }
                    }
                    h3dVar.h = null;
                    webPage = null;
                }
                if (webPage == null || webPage.cached_page != null) {
                    webPage2 = webPage;
                } else {
                    h3dVar.h = null;
                }
                if (!vja.t0 && webPage2 != null && (cn1Var = h3dVar.l) != null) {
                    cn1Var.run();
                }
                h3dVar.c();
                return;
            case 9:
                ((h3d) this.b).m.remove((xzc) this.c);
                return;
            case 10:
                final y3d y3dVar = (y3d) this.b;
                y3dVar.e.b.evaluateJavascript((String) this.c, new ValueCallback() { // from class: x3d
                    @Override // android.webkit.ValueCallback
                    public final void onReceiveValue(Object obj) {
                        String str5 = (String) obj;
                        y3d y3dVar2 = y3d.this;
                        String[] strArr = y3dVar2.c;
                        strArr[0] = strArr[0].replace(y3dVar2.d, "/signature/".concat(str5.substring(1, str5.length() - 1)));
                        y3dVar2.b.countDown();
                    }
                });
                return;
            case 11:
                h4d h4dVar = (h4d) this.b;
                g4d g4dVar = (g4d) this.c;
                h4dVar.getClass();
                byte[] bArr = new byte[65536];
                try {
                    inputStream = g4dVar.b.getInputStream();
                } catch (Exception unused) {
                    h4dVar.d(g4dVar, true);
                    return;
                }
                while (true) {
                    synchronized (h4dVar.a) {
                        while (!h4dVar.u && h4dVar.m.get(Integer.valueOf(g4dVar.a)) == g4dVar && (!h4dVar.t || !g4dVar.e || g4dVar.c == 0)) {
                            h4dVar.a.wait();
                        }
                        if (!h4dVar.u && h4dVar.m.get(Integer.valueOf(g4dVar.a)) == g4dVar) {
                            int read = inputStream.read(bArr, 0, (int) Math.min(65536L, g4dVar.c));
                            if (read < 0) {
                                h4dVar.d(g4dVar, true);
                                return;
                            }
                            if (read != 0) {
                                byte[] bArr2 = new byte[read];
                                System.arraycopy(bArr, 0, bArr2, 0, read);
                                synchronized (h4dVar.a) {
                                    if (!h4dVar.u && h4dVar.m.get(Integer.valueOf(g4dVar.a)) == g4dVar && h4dVar.t) {
                                        g4dVar.c -= read;
                                        h4dVar.n(2, g4dVar.a, bArr2);
                                    }
                                }
                            }
                        }
                        h4dVar.d(g4dVar, true);
                        return;
                    }
                }
                return;
            case 12:
                h4d h4dVar2 = (h4d) this.b;
                String str5 = (String) this.c;
                h4dVar2.getClass();
                try {
                    byte[] decode = Base64.decode(str5.substring(14), 2);
                    if (decode.length < 8 || decode.length > 1048584) {
                        h4dVar2.h();
                    } else {
                        h4dVar2.m(decode);
                    }
                    return;
                } catch (IllegalArgumentException e) {
                    ae4.g(e, true);
                    h4dVar2.h();
                    return;
                }
            case 13:
                ((h4d) this.b).m((byte[]) this.c);
                return;
            case 14:
                z4d z4dVar = (z4d) this.b;
                String str6 = (String) this.c;
                a5d a5dVar = z4dVar.a;
                Activity parentActivity = a5dVar.getParentActivity();
                a87 a87Var = a5dVar.n;
                if (parentActivity != null) {
                    if (r11.a) {
                        ae4.b(str6);
                    }
                    str6.getClass();
                    if (str6.equals("share_game")) {
                        a87Var.k.with_my_score = false;
                    } else if (str6.equals("share_score")) {
                        a87Var.k.with_my_score = true;
                    }
                    a5dVar.showDialog(ija.B0(a5dVar.getParentActivity(), a87Var, null, false, a5dVar.h));
                    return;
                }
                return;
            case 15:
                z5d z5dVar = (z5d) this.b;
                TLRPC.TL_messageMediaWidget tL_messageMediaWidget = (TLRPC.TL_messageMediaWidget) this.c;
                z5dVar.t = tL_messageMediaWidget;
                z5dVar.s = tL_messageMediaWidget.public_data_hash;
                d6d.a(z5dVar, d6d.D(tL_messageMediaWidget.chat_data), d6d.D(tL_messageMediaWidget.public_data));
                return;
            case 16:
                ((fn3) this.b).a(null, (TLRPC.TL_error) this.c);
                return;
            case 17:
                a();
                return;
            case 18:
                z5d z5dVar2 = (z5d) this.b;
                String str7 = (String) ((Object[]) this.c)[0];
                HashMap hashMap = d6d.c;
                z5dVar2.B = true;
                String a = z5dVar2.a();
                if (str7 != null && !hashMap.containsKey(a)) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("local", new JSONObject(str7));
                        hashMap.put(a, jSONObject);
                    } catch (Exception e2) {
                        ae4.g(e2, true);
                    }
                }
                j6d j6dVar4 = z5dVar2.v;
                if (j6dVar4 != null) {
                    JSONObject jSONObject2 = (JSONObject) hashMap.get(a);
                    try {
                        str = ve6.D0().y.toLanguageTag();
                    } catch (Exception unused2) {
                        str = null;
                    }
                    String jSONObject3 = jSONObject2 != null ? jSONObject2.toString() : null;
                    j6dVar4.s = str;
                    j6dVar4.t = jSONObject3;
                }
                gr9 gr9Var = z5dVar2.w;
                if (gr9Var != null && (j6dVar4 == null || j6dVar4.h <= 0)) {
                    gr9Var.q0("cached heights read");
                }
                if (z5dVar2.C) {
                    z5dVar2.C = false;
                    if (z5dVar2.z > 0 && j6dVar4 != null) {
                        d6d.B(z5dVar2);
                    }
                }
                d6d.o();
                return;
            case 19:
                TLObject tLObject2 = (TLObject) this.b;
                c6d c6dVar = (c6d) this.c;
                ConcurrentHashMap concurrentHashMap = d6d.a;
                TLRPC.messages_WidgetPublicData messages_widgetpublicdata = tLObject2 instanceof TLRPC.messages_WidgetPublicData ? (TLRPC.messages_WidgetPublicData) tLObject2 : null;
                c6dVar.f = 0;
                long j = c6dVar.b;
                int i6 = c6dVar.a;
                long j2 = c6dVar.c;
                HashMap hashMap2 = d6d.l;
                if (j2 != 0) {
                    sb = new StringBuilder();
                    sb.append(i6);
                    sb.append("/bot");
                    sb.append(j2);
                } else {
                    sb = new StringBuilder();
                    sb.append(i6);
                    sb.append("/");
                    sb.append(j);
                }
                if (hashMap2.get(sb.toString()) == c6dVar) {
                    if (messages_widgetpublicdata != null) {
                        int i7 = messages_widgetpublicdata.period;
                        c6dVar.e = i7 <= 0 ? 30 : Math.max(5, Math.min(3600, i7));
                        if (messages_widgetpublicdata instanceof TLRPC.TL_messages_widgetPublicData) {
                            TLRPC.TL_messages_widgetPublicData tL_messages_widgetPublicData = (TLRPC.TL_messages_widgetPublicData) messages_widgetpublicdata;
                            long j3 = tL_messages_widgetPublicData.hash;
                            c6dVar.d = j3;
                            String str8 = tL_messages_widgetPublicData.data;
                            if (j2 != 0) {
                                String D = d6d.D(str8);
                                for (z5d z5dVar3 : concurrentHashMap.values()) {
                                    if (z5dVar3.o && z5dVar3.b == i6 && z5dVar3.n == j2) {
                                        z5dVar3.s = j3;
                                        d6d.a(z5dVar3, z5dVar3.q, D);
                                    }
                                }
                                TLRPC.UserFull Y1 = fg7.s1(i6).Y1(j2);
                                if (Y1 != null && (tL_botProfileWidget = Y1.bot_profile_widget) != null) {
                                    tL_botProfileWidget.public_data = str8;
                                    tL_botProfileWidget.public_data_hash = j3;
                                }
                            } else {
                                String D2 = d6d.D(str8);
                                for (z5d z5dVar4 : concurrentHashMap.values()) {
                                    if (z5dVar4.b == i6 && z5dVar4.l == j && !z5dVar4.k && (!TextUtils.equals(z5dVar4.r, D2) || z5dVar4.s != j3)) {
                                        z5dVar4.s = j3;
                                        d6d.a(z5dVar4, z5dVar4.q, D2);
                                        TLRPC.TL_messageMediaWidget tL_messageMediaWidget2 = z5dVar4.t;
                                        if (tL_messageMediaWidget2 != null) {
                                            tL_messageMediaWidget2.public_data_hash = j3;
                                        }
                                        long j4 = j3;
                                        vi7 a0 = vi7.a0(i6);
                                        a0.a.c(new kd2(a0, z5dVar4.d, z5dVar4.c, str8 == null ? "" : str8, j4, (String) null));
                                        j3 = j4;
                                    }
                                }
                            }
                        }
                    }
                    gl.e3(c6dVar.g, c6dVar.e * 1000);
                    return;
                }
                return;
            case 20:
                ((x) this.b).q((g6d) this.c, "did not make a session in 15000 ms");
                return;
            case 21:
                z zVar = (z) this.b;
                String str9 = (String) this.c;
                if (zVar.A || (j6dVar = zVar.R) == null || (o6dVar = j6dVar.g) == null) {
                    return;
                }
                if (o6dVar.F || (o6dVar.w && o6dVar.E)) {
                    o6dVar.a.setCursor(str9);
                    return;
                }
                return;
            case 22:
                z zVar2 = (z) this.b;
                JSONObject jSONObject4 = (JSONObject) this.c;
                if (zVar2.A || (j6dVar2 = zVar2.R) == null || j6dVar2.d == null) {
                    return;
                }
                z5d g = d6d.g(j6dVar2);
                String optString = jSONObject4.optString("kind");
                if (!"openLink".equals(optString) && !"openTelegramLink".equals(optString)) {
                    if ("haptic".equals(optString)) {
                        if (g != null && g.z != 0) {
                            gr9 gr9Var2 = g.y;
                            if (gr9Var2 != null) {
                                view = gr9Var2.Y;
                            } else {
                                ds0 ds0Var = g.p;
                                if (ds0Var != null) {
                                    view = ds0Var.h;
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
                if (TextUtils.isEmpty(optString3) || d6d.i || (S = LaunchActivity.S()) == null || S.getParentActivity() == null) {
                    return;
                }
                Activity parentActivity2 = S.getParentActivity();
                if (equals) {
                    y01.u(parentActivity2, optString3);
                    return;
                }
                d6d.i = true;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, S.getResourceProvider(), parentActivity2);
                alertDialog$Builder.a.S = ve6.M0(2131742422, null);
                alertDialog$Builder.a.U = ve6.a0(null, null, 2131742423, optString3);
                alertDialog$Builder.j(ve6.M0(2131747536, null), new t1a(parentActivity2, optString3, (byte) 28));
                alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.setOnDismissListener(new h5((byte) 7));
                if (S.showDialog(hdVar) == null) {
                    d6d.i = false;
                    return;
                }
                return;
            default:
                z zVar3 = (z) this.b;
                zVar3.U = ((Exception) this.c).toString();
                if (zVar3.A || (j6dVar3 = zVar3.R) == null) {
                    return;
                }
                j6dVar3.g(zVar3.U);
                return;
        }
    }
}
