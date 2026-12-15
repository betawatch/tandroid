// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodManager;
import android.view.inputmethod.InputMethodSubtype;
import android.widget.FrameLayout;
import j$.util.Collection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class vm9 extends e implements kv7 {
    public static boolean s;
    public static HashSet w;
    public y56 a;
    public ag9 b;
    public y56 c;
    public z54 d;
    public int e;
    public ArrayList f;
    public ArrayList h;
    public HashSet n;
    public HashSet r;

    public vm9() {
        super(null);
        this.e = -1;
    }

    public static void a0(boolean z) {
        final byte b = 0;
        boolean z2 = ij7.e1().getBoolean("translate_button_restricted_languages_changed", false);
        final byte b2 = 2;
        if (ij7.e1().getInt("translate_button_restricted_languages_version", 0) != 2 || (z && !z2)) {
            jn0 jn0Var = new jn0((byte) 23);
            final HashSet hashSet = new HashSet();
            final byte b3 = 1;
            Utilities.u(0, new qmc() { // from class: um9
                @Override // qmc
                public final void a(Object obj) {
                    byte b4 = b;
                    HashSet hashSet2 = hashSet;
                    Runnable runnable = (Runnable) obj;
                    switch (b4) {
                        case 0:
                            try {
                                String str = fi6.D0().B.f;
                                if (qdc.F0(str, null, null, false) != null) {
                                    hashSet2.add(str);
                                }
                            } catch (Exception e) {
                                zf4.g(e, true);
                            }
                            runnable.run();
                            break;
                        case 1:
                            try {
                                String language = Resources.getSystem().getConfiguration().locale.getLanguage();
                                if (qdc.F0(language, null, null, false) != null) {
                                    hashSet2.add(language);
                                }
                            } catch (Exception e2) {
                                zf4.g(e2, true);
                            }
                            runnable.run();
                            break;
                        default:
                            try {
                                InputMethodManager inputMethodManager = (InputMethodManager) a.b.getSystemService("input_method");
                                Iterator<InputMethodInfo> it = inputMethodManager.getEnabledInputMethodList().iterator();
                                while (it.hasNext()) {
                                    for (InputMethodSubtype inputMethodSubtype : inputMethodManager.getEnabledInputMethodSubtypeList(it.next(), true)) {
                                        if ("keyboard".equals(inputMethodSubtype.getMode())) {
                                            String locale = inputMethodSubtype.getLocale();
                                            if (locale != null && locale.contains("_")) {
                                                locale = locale.split("_")[0];
                                            }
                                            if (qdc.F0(locale, null, null, false) != null) {
                                                hashSet2.add(locale);
                                            }
                                        }
                                    }
                                }
                            } catch (Exception e3) {
                                zf4.g(e3, true);
                            }
                            runnable.run();
                            break;
                    }
                }
            }, new qmc() { // from class: um9
                @Override // qmc
                public final void a(Object obj) {
                    byte b4 = b3;
                    HashSet hashSet2 = hashSet;
                    Runnable runnable = (Runnable) obj;
                    switch (b4) {
                        case 0:
                            try {
                                String str = fi6.D0().B.f;
                                if (qdc.F0(str, null, null, false) != null) {
                                    hashSet2.add(str);
                                }
                            } catch (Exception e) {
                                zf4.g(e, true);
                            }
                            runnable.run();
                            break;
                        case 1:
                            try {
                                String language = Resources.getSystem().getConfiguration().locale.getLanguage();
                                if (qdc.F0(language, null, null, false) != null) {
                                    hashSet2.add(language);
                                }
                            } catch (Exception e2) {
                                zf4.g(e2, true);
                            }
                            runnable.run();
                            break;
                        default:
                            try {
                                InputMethodManager inputMethodManager = (InputMethodManager) a.b.getSystemService("input_method");
                                Iterator<InputMethodInfo> it = inputMethodManager.getEnabledInputMethodList().iterator();
                                while (it.hasNext()) {
                                    for (InputMethodSubtype inputMethodSubtype : inputMethodManager.getEnabledInputMethodSubtypeList(it.next(), true)) {
                                        if ("keyboard".equals(inputMethodSubtype.getMode())) {
                                            String locale = inputMethodSubtype.getLocale();
                                            if (locale != null && locale.contains("_")) {
                                                locale = locale.split("_")[0];
                                            }
                                            if (qdc.F0(locale, null, null, false) != null) {
                                                hashSet2.add(locale);
                                            }
                                        }
                                    }
                                }
                            } catch (Exception e3) {
                                zf4.g(e3, true);
                            }
                            runnable.run();
                            break;
                    }
                }
            }, new qmc() { // from class: um9
                @Override // qmc
                public final void a(Object obj) {
                    byte b4 = b2;
                    HashSet hashSet2 = hashSet;
                    Runnable runnable = (Runnable) obj;
                    switch (b4) {
                        case 0:
                            try {
                                String str = fi6.D0().B.f;
                                if (qdc.F0(str, null, null, false) != null) {
                                    hashSet2.add(str);
                                }
                            } catch (Exception e) {
                                zf4.g(e, true);
                            }
                            runnable.run();
                            break;
                        case 1:
                            try {
                                String language = Resources.getSystem().getConfiguration().locale.getLanguage();
                                if (qdc.F0(language, null, null, false) != null) {
                                    hashSet2.add(language);
                                }
                            } catch (Exception e2) {
                                zf4.g(e2, true);
                            }
                            runnable.run();
                            break;
                        default:
                            try {
                                InputMethodManager inputMethodManager = (InputMethodManager) a.b.getSystemService("input_method");
                                Iterator<InputMethodInfo> it = inputMethodManager.getEnabledInputMethodList().iterator();
                                while (it.hasNext()) {
                                    for (InputMethodSubtype inputMethodSubtype : inputMethodManager.getEnabledInputMethodSubtypeList(it.next(), true)) {
                                        if ("keyboard".equals(inputMethodSubtype.getMode())) {
                                            String locale = inputMethodSubtype.getLocale();
                                            if (locale != null && locale.contains("_")) {
                                                locale = locale.split("_")[0];
                                            }
                                            if (qdc.F0(locale, null, null, false) != null) {
                                                hashSet2.add(locale);
                                            }
                                        }
                                    }
                                }
                            } catch (Exception e3) {
                                zf4.g(e3, true);
                            }
                            runnable.run();
                            break;
                    }
                }
            }, new j85(jn0Var, hashSet, (byte) 29));
        }
    }

    public static void b0() {
        s = false;
        ij7.e1().edit().remove("translate_button_restricted_languages_changed").remove("translate_button_restricted_languages_version").remove("translate_button_restricted_languages").apply();
        a0(false);
    }

    public static HashSet d0() {
        if (!s) {
            Set<String> stringSet = ij7.e1().getStringSet("translate_button_restricted_languages", null);
            w = stringSet != null ? new HashSet(stringSet) : null;
            s = true;
        }
        HashSet hashSet = w;
        if (hashSet != null) {
            return hashSet;
        }
        String[] strArr = {fi6.D0().B.f};
        HashSet hashSet2 = new HashSet(u3f.a(1));
        Collections.addAll(hashSet2, strArr);
        w = hashSet2;
        return hashSet2;
    }

    public static void g0(HashSet hashSet, Boolean bool) {
        w = hashSet;
        s = true;
        SharedPreferences.Editor edit = ij7.e1().edit();
        if (hashSet == null) {
            edit.remove("translate_button_restricted_languages");
        } else {
            edit.putStringSet("translate_button_restricted_languages", hashSet);
        }
        if (bool == null) {
            edit.remove("translate_button_restricted_languages_changed");
        } else if (bool.booleanValue()) {
            edit.putBoolean("translate_button_restricted_languages_changed", true);
        }
        edit.apply();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(vxb.u6));
        hashSet.add(Integer.valueOf(vxb.A6));
        hashSet.add(Integer.valueOf(vxb.X6));
        hashSet.add(Integer.valueOf(vxb.c6));
        hashSet.add(Integer.valueOf(vxb.n8));
        hashSet.add(Integer.valueOf(vxb.u8));
        hashSet.add(Integer.valueOf(vxb.p8));
        hashSet.add(Integer.valueOf(vxb.m8));
        hashSet.add(Integer.valueOf(vxb.X5));
    }

    public final void c0() {
        this.h = afc.n();
        String str = fi6.D0().B.f;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(this.n);
        sec secVar = null;
        int i = 0;
        while (i < this.h.size()) {
            sec secVar2 = (sec) this.h.get(i);
            if (TextUtils.equals(secVar2.a, str)) {
                arrayList2.remove(secVar2.a);
                this.h.remove(i);
                i--;
                secVar = secVar2;
            } else if (this.n.contains(secVar2.a)) {
                arrayList.add(secVar2);
                arrayList2.remove(secVar2.a);
                this.h.remove(i);
                i--;
            }
            i++;
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            sec secVar3 = new sec();
            String str2 = (String) arrayList2.get(i2);
            secVar3.a = str2;
            String upperCase = str2.toUpperCase();
            secVar3.b = upperCase;
            secVar3.c = upperCase;
            secVar3.d = secVar3.a.toLowerCase();
            arrayList.add(secVar3);
        }
        this.e = 0;
        this.h.addAll(0, arrayList);
        int size = arrayList.size() + this.e;
        this.e = size;
        if (secVar != null) {
            this.h.add(0, secVar);
            size = this.e + 1;
            this.e = size;
        }
        if (size <= 0) {
            this.e = -1;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(fi6.M0(2131751317, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new lw8(this, (byte) 9));
        fva a = this.simpleActionBar.D().a(0, R.drawable.outline_header_search);
        a.N();
        a.E0 = new y20(this, (byte) 21);
        a.setSearchFieldHint(fi6.M0(2131745476, null));
        this.a = new y56(this, context, false, (byte) 1);
        this.c = new y56(this, context, 1 == true ? 1 : 0, 1 == true ? 1 : 0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        z54 z54Var = new z54(context, null);
        this.d = z54Var;
        z54Var.setText(fi6.M0(2131747813, null));
        this.d.c();
        this.d.setShowAtCenter(true);
        ag9 ag9Var = new ag9(context, null);
        this.b = ag9Var;
        ag9Var.y1();
        this.b.setEmptyView(this.d);
        this.b.setSectionsDrawBackground(true);
        this.b.setLayoutManager(new lb6(1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        frameLayout.addView(this.b, x2f.c(-1.0f, -1));
        frameLayout.addView(this.d, x2f.c(-1.0f, -1));
        this.b.setOnItemClickListener(new dc9(this, (byte) 3));
        this.b.setOnScrollListener(new wo7(this, (byte) 16));
        return this.fragmentView;
    }

    @Override // kv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != ov7.D4 || this.a == null) {
            return;
        }
        c0();
        this.a.f();
    }

    public final void e0(int i, View view) {
        sec secVar;
        ArrayList arrayList;
        if (getParentActivity() == null || this.parentLayout == null || !(view instanceof uub)) {
            return;
        }
        int i2 = 0;
        boolean z = this.b.getAdapter() == this.c;
        if (!z || (arrayList = this.f) == null) {
            int i3 = this.e;
            if (i3 >= 0 && i > i3) {
                i--;
            }
            secVar = (i < 0 || i >= this.h.size()) ? null : (sec) this.h.get(i);
        } else {
            secVar = (sec) arrayList.get(i);
        }
        if (secVar == null || secVar.a == null) {
            return;
        }
        ci6 ci6Var = fi6.D0().B;
        String str = secVar.a;
        boolean contains = this.r.contains(str);
        HashSet hashSet = this.r;
        if (contains) {
            Collection.-EL.removeIf(hashSet, new w56(str, (byte) 2));
        } else {
            hashSet.add(str);
        }
        if (this.r.size() == 1 && this.r.contains(ci6Var.f)) {
            g0(null, null);
        } else {
            g0(this.r, Boolean.TRUE);
        }
        if (z) {
            int i4 = 0;
            while (i2 < this.f.size()) {
                if (TextUtils.equals(str, ((sec) this.f.get(i2)).a)) {
                    f0(i4);
                }
                i2++;
                i4++;
            }
        } else {
            int i5 = 0;
            while (i2 < this.h.size()) {
                if (i5 == this.e) {
                    i5++;
                }
                if (TextUtils.equals(str, ((sec) this.h.get(i2)).a)) {
                    f0(i5);
                }
                i2++;
                i5++;
            }
        }
        ij7.s1(this.currentAccount).l4.g();
    }

    public final void f0(int i) {
        int b;
        fg9 adapter = this.b.getAdapter();
        for (int i2 = 0; i2 < this.b.getChildCount(); i2++) {
            bh9 V = this.b.V(this.b.getChildAt(i2));
            if (V != null && (b = V.b()) != -1 && b == i) {
                adapter.t(V, i);
                return;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ag9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new zyb(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.W6));
        arrayList.add(new zyb(this.b, 0, new Class[]{n56.class}, new String[]{"checkImage"}, (Drawable[]) null, (yyb) null, vxb.vi));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        this.n = d0();
        this.r = d0();
        c0();
        fi6.D0().V0(this.currentAccount, true);
        ov7.e().b(this, ov7.D4);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ov7.e().n(this, ov7.D4);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        y56 y56Var = this.a;
        if (y56Var != null) {
            y56Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
