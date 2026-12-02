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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vyc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ vyc(Object obj, Object obj2, byte b) {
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
        b6d b6dVar = (b6d) this.c;
        long j = b6dVar.c;
        int i = b6dVar.d;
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
                            gl.d3(new vyc(b6dVar, objArr, (byte) 19));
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
            c6d k = e6d.k(b6dVar.a());
            synchronized (k) {
                if (k.a.isEmpty()) {
                    for (int i2 = 0; i2 < arrayList.size() && i2 < 4; i2++) {
                        k.a.add((int[]) arrayList.get(i2));
                    }
                }
            }
        }
        gl.d3(new vyc(b6dVar, objArr2, (byte) 19));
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
        k6d k6dVar;
        p6d p6dVar;
        k6d k6dVar2;
        e S;
        k6d k6dVar3;
        byte b = 2;
        TLRPC.WebPage webPage2 = null;
        r5 = null;
        r5 = null;
        View view = null;
        switch (this.a) {
            case 0:
                hd[] hdVarArr = (hd[]) this.b;
                Runnable runnable = (Runnable) this.c;
                hdVarArr[0].dismiss();
                runnable.run();
                return;
            case 1:
                ((ViewGroup) this.c).removeView(((b0d) this.b).h);
                return;
            case 2:
                n1d n1dVar = (n1d) this.b;
                int[] iArr = (int[]) this.c;
                int i3 = iArr[0] - 1;
                iArr[0] = i3;
                if (i3 == 0) {
                    n1dVar.a.E0(true);
                    return;
                }
                return;
            case 3:
                t1d t1dVar = (t1d) this.b;
                String str2 = (String) this.c;
                t1dVar.d.clear();
                t1dVar.e.clear();
                t1dVar.f = true;
                t1dVar.F(str2, "", true);
                t1dVar.h = str2;
                t1dVar.f();
                t1dVar.E = null;
                return;
            case 4:
                t1d t1dVar2 = (t1d) this.b;
                TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) ((TLObject) this.c);
                WallpapersListActivity wallpapersListActivity = t1dVar2.F;
                i = ((e) wallpapersListActivity).currentAccount;
                fg7.s1(i).j4(tL_contacts_resolvedPeer.users, false);
                i2 = ((e) wallpapersListActivity).currentAccount;
                fg7.s1(i2).c4(tL_contacts_resolvedPeer.chats, false);
                wallpapersListActivity.getMessagesStorage().n1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                String str3 = t1dVar2.y;
                t1dVar2.y = null;
                t1dVar2.F(str3, "", false);
                return;
            case 5:
                int[] iArr2 = (int[]) this.b;
                ConnectionsManager connectionsManager = (ConnectionsManager) this.c;
                int i4 = iArr2[0];
                if (i4 != 0) {
                    connectionsManager.cancelRequest(i4, true);
                    iArr2[0] = 0;
                    return;
                }
                return;
            case 6:
                ((vt) this.b).g0.a((Integer) this.c);
                return;
            case 7:
                a8 a8Var = (a8) this.b;
                a8Var.setEnabled(((i3d) this.c).b() != null);
                a8Var.animate().alpha(a8Var.isEnabled() ? 1.0f : 0.5f);
                return;
            case 8:
                b3d b3dVar = (b3d) this.b;
                String str4 = (String) this.c;
                fg7 messagesController = b3dVar.getMessagesController();
                messagesController.getClass();
                TL_account.toggleWebBrowserSettingsException togglewebbrowsersettingsexception = new TL_account.toggleWebBrowserSettingsException();
                togglewebbrowsersettingsexception.url = str4;
                togglewebbrowsersettingsexception.delete = true;
                messagesController.getConnectionsManager().sendRequestTyped(togglewebbrowsersettingsexception, new pb7(messagesController, b));
                b3dVar.a.g3.O(true);
                return;
            case 9:
                i3d i3dVar = (i3d) this.b;
                TLObject tLObject = (TLObject) this.c;
                int i5 = i3dVar.a;
                i3dVar.g = true;
                if (tLObject instanceof TLRPC.TL_messages_webPage) {
                    TLRPC.TL_messages_webPage tL_messages_webPage = (TLRPC.TL_messages_webPage) tLObject;
                    fg7.s1(i5).j4(tL_messages_webPage.users, false);
                    fg7.s1(i5).c4(tL_messages_webPage.chats, false);
                    webPage = tL_messages_webPage.webpage;
                    i3dVar.h = webPage;
                } else {
                    if (tLObject instanceof TLRPC.TL_webPage) {
                        webPage = (TLRPC.TL_webPage) tLObject;
                        if (webPage.cached_page instanceof TL_iv.TL_page) {
                            i3dVar.h = webPage;
                        }
                    }
                    i3dVar.h = null;
                    webPage = null;
                }
                if (webPage == null || webPage.cached_page != null) {
                    webPage2 = webPage;
                } else {
                    i3dVar.h = null;
                }
                if (!wja.t0 && webPage2 != null && (cn1Var = i3dVar.l) != null) {
                    cn1Var.run();
                }
                i3dVar.c();
                return;
            case 10:
                ((i3d) this.b).m.remove((vyc) this.c);
                return;
            case 11:
                final z3d z3dVar = (z3d) this.b;
                z3dVar.e.b.evaluateJavascript((String) this.c, new ValueCallback() { // from class: y3d
                    @Override // android.webkit.ValueCallback
                    public final void onReceiveValue(Object obj) {
                        String str5 = (String) obj;
                        z3d z3dVar2 = z3d.this;
                        String[] strArr = z3dVar2.c;
                        strArr[0] = strArr[0].replace(z3dVar2.d, "/signature/".concat(str5.substring(1, str5.length() - 1)));
                        z3dVar2.b.countDown();
                    }
                });
                return;
            case 12:
                j4d j4dVar = (j4d) this.b;
                i4d i4dVar = (i4d) this.c;
                j4dVar.getClass();
                byte[] bArr = new byte[65536];
                try {
                    inputStream = i4dVar.b.getInputStream();
                } catch (Exception unused) {
                    j4dVar.d(i4dVar, true);
                    return;
                }
                while (true) {
                    synchronized (j4dVar.a) {
                        while (!j4dVar.u && j4dVar.m.get(Integer.valueOf(i4dVar.a)) == i4dVar && (!j4dVar.t || !i4dVar.e || i4dVar.c == 0)) {
                            j4dVar.a.wait();
                        }
                        if (!j4dVar.u && j4dVar.m.get(Integer.valueOf(i4dVar.a)) == i4dVar) {
                            int read = inputStream.read(bArr, 0, (int) Math.min(65536L, i4dVar.c));
                            if (read < 0) {
                                j4dVar.d(i4dVar, true);
                                return;
                            }
                            if (read != 0) {
                                byte[] bArr2 = new byte[read];
                                System.arraycopy(bArr, 0, bArr2, 0, read);
                                synchronized (j4dVar.a) {
                                    if (!j4dVar.u && j4dVar.m.get(Integer.valueOf(i4dVar.a)) == i4dVar && j4dVar.t) {
                                        i4dVar.c -= read;
                                        j4dVar.n(2, i4dVar.a, bArr2);
                                    }
                                }
                            }
                        }
                        j4dVar.d(i4dVar, true);
                        return;
                    }
                }
                return;
            case 13:
                j4d j4dVar2 = (j4d) this.b;
                String str5 = (String) this.c;
                j4dVar2.getClass();
                try {
                    byte[] decode = Base64.decode(str5.substring(14), 2);
                    if (decode.length < 8 || decode.length > 1048584) {
                        j4dVar2.h();
                    } else {
                        j4dVar2.m(decode);
                    }
                    return;
                } catch (IllegalArgumentException e) {
                    zd4.g(e, true);
                    j4dVar2.h();
                    return;
                }
            case 14:
                ((j4d) this.b).m((byte[]) this.c);
                return;
            case 15:
                b5d b5dVar = (b5d) this.b;
                String str6 = (String) this.c;
                c5d c5dVar = b5dVar.a;
                Activity parentActivity = c5dVar.getParentActivity();
                z77 z77Var = c5dVar.n;
                if (parentActivity != null) {
                    if (r11.a) {
                        zd4.b(str6);
                    }
                    str6.getClass();
                    if (str6.equals("share_game")) {
                        z77Var.k.with_my_score = false;
                    } else if (str6.equals("share_score")) {
                        z77Var.k.with_my_score = true;
                    }
                    c5dVar.showDialog(jja.B0(c5dVar.getParentActivity(), z77Var, null, false, c5dVar.h));
                    return;
                }
                return;
            case 16:
                b6d b6dVar = (b6d) this.b;
                TLRPC.TL_messageMediaWidget tL_messageMediaWidget = (TLRPC.TL_messageMediaWidget) this.c;
                b6dVar.t = tL_messageMediaWidget;
                b6dVar.s = tL_messageMediaWidget.public_data_hash;
                e6d.a(b6dVar, e6d.D(tL_messageMediaWidget.chat_data), e6d.D(tL_messageMediaWidget.public_data));
                return;
            case 17:
                ((en3) this.b).a(null, (TLRPC.TL_error) this.c);
                return;
            case 18:
                a();
                return;
            case 19:
                b6d b6dVar2 = (b6d) this.b;
                String str7 = (String) ((Object[]) this.c)[0];
                HashMap hashMap = e6d.c;
                b6dVar2.B = true;
                String a = b6dVar2.a();
                if (str7 != null && !hashMap.containsKey(a)) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("local", new JSONObject(str7));
                        hashMap.put(a, jSONObject);
                    } catch (Exception e2) {
                        zd4.g(e2, true);
                    }
                }
                k6d k6dVar4 = b6dVar2.v;
                if (k6dVar4 != null) {
                    JSONObject jSONObject2 = (JSONObject) hashMap.get(a);
                    try {
                        str = ue6.D0().y.toLanguageTag();
                    } catch (Exception unused2) {
                        str = null;
                    }
                    String jSONObject3 = jSONObject2 != null ? jSONObject2.toString() : null;
                    k6dVar4.s = str;
                    k6dVar4.t = jSONObject3;
                }
                hr9 hr9Var = b6dVar2.w;
                if (hr9Var != null && (k6dVar4 == null || k6dVar4.h <= 0)) {
                    hr9Var.q0("cached heights read");
                }
                if (b6dVar2.C) {
                    b6dVar2.C = false;
                    if (b6dVar2.z > 0 && k6dVar4 != null) {
                        e6d.B(b6dVar2);
                    }
                }
                e6d.o();
                return;
            case 20:
                TLObject tLObject2 = (TLObject) this.b;
                d6d d6dVar = (d6d) this.c;
                ConcurrentHashMap concurrentHashMap = e6d.a;
                TLRPC.messages_WidgetPublicData messages_widgetpublicdata = tLObject2 instanceof TLRPC.messages_WidgetPublicData ? (TLRPC.messages_WidgetPublicData) tLObject2 : null;
                d6dVar.f = 0;
                long j = d6dVar.b;
                int i6 = d6dVar.a;
                long j2 = d6dVar.c;
                HashMap hashMap2 = e6d.l;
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
                if (hashMap2.get(sb.toString()) == d6dVar) {
                    if (messages_widgetpublicdata != null) {
                        int i7 = messages_widgetpublicdata.period;
                        d6dVar.e = i7 <= 0 ? 30 : Math.max(5, Math.min(3600, i7));
                        if (messages_widgetpublicdata instanceof TLRPC.TL_messages_widgetPublicData) {
                            TLRPC.TL_messages_widgetPublicData tL_messages_widgetPublicData = (TLRPC.TL_messages_widgetPublicData) messages_widgetpublicdata;
                            long j3 = tL_messages_widgetPublicData.hash;
                            d6dVar.d = j3;
                            String str8 = tL_messages_widgetPublicData.data;
                            if (j2 != 0) {
                                String D = e6d.D(str8);
                                for (b6d b6dVar3 : concurrentHashMap.values()) {
                                    if (b6dVar3.o && b6dVar3.b == i6 && b6dVar3.n == j2) {
                                        b6dVar3.s = j3;
                                        e6d.a(b6dVar3, b6dVar3.q, D);
                                    }
                                }
                                TLRPC.UserFull Y1 = fg7.s1(i6).Y1(j2);
                                if (Y1 != null && (tL_botProfileWidget = Y1.bot_profile_widget) != null) {
                                    tL_botProfileWidget.public_data = str8;
                                    tL_botProfileWidget.public_data_hash = j3;
                                }
                            } else {
                                String D2 = e6d.D(str8);
                                for (b6d b6dVar4 : concurrentHashMap.values()) {
                                    if (b6dVar4.b == i6 && b6dVar4.l == j && !b6dVar4.k && (!TextUtils.equals(b6dVar4.r, D2) || b6dVar4.s != j3)) {
                                        b6dVar4.s = j3;
                                        e6d.a(b6dVar4, b6dVar4.q, D2);
                                        TLRPC.TL_messageMediaWidget tL_messageMediaWidget2 = b6dVar4.t;
                                        if (tL_messageMediaWidget2 != null) {
                                            tL_messageMediaWidget2.public_data_hash = j3;
                                        }
                                        long j4 = j3;
                                        vi7 a0 = vi7.a0(i6);
                                        a0.a.c(new kd2(a0, b6dVar4.d, b6dVar4.c, str8 == null ? "" : str8, j4, (String) null));
                                        j3 = j4;
                                    }
                                }
                            }
                        }
                    }
                    gl.e3(d6dVar.g, d6dVar.e * 1000);
                    return;
                }
                return;
            case 21:
                ((x) this.b).q((h6d) this.c, "did not make a session in 15000 ms");
                return;
            case 22:
                z zVar = (z) this.b;
                String str9 = (String) this.c;
                if (zVar.A || (k6dVar = zVar.R) == null || (p6dVar = k6dVar.g) == null) {
                    return;
                }
                if (p6dVar.F || (p6dVar.w && p6dVar.E)) {
                    p6dVar.a.setCursor(str9);
                    return;
                }
                return;
            case 23:
                z zVar2 = (z) this.b;
                JSONObject jSONObject4 = (JSONObject) this.c;
                if (zVar2.A || (k6dVar2 = zVar2.R) == null || k6dVar2.d == null) {
                    return;
                }
                b6d g = e6d.g(k6dVar2);
                String optString = jSONObject4.optString("kind");
                if (!"openLink".equals(optString) && !"openTelegramLink".equals(optString)) {
                    if ("haptic".equals(optString)) {
                        if (g != null && g.z != 0) {
                            hr9 hr9Var2 = g.y;
                            if (hr9Var2 != null) {
                                view = hr9Var2.Y;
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
                if (TextUtils.isEmpty(optString3) || e6d.i || (S = LaunchActivity.S()) == null || S.getParentActivity() == null) {
                    return;
                }
                Activity parentActivity2 = S.getParentActivity();
                if (equals) {
                    y01.u(parentActivity2, optString3);
                    return;
                }
                e6d.i = true;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, S.getResourceProvider(), parentActivity2);
                alertDialog$Builder.a.S = ue6.M0(2131742417, null);
                alertDialog$Builder.a.U = ue6.a0(null, null, 2131742418, optString3);
                alertDialog$Builder.j(ue6.M0(2131747531, null), new u1a(parentActivity2, optString3, (byte) 28));
                alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.setOnDismissListener(new h5((byte) 7));
                if (S.showDialog(hdVar) == null) {
                    e6d.i = false;
                    return;
                }
                return;
            default:
                z zVar3 = (z) this.b;
                zVar3.U = ((Exception) this.c).toString();
                if (zVar3.A || (k6dVar3 = zVar3.R) == null) {
                    return;
                }
                k6dVar3.g(zVar3.U);
                return;
        }
    }
}
