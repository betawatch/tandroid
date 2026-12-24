// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class y03 extends e {
    public bi9 a;
    public a64 b;
    public v03 c;
    public t42 d;
    public boolean e;
    public boolean f;
    public final boolean h;
    public boolean n;
    public x03 r;
    public final ArrayList s;

    public y03(ArrayList arrayList, boolean z) {
        super(null);
        if (arrayList != null && !arrayList.isEmpty()) {
            this.s = new ArrayList(arrayList);
        }
        this.h = z;
    }

    public static fzb Z(Context context) {
        fzb fzbVar = new fzb(context);
        fzbVar.setPadding(bm.M(wi6.a0 ? 16.0f : 12.0f), 0, bm.M(wi6.a0 ? 12.0f : 16.0f), 0);
        id idVar = new id();
        idVar.b = new ay2(fzbVar, (byte) 1);
        fzbVar.addOnAttachStateChangeListener(idVar);
        return fzbVar;
    }

    public static SpannableStringBuilder a0(u03 u03Var) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String E0 = wi6.E0(u03Var.d);
        if (E0 != null) {
            spannableStringBuilder.append((CharSequence) E0).append((CharSequence) " ");
            spannableStringBuilder.setSpan(new t03((byte) 0), E0.length(), E0.length() + 1, 0);
        }
        spannableStringBuilder.append((CharSequence) u03Var.a);
        return spannableStringBuilder;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(p0c.v6));
        hashSet.add(Integer.valueOf(p0c.C6));
        hashSet.add(Integer.valueOf(p0c.X6));
        hashSet.add(Integer.valueOf(p0c.c6));
        hashSet.add(Integer.valueOf(p0c.n8));
        hashSet.add(Integer.valueOf(p0c.u8));
        hashSet.add(Integer.valueOf(p0c.p8));
        hashSet.add(Integer.valueOf(p0c.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setTitle(wi6.M0(2131752090, null));
        r1c.h(p0c.X5, null, this.actionBar);
        a aVar = this.actionBar;
        int i = p0c.A6;
        r1c.l(aVar, 1, i, null);
        byte b = 3;
        r1c.l(this.actionBar, 3, p0c.o8, null);
        r1c.l(this.actionBar, 5, i, null);
        byte b2 = 8;
        this.actionBar.setActionBarMenuOnItemClick(new ui2(this, b2));
        t7 a = this.actionBar.w().a(0, R.drawable.outline_header_search);
        a.N();
        a.I = new y20(this, b2);
        a.setSearchFieldHint(wi6.M0(2131745426, null));
        this.actionBar.O(p0c.v0(null, p0c.s6, false), true);
        this.actionBar.O(p0c.v0(null, i, false), false);
        this.actionBar.setSearchCursorColor(p0c.v0(null, i, false));
        this.f = false;
        this.e = false;
        v03 v03Var = new v03(this, context, this.s, this.n);
        this.c = v03Var;
        this.d = new t42(this, context, v03Var.s);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        a64 a64Var = new a64(context, null);
        this.b = a64Var;
        a64Var.c();
        this.b.setShowAtCenter(true);
        this.b.setText(wi6.M0(2131747764, null));
        bi9 bi9Var = new bi9(context, null);
        this.a = bi9Var;
        bi9Var.setSectionsType(3);
        this.a.setEmptyView(this.b);
        this.a.setVerticalScrollBarEnabled(false);
        this.a.setFastScrollEnabled(0);
        this.a.setFastScrollVisible(true);
        this.a.setLayoutManager(new cc6(1, false));
        this.a.setAdapter(this.c);
        this.a.setVerticalScrollbarPosition(wi6.a0 ? 1 : 2);
        frameLayout.addView(this.a, o6f.c(-1.0f, -1));
        frameLayout.addView(this.b, o6f.c(-1.0f, -1));
        this.a.setOnItemClickListener(new u(this, (byte) 17));
        this.a.setOnScrollListener(new zq2(this, b));
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new t1c(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.w8));
        arrayList.add(new t1c(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.x8));
        arrayList.add(new t1c(this.a, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.f7));
        arrayList.add(new t1c(this.a, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.g7));
        arrayList.add(new t1c(this.a, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.h7));
        arrayList.add(new t1c(this.b, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.W6));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return fp2.h(p0c.v0(null, p0c.X5, true)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        v03 v03Var = this.c;
        if (v03Var != null) {
            v03Var.X(false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.O(p0c.v0(null, p0c.s6, false), true);
                a aVar2 = this.actionBar;
                int i = p0c.A6;
                aVar2.O(p0c.v0(null, i, false), false);
                this.actionBar.setSearchCursorColor(p0c.v0(null, i, false));
            }
            bi9 bi9Var = this.a;
            if (bi9Var != null) {
                bi9Var.F1();
                if (this.a.getFastScroll() != null) {
                    this.a.getFastScroll().invalidate();
                }
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}
