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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class vy2 extends e {
    public ra9 a;
    public n34 b;
    public sy2 c;
    public r32 d;
    public boolean e;
    public boolean f;
    public final boolean h;
    public boolean n;
    public uy2 r;
    public final ArrayList s;

    public vy2(ArrayList arrayList, boolean z) {
        super(null);
        if (arrayList != null && !arrayList.isEmpty()) {
            this.s = new ArrayList(arrayList);
        }
        this.h = z;
    }

    public static oqb Y(Context context) {
        oqb oqbVar = new oqb(context);
        oqbVar.setPadding(hl.M(xd6.a0 ? 16.0f : 12.0f), 0, hl.M(xd6.a0 ? 12.0f : 16.0f), 0);
        xc xcVar = new xc();
        xcVar.b = new yv2(oqbVar, (byte) 1);
        oqbVar.addOnAttachStateChangeListener(xcVar);
        return oqbVar;
    }

    public static SpannableStringBuilder Z(ry2 ry2Var) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String E0 = xd6.E0(ry2Var.d);
        if (E0 != null) {
            spannableStringBuilder.append((CharSequence) E0).append((CharSequence) " ");
            spannableStringBuilder.setSpan(new qy2((byte) 0), E0.length(), E0.length() + 1, 0);
        }
        spannableStringBuilder.append((CharSequence) ry2Var.a);
        return spannableStringBuilder;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xrb.B6));
        hashSet.add(Integer.valueOf(xrb.I6));
        hashSet.add(Integer.valueOf(xrb.d7));
        hashSet.add(Integer.valueOf(xrb.i6));
        hashSet.add(Integer.valueOf(xrb.t8));
        hashSet.add(Integer.valueOf(xrb.A8));
        hashSet.add(Integer.valueOf(xrb.v8));
        hashSet.add(Integer.valueOf(xrb.s8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setTitle(xd6.M0(2131752091, null));
        vsb.h(xrb.d6, null, this.actionBar);
        a aVar = this.actionBar;
        int i = xrb.G6;
        vsb.l(aVar, 1, i, null);
        vsb.l(this.actionBar, 3, xrb.u8, null);
        vsb.l(this.actionBar, 5, i, null);
        byte b = 8;
        this.actionBar.setActionBarMenuOnItemClick(new ug2(this, b));
        r7 a = this.actionBar.t().a(0, R.drawable.outline_header_search);
        a.N();
        a.I = new q10(this, b);
        a.setSearchFieldHint(xd6.M0(2131745556, null));
        this.actionBar.L(xrb.w0(null, xrb.y6, false), true);
        this.actionBar.L(xrb.w0(null, i, false), false);
        this.actionBar.setSearchCursorColor(xrb.w0(null, i, false));
        this.f = false;
        this.e = false;
        sy2 sy2Var = new sy2(this, context, this.s, this.n);
        this.c = sy2Var;
        this.d = new r32(this, context, sy2Var.s);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        n34 n34Var = new n34(context, null);
        this.b = n34Var;
        n34Var.c();
        this.b.setShowAtCenter(true);
        this.b.setText(xd6.M0(2131747890, null));
        ra9 ra9Var = new ra9(context, null);
        this.a = ra9Var;
        ra9Var.setSectionsType(3);
        this.a.setEmptyView(this.b);
        this.a.setVerticalScrollBarEnabled(false);
        this.a.setFastScrollEnabled(0);
        this.a.setFastScrollVisible(true);
        this.a.setLayoutManager(new e76(1, false));
        this.a.setAdapter(this.c);
        byte b2 = 2;
        this.a.setVerticalScrollbarPosition(xd6.a0 ? 1 : 2);
        frameLayout.addView(this.a, rwe.c(-1.0f, -1));
        frameLayout.addView(this.b, rwe.c(-1.0f, -1));
        this.a.setOnItemClickListener(new u(this, (byte) 17));
        this.a.setOnScrollListener(new dp2(this, b2));
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new xsb(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.C8));
        arrayList.add(new xsb(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.D8));
        arrayList.add(new xsb(this.a, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.l7));
        arrayList.add(new xsb(this.a, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.m7));
        arrayList.add(new xsb(this.a, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.n7));
        arrayList.add(new xsb(this.b, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.c7));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return fn2.h(xrb.w0(null, xrb.d6, true)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        sy2 sy2Var = this.c;
        if (sy2Var != null) {
            sy2Var.X(false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.L(xrb.w0(null, xrb.y6, false), true);
                a aVar2 = this.actionBar;
                int i = xrb.G6;
                aVar2.L(xrb.w0(null, i, false), false);
                this.actionBar.setSearchCursorColor(xrb.w0(null, i, false));
            }
            ra9 ra9Var = this.a;
            if (ra9Var != null) {
                ra9Var.A1();
                if (this.a.getFastScroll() != null) {
                    this.a.getFastScroll().invalidate();
                }
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }
}
