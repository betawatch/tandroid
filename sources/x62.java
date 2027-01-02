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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class x62 extends t02 implements xue, fq7, s84 {
    public final wn0 M;
    public final FrameLayout N;
    public final pv O;
    public final h22 P;
    public final HashSet Q;
    public final u62 R;
    public final v62 S;
    public final q24 T;
    public final x02 U;
    public final d12 V;

    public x62(f12 f12Var, ave aveVar, Context context) {
        super(f12Var, aveVar, context);
        this.M = new wn0(0, this, q33.h, 380L, false);
        this.Q = new HashSet();
        this.S = new v62(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.N = frameLayout;
        x02 x02Var = new x02(this.d, aveVar, context);
        this.U = x02Var;
        d12 d12Var = new d12(context, this.d, new rc1((Object) x02Var, (byte) 21));
        this.V = d12Var;
        x02Var.setPadding(pm.M(4.0f), pm.M(4.0f), pm.M(4.0f), pm.M(4.0f));
        u uVar = new u(this, (byte) 13);
        n7 n7Var = x02Var.r;
        n7Var.addTextChangedListener(uVar);
        n7Var.setHint(md6.M0(2131752599, null));
        frameLayout.addView(d12Var, f2i.g());
        FrameLayout.LayoutParams d = f2i.d(-1, 48.0f, 51, 7.0f, 8.0f, 7.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d).topMargin += this.d.W.c;
        frameLayout.addView(x02Var, d);
        q24 q24Var = new q24(context, aveVar);
        this.T = q24Var;
        q24Var.c();
        addView(q24Var, f2i.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        pv pvVar = new pv(this, context, aveVar, (byte) 11);
        this.O = pvVar;
        pvVar.z1();
        setBlur3Capture(pvVar);
        this.r = true;
        this.n = true;
        jq7.e().h(pvVar, jq7.r4, new fe2(this, (byte) 19));
        pvVar.setClipToPadding(false);
        getContext();
        h22 h22Var = new h22(this, pm.M(9.0f), pvVar, (byte) 4);
        this.P = h22Var;
        pvVar.setLayoutManager(h22Var);
        h22Var.P = false;
        pvVar.setHorizontalScrollBarEnabled(false);
        pvVar.setVerticalScrollBarEnabled(false);
        pvVar.setClipToPadding(false);
        addView(pvVar, f2i.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        u62 u62Var = new u62(this, context);
        this.R = u62Var;
        pvVar.setAdapter(u62Var);
        fwe.l(pvVar, 21, eve.u5, aveVar);
        pvVar.setOnItemClickListener(new t(this, (byte) 10));
        pvVar.setOnScrollListener(new x(this, (byte) 24));
        FrameLayout.LayoutParams e = f2i.e(-1, 60, 51);
        ((ViewGroup.MarginLayoutParams) e).height += this.d.W.c;
        addView(frameLayout, e);
        d0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCurrentTop() {
        pv pvVar = this.O;
        if (pvVar.getChildCount() == 0) {
            return -1000;
        }
        int i = 0;
        View childAt = pvVar.getChildAt(0);
        k79 k79Var = (k79) pvVar.J(childAt);
        if (k79Var == null) {
            return -1000;
        }
        int paddingTop = pvVar.getPaddingTop();
        if (k79Var.b() == 0 && childAt.getTop() >= 0) {
            i = childAt.getTop();
        }
        return paddingTop - i;
    }

    @Override // s84
    public final void K(int i, float f, float f2, t84 t84Var) {
        if (i == 0) {
            this.V.setFadeAlpha(f);
        }
    }

    @Override // t02
    public final void M(int i, int i2) {
        int i3;
        f12 f12Var = this.d;
        if (f12Var.B2.J() > pm.M(20.0f)) {
            i3 = pm.M(8.0f);
            f12Var.M = false;
        } else {
            i3 = f12Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1;
            f12Var.M = true;
        }
        this.O.y1(0, i3 + f12Var.W.c, 0, this.f);
    }

    @Override // t02
    public final void T(t02 t02Var) {
        this.P.g1(0, 0);
    }

    @Override // t02
    public final void V() {
        this.O.E0(0);
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.O7));
        hashSet.add(Integer.valueOf(eve.N7));
        hashSet.add(Integer.valueOf(eve.M7));
        hashSet.add(Integer.valueOf(eve.L7));
        hashSet.add(Integer.valueOf(eve.K7));
        hashSet.add(Integer.valueOf(eve.J7));
        hashSet.add(Integer.valueOf(eve.I7));
        hashSet.add(Integer.valueOf(eve.D7));
        hashSet.add(Integer.valueOf(eve.k5));
        hashSet.add(Integer.valueOf(eve.X6));
        hashSet.add(Integer.valueOf(eve.c6));
    }

    public final void d0() {
        this.T.setVisibility(this.O.getAdapter().b() == 2 ? 0 : 8);
        e0();
    }

    public final void e0() {
        View childAt;
        q24 q24Var = this.T;
        if (q24Var.getVisibility() != 0 || (childAt = this.O.getChildAt(0)) == null) {
            return;
        }
        q24Var.setTranslationY((childAt.getTop() + (q24Var.getMeasuredHeight() - getMeasuredHeight())) / 2);
    }

    @Override // t02
    public int getCurrentItemTop() {
        pv pvVar = this.O;
        if (pvVar.getChildCount() <= 0) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        View childAt = pvVar.getChildAt(0);
        k79 k79Var = (k79) pvVar.J(childAt);
        int top = (childAt.getTop() - this.d.W.c) - pm.M(8.0f);
        int i = (top <= 0 || k79Var == null || k79Var.b() != 0) ? 0 : top;
        wn0 wn0Var = this.M;
        if (top < 0 || k79Var == null || k79Var.b() != 0) {
            wn0Var.a(true, true);
            top = i;
        } else {
            wn0Var.a(false, true);
        }
        this.N.setTranslationY(top);
        return pm.M(12.0f) + top;
    }

    @Override // t02
    public int getFirstOffset() {
        return pm.M(4.0f) + getListTopPadding();
    }

    @Override // t02
    public int getListTopPadding() {
        return this.O.getPaddingTop();
    }

    @Override // t02
    public int getSelectedItemsCount() {
        return 0;
    }

    @Override // t02
    public ArrayList<hwe> getThemeDescriptions() {
        ArrayList<hwe> arrayList = new ArrayList<>();
        arrayList.add(new hwe(this.T, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.W6));
        arrayList.add(new hwe(this.T, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.b6));
        int i = eve.k5;
        arrayList.add(new hwe(this.O, 0, new Class[]{w62.class}, new String[]{"nameTextView"}, (Drawable[]) null, (gwe) null, i));
        return arrayList;
    }

    @Override // t02
    public final void j(ArrayList arrayList) {
        arrayList.add(this.T);
        super.j(arrayList);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        e0();
    }

    @Override // t02
    public final boolean s() {
        return this.U.h();
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    public void setupBlurredSearchField(bn0 bn0Var) {
        x02 x02Var = this.U;
        if (x02Var != null) {
            x02Var.setupBlurredBackground(bn0Var.c(x02Var, n3h.a(this.c), false));
        }
    }

    @Override // xue
    public final void updateColors() {
    }

    @Override // t02
    public final void w() {
    }

    @Override // s84
    public final void f0(float f, int i) {
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
    }
}
