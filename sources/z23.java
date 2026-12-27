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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class z23 extends e {
    public pn9 a;
    public v94 b;
    public w23 c;
    public q62 d;
    public boolean e;
    public boolean f;
    public final boolean h;
    public boolean n;
    public y23 r;
    public final ArrayList s;

    public z23(ArrayList arrayList, boolean z) {
        super(null);
        if (arrayList != null && !arrayList.isEmpty()) {
            this.s = new ArrayList(arrayList);
        }
        this.h = z;
    }

    public static wod h0(Context context) {
        wod wodVar = new wod(context);
        wodVar.setPadding(an.M(oo6.a0 ? 16.0f : 12.0f), 0, an.M(oo6.a0 ? 12.0f : 16.0f), 0);
        ke keVar = new ke();
        keVar.b = new c03(wodVar, (byte) 1);
        wodVar.addOnAttachStateChangeListener(keVar);
        return wodVar;
    }

    public static SpannableStringBuilder i0(v23 v23Var) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String E0 = oo6.E0(v23Var.d);
        if (E0 != null) {
            spannableStringBuilder.append((CharSequence) E0).append((CharSequence) " ");
            spannableStringBuilder.setSpan(new u23((byte) 0), E0.length(), E0.length() + 1, 0);
        }
        spannableStringBuilder.append((CharSequence) v23Var.a);
        return spannableStringBuilder;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(fqd.v6));
        hashSet.add(Integer.valueOf(fqd.C6));
        hashSet.add(Integer.valueOf(fqd.X6));
        hashSet.add(Integer.valueOf(fqd.c6));
        hashSet.add(Integer.valueOf(fqd.n8));
        hashSet.add(Integer.valueOf(fqd.u8));
        hashSet.add(Integer.valueOf(fqd.p8));
        hashSet.add(Integer.valueOf(fqd.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setTitle(oo6.M0(2131752057, null));
        hrd.h(fqd.X5, null, this.actionBar);
        a aVar = this.actionBar;
        int i = fqd.A6;
        hrd.l(aVar, 1, i, null);
        hrd.l(this.actionBar, 3, fqd.o8, null);
        hrd.l(this.actionBar, 5, i, null);
        byte b = 8;
        this.actionBar.setActionBarMenuOnItemClick(new rk2(this, b));
        t7 a = this.actionBar.y().a(0, R.drawable.outline_header_search);
        a.N();
        a.L = new h40(this, b);
        a.setSearchFieldHint(oo6.M0(2131745398, null));
        this.actionBar.Q(fqd.v0(null, fqd.s6, false), true);
        this.actionBar.Q(fqd.v0(null, i, false), false);
        this.actionBar.setSearchCursorColor(fqd.v0(null, i, false));
        this.f = false;
        this.e = false;
        w23 w23Var = new w23(this, context, this.s, this.n);
        this.c = w23Var;
        this.d = new q62(this, context, w23Var.s);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        v94 v94Var = new v94(context, null);
        this.b = v94Var;
        v94Var.c();
        this.b.setShowAtCenter(true);
        this.b.setText(oo6.M0(2131747736, null));
        pn9 pn9Var = new pn9(context, null);
        this.a = pn9Var;
        pn9Var.setSectionsType(3);
        this.a.setEmptyView(this.b);
        this.a.setVerticalScrollBarEnabled(false);
        this.a.setFastScrollEnabled(0);
        this.a.setFastScrollVisible(true);
        this.a.setLayoutManager(new vh6(1, false));
        this.a.setAdapter(this.c);
        this.a.setVerticalScrollbarPosition(oo6.a0 ? 1 : 2);
        frameLayout.addView(this.a, hyg.c(-1.0f, -1));
        frameLayout.addView(this.b, hyg.c(-1.0f, -1));
        this.a.setOnItemClickListener(new t(this, (byte) 18));
        this.a.setOnScrollListener(new ss2(this, (byte) 4));
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new jrd(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.w8));
        arrayList.add(new jrd(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.x8));
        arrayList.add(new jrd(this.a, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.f7));
        arrayList.add(new jrd(this.a, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.g7));
        arrayList.add(new jrd(this.a, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.h7));
        arrayList.add(new jrd(this.b, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.W6));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return fr2.h(fqd.v0(null, fqd.X5, true)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        w23 w23Var = this.c;
        if (w23Var != null) {
            w23Var.X(false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.Q(fqd.v0(null, fqd.s6, false), true);
                a aVar2 = this.actionBar;
                int i = fqd.A6;
                aVar2.Q(fqd.v0(null, i, false), false);
                this.actionBar.setSearchCursorColor(fqd.v0(null, i, false));
            }
            pn9 pn9Var = this.a;
            if (pn9Var != null) {
                pn9Var.F1();
                if (this.a.getFastScroll() != null) {
                    this.a.getFastScroll().invalidate();
                }
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }
}
