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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class v82 extends i22 implements h0c, tw7, nb4 {
    public final mn0 J;
    public final FrameLayout K;
    public final cv L;
    public final x32 M;
    public final HashSet N;
    public final s82 O;
    public final t82 P;
    public final a64 Q;
    public final m22 R;
    public final s22 S;

    public v82(u22 u22Var, k0c k0cVar, Context context) {
        super(u22Var, k0cVar, context);
        this.J = new mn0(0, this, a73.h, 380L, false);
        this.N = new HashSet();
        this.P = new t82(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.K = frameLayout;
        m22 m22Var = new m22(this.d, k0cVar, context);
        this.R = m22Var;
        s22 s22Var = new s22(context, this.d, new bf1((Object) m22Var, (byte) 19));
        this.S = s22Var;
        m22Var.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
        d7 d7Var = new d7(this, (byte) 8);
        n7 n7Var = m22Var.r;
        n7Var.addTextChangedListener(d7Var);
        n7Var.setHint(wi6.M0(2131752631, null));
        frameLayout.addView(s22Var, n6f.g());
        FrameLayout.LayoutParams d = n6f.d(-1, 48.0f, 51, 7.0f, 8.0f, 7.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d).topMargin += this.d.T.c;
        frameLayout.addView(m22Var, d);
        a64 a64Var = new a64(context, k0cVar);
        this.Q = a64Var;
        a64Var.c();
        addView(a64Var, n6f.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        cv cvVar = new cv(this, context, k0cVar, (byte) 11);
        this.L = cvVar;
        cvVar.z1();
        setBlur3Capture(cvVar);
        this.r = true;
        this.n = true;
        xw7.e().h(cvVar, xw7.q4, new ah2(this, (byte) 20));
        cvVar.setClipToPadding(false);
        getContext();
        x32 x32Var = new x32(this, bm.M(9.0f), cvVar, (byte) 4);
        this.M = x32Var;
        cvVar.setLayoutManager(x32Var);
        x32Var.P = false;
        cvVar.setHorizontalScrollBarEnabled(false);
        cvVar.setVerticalScrollBarEnabled(false);
        cvVar.setClipToPadding(false);
        addView(cvVar, n6f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        s82 s82Var = new s82(this, context);
        this.O = s82Var;
        cvVar.setAdapter(s82Var);
        r1c.l(cvVar, 21, p0c.u5, k0cVar);
        cvVar.setOnItemClickListener(new u(this, (byte) 9));
        cvVar.setOnScrollListener(new y(this, (byte) 23));
        FrameLayout.LayoutParams e = n6f.e(-1, 60, 51);
        ((ViewGroup.MarginLayoutParams) e).height += this.d.T.c;
        addView(frameLayout, e);
        d0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCurrentTop() {
        cv cvVar = this.L;
        if (cvVar.getChildCount() == 0) {
            return -1000;
        }
        int i = 0;
        View childAt = cvVar.getChildAt(0);
        lh9 lh9Var = (lh9) cvVar.J(childAt);
        if (lh9Var == null) {
            return -1000;
        }
        int paddingTop = cvVar.getPaddingTop();
        if (lh9Var.b() == 0 && childAt.getTop() >= 0) {
            i = childAt.getTop();
        }
        return paddingTop - i;
    }

    @Override // i22
    public final void N(int i, int i2) {
        int i3;
        u22 u22Var = this.d;
        if (u22Var.y2.J() > bm.M(20.0f)) {
            i3 = bm.M(8.0f);
            u22Var.J = false;
        } else {
            i3 = u22Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1;
            u22Var.J = true;
        }
        this.L.y1(0, i3 + u22Var.T.c, 0, this.f);
    }

    @Override // i22
    public final void T(i22 i22Var) {
        this.M.g1(0, 0);
    }

    @Override // i22
    public final void V() {
        this.L.E0(0);
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.O7));
        hashSet.add(Integer.valueOf(p0c.N7));
        hashSet.add(Integer.valueOf(p0c.M7));
        hashSet.add(Integer.valueOf(p0c.L7));
        hashSet.add(Integer.valueOf(p0c.K7));
        hashSet.add(Integer.valueOf(p0c.J7));
        hashSet.add(Integer.valueOf(p0c.I7));
        hashSet.add(Integer.valueOf(p0c.D7));
        hashSet.add(Integer.valueOf(p0c.k5));
        hashSet.add(Integer.valueOf(p0c.X6));
        hashSet.add(Integer.valueOf(p0c.c6));
    }

    public final void d0() {
        this.Q.setVisibility(this.L.getAdapter().b() == 2 ? 0 : 8);
        e0();
    }

    public final void e0() {
        View childAt;
        a64 a64Var = this.Q;
        if (a64Var.getVisibility() != 0 || (childAt = this.L.getChildAt(0)) == null) {
            return;
        }
        a64Var.setTranslationY((childAt.getTop() + (a64Var.getMeasuredHeight() - getMeasuredHeight())) / 2);
    }

    @Override // i22
    public int getCurrentItemTop() {
        cv cvVar = this.L;
        if (cvVar.getChildCount() <= 0) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        View childAt = cvVar.getChildAt(0);
        lh9 lh9Var = (lh9) cvVar.J(childAt);
        int top = (childAt.getTop() - this.d.T.c) - bm.M(8.0f);
        int i = (top <= 0 || lh9Var == null || lh9Var.b() != 0) ? 0 : top;
        mn0 mn0Var = this.J;
        if (top < 0 || lh9Var == null || lh9Var.b() != 0) {
            mn0Var.a(true, true);
            top = i;
        } else {
            mn0Var.a(false, true);
        }
        this.K.setTranslationY(top);
        return bm.M(12.0f) + top;
    }

    @Override // i22
    public int getFirstOffset() {
        return bm.M(4.0f) + getListTopPadding();
    }

    @Override // i22
    public int getListTopPadding() {
        return this.L.getPaddingTop();
    }

    @Override // i22
    public int getSelectedItemsCount() {
        return 0;
    }

    @Override // i22
    public ArrayList<t1c> getThemeDescriptions() {
        ArrayList<t1c> arrayList = new ArrayList<>();
        arrayList.add(new t1c(this.Q, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.W6));
        arrayList.add(new t1c(this.Q, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.b6));
        int i = p0c.k5;
        arrayList.add(new t1c(this.L, 0, new Class[]{u82.class}, new String[]{"nameTextView"}, (Drawable[]) null, (s1c) null, i));
        return arrayList;
    }

    @Override // i22
    public final void j(ArrayList arrayList) {
        arrayList.add(this.Q);
        super.j(arrayList);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        e0();
    }

    @Override // i22
    public final boolean s() {
        return this.R.h();
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    public void setupBlurredSearchField(sm0 sm0Var) {
        m22 m22Var = this.R;
        if (m22Var != null) {
            m22Var.setupBlurredBackground(sm0Var.c(m22Var, v7e.a(this.c), false));
        }
    }

    @Override // nb4
    public final void y(int i, float f, float f2, ob4 ob4Var) {
        if (i == 0) {
            this.S.setFadeAlpha(f);
        }
    }

    @Override // h0c
    public final void updateColors() {
    }

    @Override // i22
    public final void w() {
    }

    @Override // nb4
    public final void o0(float f, int i) {
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
    }
}
