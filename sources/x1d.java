// default package

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.CookieManager;
import android.webkit.WebStorage;
import android.webkit.WebView;
import android.widget.LinearLayout;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class x1d extends ldc implements hq7 {
    public i88 e;
    public final us f;
    public long h;
    public long n;
    public long r;
    public int s;
    public int w;

    public x1d(us usVar) {
        this.f = usVar;
    }

    public static boolean c0(File file, Boolean bool) {
        boolean z;
        if (file == null || !file.exists()) {
            return false;
        }
        if (file.isDirectory()) {
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                z = true;
                for (File file2 : listFiles) {
                    if ((bool == null || bool.booleanValue() == file2.getName().startsWith("Cookies")) && !c0(file2, bool)) {
                        z = false;
                    }
                }
            } else {
                z = true;
            }
            if (z) {
                file.delete();
            }
        } else {
            if (bool != null && bool.booleanValue() != file.getName().startsWith("Cookies")) {
                return false;
            }
            file.delete();
        }
        return true;
    }

    public static long d0(File file, Boolean bool) {
        long j = 0;
        if (file == null || !file.exists()) {
            return 0L;
        }
        if (file.isDirectory()) {
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                for (File file2 : listFiles) {
                    j += d0(file2, bool);
                }
                return j;
            }
        } else if (bool == null || bool.booleanValue() == file.getName().startsWith("Cookies")) {
            return file.length();
        }
        return 0L;
    }

    @Override // ldc
    public final void Y(ArrayList arrayList, jdc jdcVar) {
        boolean S2 = getMessagesController().S2();
        arrayList.size();
        String M0 = xd6.M0(2131752830, null);
        acc accVar = new acc(9);
        accVar.d = 1;
        accVar.m = M0;
        accVar.L(S2);
        arrayList.add(accVar);
        arrayList.add(acc.C(xd6.M0(2131752829, null)));
        int i = 0;
        if (!S2) {
            getMessagesController().U2();
            acc i2 = acc.i(17, xd6.M0(2131742484, null));
            i2.L(getMessagesController().U2());
            arrayList.add(i2);
            arrayList.add(acc.C(xd6.M0(2131742483, null)));
            arrayList.add(acc.u(xd6.M0(2131752838, null)));
            arrayList.size();
            i88 i88Var = this.e;
            String M02 = xd6.M0(2131752822, null);
            acc accVar2 = new acc(3);
            accVar2.d = 16;
            accVar2.H = i88Var;
            accVar2.m = M02;
            accVar2.r = true;
            arrayList.add(accVar2);
            TL_account.TL_webBrowserSettings tL_webBrowserSettings = getMessagesController().o5;
            ArrayList<TL_account.WebDomainException> arrayList2 = tL_webBrowserSettings == null ? new ArrayList<>() : tL_webBrowserSettings.inapp_exceptions;
            int size = arrayList2.size();
            while (i < size) {
                TL_account.WebDomainException webDomainException = arrayList2.get(i);
                i++;
                TL_account.WebDomainException webDomainException2 = webDomainException;
                String str = webDomainException2.domain;
                String str2 = webDomainException2.title;
                long j = webDomainException2.favicon;
                int i3 = v1d.b;
                acc K = acc.K(v1d.class);
                K.m = str;
                K.o = str2;
                K.C = j;
                arrayList.add(K);
            }
            arrayList.add(acc.C(xd6.M0(2131752839, null)));
            if (arrayList2.isEmpty()) {
                return;
            }
            arrayList.size();
            acc e = acc.e(5, xd6.M0(2131752821, null));
            e.s = true;
            arrayList.add(e);
            arrayList.add(acc.C(null));
            return;
        }
        arrayList.size();
        String M03 = xd6.M0(2131752835, null);
        long j2 = this.n;
        arrayList.add(acc.d(3, R.drawable.menu_clear_cookies, M03, j2 > 0 ? hl.j0(j2, false, false) : ""));
        arrayList.size();
        String M04 = xd6.M0(2131752837, null);
        long j3 = this.h;
        arrayList.add(acc.d(2, R.drawable.menu_clear_cache, M04, j3 > 0 ? hl.j0(j3, false, false) : ""));
        arrayList.add(acc.C(xd6.M0(2131752833, null)));
        if (this.r > 0) {
            arrayList.size();
            arrayList.add(acc.c(9, R.drawable.menu_clear_recent, xd6.M0(2131752823, null)));
            arrayList.size();
            arrayList.add(acc.d(7, R.drawable.menu_clear_cache, xd6.M0(2131752828, null), xd6.H(',', "BrowserSettingsHistoryPages", (int) this.r)));
            arrayList.add(acc.C(null));
        }
        arrayList.add(acc.u(xd6.M0(2131752819, null)));
        arrayList.size();
        i88 i88Var2 = this.e;
        String M05 = xd6.M0(2131752822, null);
        acc accVar3 = new acc(3);
        accVar3.d = 15;
        accVar3.H = i88Var2;
        accVar3.m = M05;
        accVar3.r = true;
        arrayList.add(accVar3);
        TL_account.TL_webBrowserSettings tL_webBrowserSettings2 = getMessagesController().o5;
        ArrayList<TL_account.WebDomainException> arrayList3 = tL_webBrowserSettings2 == null ? new ArrayList<>() : tL_webBrowserSettings2.external_exceptions;
        int size2 = arrayList3.size();
        int i4 = 0;
        while (i4 < size2) {
            TL_account.WebDomainException webDomainException3 = arrayList3.get(i4);
            i4++;
            TL_account.WebDomainException webDomainException4 = webDomainException3;
            String str3 = webDomainException4.domain;
            String str4 = webDomainException4.title;
            long j4 = webDomainException4.favicon;
            int i5 = v1d.b;
            acc K2 = acc.K(v1d.class);
            K2.m = str3;
            K2.o = str4;
            K2.C = j4;
            arrayList.add(K2);
        }
        arrayList.add(acc.C(xd6.M0(2131752820, null)));
        if (!arrayList3.isEmpty()) {
            arrayList.size();
            acc e2 = acc.e(5, xd6.M0(2131752821, null));
            e2.s = true;
            arrayList.add(e2);
            arrayList.add(acc.C(null));
        }
        arrayList.size();
        arrayList.add(acc.d(6, R.drawable.msg_search, xd6.M0(2131745519, null), sz9.a().a));
        arrayList.add(acc.C(xd6.M0(2131752815, null)));
        boolean z = g11.a;
    }

    @Override // ldc
    public final CharSequence Z() {
        return xd6.M0(2131752814, null);
    }

    @Override // ldc
    public final void a0(acc accVar, View view) {
        int i = accVar.d;
        if (i == 12) {
            qia.I();
            ((tob) view).setChecked(qia.s0);
            return;
        }
        final byte b = 1;
        if (i == 13) {
            qia.t0 = !qia.t0;
            SharedPreferences.Editor edit = ef7.e1().edit();
            edit.putBoolean("onlyLocalInstantView", qia.t0);
            edit.apply();
            ((tob) view).setChecked(qia.t0);
            return;
        }
        if (i == 17) {
            boolean z = !getMessagesController().U2();
            ef7 messagesController = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings = messagesController.o5;
            if (tL_webBrowserSettings != null) {
                messagesController.I5(tL_webBrowserSettings.open_external_browser, z);
            }
            ((tob) view).setChecked(z);
            this.a.g3.O(true);
            return;
        }
        final byte b2 = 0;
        if (i == 1) {
            ef7 messagesController2 = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings2 = messagesController2.o5;
            if (tL_webBrowserSettings2 != null) {
                messagesController2.I5(!tL_webBrowserSettings2.open_external_browser, tL_webBrowserSettings2.display_close_button);
            }
            boolean S2 = getMessagesController().S2();
            tob tobVar = (tob) view;
            tobVar.setChecked(S2);
            tobVar.b(xrb.w0(null, S2 ? xrb.f6 : xrb.e6, false), S2);
            this.a.g3.O(true);
            return;
        }
        if (i == 10) {
            ef7 messagesController3 = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings3 = messagesController3.o5;
            if (tL_webBrowserSettings3 != null) {
                messagesController3.I5(tL_webBrowserSettings3.open_external_browser, true);
            }
            this.a.g3.O(true);
            return;
        }
        byte b3 = 11;
        if (i == 11) {
            ef7 messagesController4 = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings4 = messagesController4.o5;
            if (tL_webBrowserSettings4 != null) {
                messagesController4.I5(tL_webBrowserSettings4.open_external_browser, false);
            }
            this.a.g3.O(true);
            return;
        }
        final byte b4 = 2;
        if (i == 2) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M0 = xd6.M0(2131752837, null);
            id idVar = alertDialog$Builder.a;
            idVar.S = M0;
            idVar.U = xd6.a0(null, null, 2131752836, this.h != 0 ? b00.k(new StringBuilder(" ("), hl.j0(this.h, false, false), ")") : "");
            alertDialog$Builder.j(xd6.M0(2131752058, null), new fd(this) { // from class: u1d
                public final /* synthetic */ x1d b;

                {
                    this.b = this;
                }

                @Override // fd
                public final void u(id idVar2, int i2) {
                    byte b5 = b2;
                    x1d x1dVar = this.b;
                    switch (b5) {
                        case 0:
                            a.b.deleteDatabase("webview.db");
                            a.b.deleteDatabase("webviewCache.db");
                            WebStorage.getInstance().deleteAllData();
                            try {
                                WebView webView = new WebView(x1dVar.getParentActivity());
                                webView.clearCache(true);
                                webView.clearHistory();
                                webView.destroy();
                            } catch (Exception unused) {
                            }
                            try {
                                File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file.exists()) {
                                    x1d.c0(file, Boolean.FALSE);
                                }
                            } catch (Exception e) {
                                ed4.g(e, true);
                            }
                            try {
                                File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                if (file2.exists()) {
                                    x1d.c0(file2, null);
                                }
                            } catch (Exception e2) {
                                ed4.g(e2, true);
                            }
                            u84 c = u84.c();
                            HashMap hashMap = (HashMap) c.d;
                            if (hashMap == null) {
                                c.b = false;
                                c.a = true;
                                c.d = new HashMap();
                            } else {
                                hashMap.clear();
                            }
                            c.e();
                            x1dVar.e0();
                            break;
                        case 1:
                            CookieManager cookieManager = CookieManager.getInstance();
                            cookieManager.removeAllCookies(null);
                            cookieManager.flush();
                            try {
                                File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file3.exists()) {
                                    x1d.c0(file3, Boolean.TRUE);
                                }
                            } catch (Exception e3) {
                                ed4.g(e3, true);
                            }
                            x1dVar.e0();
                            break;
                        case 2:
                            try {
                                oyd.c.clear();
                                oyd.d.clear();
                                File file4 = new File(zc4.A(4), "webhistory.dat");
                                if (file4.exists()) {
                                    file4.delete();
                                }
                            } catch (Exception e4) {
                                ed4.g(e4, true);
                            }
                            x1dVar.r = 0L;
                            x1dVar.a.g3.O(true);
                            break;
                        default:
                            ef7 messagesController5 = x1dVar.getMessagesController();
                            TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.o5;
                            if (tL_webBrowserSettings5 != null) {
                                tL_webBrowserSettings5.open_external_browser = true;
                                tL_webBrowserSettings5.display_close_button = true;
                                tL_webBrowserSettings5.external_exceptions.clear();
                                messagesController5.o5.inapp_exceptions.clear();
                                messagesController5.e5(messagesController5.o5);
                            }
                            messagesController5.getConnectionsManager().sendRequestTyped(new TL_account.deleteWebBrowserSettingsExceptions(), new ic((byte) 0), new oa7(messagesController5, (byte) 4));
                            x1dVar.a.g3.O(true);
                            break;
                    }
                }
            });
            alertDialog$Builder.g(xd6.M0(2131752562, null), null);
            alertDialog$Builder.c(-1);
            alertDialog$Builder.o();
            return;
        }
        final byte b5 = 3;
        if (i == 3) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M02 = xd6.M0(2131752835, null);
            id idVar2 = alertDialog$Builder2.a;
            idVar2.S = M02;
            idVar2.U = xd6.a0(null, null, 2131752834, this.n != 0 ? b00.k(new StringBuilder(" ("), hl.j0(this.n, false, false), ")") : "");
            alertDialog$Builder2.j(xd6.M0(2131752058, null), new fd(this) { // from class: u1d
                public final /* synthetic */ x1d b;

                {
                    this.b = this;
                }

                @Override // fd
                public final void u(id idVar22, int i2) {
                    byte b52 = b;
                    x1d x1dVar = this.b;
                    switch (b52) {
                        case 0:
                            a.b.deleteDatabase("webview.db");
                            a.b.deleteDatabase("webviewCache.db");
                            WebStorage.getInstance().deleteAllData();
                            try {
                                WebView webView = new WebView(x1dVar.getParentActivity());
                                webView.clearCache(true);
                                webView.clearHistory();
                                webView.destroy();
                            } catch (Exception unused) {
                            }
                            try {
                                File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file.exists()) {
                                    x1d.c0(file, Boolean.FALSE);
                                }
                            } catch (Exception e) {
                                ed4.g(e, true);
                            }
                            try {
                                File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                if (file2.exists()) {
                                    x1d.c0(file2, null);
                                }
                            } catch (Exception e2) {
                                ed4.g(e2, true);
                            }
                            u84 c = u84.c();
                            HashMap hashMap = (HashMap) c.d;
                            if (hashMap == null) {
                                c.b = false;
                                c.a = true;
                                c.d = new HashMap();
                            } else {
                                hashMap.clear();
                            }
                            c.e();
                            x1dVar.e0();
                            break;
                        case 1:
                            CookieManager cookieManager = CookieManager.getInstance();
                            cookieManager.removeAllCookies(null);
                            cookieManager.flush();
                            try {
                                File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file3.exists()) {
                                    x1d.c0(file3, Boolean.TRUE);
                                }
                            } catch (Exception e3) {
                                ed4.g(e3, true);
                            }
                            x1dVar.e0();
                            break;
                        case 2:
                            try {
                                oyd.c.clear();
                                oyd.d.clear();
                                File file4 = new File(zc4.A(4), "webhistory.dat");
                                if (file4.exists()) {
                                    file4.delete();
                                }
                            } catch (Exception e4) {
                                ed4.g(e4, true);
                            }
                            x1dVar.r = 0L;
                            x1dVar.a.g3.O(true);
                            break;
                        default:
                            ef7 messagesController5 = x1dVar.getMessagesController();
                            TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.o5;
                            if (tL_webBrowserSettings5 != null) {
                                tL_webBrowserSettings5.open_external_browser = true;
                                tL_webBrowserSettings5.display_close_button = true;
                                tL_webBrowserSettings5.external_exceptions.clear();
                                messagesController5.o5.inapp_exceptions.clear();
                                messagesController5.e5(messagesController5.o5);
                            }
                            messagesController5.getConnectionsManager().sendRequestTyped(new TL_account.deleteWebBrowserSettingsExceptions(), new ic((byte) 0), new oa7(messagesController5, (byte) 4));
                            x1dVar.a.g3.O(true);
                            break;
                    }
                }
            });
            alertDialog$Builder2.g(xd6.M0(2131752562, null), null);
            alertDialog$Builder2.c(-1);
            alertDialog$Builder2.o();
            return;
        }
        if (i == 7) {
            ArrayList a = oyd.a(null);
            int size = a.size();
            long j = Long.MAX_VALUE;
            int i2 = 0;
            while (i2 < size) {
                Object obj = a.get(i2);
                i2++;
                j = Math.min(j, ((o01) obj).b);
            }
            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M03 = xd6.M0(2131752828, null);
            id idVar3 = alertDialog$Builder3.a;
            idVar3.S = M03;
            idVar3.U = xd6.a0(null, null, 2131752827, xd6.u(j / 1000, false));
            alertDialog$Builder3.j(xd6.M0(2131752058, null), new fd(this) { // from class: u1d
                public final /* synthetic */ x1d b;

                {
                    this.b = this;
                }

                @Override // fd
                public final void u(id idVar22, int i22) {
                    byte b52 = b4;
                    x1d x1dVar = this.b;
                    switch (b52) {
                        case 0:
                            a.b.deleteDatabase("webview.db");
                            a.b.deleteDatabase("webviewCache.db");
                            WebStorage.getInstance().deleteAllData();
                            try {
                                WebView webView = new WebView(x1dVar.getParentActivity());
                                webView.clearCache(true);
                                webView.clearHistory();
                                webView.destroy();
                            } catch (Exception unused) {
                            }
                            try {
                                File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file.exists()) {
                                    x1d.c0(file, Boolean.FALSE);
                                }
                            } catch (Exception e) {
                                ed4.g(e, true);
                            }
                            try {
                                File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                if (file2.exists()) {
                                    x1d.c0(file2, null);
                                }
                            } catch (Exception e2) {
                                ed4.g(e2, true);
                            }
                            u84 c = u84.c();
                            HashMap hashMap = (HashMap) c.d;
                            if (hashMap == null) {
                                c.b = false;
                                c.a = true;
                                c.d = new HashMap();
                            } else {
                                hashMap.clear();
                            }
                            c.e();
                            x1dVar.e0();
                            break;
                        case 1:
                            CookieManager cookieManager = CookieManager.getInstance();
                            cookieManager.removeAllCookies(null);
                            cookieManager.flush();
                            try {
                                File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file3.exists()) {
                                    x1d.c0(file3, Boolean.TRUE);
                                }
                            } catch (Exception e3) {
                                ed4.g(e3, true);
                            }
                            x1dVar.e0();
                            break;
                        case 2:
                            try {
                                oyd.c.clear();
                                oyd.d.clear();
                                File file4 = new File(zc4.A(4), "webhistory.dat");
                                if (file4.exists()) {
                                    file4.delete();
                                }
                            } catch (Exception e4) {
                                ed4.g(e4, true);
                            }
                            x1dVar.r = 0L;
                            x1dVar.a.g3.O(true);
                            break;
                        default:
                            ef7 messagesController5 = x1dVar.getMessagesController();
                            TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.o5;
                            if (tL_webBrowserSettings5 != null) {
                                tL_webBrowserSettings5.open_external_browser = true;
                                tL_webBrowserSettings5.display_close_button = true;
                                tL_webBrowserSettings5.external_exceptions.clear();
                                messagesController5.o5.inapp_exceptions.clear();
                                messagesController5.e5(messagesController5.o5);
                            }
                            messagesController5.getConnectionsManager().sendRequestTyped(new TL_account.deleteWebBrowserSettingsExceptions(), new ic((byte) 0), new oa7(messagesController5, (byte) 4));
                            x1dVar.a.g3.O(true);
                            break;
                    }
                }
            });
            alertDialog$Builder3.g(xd6.M0(2131752562, null), null);
            alertDialog$Builder3.c(-1);
            alertDialog$Builder3.o();
            return;
        }
        if (i == 9) {
            ri5[] ri5VarArr = {null};
            e ri5Var = new ri5(null, new wu9(this, ri5VarArr, (byte) 26));
            ri5VarArr[0] = ri5Var;
            presentFragment(ri5Var);
            return;
        }
        if (i == 5) {
            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M04 = xd6.M0(2131742487, null);
            id idVar4 = alertDialog$Builder4.a;
            idVar4.S = M04;
            idVar4.U = xd6.M0(2131742488, null);
            alertDialog$Builder4.j(xd6.M0(2131751555, null), new fd(this) { // from class: u1d
                public final /* synthetic */ x1d b;

                {
                    this.b = this;
                }

                @Override // fd
                public final void u(id idVar22, int i22) {
                    byte b52 = b5;
                    x1d x1dVar = this.b;
                    switch (b52) {
                        case 0:
                            a.b.deleteDatabase("webview.db");
                            a.b.deleteDatabase("webviewCache.db");
                            WebStorage.getInstance().deleteAllData();
                            try {
                                WebView webView = new WebView(x1dVar.getParentActivity());
                                webView.clearCache(true);
                                webView.clearHistory();
                                webView.destroy();
                            } catch (Exception unused) {
                            }
                            try {
                                File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file.exists()) {
                                    x1d.c0(file, Boolean.FALSE);
                                }
                            } catch (Exception e) {
                                ed4.g(e, true);
                            }
                            try {
                                File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                if (file2.exists()) {
                                    x1d.c0(file2, null);
                                }
                            } catch (Exception e2) {
                                ed4.g(e2, true);
                            }
                            u84 c = u84.c();
                            HashMap hashMap = (HashMap) c.d;
                            if (hashMap == null) {
                                c.b = false;
                                c.a = true;
                                c.d = new HashMap();
                            } else {
                                hashMap.clear();
                            }
                            c.e();
                            x1dVar.e0();
                            break;
                        case 1:
                            CookieManager cookieManager = CookieManager.getInstance();
                            cookieManager.removeAllCookies(null);
                            cookieManager.flush();
                            try {
                                File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file3.exists()) {
                                    x1d.c0(file3, Boolean.TRUE);
                                }
                            } catch (Exception e3) {
                                ed4.g(e3, true);
                            }
                            x1dVar.e0();
                            break;
                        case 2:
                            try {
                                oyd.c.clear();
                                oyd.d.clear();
                                File file4 = new File(zc4.A(4), "webhistory.dat");
                                if (file4.exists()) {
                                    file4.delete();
                                }
                            } catch (Exception e4) {
                                ed4.g(e4, true);
                            }
                            x1dVar.r = 0L;
                            x1dVar.a.g3.O(true);
                            break;
                        default:
                            ef7 messagesController5 = x1dVar.getMessagesController();
                            TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.o5;
                            if (tL_webBrowserSettings5 != null) {
                                tL_webBrowserSettings5.open_external_browser = true;
                                tL_webBrowserSettings5.display_close_button = true;
                                tL_webBrowserSettings5.external_exceptions.clear();
                                messagesController5.o5.inapp_exceptions.clear();
                                messagesController5.e5(messagesController5.o5);
                            }
                            messagesController5.getConnectionsManager().sendRequestTyped(new TL_account.deleteWebBrowserSettingsExceptions(), new ic((byte) 0), new oa7(messagesController5, (byte) 4));
                            x1dVar.a.g3.O(true);
                            break;
                    }
                }
            });
            alertDialog$Builder4.g(xd6.M0(2131752562, null), null);
            alertDialog$Builder4.c(-1);
            alertDialog$Builder4.o();
            return;
        }
        if (accVar.H(v1d.class)) {
            w1d w1dVar = (w1d) view;
            String str = w1dVar.e;
            jw5 I = jw5.I((ViewGroup) this.fragmentView, null, w1dVar);
            I.s = (short) 40;
            I.b(R.drawable.menu_delete_old, xd6.M0(2131746040, null), new uyc(this, str, (byte) 7), false);
            I.c0();
            return;
        }
        int i3 = accVar.d;
        if (i3 == 6) {
            if (getParentActivity() != null) {
                AtomicReference atomicReference = new AtomicReference();
                LinearLayout linearLayout = new LinearLayout(getParentActivity());
                linearLayout.setOrientation(1);
                ArrayList b6 = sz9.b();
                int size2 = b6.size();
                CharSequence[] charSequenceArr = new CharSequence[size2];
                int i4 = 0;
                while (i4 < size2) {
                    charSequenceArr[i4] = ((sz9) b6.get(i4)).a;
                    x59 x59Var = new x59(getParentActivity(), null);
                    x59Var.setPadding(hl.M(4.0f), 0, hl.M(4.0f), 0);
                    x59Var.a(xrb.w0(null, xrb.g7, false), xrb.w0(null, xrb.E5, false));
                    x59Var.b(charSequenceArr[i4], i4 == qia.m0);
                    int i5 = xrb.i6;
                    hf0 f0 = xrb.f0(xrb.w0(null, i5, false), 2, -1);
                    rsb M = vsb.M(i5);
                    x59Var.setBackground(f0);
                    vsb.j(x59Var, f0, null, M, null);
                    linearLayout.addView(x59Var);
                    x59Var.setOnClickListener(new ae(i4, view, atomicReference));
                    i4++;
                }
                AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(getParentActivity());
                String M05 = xd6.M0(2131745519, null);
                id idVar5 = alertDialog$Builder5.a;
                idVar5.S = M05;
                alertDialog$Builder5.n(linearLayout);
                alertDialog$Builder5.g(xd6.M0(2131752562, null), null);
                atomicReference.set(idVar5);
                showDialog(idVar5);
                return;
            }
            return;
        }
        if (i3 == 15 || i3 == 16) {
            boolean S22 = getMessagesController().S2();
            if (getMessagesController().R2(S22)) {
                jj.r0(this, xd6.M0(2131742485, null), xd6.M0(2131742486, null), null);
                return;
            }
            Activity parentActivity = getParentActivity();
            trb resourceProvider = getResourceProvider();
            sa saVar = new sa(b3, this, S22);
            Pattern pattern = jj.a;
            Activity X = hl.X(parentActivity);
            View currentFocus = X != null ? X.getCurrentFocus() : null;
            id[] idVarArr = new id[1];
            AlertDialog$Builder alertDialog$Builder6 = new AlertDialog$Builder(0, resourceProvider, parentActivity);
            String M06 = xd6.M0(S22 ? 2131752841 : 2131752840, null);
            id idVar6 = alertDialog$Builder6.a;
            idVar6.S = M06;
            idVar6.U = xd6.M0(S22 ? 2131752843 : 2131752842, null);
            ij ijVar = new ij(parentActivity);
            ijVar.setTextSize(1, 16.0f);
            int i6 = xrb.j5;
            vsb.X(ijVar, i6, resourceProvider);
            vsb.D(ijVar, xrb.Oi, resourceProvider);
            ijVar.setHint(xd6.M0(2131752844, null));
            ijVar.setInputType(17);
            ijVar.setImeOptions(6);
            ijVar.setSingleLine(true);
            ijVar.setFocusable(true);
            ijVar.setPadding(hl.M(16.0f), hl.M(13.0f), hl.M(16.0f), hl.M(13.0f));
            ijVar.setCursorWidth(1.5f);
            ijVar.A(xrb.q6, resourceProvider);
            ShapeDrawable b0 = xrb.b0(hl.M(22.0f), xrb.p1(0.06f, xrb.v0(i6, resourceProvider)));
            rsb K = vsb.K(0.06f, i6);
            ijVar.setBackground(b0);
            vsb.j(ijVar, b0, K, null, resourceProvider);
            xb7 xb7Var = new xb7(ijVar, saVar, idVarArr, currentFocus, (byte) 7);
            ijVar.setOnEditorActionListener(new j(xb7Var, b4));
            LinearLayout linearLayout2 = new LinearLayout(parentActivity);
            linearLayout2.setOrientation(1);
            linearLayout2.addView(ijVar, rwe.k(24.0f, 4.0f, 24.0f, 9.0f, -1, -2));
            alertDialog$Builder6.b();
            alertDialog$Builder6.n(linearLayout2);
            idVar6.a = Math.min(hl.M(320.0f), (hl.q.x * 85) / 100);
            alertDialog$Builder6.j(xd6.M0(2131751311, null), new m0(xb7Var, (byte) 17));
            alertDialog$Builder6.g(xd6.M0(2131752562, null), new bg((byte) 17));
            idVarArr[0] = idVar6;
            idVar6.k0 = false;
            idVar6.setOnDismissListener(new o1(ijVar, (byte) 4));
            idVarArr[0].setOnShowListener(new df(ijVar, (byte) 1));
            idVarArr[0].show();
        }
    }

    @Override // ldc
    public final boolean b0(acc accVar, View view) {
        return false;
    }

    @Override // ldc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        Drawable mutate = context.getResources().getDrawable(R.drawable.poll_add_circle).mutate();
        Drawable e = b00.e(context, R.drawable.poll_add_plus);
        int themedColor = getThemedColor(xrb.N6);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        mutate.setColorFilter(new PorterDuffColorFilter(themedColor, mode));
        e.setColorFilter(new PorterDuffColorFilter(getThemedColor(xrb.k7), mode));
        i88 i88Var = new i88(mutate, e, (byte) 4);
        i88Var.y = hl.M(2.0f);
        this.e = i88Var;
        this.fragmentView = super.createView(context);
        this.a.u1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wa waVar;
        if (i != lq7.U5 || (waVar = this.a) == null) {
            return;
        }
        waVar.g3.O(true);
    }

    public final void e0() {
        jdc jdcVar;
        if (oyd.a(new hl9(this, (byte) 29)) != null) {
            this.r = r0.size();
            wa waVar = this.a;
            if (waVar != null && (jdcVar = waVar.g3) != null && waVar.H) {
                jdcVar.O(true);
            }
        }
        Utilities.e.c(new zoc(this, (byte) 23));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ra9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        e0();
        getNotificationCenter().b(this, lq7.U5);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, lq7.U5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            i88 i88Var = this.e;
            if (i88Var != null) {
                int themedColor = getThemedColor(xrb.N6);
                int themedColor2 = getThemedColor(xrb.k7);
                if (themedColor == this.s && themedColor2 == this.w) {
                    return;
                }
                this.s = themedColor;
                this.w = themedColor2;
                Drawable drawable = i88Var.a;
                if (drawable != null) {
                    drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                }
                Drawable drawable2 = i88Var.b;
                if (drawable2 != null) {
                    drawable2.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
                }
                wa waVar = this.a;
                if (waVar != null) {
                    waVar.k1();
                }
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
