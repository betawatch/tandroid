// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class zo0 extends yde {
    public gb f;
    public final xu h;
    public final uu n;
    public u4b r;
    public u4b s;
    public String w;
    public final gb e = new gb(null, this.currentAccount, new f00(this, 17));
    public final HashSet x = new HashSet();
    public final HashSet y = new HashSet();

    public zo0(xu xuVar, uu uuVar) {
        this.h = xuVar;
        this.n = uuVar;
    }

    public static boolean s0(String str, String str2) {
        if (str == null || str2 == null) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        String lowerCase2 = str2.toLowerCase();
        if (!lowerCase.startsWith(lowerCase2) && !de9.s(" ", lowerCase2, lowerCase) && !de9.s(".", lowerCase2, lowerCase)) {
            String N3 = an.N3(lowerCase);
            String N32 = an.N3(lowerCase2);
            if (!N3.startsWith(N32) && !N3.contains(" ".concat(N32)) && !N3.contains(".".concat(N32))) {
                return false;
            }
        }
        return true;
    }

    @Override // yde, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        View createView = super.createView(context);
        this.fragmentView = createView;
        qsd.h(ord.U6, getResourceProvider(), createView);
        this.a.z1();
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 8));
        t4b B = this.simpleActionBar.B();
        this.s = B.b(R.id.menu_link, R.drawable.msg_message, null, null, an.M(54.0f), qo6.M0(2131754873, null));
        B.c(R.id.menu_delete, R.drawable.msg_delete, an.M(54.0f), qo6.M0(2131751521, null));
        t4b E = this.simpleActionBar.E();
        getResourceProvider();
        u4b a = E.a(0, R.drawable.outline_header_search);
        a.N();
        a.H0 = new yo0(this);
        this.r = a;
        a.setSearchFieldHint(qo6.M0(2131745398, null));
        this.r.setContentDescription(qo6.M0(2131745398, null));
        this.a.l(new x(this, (byte) 7));
        hmb hmbVar = new hmb(context, null, 1, null);
        hmbVar.d.setText(qo6.M0(2131742265, null));
        hmbVar.e.setVisibility(8);
        hmbVar.e(false, false);
        hmbVar.setAnimateLayoutChange(true);
        ((FrameLayout) this.fragmentView).addView(hmbVar, tzg.c(-1.0f, -1));
        this.a.setEmptyView(hmbVar);
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final oo9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // yde
    public final void h0(ArrayList arrayList, wde wdeVar) {
        CharSequence charSequence;
        TLRPC.MessageMedia messageMedia;
        HashSet hashSet = this.y;
        hashSet.clear();
        boolean isEmpty = TextUtils.isEmpty(this.w);
        gb gbVar = this.e;
        if (isEmpty) {
            ArrayList arrayList2 = gbVar.a;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                vh7 vh7Var = (vh7) obj;
                String a = ib.a(vh7Var);
                if (!TextUtils.isEmpty(a) && !a.startsWith("#") && !a.startsWith("$") && !a.startsWith("@")) {
                    hashSet.add(a);
                    int i2 = eb.b;
                    lce M = lce.M(eb.class);
                    M.A = 3;
                    M.r = false;
                    M.I = vh7Var;
                    M.N(q0(vh7Var));
                    arrayList.add(M);
                }
            }
            charSequence = null;
            if (!gbVar.f) {
                arrayList.add(lce.q(arrayList.size(), 32));
                arrayList.add(lce.q(arrayList.size(), 32));
                arrayList.add(lce.q(arrayList.size(), 32));
            }
        } else {
            charSequence = null;
            ArrayList arrayList3 = gbVar.a;
            int size2 = arrayList3.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList3.get(i3);
                i3++;
                vh7 vh7Var2 = (vh7) obj2;
                String a2 = ib.a(vh7Var2);
                if (!TextUtils.isEmpty(a2) && !a2.startsWith("#") && !a2.startsWith("$") && !a2.startsWith("@")) {
                    hashSet.add(a2);
                    String L0 = an.L0(a2, true);
                    e5f b = rf4.c().b(L0);
                    TLRPC.Message message = vh7Var2.k;
                    TLRPC.WebPage webPage = (message == null || (messageMedia = message.media) == null) ? null : messageMedia.webpage;
                    String str = (webPage == null || TextUtils.isEmpty(webPage.site_name)) ? (b == null || TextUtils.isEmpty(b.d)) ? null : b.d : webPage.site_name;
                    String str2 = (webPage == null || TextUtils.isEmpty(webPage.title)) ? null : webPage.title;
                    if (s0(L0, this.w) || s0(str, this.w) || s0(str2, this.w)) {
                        String str3 = this.w;
                        int i4 = eb.b;
                        lce M2 = lce.M(eb.class);
                        M2.A = 3;
                        M2.r = false;
                        M2.I = vh7Var2;
                        M2.n = str3;
                        M2.N(q0(vh7Var2));
                        arrayList.add(M2);
                    }
                }
            }
            ArrayList arrayList4 = this.f.a;
            int size3 = arrayList4.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj3 = arrayList4.get(i5);
                i5++;
                vh7 vh7Var3 = (vh7) obj3;
                String a3 = ib.a(vh7Var3);
                if (!TextUtils.isEmpty(a3) && !a3.startsWith("#") && !a3.startsWith("$") && !a3.startsWith("@")) {
                    hashSet.add(a3);
                    String str4 = this.w;
                    int i6 = eb.b;
                    lce M3 = lce.M(eb.class);
                    M3.A = 3;
                    M3.r = false;
                    M3.I = vh7Var3;
                    M3.n = str4;
                    M3.N(q0(vh7Var3));
                    arrayList.add(M3);
                }
            }
            if (!this.f.f) {
                arrayList.add(lce.q(arrayList.size(), 32));
                arrayList.add(lce.q(arrayList.size(), 32));
                arrayList.add(lce.q(arrayList.size(), 32));
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        arrayList.add(lce.E(charSequence));
    }

    @Override // yde
    public final CharSequence i0() {
        return qo6.M0(2131742285, null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // yde
    public final void j0(lce lceVar, View view) {
        if (lceVar.J(eb.class)) {
            if (this.simpleActionBar.M()) {
                o0(lceVar, view);
                return;
            }
            finishFragment();
            this.n.a(ib.a((vh7) lceVar.I));
        }
    }

    @Override // yde
    public final boolean k0(lce lceVar, View view) {
        if (!lceVar.J(eb.class)) {
            return false;
        }
        o0(lceVar, view);
        return true;
    }

    public final void n0() {
        this.simpleActionBar.L();
        this.x.clear();
        an.e0(this.a, new wo0((byte) 0));
    }

    public final void o0(lce lceVar, View view) {
        fb fbVar = (fb) view;
        vh7 vh7Var = (vh7) lceVar.I;
        boolean q0 = q0(vh7Var);
        HashSet hashSet = this.x;
        if (q0) {
            if (vh7Var != null) {
                hashSet.remove(Integer.valueOf(vh7Var.i1()));
            }
            fbVar.setChecked(false);
        } else {
            if (vh7Var != null) {
                hashSet.add(Integer.valueOf(vh7Var.i1()));
            }
            fbVar.setChecked(true);
        }
        this.simpleActionBar.Z(hashSet.size(), this.simpleActionBar.M());
        boolean isEmpty = hashSet.isEmpty();
        n4b n4bVar = this.simpleActionBar;
        if (isEmpty) {
            n4bVar.L();
        } else {
            n4bVar.h0();
        }
        an.U3(this.s, hashSet.size() == 1, true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        n4b n4bVar = this.simpleActionBar;
        if (n4bVar == null || !n4bVar.M()) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        n0();
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        this.e.a();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.e.c();
    }

    public final void p0() {
        HashSet hashSet = this.x;
        if (hashSet.size() != 1) {
            return;
        }
        long e = mfe.h(this.currentAccount).e();
        int intValue = ((Integer) hashSet.iterator().next()).intValue();
        finishFragment();
        xu xuVar = this.h;
        if (xuVar != null) {
            xuVar.run();
        }
        an.i3(new xo0(e, intValue, (byte) 0), 80L);
    }

    public final boolean q0(vh7 vh7Var) {
        if (vh7Var != null) {
            return this.x.contains(Integer.valueOf(vh7Var.i1()));
        }
        return false;
    }

    public final /* synthetic */ void r0(HashSet hashSet) {
        kq7.w1(this.currentAccount).X(new ArrayList(hashSet), null, null, mfe.h(this.currentAccount).e(), 0, true, 0);
        this.e.b(new ArrayList(hashSet));
        gb gbVar = this.f;
        if (gbVar != null) {
            gbVar.b(new ArrayList(hashSet));
        }
        this.x.clear();
        this.simpleActionBar.L();
        this.a.j3.O(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
