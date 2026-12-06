// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class y82 extends p22 implements kvb, ut7, wa4 {
    public final in0 J;
    public final FrameLayout K;
    public final xu L;
    public final d42 M;
    public final HashSet N;
    public final v82 O;
    public final w82 P;
    public final j54 Q;
    public final t22 R;
    public final z22 S;

    public y82(b32 b32Var, nvb nvbVar, Context context) {
        super(b32Var, nvbVar, context);
        this.J = new in0(0, this, n63.h, 380L, false);
        this.N = new HashSet();
        this.P = new w82(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.K = frameLayout;
        t22 t22Var = new t22(this.d, nvbVar, context);
        this.R = t22Var;
        byte b = 19;
        z22 z22Var = new z22(context, this.d, new gf1(t22Var, b));
        this.S = z22Var;
        t22Var.setPadding(ul.M(4.0f), ul.M(4.0f), ul.M(4.0f), ul.M(4.0f));
        byte b2 = 9;
        d7 d7Var = new d7(this, b2);
        n7 n7Var = t22Var.r;
        n7Var.addTextChangedListener(d7Var);
        n7Var.setHint(fg6.M0(2131752630, null));
        frameLayout.addView(z22Var, n0f.g());
        FrameLayout.LayoutParams d = n0f.d(-1, 48.0f, 51, 7.0f, 8.0f, 7.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d).topMargin += this.d.T.c;
        frameLayout.addView(t22Var, d);
        j54 j54Var = new j54(context, nvbVar);
        this.Q = j54Var;
        j54Var.c();
        addView(j54Var, n0f.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        xu xuVar = new xu(this, context, nvbVar, (byte) 11);
        this.L = xuVar;
        xuVar.y1();
        setBlur3Capture(xuVar);
        this.r = true;
        this.n = true;
        yt7.e().h(xuVar, yt7.n4, new og2(this, b));
        xuVar.setClipToPadding(false);
        getContext();
        d42 d42Var = new d42(this, ul.M(9.0f), xuVar, (byte) 4);
        this.M = d42Var;
        xuVar.setLayoutManager(d42Var);
        d42Var.P = false;
        xuVar.setHorizontalScrollBarEnabled(false);
        xuVar.setVerticalScrollBarEnabled(false);
        xuVar.setClipToPadding(false);
        addView(xuVar, n0f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        v82 v82Var = new v82(this, context);
        this.O = v82Var;
        xuVar.setAdapter(v82Var);
        qwb.l(xuVar, 21, svb.A5, nvbVar);
        xuVar.setOnItemClickListener(new u(this, b2));
        xuVar.setOnScrollListener(new y(this, (byte) 23));
        FrameLayout.LayoutParams e = n0f.e(-1, 60, 51);
        ((ViewGroup.MarginLayoutParams) e).height += this.d.T.c;
        addView(frameLayout, e);
        d0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCurrentTop() {
        xu xuVar = this.L;
        if (xuVar.getChildCount() == 0) {
            return -1000;
        }
        int i = 0;
        View childAt = xuVar.getChildAt(0);
        md9 md9Var = (md9) xuVar.H(childAt);
        if (md9Var == null) {
            return -1000;
        }
        int paddingTop = xuVar.getPaddingTop();
        if (md9Var.b() == 0 && childAt.getTop() >= 0) {
            i = childAt.getTop();
        }
        return paddingTop - i;
    }

    @Override // p22
    public final void N(int i, int i2) {
        int i3;
        b32 b32Var = this.d;
        if (b32Var.y2.J() > ul.M(20.0f)) {
            i3 = ul.M(8.0f);
            b32Var.J = false;
        } else {
            i3 = b32Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1;
            b32Var.J = true;
        }
        this.L.x1(0, i3 + b32Var.T.c, 0, this.f);
    }

    @Override // p22
    public final void T(p22 p22Var) {
        this.M.g1(0, 0);
    }

    @Override // p22
    public final void V() {
        this.L.C0(0);
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.U7));
        hashSet.add(Integer.valueOf(svb.T7));
        hashSet.add(Integer.valueOf(svb.S7));
        hashSet.add(Integer.valueOf(svb.R7));
        hashSet.add(Integer.valueOf(svb.Q7));
        hashSet.add(Integer.valueOf(svb.P7));
        hashSet.add(Integer.valueOf(svb.O7));
        hashSet.add(Integer.valueOf(svb.J7));
        hashSet.add(Integer.valueOf(svb.q5));
        hashSet.add(Integer.valueOf(svb.d7));
        hashSet.add(Integer.valueOf(svb.i6));
    }

    public final void d0() {
        this.Q.setVisibility(this.L.getAdapter().b() == 2 ? 0 : 8);
        e0();
    }

    public final void e0() {
        View childAt;
        j54 j54Var = this.Q;
        if (j54Var.getVisibility() != 0 || (childAt = this.L.getChildAt(0)) == null) {
            return;
        }
        j54Var.setTranslationY((childAt.getTop() + (j54Var.getMeasuredHeight() - getMeasuredHeight())) / 2);
    }

    @Override // p22
    public int getCurrentItemTop() {
        xu xuVar = this.L;
        if (xuVar.getChildCount() <= 0) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        View childAt = xuVar.getChildAt(0);
        md9 md9Var = (md9) xuVar.H(childAt);
        int top = (childAt.getTop() - this.d.T.c) - ul.M(8.0f);
        int i = (top <= 0 || md9Var == null || md9Var.b() != 0) ? 0 : top;
        in0 in0Var = this.J;
        if (top < 0 || md9Var == null || md9Var.b() != 0) {
            in0Var.a(true, true);
            top = i;
        } else {
            in0Var.a(false, true);
        }
        this.K.setTranslationY(top);
        return ul.M(12.0f) + top;
    }

    @Override // p22
    public int getFirstOffset() {
        return ul.M(4.0f) + getListTopPadding();
    }

    @Override // p22
    public int getListTopPadding() {
        return this.L.getPaddingTop();
    }

    @Override // p22
    public int getSelectedItemsCount() {
        return 0;
    }

    @Override // p22
    public ArrayList<swb> getThemeDescriptions() {
        ArrayList<swb> arrayList = new ArrayList<>();
        arrayList.add(new swb(this.Q, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.c7));
        arrayList.add(new swb(this.Q, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.h6));
        int i = svb.q5;
        arrayList.add(new swb(this.L, 0, new Class[]{x82.class}, new String[]{"nameTextView"}, (Drawable[]) null, (rwb) null, i));
        return arrayList;
    }

    @Override // p22
    public final void j(ArrayList arrayList) {
        arrayList.add(this.Q);
        super.j(arrayList);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        e0();
    }

    @Override // wa4
    public final void q(int i, float f, float f2, xa4 xa4Var) {
        if (i == 0) {
            this.S.setFadeAlpha(f);
        }
    }

    @Override // p22
    public final boolean s() {
        return this.R.h();
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    public void setupBlurredSearchField(nm0 nm0Var) {
        t22 t22Var = this.R;
        if (t22Var != null) {
            t22Var.setupBlurredBackground(nm0Var.c(t22Var, c2e.a(this.c), false));
        }
    }

    @Override // kvb
    public final void updateColors() {
    }

    @Override // p22
    public final void w() {
    }

    @Override // wa4
    public final void J(float f, int i) {
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
    }
}
