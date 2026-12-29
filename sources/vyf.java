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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class vyf extends i8f implements ax7 {
    public jf8 e;
    public final gu f;
    public long h;
    public long n;
    public long r;
    public int s;
    public int w;

    public vyf(gu guVar) {
        this.f = guVar;
    }

    public static boolean l0(File file, Boolean bool) {
        boolean z;
        if (file == null || !file.exists()) {
            return false;
        }
        if (file.isDirectory()) {
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                z = true;
                for (File file2 : listFiles) {
                    if ((bool == null || bool.booleanValue() == file2.getName().startsWith("Cookies")) && !l0(file2, bool)) {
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

    public static long m0(File file, Boolean bool) {
        long j = 0;
        if (file == null || !file.exists()) {
            return 0L;
        }
        if (file.isDirectory()) {
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                for (File file2 : listFiles) {
                    j += m0(file2, bool);
                }
                return j;
            }
        } else if (bool == null || bool.booleanValue() == file.getName().startsWith("Cookies")) {
            return file.length();
        }
        return 0L;
    }

    @Override // i8f, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        Drawable mutate = context.getResources().getDrawable(R.drawable.poll_add_circle).mutate();
        Drawable e = h50.e(context, R.drawable.poll_add_plus);
        int themedColor = getThemedColor(yle.H6);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        mutate.setColorFilter(new PorterDuffColorFilter(themedColor, mode));
        e.setColorFilter(new PorterDuffColorFilter(getThemedColor(yle.e7), mode));
        jf8 jf8Var = new jf8(mutate, e, (byte) 4);
        jf8Var.y = nm.M(2.0f);
        this.e = jf8Var;
        this.fragmentView = super.createView(context);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        xa xaVar;
        if (i != ex7.a6 || (xaVar = this.a) == null) {
            return;
        }
        xaVar.j3.O(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ch9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // i8f
    public final void h0(ArrayList arrayList, f8f f8fVar) {
        boolean U2 = getMessagesController().U2();
        arrayList.size();
        String M0 = fj6.M0(2131752800, null);
        v6f v6fVar = new v6f(9);
        v6fVar.d = 1;
        v6fVar.m = M0;
        v6fVar.N(U2);
        arrayList.add(v6fVar);
        arrayList.add(v6f.E(fj6.M0(2131752799, null)));
        int i = 0;
        if (!U2) {
            getMessagesController().W2();
            v6f i2 = v6f.i(17, fj6.M0(2131742245, null));
            i2.N(getMessagesController().W2());
            arrayList.add(i2);
            arrayList.add(v6f.E(fj6.M0(2131742244, null)));
            arrayList.add(v6f.v(fj6.M0(2131752808, null)));
            arrayList.size();
            jf8 jf8Var = this.e;
            String M02 = fj6.M0(2131752792, null);
            v6f v6fVar2 = new v6f(3);
            v6fVar2.d = 16;
            v6fVar2.H = jf8Var;
            v6fVar2.m = M02;
            v6fVar2.r = true;
            arrayList.add(v6fVar2);
            p7d p7dVar = getMessagesController().w5;
            ArrayList<c5d> arrayList2 = p7dVar == null ? new ArrayList<>() : p7dVar.inapp_exceptions;
            int size = arrayList2.size();
            while (i < size) {
                c5d c5dVar = arrayList2.get(i);
                i++;
                c5d c5dVar2 = c5dVar;
                String str = c5dVar2.domain;
                String str2 = c5dVar2.title;
                long j = c5dVar2.favicon;
                int i3 = tyf.b;
                v6f M = v6f.M(tyf.class);
                M.m = str;
                M.o = str2;
                M.C = j;
                arrayList.add(M);
            }
            arrayList.add(v6f.E(fj6.M0(2131752809, null)));
            if (arrayList2.isEmpty()) {
                return;
            }
            arrayList.size();
            v6f e = v6f.e(5, fj6.M0(2131752791, null));
            e.s = true;
            arrayList.add(e);
            arrayList.add(v6f.E(null));
            return;
        }
        arrayList.size();
        String M03 = fj6.M0(2131752805, null);
        long j2 = this.n;
        arrayList.add(v6f.d(3, R.drawable.menu_clear_cookies, M03, j2 > 0 ? nm.j0(j2, false, false) : ""));
        arrayList.size();
        String M04 = fj6.M0(2131752807, null);
        long j3 = this.h;
        arrayList.add(v6f.d(2, R.drawable.menu_clear_cache, M04, j3 > 0 ? nm.j0(j3, false, false) : ""));
        arrayList.add(v6f.E(fj6.M0(2131752803, null)));
        if (this.r > 0) {
            arrayList.size();
            arrayList.add(v6f.c(9, R.drawable.menu_clear_recent, fj6.M0(2131752793, null)));
            arrayList.size();
            arrayList.add(v6f.d(7, R.drawable.menu_clear_cache, fj6.M0(2131752798, null), fj6.H(',', "BrowserSettingsHistoryPages", (int) this.r)));
            arrayList.add(v6f.E(null));
        }
        arrayList.add(v6f.v(fj6.M0(2131752789, null)));
        arrayList.size();
        jf8 jf8Var2 = this.e;
        String M05 = fj6.M0(2131752792, null);
        v6f v6fVar3 = new v6f(3);
        v6fVar3.d = 15;
        v6fVar3.H = jf8Var2;
        v6fVar3.m = M05;
        v6fVar3.r = true;
        arrayList.add(v6fVar3);
        p7d p7dVar2 = getMessagesController().w5;
        ArrayList<c5d> arrayList3 = p7dVar2 == null ? new ArrayList<>() : p7dVar2.external_exceptions;
        int size2 = arrayList3.size();
        int i4 = 0;
        while (i4 < size2) {
            c5d c5dVar3 = arrayList3.get(i4);
            i4++;
            c5d c5dVar4 = c5dVar3;
            String str3 = c5dVar4.domain;
            String str4 = c5dVar4.title;
            long j4 = c5dVar4.favicon;
            int i5 = tyf.b;
            v6f M2 = v6f.M(tyf.class);
            M2.m = str3;
            M2.o = str4;
            M2.C = j4;
            arrayList.add(M2);
        }
        arrayList.add(v6f.E(fj6.M0(2131752790, null)));
        if (!arrayList3.isEmpty()) {
            arrayList.size();
            v6f e2 = v6f.e(5, fj6.M0(2131752791, null));
            e2.s = true;
            arrayList.add(e2);
            arrayList.add(v6f.E(null));
        }
        arrayList.size();
        arrayList.add(v6f.d(6, R.drawable.msg_search, fj6.M0(2131745328, null), a6a.a().a));
        arrayList.add(v6f.E(fj6.M0(2131752785, null)));
        boolean z = z21.a;
    }

    @Override // i8f
    public final CharSequence i0() {
        return fj6.M0(2131752784, null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // i8f
    public final void j0(v6f v6fVar, View view) {
        int i = v6fVar.d;
        byte b = 12;
        if (i == 12) {
            apa.K();
            ((tie) view).setChecked(apa.q0);
            return;
        }
        final byte b2 = 1;
        if (i == 13) {
            apa.r0 = !apa.r0;
            SharedPreferences.Editor edit = mk7.g1().edit();
            edit.putBoolean("onlyLocalInstantView", apa.r0);
            edit.apply();
            ((tie) view).setChecked(apa.r0);
            return;
        }
        if (i == 17) {
            boolean z = !getMessagesController().W2();
            mk7 messagesController = getMessagesController();
            p7d p7dVar = messagesController.w5;
            if (p7dVar != null) {
                messagesController.O5(p7dVar.open_external_browser, z);
            }
            ((tie) view).setChecked(z);
            this.a.j3.O(true);
            return;
        }
        final byte b3 = 0;
        if (i == 1) {
            mk7 messagesController2 = getMessagesController();
            p7d p7dVar2 = messagesController2.w5;
            if (p7dVar2 != null) {
                messagesController2.O5(!p7dVar2.open_external_browser, p7dVar2.display_close_button);
            }
            boolean U2 = getMessagesController().U2();
            tie tieVar = (tie) view;
            tieVar.setChecked(U2);
            tieVar.b(yle.v0(null, U2 ? yle.Z5 : yle.Y5, false), U2);
            this.a.j3.O(true);
            return;
        }
        if (i == 10) {
            mk7 messagesController3 = getMessagesController();
            p7d p7dVar3 = messagesController3.w5;
            if (p7dVar3 != null) {
                messagesController3.O5(p7dVar3.open_external_browser, true);
            }
            this.a.j3.O(true);
            return;
        }
        if (i == 11) {
            mk7 messagesController4 = getMessagesController();
            p7d p7dVar4 = messagesController4.w5;
            if (p7dVar4 != null) {
                messagesController4.O5(p7dVar4.open_external_browser, false);
            }
            this.a.j3.O(true);
            return;
        }
        final byte b4 = 2;
        if (i == 2) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M0 = fj6.M0(2131752807, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = fj6.a0(null, null, 2131752806, this.h != 0 ? h50.k(new StringBuilder(" ("), nm.j0(this.h, false, false), ")") : "");
            alertDialog$Builder.j(fj6.M0(2131752024, null), new re(this) { // from class: syf
                public final /* synthetic */ vyf b;

                {
                    this.b = this;
                }

                @Override // re
                public final void u(ze zeVar2, int i2) {
                    byte b5 = b3;
                    vyf vyfVar = this.b;
                    switch (b5) {
                        case 0:
                            a.b.deleteDatabase("webview.db");
                            a.b.deleteDatabase("webviewCache.db");
                            WebStorage.getInstance().deleteAllData();
                            try {
                                WebView webView = new WebView(vyfVar.getParentActivity());
                                webView.clearCache(true);
                                webView.clearHistory();
                                webView.destroy();
                            } catch (Exception unused) {
                            }
                            try {
                                File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file.exists()) {
                                    vyf.l0(file, Boolean.FALSE);
                                }
                            } catch (Exception e) {
                                ug4.g(e, true);
                            }
                            try {
                                File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                if (file2.exists()) {
                                    vyf.l0(file2, null);
                                }
                            } catch (Exception e2) {
                                ug4.g(e2, true);
                            }
                            cc4 c = cc4.c();
                            HashMap hashMap = (HashMap) c.d;
                            if (hashMap == null) {
                                c.b = false;
                                c.a = true;
                                c.d = new HashMap();
                            } else {
                                hashMap.clear();
                            }
                            c.e();
                            vyfVar.n0();
                            break;
                        case 1:
                            CookieManager cookieManager = CookieManager.getInstance();
                            cookieManager.removeAllCookies(null);
                            cookieManager.flush();
                            try {
                                File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file3.exists()) {
                                    vyf.l0(file3, Boolean.TRUE);
                                }
                            } catch (Exception e3) {
                                ug4.g(e3, true);
                            }
                            vyfVar.n0();
                            break;
                        case 2:
                            try {
                                kwg.c.clear();
                                kwg.d.clear();
                                File file4 = new File(pg4.B(4), "webhistory.dat");
                                if (file4.exists()) {
                                    file4.delete();
                                }
                            } catch (Exception e4) {
                                ug4.g(e4, true);
                            }
                            vyfVar.r = 0L;
                            vyfVar.a.j3.O(true);
                            break;
                        default:
                            mk7 messagesController5 = vyfVar.getMessagesController();
                            p7d p7dVar5 = messagesController5.w5;
                            if (p7dVar5 != null) {
                                p7dVar5.open_external_browser = true;
                                p7dVar5.display_close_button = true;
                                p7dVar5.external_exceptions.clear();
                                messagesController5.w5.inapp_exceptions.clear();
                                messagesController5.j5(messagesController5.w5);
                            }
                            messagesController5.getConnectionsManager().sendRequestTyped(new cnd((byte) 0), new lc((byte) 0), new sf7(messagesController5, (byte) 4));
                            vyfVar.a.j3.O(true);
                            break;
                    }
                }
            });
            alertDialog$Builder.g(fj6.M0(2131752532, null), null);
            alertDialog$Builder.c(-1);
            alertDialog$Builder.o();
            return;
        }
        final byte b5 = 3;
        if (i == 3) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M02 = fj6.M0(2131752805, null);
            ze zeVar2 = alertDialog$Builder2.a;
            zeVar2.V = M02;
            zeVar2.X = fj6.a0(null, null, 2131752804, this.n != 0 ? h50.k(new StringBuilder(" ("), nm.j0(this.n, false, false), ")") : "");
            alertDialog$Builder2.j(fj6.M0(2131752024, null), new re(this) { // from class: syf
                public final /* synthetic */ vyf b;

                {
                    this.b = this;
                }

                @Override // re
                public final void u(ze zeVar22, int i2) {
                    byte b52 = b2;
                    vyf vyfVar = this.b;
                    switch (b52) {
                        case 0:
                            a.b.deleteDatabase("webview.db");
                            a.b.deleteDatabase("webviewCache.db");
                            WebStorage.getInstance().deleteAllData();
                            try {
                                WebView webView = new WebView(vyfVar.getParentActivity());
                                webView.clearCache(true);
                                webView.clearHistory();
                                webView.destroy();
                            } catch (Exception unused) {
                            }
                            try {
                                File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file.exists()) {
                                    vyf.l0(file, Boolean.FALSE);
                                }
                            } catch (Exception e) {
                                ug4.g(e, true);
                            }
                            try {
                                File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                if (file2.exists()) {
                                    vyf.l0(file2, null);
                                }
                            } catch (Exception e2) {
                                ug4.g(e2, true);
                            }
                            cc4 c = cc4.c();
                            HashMap hashMap = (HashMap) c.d;
                            if (hashMap == null) {
                                c.b = false;
                                c.a = true;
                                c.d = new HashMap();
                            } else {
                                hashMap.clear();
                            }
                            c.e();
                            vyfVar.n0();
                            break;
                        case 1:
                            CookieManager cookieManager = CookieManager.getInstance();
                            cookieManager.removeAllCookies(null);
                            cookieManager.flush();
                            try {
                                File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file3.exists()) {
                                    vyf.l0(file3, Boolean.TRUE);
                                }
                            } catch (Exception e3) {
                                ug4.g(e3, true);
                            }
                            vyfVar.n0();
                            break;
                        case 2:
                            try {
                                kwg.c.clear();
                                kwg.d.clear();
                                File file4 = new File(pg4.B(4), "webhistory.dat");
                                if (file4.exists()) {
                                    file4.delete();
                                }
                            } catch (Exception e4) {
                                ug4.g(e4, true);
                            }
                            vyfVar.r = 0L;
                            vyfVar.a.j3.O(true);
                            break;
                        default:
                            mk7 messagesController5 = vyfVar.getMessagesController();
                            p7d p7dVar5 = messagesController5.w5;
                            if (p7dVar5 != null) {
                                p7dVar5.open_external_browser = true;
                                p7dVar5.display_close_button = true;
                                p7dVar5.external_exceptions.clear();
                                messagesController5.w5.inapp_exceptions.clear();
                                messagesController5.j5(messagesController5.w5);
                            }
                            messagesController5.getConnectionsManager().sendRequestTyped(new cnd((byte) 0), new lc((byte) 0), new sf7(messagesController5, (byte) 4));
                            vyfVar.a.j3.O(true);
                            break;
                    }
                }
            });
            alertDialog$Builder2.g(fj6.M0(2131752532, null), null);
            alertDialog$Builder2.c(-1);
            alertDialog$Builder2.o();
            return;
        }
        if (i == 7) {
            ArrayList a = kwg.a(null);
            int size = a.size();
            long j = Long.MAX_VALUE;
            int i2 = 0;
            while (i2 < size) {
                Object obj = a.get(i2);
                i2++;
                j = Math.min(j, ((g21) obj).b);
            }
            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M03 = fj6.M0(2131752798, null);
            ze zeVar3 = alertDialog$Builder3.a;
            zeVar3.V = M03;
            zeVar3.X = fj6.a0(null, null, 2131752797, fj6.u(j / 1000, false));
            alertDialog$Builder3.j(fj6.M0(2131752024, null), new re(this) { // from class: syf
                public final /* synthetic */ vyf b;

                {
                    this.b = this;
                }

                @Override // re
                public final void u(ze zeVar22, int i22) {
                    byte b52 = b4;
                    vyf vyfVar = this.b;
                    switch (b52) {
                        case 0:
                            a.b.deleteDatabase("webview.db");
                            a.b.deleteDatabase("webviewCache.db");
                            WebStorage.getInstance().deleteAllData();
                            try {
                                WebView webView = new WebView(vyfVar.getParentActivity());
                                webView.clearCache(true);
                                webView.clearHistory();
                                webView.destroy();
                            } catch (Exception unused) {
                            }
                            try {
                                File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file.exists()) {
                                    vyf.l0(file, Boolean.FALSE);
                                }
                            } catch (Exception e) {
                                ug4.g(e, true);
                            }
                            try {
                                File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                if (file2.exists()) {
                                    vyf.l0(file2, null);
                                }
                            } catch (Exception e2) {
                                ug4.g(e2, true);
                            }
                            cc4 c = cc4.c();
                            HashMap hashMap = (HashMap) c.d;
                            if (hashMap == null) {
                                c.b = false;
                                c.a = true;
                                c.d = new HashMap();
                            } else {
                                hashMap.clear();
                            }
                            c.e();
                            vyfVar.n0();
                            break;
                        case 1:
                            CookieManager cookieManager = CookieManager.getInstance();
                            cookieManager.removeAllCookies(null);
                            cookieManager.flush();
                            try {
                                File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file3.exists()) {
                                    vyf.l0(file3, Boolean.TRUE);
                                }
                            } catch (Exception e3) {
                                ug4.g(e3, true);
                            }
                            vyfVar.n0();
                            break;
                        case 2:
                            try {
                                kwg.c.clear();
                                kwg.d.clear();
                                File file4 = new File(pg4.B(4), "webhistory.dat");
                                if (file4.exists()) {
                                    file4.delete();
                                }
                            } catch (Exception e4) {
                                ug4.g(e4, true);
                            }
                            vyfVar.r = 0L;
                            vyfVar.a.j3.O(true);
                            break;
                        default:
                            mk7 messagesController5 = vyfVar.getMessagesController();
                            p7d p7dVar5 = messagesController5.w5;
                            if (p7dVar5 != null) {
                                p7dVar5.open_external_browser = true;
                                p7dVar5.display_close_button = true;
                                p7dVar5.external_exceptions.clear();
                                messagesController5.w5.inapp_exceptions.clear();
                                messagesController5.j5(messagesController5.w5);
                            }
                            messagesController5.getConnectionsManager().sendRequestTyped(new cnd((byte) 0), new lc((byte) 0), new sf7(messagesController5, (byte) 4));
                            vyfVar.a.j3.O(true);
                            break;
                    }
                }
            });
            alertDialog$Builder3.g(fj6.M0(2131752532, null), null);
            alertDialog$Builder3.c(-1);
            alertDialog$Builder3.o();
            return;
        }
        if (i == 9) {
            dn5[] dn5VarArr = {null};
            e dn5Var = new dn5(null, new duf(this, dn5VarArr, (byte) 4));
            dn5VarArr[0] = dn5Var;
            presentFragment(dn5Var);
            return;
        }
        if (i == 5) {
            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M04 = fj6.M0(2131742248, null);
            ze zeVar4 = alertDialog$Builder4.a;
            zeVar4.V = M04;
            zeVar4.X = fj6.M0(2131742249, null);
            alertDialog$Builder4.j(fj6.M0(2131751521, null), new re(this) { // from class: syf
                public final /* synthetic */ vyf b;

                {
                    this.b = this;
                }

                @Override // re
                public final void u(ze zeVar22, int i22) {
                    byte b52 = b5;
                    vyf vyfVar = this.b;
                    switch (b52) {
                        case 0:
                            a.b.deleteDatabase("webview.db");
                            a.b.deleteDatabase("webviewCache.db");
                            WebStorage.getInstance().deleteAllData();
                            try {
                                WebView webView = new WebView(vyfVar.getParentActivity());
                                webView.clearCache(true);
                                webView.clearHistory();
                                webView.destroy();
                            } catch (Exception unused) {
                            }
                            try {
                                File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file.exists()) {
                                    vyf.l0(file, Boolean.FALSE);
                                }
                            } catch (Exception e) {
                                ug4.g(e, true);
                            }
                            try {
                                File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                if (file2.exists()) {
                                    vyf.l0(file2, null);
                                }
                            } catch (Exception e2) {
                                ug4.g(e2, true);
                            }
                            cc4 c = cc4.c();
                            HashMap hashMap = (HashMap) c.d;
                            if (hashMap == null) {
                                c.b = false;
                                c.a = true;
                                c.d = new HashMap();
                            } else {
                                hashMap.clear();
                            }
                            c.e();
                            vyfVar.n0();
                            break;
                        case 1:
                            CookieManager cookieManager = CookieManager.getInstance();
                            cookieManager.removeAllCookies(null);
                            cookieManager.flush();
                            try {
                                File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file3.exists()) {
                                    vyf.l0(file3, Boolean.TRUE);
                                }
                            } catch (Exception e3) {
                                ug4.g(e3, true);
                            }
                            vyfVar.n0();
                            break;
                        case 2:
                            try {
                                kwg.c.clear();
                                kwg.d.clear();
                                File file4 = new File(pg4.B(4), "webhistory.dat");
                                if (file4.exists()) {
                                    file4.delete();
                                }
                            } catch (Exception e4) {
                                ug4.g(e4, true);
                            }
                            vyfVar.r = 0L;
                            vyfVar.a.j3.O(true);
                            break;
                        default:
                            mk7 messagesController5 = vyfVar.getMessagesController();
                            p7d p7dVar5 = messagesController5.w5;
                            if (p7dVar5 != null) {
                                p7dVar5.open_external_browser = true;
                                p7dVar5.display_close_button = true;
                                p7dVar5.external_exceptions.clear();
                                messagesController5.w5.inapp_exceptions.clear();
                                messagesController5.j5(messagesController5.w5);
                            }
                            messagesController5.getConnectionsManager().sendRequestTyped(new cnd((byte) 0), new lc((byte) 0), new sf7(messagesController5, (byte) 4));
                            vyfVar.a.j3.O(true);
                            break;
                    }
                }
            });
            alertDialog$Builder4.g(fj6.M0(2131752532, null), null);
            alertDialog$Builder4.c(-1);
            alertDialog$Builder4.o();
            return;
        }
        if (v6fVar.J(tyf.class)) {
            uyf uyfVar = (uyf) view;
            String str = uyfVar.e;
            h16 I = h16.I((ViewGroup) this.fragmentView, null, uyfVar);
            I.s = (short) 40;
            I.b(R.drawable.menu_delete_old, fj6.M0(2131745852, null), new jxf(this, str, (byte) 6), false);
            I.c0();
            return;
        }
        int i3 = v6fVar.d;
        if (i3 == 6) {
            if (getParentActivity() != null) {
                AtomicReference atomicReference = new AtomicReference();
                LinearLayout linearLayout = new LinearLayout(getParentActivity());
                linearLayout.setOrientation(1);
                ArrayList b6 = a6a.b();
                int size2 = b6.size();
                CharSequence[] charSequenceArr = new CharSequence[size2];
                int i4 = 0;
                while (i4 < size2) {
                    charSequenceArr[i4] = ((a6a) b6.get(i4)).a;
                    qc9 qc9Var = new qc9(getParentActivity(), null);
                    qc9Var.setPadding(nm.M(4.0f), 0, nm.M(4.0f), 0);
                    qc9Var.a(yle.v0(null, yle.a7, false), yle.v0(null, yle.y5, false));
                    qc9Var.b(charSequenceArr[i4], i4 == apa.k0);
                    int i5 = yle.c6;
                    qw9 d0 = yle.d0(yle.v0(null, i5, false), 2, -1);
                    wme M = ane.M(i5);
                    qc9Var.setBackground(d0);
                    ane.j(qc9Var, d0, null, M, null);
                    linearLayout.addView(qc9Var);
                    qc9Var.setOnClickListener(new yf(i4, view, atomicReference));
                    i4++;
                }
                AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(getParentActivity());
                String M05 = fj6.M0(2131745328, null);
                ze zeVar5 = alertDialog$Builder5.a;
                zeVar5.V = M05;
                alertDialog$Builder5.n(linearLayout);
                alertDialog$Builder5.g(fj6.M0(2131752532, null), null);
                atomicReference.set(zeVar5);
                showDialog(zeVar5);
                return;
            }
            return;
        }
        if (i3 == 15 || i3 == 16) {
            boolean U22 = getMessagesController().U2();
            if (getMessagesController().T2(U22)) {
                qk.r0(this, fj6.M0(2131742246, null), fj6.M0(2131742247, null), null);
                return;
            }
            Activity parentActivity = getParentActivity();
            ule resourceProvider = getResourceProvider();
            ta taVar = new ta(this, U22, b);
            Pattern pattern = qk.a;
            Activity X = nm.X(parentActivity);
            View currentFocus = X != null ? X.getCurrentFocus() : null;
            ze[] zeVarArr = new ze[1];
            AlertDialog$Builder alertDialog$Builder6 = new AlertDialog$Builder(0, resourceProvider, parentActivity);
            String M06 = fj6.M0(U22 ? 2131752811 : 2131752810, null);
            ze zeVar6 = alertDialog$Builder6.a;
            zeVar6.V = M06;
            zeVar6.X = fj6.M0(U22 ? 2131752813 : 2131752812, null);
            pk pkVar = new pk(parentActivity);
            pkVar.setTextSize(1, 16.0f);
            int i6 = yle.d5;
            ane.X(pkVar, i6, resourceProvider);
            ane.D(pkVar, yle.Gi, resourceProvider);
            pkVar.setHint(fj6.M0(2131752814, null));
            pkVar.setInputType(17);
            pkVar.setImeOptions(6);
            pkVar.setSingleLine(true);
            pkVar.setFocusable(true);
            pkVar.setPadding(nm.M(16.0f), nm.M(13.0f), nm.M(16.0f), nm.M(13.0f));
            pkVar.setCursorWidth(1.5f);
            pkVar.B(yle.k6, resourceProvider);
            ShapeDrawable Z = yle.Z(nm.M(22.0f), yle.q1(0.06f, yle.u0(i6, resourceProvider)));
            wme K = ane.K(0.06f, i6);
            pkVar.setBackground(Z);
            ane.j(pkVar, Z, K, null, resourceProvider);
            jg7 jg7Var = new jg7(pkVar, taVar, zeVarArr, currentFocus, (byte) 7);
            pkVar.setOnEditorActionListener(new s6(jg7Var, b4));
            LinearLayout linearLayout2 = new LinearLayout(parentActivity);
            linearLayout2.setOrientation(1);
            linearLayout2.addView(pkVar, euh.k(24.0f, 4.0f, 24.0f, 9.0f, -1, -2));
            alertDialog$Builder6.b();
            alertDialog$Builder6.n(linearLayout2);
            zeVar6.a = Math.min(nm.M(320.0f), (nm.q.x * 85) / 100);
            alertDialog$Builder6.j(fj6.M0(2131751277, null), new l0(jg7Var, (byte) 19));
            alertDialog$Builder6.g(fj6.M0(2131752532, null), new sh((byte) 18));
            zeVarArr[0] = zeVar6;
            zeVar6.n0 = false;
            zeVar6.setOnDismissListener(new n1(pkVar, (byte) 4));
            zeVarArr[0].setOnShowListener(new vg(pkVar, (byte) 1));
            zeVarArr[0].show();
        }
    }

    @Override // i8f
    public final boolean k0(v6f v6fVar, View view) {
        return false;
    }

    public final void n0() {
        f8f f8fVar;
        if (kwg.a(new nof(this, (byte) 3)) != null) {
            this.r = r0.size();
            xa xaVar = this.a;
            if (xaVar != null && (f8fVar = xaVar.j3) != null && xaVar.K) {
                f8fVar.O(true);
            }
        }
        Utilities.e.b(new wvf(this, (byte) 6));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        n0();
        getNotificationCenter().b(this, ex7.a6);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ex7.a6);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            jf8 jf8Var = this.e;
            if (jf8Var != null) {
                int themedColor = getThemedColor(yle.H6);
                int themedColor2 = getThemedColor(yle.e7);
                if (themedColor == this.s && themedColor2 == this.w) {
                    return;
                }
                this.s = themedColor;
                this.w = themedColor2;
                Drawable drawable = jf8Var.a;
                if (drawable != null) {
                    drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                }
                Drawable drawable2 = jf8Var.b;
                if (drawable2 != null) {
                    drawable2.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
                }
                xa xaVar = this.a;
                if (xaVar != null) {
                    xaVar.n1();
                }
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
