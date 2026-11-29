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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class yg9 extends e implements kp7 {
    public static boolean s;
    public static HashSet w;
    public k16 a;
    public u99 b;
    public k16 c;
    public g44 d;
    public int e;
    public ArrayList f;
    public ArrayList h;
    public HashSet n;
    public HashSet r;

    public yg9() {
        super(null);
        this.e = -1;
    }

    public static void Z(boolean z) {
        final byte b = 0;
        boolean z2 = ye7.f1().getBoolean("translate_button_restricted_languages_changed", false);
        final byte b2 = 2;
        if (ye7.f1().getInt("translate_button_restricted_languages_version", 0) != 2 || (z && !z2)) {
            bn0 bn0Var = new bn0((byte) 24);
            final HashSet hashSet = new HashSet();
            final byte b3 = 1;
            Utilities.u(0, new rfc() { // from class: xg9
                @Override // rfc
                public final void a(Object obj) {
                    byte b4 = b;
                    HashSet hashSet2 = hashSet;
                    Runnable runnable = (Runnable) obj;
                    switch (b4) {
                        case 0:
                            try {
                                String str = nd6.D0().B.f;
                                if (s6c.K0(str, null, null) != null) {
                                    hashSet2.add(str);
                                }
                            } catch (Exception e) {
                                fd4.g(e, true);
                            }
                            runnable.run();
                            break;
                        case 1:
                            try {
                                String language = Resources.getSystem().getConfiguration().locale.getLanguage();
                                if (s6c.K0(language, null, null) != null) {
                                    hashSet2.add(language);
                                }
                            } catch (Exception e2) {
                                fd4.g(e2, true);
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
                                            if (s6c.K0(locale, null, null) != null) {
                                                hashSet2.add(locale);
                                            }
                                        }
                                    }
                                }
                            } catch (Exception e3) {
                                fd4.g(e3, true);
                            }
                            runnable.run();
                            break;
                    }
                }
            }, new rfc() { // from class: xg9
                @Override // rfc
                public final void a(Object obj) {
                    byte b4 = b3;
                    HashSet hashSet2 = hashSet;
                    Runnable runnable = (Runnable) obj;
                    switch (b4) {
                        case 0:
                            try {
                                String str = nd6.D0().B.f;
                                if (s6c.K0(str, null, null) != null) {
                                    hashSet2.add(str);
                                }
                            } catch (Exception e) {
                                fd4.g(e, true);
                            }
                            runnable.run();
                            break;
                        case 1:
                            try {
                                String language = Resources.getSystem().getConfiguration().locale.getLanguage();
                                if (s6c.K0(language, null, null) != null) {
                                    hashSet2.add(language);
                                }
                            } catch (Exception e2) {
                                fd4.g(e2, true);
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
                                            if (s6c.K0(locale, null, null) != null) {
                                                hashSet2.add(locale);
                                            }
                                        }
                                    }
                                }
                            } catch (Exception e3) {
                                fd4.g(e3, true);
                            }
                            runnable.run();
                            break;
                    }
                }
            }, new rfc() { // from class: xg9
                @Override // rfc
                public final void a(Object obj) {
                    byte b4 = b2;
                    HashSet hashSet2 = hashSet;
                    Runnable runnable = (Runnable) obj;
                    switch (b4) {
                        case 0:
                            try {
                                String str = nd6.D0().B.f;
                                if (s6c.K0(str, null, null) != null) {
                                    hashSet2.add(str);
                                }
                            } catch (Exception e) {
                                fd4.g(e, true);
                            }
                            runnable.run();
                            break;
                        case 1:
                            try {
                                String language = Resources.getSystem().getConfiguration().locale.getLanguage();
                                if (s6c.K0(language, null, null) != null) {
                                    hashSet2.add(language);
                                }
                            } catch (Exception e2) {
                                fd4.g(e2, true);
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
                                            if (s6c.K0(locale, null, null) != null) {
                                                hashSet2.add(locale);
                                            }
                                        }
                                    }
                                }
                            } catch (Exception e3) {
                                fd4.g(e3, true);
                            }
                            runnable.run();
                            break;
                    }
                }
            }, new i45(bn0Var, hashSet, (byte) 26));
        }
    }

    public static void a0() {
        s = false;
        ye7.f1().edit().remove("translate_button_restricted_languages_changed").remove("translate_button_restricted_languages_version").remove("translate_button_restricted_languages").apply();
        Z(false);
    }

    public static HashSet c0() {
        if (!s) {
            Set<String> stringSet = ye7.f1().getStringSet("translate_button_restricted_languages", null);
            w = stringSet != null ? new HashSet(stringSet) : null;
            s = true;
        }
        HashSet hashSet = w;
        if (hashSet != null) {
            return hashSet;
        }
        String[] strArr = {nd6.D0().B.f};
        HashSet hashSet2 = new HashSet(iwe.a(1));
        Collections.addAll(hashSet2, strArr);
        w = hashSet2;
        return hashSet2;
    }

    public static void f0(HashSet hashSet, Boolean bool) {
        w = hashSet;
        s = true;
        SharedPreferences.Editor edit = ye7.f1().edit();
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
        hashSet.add(Integer.valueOf(brb.A6));
        hashSet.add(Integer.valueOf(brb.G6));
        hashSet.add(Integer.valueOf(brb.d7));
        hashSet.add(Integer.valueOf(brb.i6));
        hashSet.add(Integer.valueOf(brb.t8));
        hashSet.add(Integer.valueOf(brb.A8));
        hashSet.add(Integer.valueOf(brb.v8));
        hashSet.add(Integer.valueOf(brb.s8));
        hashSet.add(Integer.valueOf(brb.d6));
    }

    public final void b0() {
        this.h = b8c.m();
        String str = nd6.D0().B.f;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(this.n);
        u7c u7cVar = null;
        int i = 0;
        while (i < this.h.size()) {
            u7c u7cVar2 = (u7c) this.h.get(i);
            if (TextUtils.equals(u7cVar2.a, str)) {
                arrayList2.remove(u7cVar2.a);
                this.h.remove(i);
                i--;
                u7cVar = u7cVar2;
            } else if (this.n.contains(u7cVar2.a)) {
                arrayList.add(u7cVar2);
                arrayList2.remove(u7cVar2.a);
                this.h.remove(i);
                i--;
            }
            i++;
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            u7c u7cVar3 = new u7c();
            String str2 = (String) arrayList2.get(i2);
            u7cVar3.a = str2;
            String upperCase = str2.toUpperCase();
            u7cVar3.b = upperCase;
            u7cVar3.c = upperCase;
            u7cVar3.d = u7cVar3.a.toLowerCase();
            arrayList.add(u7cVar3);
        }
        this.e = 0;
        this.h.addAll(0, arrayList);
        int size = arrayList.size() + this.e;
        this.e = size;
        if (u7cVar != null) {
            this.h.add(0, u7cVar);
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
        this.simpleActionBar.setTitle(nd6.M0(2131751291, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new eq8(this, (byte) 10));
        moa a = this.simpleActionBar.v().a(0, R.drawable.outline_header_search);
        a.N();
        a.C0 = new q20(this, (byte) 21);
        a.setSearchFieldHint(nd6.M0(2131745532, null));
        this.a = new k16(this, context, false, (byte) 1);
        this.c = new k16(this, context, 1 == true ? 1 : 0, 1 == true ? 1 : 0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        g44 g44Var = new g44(context, null);
        this.d = g44Var;
        g44Var.setText(nd6.M0(2131747866, null));
        this.d.c();
        this.d.setShowAtCenter(true);
        u99 u99Var = new u99(context, null);
        this.b = u99Var;
        u99Var.t1();
        this.b.setEmptyView(this.d);
        this.b.setSectionsDrawBackground(true);
        this.b.setLayoutManager(new v66(1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        frameLayout.addView(this.b, dve.c(-1.0f, -1));
        frameLayout.addView(this.d, dve.c(-1.0f, -1));
        this.b.setOnItemClickListener(new u59(this, (byte) 3));
        this.b.setOnScrollListener(new ur7(this, (byte) 14));
        return this.fragmentView;
    }

    public final void d0(int i, View view) {
        u7c u7cVar;
        ArrayList arrayList;
        if (getParentActivity() == null || this.parentLayout == null || !(view instanceof ynb)) {
            return;
        }
        int i2 = 0;
        boolean z = this.b.getAdapter() == this.c;
        if (!z || (arrayList = this.f) == null) {
            int i3 = this.e;
            if (i3 >= 0 && i > i3) {
                i--;
            }
            u7cVar = (i < 0 || i >= this.h.size()) ? null : (u7c) this.h.get(i);
        } else {
            u7cVar = (u7c) arrayList.get(i);
        }
        if (u7cVar == null || u7cVar.a == null) {
            return;
        }
        ld6 ld6Var = nd6.D0().B;
        String str = u7cVar.a;
        boolean contains = this.r.contains(str);
        HashSet hashSet = this.r;
        if (contains) {
            Collection.-EL.removeIf(hashSet, new i16(str, (byte) 2));
        } else {
            hashSet.add(str);
        }
        if (this.r.size() == 1 && this.r.contains(ld6Var.f)) {
            f0(null, null);
        } else {
            f0(this.r, Boolean.TRUE);
        }
        if (z) {
            int i4 = 0;
            while (i2 < this.f.size()) {
                if (TextUtils.equals(str, ((u7c) this.f.get(i2)).a)) {
                    e0(i4);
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
                if (TextUtils.equals(str, ((u7c) this.h.get(i2)).a)) {
                    e0(i5);
                }
                i2++;
                i5++;
            }
        }
        ye7.t1(this.currentAccount).j4.f();
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != op7.B4 || this.a == null) {
            return;
        }
        b0();
        this.a.f();
    }

    public final void e0(int i) {
        int b;
        aa9 adapter = this.b.getAdapter();
        for (int i2 = 0; i2 < this.b.getChildCount(); i2++) {
            xa9 U = this.b.U(this.b.getChildAt(i2));
            if (U != null && (b = U.b()) != -1 && b == i) {
                adapter.t(U, i);
                return;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final u99 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new csb(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.c7));
        arrayList.add(new csb(this.b, 0, new Class[]{z06.class}, new String[]{"checkImage"}, (Drawable[]) null, (bsb) null, brb.Di));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        this.n = c0();
        this.r = c0();
        b0();
        nd6.D0().V0(this.currentAccount, true);
        op7.e().b(this, op7.B4);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        op7.e().n(this, op7.B4);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        k16 k16Var = this.a;
        if (k16Var != null) {
            k16Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
