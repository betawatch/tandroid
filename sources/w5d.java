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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class w5d extends jhc implements ut7 {
    public sb8 e;
    public final nt f;
    public long h;
    public long n;
    public long r;
    public int s;
    public int w;

    public w5d(nt ntVar) {
        this.f = ntVar;
    }

    public static boolean d0(File file, Boolean bool) {
        boolean z;
        if (file == null || !file.exists()) {
            return false;
        }
        if (file.isDirectory()) {
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                z = true;
                for (File file2 : listFiles) {
                    if ((bool == null || bool.booleanValue() == file2.getName().startsWith("Cookies")) && !d0(file2, bool)) {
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

    public static long e0(File file, Boolean bool) {
        long j = 0;
        if (file == null || !file.exists()) {
            return 0L;
        }
        if (file.isDirectory()) {
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                for (File file2 : listFiles) {
                    j += e0(file2, bool);
                }
                return j;
            }
        } else if (bool == null || bool.booleanValue() == file.getName().startsWith("Cookies")) {
            return file.length();
        }
        return 0L;
    }

    @Override // jhc
    public final void Z(ArrayList arrayList, hhc hhcVar) {
        boolean S2 = getMessagesController().S2();
        arrayList.size();
        String M0 = fg6.M0(2131752831, null);
        yfc yfcVar = new yfc(9);
        yfcVar.d = 1;
        yfcVar.m = M0;
        yfcVar.M(S2);
        arrayList.add(yfcVar);
        arrayList.add(yfc.D(fg6.M0(2131752830, null)));
        int i = 0;
        if (!S2) {
            getMessagesController().U2();
            yfc i2 = yfc.i(17, fg6.M0(2131742434, null));
            i2.M(getMessagesController().U2());
            arrayList.add(i2);
            arrayList.add(yfc.D(fg6.M0(2131742433, null)));
            arrayList.add(yfc.v(fg6.M0(2131752839, null)));
            arrayList.size();
            sb8 sb8Var = this.e;
            String M02 = fg6.M0(2131752823, null);
            yfc yfcVar2 = new yfc(3);
            yfcVar2.d = 16;
            yfcVar2.H = sb8Var;
            yfcVar2.m = M02;
            yfcVar2.r = true;
            arrayList.add(yfcVar2);
            TL_account.TL_webBrowserSettings tL_webBrowserSettings = getMessagesController().s5;
            ArrayList<TL_account.WebDomainException> arrayList2 = tL_webBrowserSettings == null ? new ArrayList<>() : tL_webBrowserSettings.inapp_exceptions;
            int size = arrayList2.size();
            while (i < size) {
                TL_account.WebDomainException webDomainException = arrayList2.get(i);
                i++;
                TL_account.WebDomainException webDomainException2 = webDomainException;
                String str = webDomainException2.domain;
                String str2 = webDomainException2.title;
                long j = webDomainException2.favicon;
                int i3 = u5d.b;
                yfc L = yfc.L(u5d.class);
                L.m = str;
                L.o = str2;
                L.C = j;
                arrayList.add(L);
            }
            arrayList.add(yfc.D(fg6.M0(2131752840, null)));
            if (arrayList2.isEmpty()) {
                return;
            }
            arrayList.size();
            yfc e = yfc.e(5, fg6.M0(2131752822, null));
            e.s = true;
            arrayList.add(e);
            arrayList.add(yfc.D(null));
            return;
        }
        arrayList.size();
        String M03 = fg6.M0(2131752836, null);
        long j2 = this.n;
        arrayList.add(yfc.d(3, R.drawable.menu_clear_cookies, M03, j2 > 0 ? ul.j0(j2, false, false) : ""));
        arrayList.size();
        String M04 = fg6.M0(2131752838, null);
        long j3 = this.h;
        arrayList.add(yfc.d(2, R.drawable.menu_clear_cache, M04, j3 > 0 ? ul.j0(j3, false, false) : ""));
        arrayList.add(yfc.D(fg6.M0(2131752834, null)));
        if (this.r > 0) {
            arrayList.size();
            arrayList.add(yfc.c(9, R.drawable.menu_clear_recent, fg6.M0(2131752824, null)));
            arrayList.size();
            arrayList.add(yfc.d(7, R.drawable.menu_clear_cache, fg6.M0(2131752829, null), fg6.H(',', "BrowserSettingsHistoryPages", (int) this.r)));
            arrayList.add(yfc.D(null));
        }
        arrayList.add(yfc.v(fg6.M0(2131752820, null)));
        arrayList.size();
        sb8 sb8Var2 = this.e;
        String M05 = fg6.M0(2131752823, null);
        yfc yfcVar3 = new yfc(3);
        yfcVar3.d = 15;
        yfcVar3.H = sb8Var2;
        yfcVar3.m = M05;
        yfcVar3.r = true;
        arrayList.add(yfcVar3);
        TL_account.TL_webBrowserSettings tL_webBrowserSettings2 = getMessagesController().s5;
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
            int i5 = u5d.b;
            yfc L2 = yfc.L(u5d.class);
            L2.m = str3;
            L2.o = str4;
            L2.C = j4;
            arrayList.add(L2);
        }
        arrayList.add(yfc.D(fg6.M0(2131752821, null)));
        if (!arrayList3.isEmpty()) {
            arrayList.size();
            yfc e2 = yfc.e(5, fg6.M0(2131752822, null));
            e2.s = true;
            arrayList.add(e2);
            arrayList.add(yfc.D(null));
        }
        arrayList.size();
        arrayList.add(yfc.d(6, R.drawable.msg_search, fg6.M0(2131745472, null), d3a.a().a));
        arrayList.add(yfc.D(fg6.M0(2131752816, null)));
        boolean z = j21.a;
    }

    @Override // jhc
    public final CharSequence a0() {
        return fg6.M0(2131752815, null);
    }

    @Override // jhc
    public final void b0(yfc yfcVar, View view) {
        int i = yfcVar.d;
        if (i == 12) {
            fma.I();
            ((osb) view).setChecked(fma.r0);
            return;
        }
        final byte b = 1;
        if (i == 13) {
            fma.s0 = !fma.s0;
            SharedPreferences.Editor edit = qh7.e1().edit();
            edit.putBoolean("onlyLocalInstantView", fma.s0);
            edit.apply();
            ((osb) view).setChecked(fma.s0);
            return;
        }
        if (i == 17) {
            boolean z = !getMessagesController().U2();
            qh7 messagesController = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings = messagesController.s5;
            if (tL_webBrowserSettings != null) {
                messagesController.K5(tL_webBrowserSettings.open_external_browser, z);
            }
            ((osb) view).setChecked(z);
            this.a.h3.O(true);
            return;
        }
        final byte b2 = 0;
        if (i == 1) {
            qh7 messagesController2 = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings2 = messagesController2.s5;
            if (tL_webBrowserSettings2 != null) {
                messagesController2.K5(!tL_webBrowserSettings2.open_external_browser, tL_webBrowserSettings2.display_close_button);
            }
            boolean S2 = getMessagesController().S2();
            osb osbVar = (osb) view;
            osbVar.setChecked(S2);
            osbVar.b(svb.x0(null, S2 ? svb.f6 : svb.e6, false), S2);
            this.a.h3.O(true);
            return;
        }
        if (i == 10) {
            qh7 messagesController3 = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings3 = messagesController3.s5;
            if (tL_webBrowserSettings3 != null) {
                messagesController3.K5(tL_webBrowserSettings3.open_external_browser, true);
            }
            this.a.h3.O(true);
            return;
        }
        byte b3 = 11;
        if (i == 11) {
            qh7 messagesController4 = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings4 = messagesController4.s5;
            if (tL_webBrowserSettings4 != null) {
                messagesController4.K5(tL_webBrowserSettings4.open_external_browser, false);
            }
            this.a.h3.O(true);
            return;
        }
        final byte b4 = 2;
        if (i == 2) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M0 = fg6.M0(2131752838, null);
            wd wdVar = alertDialog$Builder.a;
            wdVar.S = M0;
            wdVar.U = fg6.a0(null, null, 2131752837, this.h != 0 ? f10.k(new StringBuilder(" ("), ul.j0(this.h, false, false), ")") : "");
            alertDialog$Builder.j(fg6.M0(2131752059, null), new td(this) { // from class: t5d
                public final /* synthetic */ w5d b;

                {
                    this.b = this;
                }

                @Override // td
                public final void r(wd wdVar2, int i2) {
                    byte b5 = b2;
                    w5d w5dVar = this.b;
                    switch (b5) {
                        case 0:
                            a.b.deleteDatabase("webview.db");
                            a.b.deleteDatabase("webviewCache.db");
                            WebStorage.getInstance().deleteAllData();
                            try {
                                WebView webView = new WebView(w5dVar.getParentActivity());
                                webView.clearCache(true);
                                webView.clearHistory();
                                webView.destroy();
                            } catch (Exception unused) {
                            }
                            try {
                                File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file.exists()) {
                                    w5d.d0(file, Boolean.FALSE);
                                }
                            } catch (Exception e) {
                                if4.g(e, true);
                            }
                            try {
                                File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                if (file2.exists()) {
                                    w5d.d0(file2, null);
                                }
                            } catch (Exception e2) {
                                if4.g(e2, true);
                            }
                            na4 c = na4.c();
                            HashMap hashMap = (HashMap) c.d;
                            if (hashMap == null) {
                                c.b = false;
                                c.a = true;
                                c.d = new HashMap();
                            } else {
                                hashMap.clear();
                            }
                            c.e();
                            w5dVar.f0();
                            break;
                        case 1:
                            CookieManager cookieManager = CookieManager.getInstance();
                            cookieManager.removeAllCookies(null);
                            cookieManager.flush();
                            try {
                                File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file3.exists()) {
                                    w5d.d0(file3, Boolean.TRUE);
                                }
                            } catch (Exception e3) {
                                if4.g(e3, true);
                            }
                            w5dVar.f0();
                            break;
                        case 2:
                            try {
                                s2e.c.clear();
                                s2e.d.clear();
                                File file4 = new File(df4.A(4), "webhistory.dat");
                                if (file4.exists()) {
                                    file4.delete();
                                }
                            } catch (Exception e4) {
                                if4.g(e4, true);
                            }
                            w5dVar.r = 0L;
                            w5dVar.a.h3.O(true);
                            break;
                        default:
                            qh7 messagesController5 = w5dVar.getMessagesController();
                            TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.s5;
                            if (tL_webBrowserSettings5 != null) {
                                tL_webBrowserSettings5.open_external_browser = true;
                                tL_webBrowserSettings5.display_close_button = true;
                                tL_webBrowserSettings5.external_exceptions.clear();
                                messagesController5.s5.inapp_exceptions.clear();
                                messagesController5.f5(messagesController5.s5);
                            }
                            messagesController5.getConnectionsManager().sendRequestTyped(new TL_account.deleteWebBrowserSettingsExceptions(), new sc((byte) 0), new yc7(messagesController5, (byte) 4));
                            w5dVar.a.h3.O(true);
                            break;
                    }
                }
            });
            alertDialog$Builder.g(fg6.M0(2131752563, null), null);
            alertDialog$Builder.c(-1);
            alertDialog$Builder.o();
            return;
        }
        final byte b5 = 3;
        if (i == 3) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M02 = fg6.M0(2131752836, null);
            wd wdVar2 = alertDialog$Builder2.a;
            wdVar2.S = M02;
            wdVar2.U = fg6.a0(null, null, 2131752835, this.n != 0 ? f10.k(new StringBuilder(" ("), ul.j0(this.n, false, false), ")") : "");
            alertDialog$Builder2.j(fg6.M0(2131752059, null), new td(this) { // from class: t5d
                public final /* synthetic */ w5d b;

                {
                    this.b = this;
                }

                @Override // td
                public final void r(wd wdVar22, int i2) {
                    byte b52 = b;
                    w5d w5dVar = this.b;
                    switch (b52) {
                        case 0:
                            a.b.deleteDatabase("webview.db");
                            a.b.deleteDatabase("webviewCache.db");
                            WebStorage.getInstance().deleteAllData();
                            try {
                                WebView webView = new WebView(w5dVar.getParentActivity());
                                webView.clearCache(true);
                                webView.clearHistory();
                                webView.destroy();
                            } catch (Exception unused) {
                            }
                            try {
                                File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file.exists()) {
                                    w5d.d0(file, Boolean.FALSE);
                                }
                            } catch (Exception e) {
                                if4.g(e, true);
                            }
                            try {
                                File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                if (file2.exists()) {
                                    w5d.d0(file2, null);
                                }
                            } catch (Exception e2) {
                                if4.g(e2, true);
                            }
                            na4 c = na4.c();
                            HashMap hashMap = (HashMap) c.d;
                            if (hashMap == null) {
                                c.b = false;
                                c.a = true;
                                c.d = new HashMap();
                            } else {
                                hashMap.clear();
                            }
                            c.e();
                            w5dVar.f0();
                            break;
                        case 1:
                            CookieManager cookieManager = CookieManager.getInstance();
                            cookieManager.removeAllCookies(null);
                            cookieManager.flush();
                            try {
                                File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file3.exists()) {
                                    w5d.d0(file3, Boolean.TRUE);
                                }
                            } catch (Exception e3) {
                                if4.g(e3, true);
                            }
                            w5dVar.f0();
                            break;
                        case 2:
                            try {
                                s2e.c.clear();
                                s2e.d.clear();
                                File file4 = new File(df4.A(4), "webhistory.dat");
                                if (file4.exists()) {
                                    file4.delete();
                                }
                            } catch (Exception e4) {
                                if4.g(e4, true);
                            }
                            w5dVar.r = 0L;
                            w5dVar.a.h3.O(true);
                            break;
                        default:
                            qh7 messagesController5 = w5dVar.getMessagesController();
                            TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.s5;
                            if (tL_webBrowserSettings5 != null) {
                                tL_webBrowserSettings5.open_external_browser = true;
                                tL_webBrowserSettings5.display_close_button = true;
                                tL_webBrowserSettings5.external_exceptions.clear();
                                messagesController5.s5.inapp_exceptions.clear();
                                messagesController5.f5(messagesController5.s5);
                            }
                            messagesController5.getConnectionsManager().sendRequestTyped(new TL_account.deleteWebBrowserSettingsExceptions(), new sc((byte) 0), new yc7(messagesController5, (byte) 4));
                            w5dVar.a.h3.O(true);
                            break;
                    }
                }
            });
            alertDialog$Builder2.g(fg6.M0(2131752563, null), null);
            alertDialog$Builder2.c(-1);
            alertDialog$Builder2.o();
            return;
        }
        if (i == 7) {
            ArrayList a = s2e.a(null);
            int size = a.size();
            long j = Long.MAX_VALUE;
            int i2 = 0;
            while (i2 < size) {
                Object obj = a.get(i2);
                i2++;
                j = Math.min(j, ((r11) obj).b);
            }
            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M03 = fg6.M0(2131752829, null);
            wd wdVar3 = alertDialog$Builder3.a;
            wdVar3.S = M03;
            wdVar3.U = fg6.a0(null, null, 2131752828, fg6.u(j / 1000, false));
            alertDialog$Builder3.j(fg6.M0(2131752059, null), new td(this) { // from class: t5d
                public final /* synthetic */ w5d b;

                {
                    this.b = this;
                }

                @Override // td
                public final void r(wd wdVar22, int i22) {
                    byte b52 = b4;
                    w5d w5dVar = this.b;
                    switch (b52) {
                        case 0:
                            a.b.deleteDatabase("webview.db");
                            a.b.deleteDatabase("webviewCache.db");
                            WebStorage.getInstance().deleteAllData();
                            try {
                                WebView webView = new WebView(w5dVar.getParentActivity());
                                webView.clearCache(true);
                                webView.clearHistory();
                                webView.destroy();
                            } catch (Exception unused) {
                            }
                            try {
                                File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file.exists()) {
                                    w5d.d0(file, Boolean.FALSE);
                                }
                            } catch (Exception e) {
                                if4.g(e, true);
                            }
                            try {
                                File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                if (file2.exists()) {
                                    w5d.d0(file2, null);
                                }
                            } catch (Exception e2) {
                                if4.g(e2, true);
                            }
                            na4 c = na4.c();
                            HashMap hashMap = (HashMap) c.d;
                            if (hashMap == null) {
                                c.b = false;
                                c.a = true;
                                c.d = new HashMap();
                            } else {
                                hashMap.clear();
                            }
                            c.e();
                            w5dVar.f0();
                            break;
                        case 1:
                            CookieManager cookieManager = CookieManager.getInstance();
                            cookieManager.removeAllCookies(null);
                            cookieManager.flush();
                            try {
                                File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file3.exists()) {
                                    w5d.d0(file3, Boolean.TRUE);
                                }
                            } catch (Exception e3) {
                                if4.g(e3, true);
                            }
                            w5dVar.f0();
                            break;
                        case 2:
                            try {
                                s2e.c.clear();
                                s2e.d.clear();
                                File file4 = new File(df4.A(4), "webhistory.dat");
                                if (file4.exists()) {
                                    file4.delete();
                                }
                            } catch (Exception e4) {
                                if4.g(e4, true);
                            }
                            w5dVar.r = 0L;
                            w5dVar.a.h3.O(true);
                            break;
                        default:
                            qh7 messagesController5 = w5dVar.getMessagesController();
                            TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.s5;
                            if (tL_webBrowserSettings5 != null) {
                                tL_webBrowserSettings5.open_external_browser = true;
                                tL_webBrowserSettings5.display_close_button = true;
                                tL_webBrowserSettings5.external_exceptions.clear();
                                messagesController5.s5.inapp_exceptions.clear();
                                messagesController5.f5(messagesController5.s5);
                            }
                            messagesController5.getConnectionsManager().sendRequestTyped(new TL_account.deleteWebBrowserSettingsExceptions(), new sc((byte) 0), new yc7(messagesController5, (byte) 4));
                            w5dVar.a.h3.O(true);
                            break;
                    }
                }
            });
            alertDialog$Builder3.g(fg6.M0(2131752563, null), null);
            alertDialog$Builder3.c(-1);
            alertDialog$Builder3.o();
            return;
        }
        if (i == 9) {
            xk5[] xk5VarArr = {null};
            e xk5Var = new xk5(null, new iy9(this, xk5VarArr, (byte) 26));
            xk5VarArr[0] = xk5Var;
            presentFragment(xk5Var);
            return;
        }
        if (i == 5) {
            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M04 = fg6.M0(2131742437, null);
            wd wdVar4 = alertDialog$Builder4.a;
            wdVar4.S = M04;
            wdVar4.U = fg6.M0(2131742438, null);
            alertDialog$Builder4.j(fg6.M0(2131751556, null), new td(this) { // from class: t5d
                public final /* synthetic */ w5d b;

                {
                    this.b = this;
                }

                @Override // td
                public final void r(wd wdVar22, int i22) {
                    byte b52 = b5;
                    w5d w5dVar = this.b;
                    switch (b52) {
                        case 0:
                            a.b.deleteDatabase("webview.db");
                            a.b.deleteDatabase("webviewCache.db");
                            WebStorage.getInstance().deleteAllData();
                            try {
                                WebView webView = new WebView(w5dVar.getParentActivity());
                                webView.clearCache(true);
                                webView.clearHistory();
                                webView.destroy();
                            } catch (Exception unused) {
                            }
                            try {
                                File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file.exists()) {
                                    w5d.d0(file, Boolean.FALSE);
                                }
                            } catch (Exception e) {
                                if4.g(e, true);
                            }
                            try {
                                File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                if (file2.exists()) {
                                    w5d.d0(file2, null);
                                }
                            } catch (Exception e2) {
                                if4.g(e2, true);
                            }
                            na4 c = na4.c();
                            HashMap hashMap = (HashMap) c.d;
                            if (hashMap == null) {
                                c.b = false;
                                c.a = true;
                                c.d = new HashMap();
                            } else {
                                hashMap.clear();
                            }
                            c.e();
                            w5dVar.f0();
                            break;
                        case 1:
                            CookieManager cookieManager = CookieManager.getInstance();
                            cookieManager.removeAllCookies(null);
                            cookieManager.flush();
                            try {
                                File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file3.exists()) {
                                    w5d.d0(file3, Boolean.TRUE);
                                }
                            } catch (Exception e3) {
                                if4.g(e3, true);
                            }
                            w5dVar.f0();
                            break;
                        case 2:
                            try {
                                s2e.c.clear();
                                s2e.d.clear();
                                File file4 = new File(df4.A(4), "webhistory.dat");
                                if (file4.exists()) {
                                    file4.delete();
                                }
                            } catch (Exception e4) {
                                if4.g(e4, true);
                            }
                            w5dVar.r = 0L;
                            w5dVar.a.h3.O(true);
                            break;
                        default:
                            qh7 messagesController5 = w5dVar.getMessagesController();
                            TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.s5;
                            if (tL_webBrowserSettings5 != null) {
                                tL_webBrowserSettings5.open_external_browser = true;
                                tL_webBrowserSettings5.display_close_button = true;
                                tL_webBrowserSettings5.external_exceptions.clear();
                                messagesController5.s5.inapp_exceptions.clear();
                                messagesController5.f5(messagesController5.s5);
                            }
                            messagesController5.getConnectionsManager().sendRequestTyped(new TL_account.deleteWebBrowserSettingsExceptions(), new sc((byte) 0), new yc7(messagesController5, (byte) 4));
                            w5dVar.a.h3.O(true);
                            break;
                    }
                }
            });
            alertDialog$Builder4.g(fg6.M0(2131752563, null), null);
            alertDialog$Builder4.c(-1);
            alertDialog$Builder4.o();
            return;
        }
        if (yfcVar.I(u5d.class)) {
            v5d v5dVar = (v5d) view;
            String str = v5dVar.e;
            sy5 I = sy5.I((ViewGroup) this.fragmentView, null, v5dVar);
            I.s = (short) 40;
            I.b(R.drawable.menu_delete_old, fg6.M0(2131745996, null), new pxc(this, str, (byte) 19), false);
            I.c0();
            return;
        }
        int i3 = yfcVar.d;
        if (i3 == 6) {
            if (getParentActivity() != null) {
                AtomicReference atomicReference = new AtomicReference();
                LinearLayout linearLayout = new LinearLayout(getParentActivity());
                linearLayout.setOrientation(1);
                ArrayList b6 = d3a.b();
                int size2 = b6.size();
                CharSequence[] charSequenceArr = new CharSequence[size2];
                int i4 = 0;
                while (i4 < size2) {
                    charSequenceArr[i4] = ((d3a) b6.get(i4)).a;
                    l99 l99Var = new l99(getParentActivity(), null);
                    l99Var.setPadding(ul.M(4.0f), 0, ul.M(4.0f), 0);
                    l99Var.a(svb.x0(null, svb.g7, false), svb.x0(null, svb.E5, false));
                    l99Var.b(charSequenceArr[i4], i4 == fma.l0);
                    int i5 = svb.i6;
                    kg0 f0 = svb.f0(svb.x0(null, i5, false), 2, -1);
                    mwb M = qwb.M(i5);
                    l99Var.setBackground(f0);
                    qwb.j(l99Var, f0, null, M, null);
                    linearLayout.addView(l99Var);
                    l99Var.setOnClickListener(new oe(i4, view, atomicReference));
                    i4++;
                }
                AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(getParentActivity());
                String M05 = fg6.M0(2131745472, null);
                wd wdVar5 = alertDialog$Builder5.a;
                wdVar5.S = M05;
                alertDialog$Builder5.n(linearLayout);
                alertDialog$Builder5.g(fg6.M0(2131752563, null), null);
                atomicReference.set(wdVar5);
                showDialog(wdVar5);
                return;
            }
            return;
        }
        byte b7 = 16;
        if (i3 == 15 || i3 == 16) {
            boolean S22 = getMessagesController().S2();
            if (getMessagesController().R2(S22)) {
                xj.r0(this, fg6.M0(2131742435, null), fg6.M0(2131742436, null), null);
                return;
            }
            Activity parentActivity = getParentActivity();
            nvb resourceProvider = getResourceProvider();
            ua uaVar = new ua(b3, this, S22);
            Pattern pattern = xj.a;
            Activity X = ul.X(parentActivity);
            View currentFocus = X != null ? X.getCurrentFocus() : null;
            wd[] wdVarArr = new wd[1];
            AlertDialog$Builder alertDialog$Builder6 = new AlertDialog$Builder(0, resourceProvider, parentActivity);
            String M06 = fg6.M0(S22 ? 2131752842 : 2131752841, null);
            wd wdVar6 = alertDialog$Builder6.a;
            wdVar6.S = M06;
            wdVar6.U = fg6.M0(S22 ? 2131752844 : 2131752843, null);
            wj wjVar = new wj(parentActivity);
            wjVar.setTextSize(1, 16.0f);
            int i6 = svb.j5;
            qwb.X(wjVar, i6, resourceProvider);
            qwb.D(wjVar, svb.Mi, resourceProvider);
            wjVar.setHint(fg6.M0(2131752845, null));
            wjVar.setInputType(17);
            wjVar.setImeOptions(6);
            wjVar.setSingleLine(true);
            wjVar.setFocusable(true);
            wjVar.setPadding(ul.M(16.0f), ul.M(13.0f), ul.M(16.0f), ul.M(13.0f));
            wjVar.setCursorWidth(1.5f);
            wjVar.B(svb.q6, resourceProvider);
            ShapeDrawable b0 = svb.b0(ul.M(22.0f), svb.r1(0.06f, svb.w0(i6, resourceProvider)));
            mwb K = qwb.K(0.06f, i6);
            wjVar.setBackground(b0);
            qwb.j(wjVar, b0, K, null, resourceProvider);
            ie7 ie7Var = new ie7(wjVar, uaVar, wdVarArr, currentFocus, (byte) 7);
            wjVar.setOnEditorActionListener(new t6(ie7Var, b));
            LinearLayout linearLayout2 = new LinearLayout(parentActivity);
            linearLayout2.setOrientation(1);
            linearLayout2.addView(wjVar, n0f.k(24.0f, 4.0f, 24.0f, 9.0f, -1, -2));
            alertDialog$Builder6.b();
            alertDialog$Builder6.n(linearLayout2);
            wdVar6.a = Math.min(ul.M(320.0f), (ul.q.x * 85) / 100);
            alertDialog$Builder6.j(fg6.M0(2131751312, null), new m0(ie7Var, b7));
            alertDialog$Builder6.g(fg6.M0(2131752563, null), new pg((byte) 17));
            wdVarArr[0] = wdVar6;
            wdVar6.k0 = false;
            wdVar6.setOnDismissListener(new o1(wjVar, (byte) 4));
            wdVarArr[0].setOnShowListener(new sf(wjVar, (byte) 1));
            wdVarArr[0].show();
        }
    }

    @Override // jhc
    public final boolean c0(yfc yfcVar, View view) {
        return false;
    }

    @Override // jhc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        Drawable mutate = context.getResources().getDrawable(R.drawable.poll_add_circle).mutate();
        Drawable e = f10.e(context, R.drawable.poll_add_plus);
        int themedColor = getThemedColor(svb.N6);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        mutate.setColorFilter(new PorterDuffColorFilter(themedColor, mode));
        e.setColorFilter(new PorterDuffColorFilter(getThemedColor(svb.k7), mode));
        sb8 sb8Var = new sb8(mutate, e, (byte) 4);
        sb8Var.y = ul.M(2.0f);
        this.e = sb8Var;
        this.fragmentView = super.createView(context);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ya yaVar;
        if (i != yt7.W5 || (yaVar = this.a) == null) {
            return;
        }
        yaVar.h3.O(true);
    }

    public final void f0() {
        hhc hhcVar;
        if (s2e.a(new ax9(this, (byte) 28)) != null) {
            this.r = r0.size();
            ya yaVar = this.a;
            if (yaVar != null && (hhcVar = yaVar.h3) != null && yaVar.H) {
                hhcVar.O(true);
            }
        }
        Utilities.e.b(new p5d(this, (byte) 1));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ce9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        f0();
        getNotificationCenter().b(this, yt7.W5);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, yt7.W5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            sb8 sb8Var = this.e;
            if (sb8Var != null) {
                int themedColor = getThemedColor(svb.N6);
                int themedColor2 = getThemedColor(svb.k7);
                if (themedColor == this.s && themedColor2 == this.w) {
                    return;
                }
                this.s = themedColor;
                this.w = themedColor2;
                Drawable drawable = sb8Var.a;
                if (drawable != null) {
                    drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                }
                Drawable drawable2 = sb8Var.b;
                if (drawable2 != null) {
                    drawable2.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
                }
                ya yaVar = this.a;
                if (yaVar != null) {
                    yaVar.m1();
                }
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
