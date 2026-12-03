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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class z3d extends mfc implements zr7 {
    public ba8 e;
    public final gt f;
    public long h;
    public long n;
    public long r;
    public int s;
    public int w;

    public z3d(gt gtVar) {
        this.f = gtVar;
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

    @Override // mfc
    public final void Z(ArrayList arrayList, kfc kfcVar) {
        boolean R2 = getMessagesController().R2();
        arrayList.size();
        String M0 = of6.M0(2131752830, null);
        bec becVar = new bec(9);
        becVar.d = 1;
        becVar.m = M0;
        becVar.M(R2);
        arrayList.add(becVar);
        arrayList.add(bec.D(of6.M0(2131752829, null)));
        int i = 0;
        if (!R2) {
            getMessagesController().T2();
            bec i2 = bec.i(17, of6.M0(2131742478, null));
            i2.M(getMessagesController().T2());
            arrayList.add(i2);
            arrayList.add(bec.D(of6.M0(2131742477, null)));
            arrayList.add(bec.v(of6.M0(2131752838, null)));
            arrayList.size();
            ba8 ba8Var = this.e;
            String M02 = of6.M0(2131752822, null);
            bec becVar2 = new bec(3);
            becVar2.d = 16;
            becVar2.H = ba8Var;
            becVar2.m = M02;
            becVar2.r = true;
            arrayList.add(becVar2);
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
                int i3 = x3d.b;
                bec L = bec.L(x3d.class);
                L.m = str;
                L.o = str2;
                L.C = j;
                arrayList.add(L);
            }
            arrayList.add(bec.D(of6.M0(2131752839, null)));
            if (arrayList2.isEmpty()) {
                return;
            }
            arrayList.size();
            bec e = bec.e(5, of6.M0(2131752821, null));
            e.s = true;
            arrayList.add(e);
            arrayList.add(bec.D(null));
            return;
        }
        arrayList.size();
        String M03 = of6.M0(2131752835, null);
        long j2 = this.n;
        arrayList.add(bec.d(3, R.drawable.menu_clear_cookies, M03, j2 > 0 ? ol.j0(j2, false, false) : ""));
        arrayList.size();
        String M04 = of6.M0(2131752837, null);
        long j3 = this.h;
        arrayList.add(bec.d(2, R.drawable.menu_clear_cache, M04, j3 > 0 ? ol.j0(j3, false, false) : ""));
        arrayList.add(bec.D(of6.M0(2131752833, null)));
        if (this.r > 0) {
            arrayList.size();
            arrayList.add(bec.c(9, R.drawable.menu_clear_recent, of6.M0(2131752823, null)));
            arrayList.size();
            arrayList.add(bec.d(7, R.drawable.menu_clear_cache, of6.M0(2131752828, null), of6.H(',', "BrowserSettingsHistoryPages", (int) this.r)));
            arrayList.add(bec.D(null));
        }
        arrayList.add(bec.v(of6.M0(2131752819, null)));
        arrayList.size();
        ba8 ba8Var2 = this.e;
        String M05 = of6.M0(2131752822, null);
        bec becVar3 = new bec(3);
        becVar3.d = 15;
        becVar3.H = ba8Var2;
        becVar3.m = M05;
        becVar3.r = true;
        arrayList.add(becVar3);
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
            int i5 = x3d.b;
            bec L2 = bec.L(x3d.class);
            L2.m = str3;
            L2.o = str4;
            L2.C = j4;
            arrayList.add(L2);
        }
        arrayList.add(bec.D(of6.M0(2131752820, null)));
        if (!arrayList3.isEmpty()) {
            arrayList.size();
            bec e2 = bec.e(5, of6.M0(2131752821, null));
            e2.s = true;
            arrayList.add(e2);
            arrayList.add(bec.D(null));
        }
        arrayList.size();
        arrayList.add(bec.d(6, R.drawable.msg_search, of6.M0(2131745514, null), l1a.a().a));
        arrayList.add(bec.D(of6.M0(2131752815, null)));
        boolean z = d21.a;
    }

    @Override // mfc
    public final CharSequence a0() {
        return of6.M0(2131752814, null);
    }

    @Override // mfc
    public final void b0(bec becVar, View view) {
        int i = becVar.d;
        if (i == 12) {
            lka.I();
            ((tqb) view).setChecked(lka.r0);
            return;
        }
        final byte b = 1;
        if (i == 13) {
            lka.s0 = !lka.s0;
            SharedPreferences.Editor edit = yg7.e1().edit();
            edit.putBoolean("onlyLocalInstantView", lka.s0);
            edit.apply();
            ((tqb) view).setChecked(lka.s0);
            return;
        }
        if (i == 17) {
            boolean z = !getMessagesController().T2();
            yg7 messagesController = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings = messagesController.o5;
            if (tL_webBrowserSettings != null) {
                messagesController.H5(tL_webBrowserSettings.open_external_browser, z);
            }
            ((tqb) view).setChecked(z);
            this.a.g3.O(true);
            return;
        }
        final byte b2 = 0;
        if (i == 1) {
            yg7 messagesController2 = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings2 = messagesController2.o5;
            if (tL_webBrowserSettings2 != null) {
                messagesController2.H5(!tL_webBrowserSettings2.open_external_browser, tL_webBrowserSettings2.display_close_button);
            }
            boolean R2 = getMessagesController().R2();
            tqb tqbVar = (tqb) view;
            tqbVar.setChecked(R2);
            tqbVar.b(wtb.w0(null, R2 ? wtb.f6 : wtb.e6, false), R2);
            this.a.g3.O(true);
            return;
        }
        if (i == 10) {
            yg7 messagesController3 = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings3 = messagesController3.o5;
            if (tL_webBrowserSettings3 != null) {
                messagesController3.H5(tL_webBrowserSettings3.open_external_browser, true);
            }
            this.a.g3.O(true);
            return;
        }
        byte b3 = 11;
        if (i == 11) {
            yg7 messagesController4 = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings4 = messagesController4.o5;
            if (tL_webBrowserSettings4 != null) {
                messagesController4.H5(tL_webBrowserSettings4.open_external_browser, false);
            }
            this.a.g3.O(true);
            return;
        }
        final byte b4 = 2;
        if (i == 2) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M0 = of6.M0(2131752837, null);
            pd pdVar = alertDialog$Builder.a;
            pdVar.S = M0;
            pdVar.U = of6.a0(null, null, 2131752836, this.h != 0 ? z00.k(new StringBuilder(" ("), ol.j0(this.h, false, false), ")") : "");
            alertDialog$Builder.j(of6.M0(2131752058, null), new md(this) { // from class: w3d
                public final /* synthetic */ z3d b;

                {
                    this.b = this;
                }

                @Override // md
                public final void n(pd pdVar2, int i2) {
                    byte b5 = b2;
                    z3d z3dVar = this.b;
                    switch (b5) {
                        case 0:
                            a.b.deleteDatabase("webview.db");
                            a.b.deleteDatabase("webviewCache.db");
                            WebStorage.getInstance().deleteAllData();
                            try {
                                WebView webView = new WebView(z3dVar.getParentActivity());
                                webView.clearCache(true);
                                webView.clearHistory();
                                webView.destroy();
                            } catch (Exception unused) {
                            }
                            try {
                                File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file.exists()) {
                                    z3d.d0(file, Boolean.FALSE);
                                }
                            } catch (Exception e) {
                                ue4.g(e, true);
                            }
                            try {
                                File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                if (file2.exists()) {
                                    z3d.d0(file2, null);
                                }
                            } catch (Exception e2) {
                                ue4.g(e2, true);
                            }
                            ja4 c = ja4.c();
                            HashMap hashMap = (HashMap) c.d;
                            if (hashMap == null) {
                                c.b = false;
                                c.a = true;
                                c.d = new HashMap();
                            } else {
                                hashMap.clear();
                            }
                            c.e();
                            z3dVar.f0();
                            break;
                        case 1:
                            CookieManager cookieManager = CookieManager.getInstance();
                            cookieManager.removeAllCookies(null);
                            cookieManager.flush();
                            try {
                                File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file3.exists()) {
                                    z3d.d0(file3, Boolean.TRUE);
                                }
                            } catch (Exception e3) {
                                ue4.g(e3, true);
                            }
                            z3dVar.f0();
                            break;
                        case 2:
                            try {
                                x0e.c.clear();
                                x0e.d.clear();
                                File file4 = new File(pe4.A(4), "webhistory.dat");
                                if (file4.exists()) {
                                    file4.delete();
                                }
                            } catch (Exception e4) {
                                ue4.g(e4, true);
                            }
                            z3dVar.r = 0L;
                            z3dVar.a.g3.O(true);
                            break;
                        default:
                            yg7 messagesController5 = z3dVar.getMessagesController();
                            TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.o5;
                            if (tL_webBrowserSettings5 != null) {
                                tL_webBrowserSettings5.open_external_browser = true;
                                tL_webBrowserSettings5.display_close_button = true;
                                tL_webBrowserSettings5.external_exceptions.clear();
                                messagesController5.o5.inapp_exceptions.clear();
                                messagesController5.d5(messagesController5.o5);
                            }
                            messagesController5.getConnectionsManager().sendRequestTyped(new TL_account.deleteWebBrowserSettingsExceptions(), new pc((byte) 0), new hc7(messagesController5, (byte) 4));
                            z3dVar.a.g3.O(true);
                            break;
                    }
                }
            });
            alertDialog$Builder.g(of6.M0(2131752562, null), null);
            alertDialog$Builder.c(-1);
            alertDialog$Builder.o();
            return;
        }
        final byte b5 = 3;
        if (i == 3) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M02 = of6.M0(2131752835, null);
            pd pdVar2 = alertDialog$Builder2.a;
            pdVar2.S = M02;
            pdVar2.U = of6.a0(null, null, 2131752834, this.n != 0 ? z00.k(new StringBuilder(" ("), ol.j0(this.n, false, false), ")") : "");
            alertDialog$Builder2.j(of6.M0(2131752058, null), new md(this) { // from class: w3d
                public final /* synthetic */ z3d b;

                {
                    this.b = this;
                }

                @Override // md
                public final void n(pd pdVar22, int i2) {
                    byte b52 = b;
                    z3d z3dVar = this.b;
                    switch (b52) {
                        case 0:
                            a.b.deleteDatabase("webview.db");
                            a.b.deleteDatabase("webviewCache.db");
                            WebStorage.getInstance().deleteAllData();
                            try {
                                WebView webView = new WebView(z3dVar.getParentActivity());
                                webView.clearCache(true);
                                webView.clearHistory();
                                webView.destroy();
                            } catch (Exception unused) {
                            }
                            try {
                                File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file.exists()) {
                                    z3d.d0(file, Boolean.FALSE);
                                }
                            } catch (Exception e) {
                                ue4.g(e, true);
                            }
                            try {
                                File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                if (file2.exists()) {
                                    z3d.d0(file2, null);
                                }
                            } catch (Exception e2) {
                                ue4.g(e2, true);
                            }
                            ja4 c = ja4.c();
                            HashMap hashMap = (HashMap) c.d;
                            if (hashMap == null) {
                                c.b = false;
                                c.a = true;
                                c.d = new HashMap();
                            } else {
                                hashMap.clear();
                            }
                            c.e();
                            z3dVar.f0();
                            break;
                        case 1:
                            CookieManager cookieManager = CookieManager.getInstance();
                            cookieManager.removeAllCookies(null);
                            cookieManager.flush();
                            try {
                                File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file3.exists()) {
                                    z3d.d0(file3, Boolean.TRUE);
                                }
                            } catch (Exception e3) {
                                ue4.g(e3, true);
                            }
                            z3dVar.f0();
                            break;
                        case 2:
                            try {
                                x0e.c.clear();
                                x0e.d.clear();
                                File file4 = new File(pe4.A(4), "webhistory.dat");
                                if (file4.exists()) {
                                    file4.delete();
                                }
                            } catch (Exception e4) {
                                ue4.g(e4, true);
                            }
                            z3dVar.r = 0L;
                            z3dVar.a.g3.O(true);
                            break;
                        default:
                            yg7 messagesController5 = z3dVar.getMessagesController();
                            TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.o5;
                            if (tL_webBrowserSettings5 != null) {
                                tL_webBrowserSettings5.open_external_browser = true;
                                tL_webBrowserSettings5.display_close_button = true;
                                tL_webBrowserSettings5.external_exceptions.clear();
                                messagesController5.o5.inapp_exceptions.clear();
                                messagesController5.d5(messagesController5.o5);
                            }
                            messagesController5.getConnectionsManager().sendRequestTyped(new TL_account.deleteWebBrowserSettingsExceptions(), new pc((byte) 0), new hc7(messagesController5, (byte) 4));
                            z3dVar.a.g3.O(true);
                            break;
                    }
                }
            });
            alertDialog$Builder2.g(of6.M0(2131752562, null), null);
            alertDialog$Builder2.c(-1);
            alertDialog$Builder2.o();
            return;
        }
        if (i == 7) {
            ArrayList a = x0e.a(null);
            int size = a.size();
            long j = Long.MAX_VALUE;
            int i2 = 0;
            while (i2 < size) {
                Object obj = a.get(i2);
                i2++;
                j = Math.min(j, ((l11) obj).b);
            }
            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M03 = of6.M0(2131752828, null);
            pd pdVar3 = alertDialog$Builder3.a;
            pdVar3.S = M03;
            pdVar3.U = of6.a0(null, null, 2131752827, of6.u(j / 1000, false));
            alertDialog$Builder3.j(of6.M0(2131752058, null), new md(this) { // from class: w3d
                public final /* synthetic */ z3d b;

                {
                    this.b = this;
                }

                @Override // md
                public final void n(pd pdVar22, int i22) {
                    byte b52 = b4;
                    z3d z3dVar = this.b;
                    switch (b52) {
                        case 0:
                            a.b.deleteDatabase("webview.db");
                            a.b.deleteDatabase("webviewCache.db");
                            WebStorage.getInstance().deleteAllData();
                            try {
                                WebView webView = new WebView(z3dVar.getParentActivity());
                                webView.clearCache(true);
                                webView.clearHistory();
                                webView.destroy();
                            } catch (Exception unused) {
                            }
                            try {
                                File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file.exists()) {
                                    z3d.d0(file, Boolean.FALSE);
                                }
                            } catch (Exception e) {
                                ue4.g(e, true);
                            }
                            try {
                                File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                if (file2.exists()) {
                                    z3d.d0(file2, null);
                                }
                            } catch (Exception e2) {
                                ue4.g(e2, true);
                            }
                            ja4 c = ja4.c();
                            HashMap hashMap = (HashMap) c.d;
                            if (hashMap == null) {
                                c.b = false;
                                c.a = true;
                                c.d = new HashMap();
                            } else {
                                hashMap.clear();
                            }
                            c.e();
                            z3dVar.f0();
                            break;
                        case 1:
                            CookieManager cookieManager = CookieManager.getInstance();
                            cookieManager.removeAllCookies(null);
                            cookieManager.flush();
                            try {
                                File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file3.exists()) {
                                    z3d.d0(file3, Boolean.TRUE);
                                }
                            } catch (Exception e3) {
                                ue4.g(e3, true);
                            }
                            z3dVar.f0();
                            break;
                        case 2:
                            try {
                                x0e.c.clear();
                                x0e.d.clear();
                                File file4 = new File(pe4.A(4), "webhistory.dat");
                                if (file4.exists()) {
                                    file4.delete();
                                }
                            } catch (Exception e4) {
                                ue4.g(e4, true);
                            }
                            z3dVar.r = 0L;
                            z3dVar.a.g3.O(true);
                            break;
                        default:
                            yg7 messagesController5 = z3dVar.getMessagesController();
                            TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.o5;
                            if (tL_webBrowserSettings5 != null) {
                                tL_webBrowserSettings5.open_external_browser = true;
                                tL_webBrowserSettings5.display_close_button = true;
                                tL_webBrowserSettings5.external_exceptions.clear();
                                messagesController5.o5.inapp_exceptions.clear();
                                messagesController5.d5(messagesController5.o5);
                            }
                            messagesController5.getConnectionsManager().sendRequestTyped(new TL_account.deleteWebBrowserSettingsExceptions(), new pc((byte) 0), new hc7(messagesController5, (byte) 4));
                            z3dVar.a.g3.O(true);
                            break;
                    }
                }
            });
            alertDialog$Builder3.g(of6.M0(2131752562, null), null);
            alertDialog$Builder3.c(-1);
            alertDialog$Builder3.o();
            return;
        }
        if (i == 9) {
            hk5[] hk5VarArr = {null};
            e hk5Var = new hk5(null, new ow9(this, hk5VarArr, (byte) 26));
            hk5VarArr[0] = hk5Var;
            presentFragment(hk5Var);
            return;
        }
        if (i == 5) {
            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M04 = of6.M0(2131742481, null);
            pd pdVar4 = alertDialog$Builder4.a;
            pdVar4.S = M04;
            pdVar4.U = of6.M0(2131742482, null);
            alertDialog$Builder4.j(of6.M0(2131751555, null), new md(this) { // from class: w3d
                public final /* synthetic */ z3d b;

                {
                    this.b = this;
                }

                @Override // md
                public final void n(pd pdVar22, int i22) {
                    byte b52 = b5;
                    z3d z3dVar = this.b;
                    switch (b52) {
                        case 0:
                            a.b.deleteDatabase("webview.db");
                            a.b.deleteDatabase("webviewCache.db");
                            WebStorage.getInstance().deleteAllData();
                            try {
                                WebView webView = new WebView(z3dVar.getParentActivity());
                                webView.clearCache(true);
                                webView.clearHistory();
                                webView.destroy();
                            } catch (Exception unused) {
                            }
                            try {
                                File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file.exists()) {
                                    z3d.d0(file, Boolean.FALSE);
                                }
                            } catch (Exception e) {
                                ue4.g(e, true);
                            }
                            try {
                                File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                if (file2.exists()) {
                                    z3d.d0(file2, null);
                                }
                            } catch (Exception e2) {
                                ue4.g(e2, true);
                            }
                            ja4 c = ja4.c();
                            HashMap hashMap = (HashMap) c.d;
                            if (hashMap == null) {
                                c.b = false;
                                c.a = true;
                                c.d = new HashMap();
                            } else {
                                hashMap.clear();
                            }
                            c.e();
                            z3dVar.f0();
                            break;
                        case 1:
                            CookieManager cookieManager = CookieManager.getInstance();
                            cookieManager.removeAllCookies(null);
                            cookieManager.flush();
                            try {
                                File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file3.exists()) {
                                    z3d.d0(file3, Boolean.TRUE);
                                }
                            } catch (Exception e3) {
                                ue4.g(e3, true);
                            }
                            z3dVar.f0();
                            break;
                        case 2:
                            try {
                                x0e.c.clear();
                                x0e.d.clear();
                                File file4 = new File(pe4.A(4), "webhistory.dat");
                                if (file4.exists()) {
                                    file4.delete();
                                }
                            } catch (Exception e4) {
                                ue4.g(e4, true);
                            }
                            z3dVar.r = 0L;
                            z3dVar.a.g3.O(true);
                            break;
                        default:
                            yg7 messagesController5 = z3dVar.getMessagesController();
                            TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.o5;
                            if (tL_webBrowserSettings5 != null) {
                                tL_webBrowserSettings5.open_external_browser = true;
                                tL_webBrowserSettings5.display_close_button = true;
                                tL_webBrowserSettings5.external_exceptions.clear();
                                messagesController5.o5.inapp_exceptions.clear();
                                messagesController5.d5(messagesController5.o5);
                            }
                            messagesController5.getConnectionsManager().sendRequestTyped(new TL_account.deleteWebBrowserSettingsExceptions(), new pc((byte) 0), new hc7(messagesController5, (byte) 4));
                            z3dVar.a.g3.O(true);
                            break;
                    }
                }
            });
            alertDialog$Builder4.g(of6.M0(2131752562, null), null);
            alertDialog$Builder4.c(-1);
            alertDialog$Builder4.o();
            return;
        }
        if (becVar.I(x3d.class)) {
            y3d y3dVar = (y3d) view;
            String str = y3dVar.e;
            by5 I = by5.I((ViewGroup) this.fragmentView, null, y3dVar);
            I.s = (short) 40;
            I.b(R.drawable.menu_delete_old, of6.M0(2131746035, null), new pzc(this, str, (byte) 8), false);
            I.c0();
            return;
        }
        int i3 = becVar.d;
        if (i3 == 6) {
            if (getParentActivity() != null) {
                AtomicReference atomicReference = new AtomicReference();
                LinearLayout linearLayout = new LinearLayout(getParentActivity());
                linearLayout.setOrientation(1);
                ArrayList b6 = l1a.b();
                int size2 = b6.size();
                CharSequence[] charSequenceArr = new CharSequence[size2];
                int i4 = 0;
                while (i4 < size2) {
                    charSequenceArr[i4] = ((l1a) b6.get(i4)).a;
                    s79 s79Var = new s79(getParentActivity(), null);
                    s79Var.setPadding(ol.M(4.0f), 0, ol.M(4.0f), 0);
                    s79Var.a(wtb.w0(null, wtb.g7, false), wtb.w0(null, wtb.E5, false));
                    s79Var.b(charSequenceArr[i4], i4 == lka.l0);
                    int i5 = wtb.i6;
                    eg0 f0 = wtb.f0(wtb.w0(null, i5, false), 2, -1);
                    qub M = uub.M(i5);
                    s79Var.setBackground(f0);
                    uub.j(s79Var, f0, null, M, null);
                    linearLayout.addView(s79Var);
                    s79Var.setOnClickListener(new he(i4, view, atomicReference));
                    i4++;
                }
                AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(getParentActivity());
                String M05 = of6.M0(2131745514, null);
                pd pdVar5 = alertDialog$Builder5.a;
                pdVar5.S = M05;
                alertDialog$Builder5.n(linearLayout);
                alertDialog$Builder5.g(of6.M0(2131752562, null), null);
                atomicReference.set(pdVar5);
                showDialog(pdVar5);
                return;
            }
            return;
        }
        if (i3 == 15 || i3 == 16) {
            boolean R22 = getMessagesController().R2();
            if (getMessagesController().Q2(R22)) {
                qj.r0(this, of6.M0(2131742479, null), of6.M0(2131742480, null), null);
                return;
            }
            Activity parentActivity = getParentActivity();
            rtb resourceProvider = getResourceProvider();
            sa saVar = new sa(b3, this, R22);
            Pattern pattern = qj.a;
            Activity X = ol.X(parentActivity);
            View currentFocus = X != null ? X.getCurrentFocus() : null;
            pd[] pdVarArr = new pd[1];
            AlertDialog$Builder alertDialog$Builder6 = new AlertDialog$Builder(0, resourceProvider, parentActivity);
            String M06 = of6.M0(R22 ? 2131752841 : 2131752840, null);
            pd pdVar6 = alertDialog$Builder6.a;
            pdVar6.S = M06;
            pdVar6.U = of6.M0(R22 ? 2131752843 : 2131752842, null);
            pj pjVar = new pj(parentActivity);
            pjVar.setTextSize(1, 16.0f);
            int i6 = wtb.j5;
            uub.X(pjVar, i6, resourceProvider);
            uub.D(pjVar, wtb.Oi, resourceProvider);
            pjVar.setHint(of6.M0(2131752844, null));
            pjVar.setInputType(17);
            pjVar.setImeOptions(6);
            pjVar.setSingleLine(true);
            pjVar.setFocusable(true);
            pjVar.setPadding(ol.M(16.0f), ol.M(13.0f), ol.M(16.0f), ol.M(13.0f));
            pjVar.setCursorWidth(1.5f);
            pjVar.B(wtb.q6, resourceProvider);
            ShapeDrawable b0 = wtb.b0(ol.M(22.0f), wtb.p1(0.06f, wtb.v0(i6, resourceProvider)));
            qub K = uub.K(0.06f, i6);
            pjVar.setBackground(b0);
            uub.j(pjVar, b0, K, null, resourceProvider);
            qd7 qd7Var = new qd7(pjVar, saVar, pdVarArr, currentFocus, (byte) 7);
            pjVar.setOnEditorActionListener(new j(qd7Var, b4));
            LinearLayout linearLayout2 = new LinearLayout(parentActivity);
            linearLayout2.setOrientation(1);
            linearLayout2.addView(pjVar, sye.k(24.0f, 4.0f, 24.0f, 9.0f, -1, -2));
            alertDialog$Builder6.b();
            alertDialog$Builder6.n(linearLayout2);
            pdVar6.a = Math.min(ol.M(320.0f), (ol.q.x * 85) / 100);
            alertDialog$Builder6.j(of6.M0(2131751311, null), new m0(qd7Var, (byte) 17));
            alertDialog$Builder6.g(of6.M0(2131752562, null), new ig((byte) 17));
            pdVarArr[0] = pdVar6;
            pdVar6.k0 = false;
            pdVar6.setOnDismissListener(new o1(pjVar, (byte) 4));
            pdVarArr[0].setOnShowListener(new lf(pjVar, (byte) 1));
            pdVarArr[0].show();
        }
    }

    @Override // mfc
    public final boolean c0(bec becVar, View view) {
        return false;
    }

    @Override // mfc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        Drawable mutate = context.getResources().getDrawable(R.drawable.poll_add_circle).mutate();
        Drawable e = z00.e(context, R.drawable.poll_add_plus);
        int themedColor = getThemedColor(wtb.N6);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        mutate.setColorFilter(new PorterDuffColorFilter(themedColor, mode));
        e.setColorFilter(new PorterDuffColorFilter(getThemedColor(wtb.k7), mode));
        ba8 ba8Var = new ba8(mutate, e, (byte) 4);
        ba8Var.y = ol.M(2.0f);
        this.e = ba8Var;
        this.fragmentView = super.createView(context);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wa waVar;
        if (i != ds7.U5 || (waVar = this.a) == null) {
            return;
        }
        waVar.g3.O(true);
    }

    public final void f0() {
        kfc kfcVar;
        if (x0e.a(new an9(this, (byte) 29)) != null) {
            this.r = r0.size();
            wa waVar = this.a;
            if (waVar != null && (kfcVar = waVar.g3) != null && waVar.H) {
                kfcVar.O(true);
            }
        }
        Utilities.e.c(new hqc(this, (byte) 25));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final lc9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        f0();
        getNotificationCenter().b(this, ds7.U5);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ds7.U5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            ba8 ba8Var = this.e;
            if (ba8Var != null) {
                int themedColor = getThemedColor(wtb.N6);
                int themedColor2 = getThemedColor(wtb.k7);
                if (themedColor == this.s && themedColor2 == this.w) {
                    return;
                }
                this.s = themedColor;
                this.w = themedColor2;
                Drawable drawable = ba8Var.a;
                if (drawable != null) {
                    drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                }
                Drawable drawable2 = ba8Var.b;
                if (drawable2 != null) {
                    drawable2.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
                }
                wa waVar = this.a;
                if (waVar != null) {
                    waVar.m1();
                }
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
