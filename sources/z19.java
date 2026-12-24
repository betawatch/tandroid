// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class z19 extends i01 implements f38 {
    public static final /* synthetic */ int H1 = 0;
    public int A1;
    public float B1;
    public final x29 C1;
    public int D1;
    public int E1;
    public int F1;
    public p40 G1;
    public final e k1;
    public final q19 l1;
    public final ArrayList m1;
    public float n1;
    public float o1;
    public boolean p1;
    public final v19 q1;
    public final wga r1;
    public int s1;
    public final FrameLayout t1;
    public boolean u1;
    public final q0c v1;
    public final byte w1;
    public final boolean x1;
    public boolean y1;
    public int z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public z19(e eVar, Context context, int i, boolean z, int i2, boolean z2, x29 x29Var, h8c h8cVar) {
        super(1, h8cVar, context, false);
        final byte b = 0;
        ArrayList arrayList = new ArrayList();
        this.m1 = arrayList;
        this.D1 = j38.d4;
        this.k1 = eVar;
        this.C1 = x29Var;
        H(l8c.b5);
        this.w1 = i2;
        this.x1 = z2;
        this.v1 = r0c.h(cn.z2(null, R.raw.star_loader));
        if6 if6Var = new if6((byte) 13, getContext(), this);
        if (z || i2 == 35) {
            PremiumPreviewFragment.y0(i, arrayList, false);
            PremiumPreviewFragment.y0(i, arrayList, true);
        } else {
            PremiumPreviewFragment.z0(i, arrayList);
        }
        if (i2 == 40) {
            arrayList.clear();
            arrayList.add(new w29(40, R.drawable.gift, xo6.M0(2131750760, null), xo6.M0(2131750759, null)));
        }
        int i3 = 0;
        while (true) {
            if (i3 >= this.m1.size()) {
                i3 = 0;
                break;
            } else if (((w29) this.m1.get(i3)).a == i2) {
                break;
            } else {
                i3++;
            }
        }
        if (z2) {
            w29 w29Var = (w29) this.m1.get(i3);
            this.m1.clear();
            this.m1.add(w29Var);
            i3 = 0;
        }
        w29 w29Var2 = (w29) this.m1.get(i3);
        this.w0 = false;
        this.x0 = false;
        this.U0 = false;
        c29 c29Var = new c29(l8c.Jk, l8c.Kk, l8c.Lk, -1, null);
        c29Var.o = 1.1f;
        c29Var.p = 1.5f;
        c29Var.q = -0.2f;
        c29Var.m = true;
        wga wgaVar = new wga(this, getContext(), c29Var, (byte) 23);
        this.r1 = wgaVar;
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.t1 = frameLayout;
        frameLayout.setContentDescription(xo6.M0(2131751964, null));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(R.drawable.msg_close);
        int M = cn.M(12.0f);
        int p = or2.p(-1, 40);
        int p2 = or2.p(-1, 100);
        imageView.setBackground(l8c.h0(M, M, M, M, p, p2, p2));
        frameLayout.addView(imageView, mgf.e(24, 24, 17));
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: r19
            public final /* synthetic */ z19 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                z19 z19Var = this.b;
                switch (b2) {
                    case 0:
                        z19Var.dismiss();
                        break;
                    default:
                        z19Var.dismiss();
                        break;
                }
            }
        });
        if6Var.addView(wgaVar, mgf.t(-1, -2, 1, 0, 16, 0, 0));
        v19 v19Var = new v19(this, getContext());
        this.q1 = v19Var;
        v19Var.setOverScrollMode(2);
        v19Var.setOffscreenPageLimit(0);
        v19Var.setAdapter(new tn5(this, (byte) 2));
        this.z1 = i3;
        v19Var.setCurrentItem(i3);
        if6Var.addView(v19Var, mgf.d(-1, 100.0f, 0, 0.0f, 18.0f, 0.0f, 0.0f));
        if6Var.addView(frameLayout, mgf.d(52, 52.0f, 53, 0.0f, 24.0f, 0.0f, 0.0f));
        uz0 uz0Var = new uz0(getContext(), v19Var, this.m1.size());
        v19Var.b(new w19(this, uz0Var, b));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.addView(if6Var);
        linearLayout.setOrientation(1);
        int i4 = l8c.P8;
        int i5 = l8c.J9;
        uz0Var.n = i4;
        uz0Var.r = i5;
        if (!z2) {
            linearLayout.addView(uz0Var, mgf.t(this.m1.size() * 11, 5, 1, 0, 0, 0, 10));
        }
        final byte b2 = 1;
        q19 q19Var = new q19(h8cVar, getContext(), true);
        this.l1 = q19Var;
        q19Var.y.setOnClickListener(new jc3(this, eVar, z2, w29Var2, (byte) 6));
        q19Var.r.setOnClickListener(new View.OnClickListener(this) { // from class: r19
            public final /* synthetic */ z19 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                z19 z19Var = this.b;
                switch (b22) {
                    case 0:
                        z19Var.dismiss();
                        break;
                    default:
                        z19Var.dismiss();
                        break;
                }
            }
        });
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        frameLayout2.addView(q19Var, mgf.d(-1, 48.0f, 16, 16.0f, 0.0f, 16.0f, 0.0f));
        n9c.h(l8c.b5, h8cVar, frameLayout2);
        linearLayout.addView(frameLayout2, mgf.r(-1, 68, 80));
        if (i2 == 40) {
            q19Var.c(meb.k2(xo6.M0(2131743334, null)), true, false);
        } else if (hwc.h(i).p()) {
            q19Var.c(xo6.M0(2131747393, null), false, false);
        }
        ScrollView scrollView = new ScrollView(getContext());
        scrollView.addView(linearLayout);
        this.Q = scrollView;
        x57.e0(i).r1();
        A0();
        this.V0 = (byte) 83;
        x19 x19Var = new x19(this, getContext(), scrollView, getContext().getDrawable(R.drawable.header_shadow).mutate());
        this.b = x19Var;
        int i6 = this.v0;
        x19Var.setPadding(i6, this.u0 - 1, i6, 0);
    }

    @Override // i01
    public final boolean A() {
        int i = 0;
        while (true) {
            v19 v19Var = this.q1;
            if (i >= v19Var.getChildCount()) {
                return true;
            }
            y19 y19Var = (y19) v19Var.getChildAt(i);
            if (y19Var.a == this.z1) {
                if (y19Var.f instanceof hj0) {
                    return !((hj0) r1).b.canScrollVertically(-1);
                }
            }
            i++;
        }
    }

    public final void A0() {
        boolean z = this.y1;
        q19 q19Var = this.l1;
        if (z) {
            q19Var.n.setText(xo6.M0(2131754938, null));
            return;
        }
        if (!this.x1) {
            q19Var.n.setText(PremiumPreviewFragment.A0(this.a, this.C1));
            return;
        }
        byte b = this.w1;
        if (b == 4) {
            q19Var.n.setText(xo6.M0(2131743305, null));
            q19Var.setIcon(R.raw.unlock_icon);
        } else if (b != 10) {
            q19Var.n.setText(xo6.M0(2131754938, null));
        } else {
            q19Var.n.setText(xo6.M0(2131743306, null));
            q19Var.setIcon(R.raw.unlock_icon);
        }
    }

    public final void B0() {
        this.y1 = true;
        q19 q19Var = this.l1;
        q19Var.w = false;
        q19Var.d(true);
        A0();
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.s5 || i == j38.p5) {
            A0();
            return;
        }
        if (i == j38.o5) {
            boolean p = hwc.h(this.a).p();
            q19 q19Var = this.l1;
            if (p) {
                q19Var.c(xo6.M0(2131747393, null), false, true);
            } else {
                q19Var.w = false;
                q19Var.d(true);
            }
        }
    }

    @Override // i01, android.app.Dialog, android.content.DialogInterface, vi0
    public final void dismiss() {
        super.dismiss();
        j38.e().n(this, j38.s5);
        j38.f(this.a).n(this, j38.p5);
        j38.f(this.a).n(this, j38.o5);
        j38.e().k(j38.m1, 16);
    }

    @Override // i01
    public final boolean f0() {
        v19 v19Var = this.q1;
        if (v19Var.getChildCount() > 0) {
            ViewGroup viewGroup = ((y19) v19Var.getChildAt(0)).f;
            if (viewGroup instanceof m19) {
                m19 m19Var = (m19) viewGroup;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(r0.getMeasuredWidth(), 0.0f);
                m19Var.setOffset(r0.getMeasuredWidth());
                this.u1 = true;
                ofFloat.addUpdateListener(new xg0(m19Var, (byte) 10));
                ofFloat.addListener(new fh8((Object) this, (Object) m19Var, (byte) 3));
                ofFloat.setDuration(500L);
                ofFloat.setStartDelay(100L);
                ofFloat.setInterpolator(m93.h);
                ofFloat.start();
            }
        }
        return false;
    }

    @Override // i01, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        j38.e().b(this, j38.s5);
        j38.f(this.a).b(this, j38.p5);
        j38.f(this.a).b(this, j38.o5);
        p40 p40Var = new p40((byte) 4, getContext(), this);
        this.G1 = p40Var;
        n9c.h(l8c.b5, this.K0, p40Var);
        n9c.l(this.G1, 5, l8c.A6, this.K0);
        n9c.l(this.G1, 3, l8c.t8, this.K0);
        p40 p40Var2 = this.G1;
        int i = l8c.s8;
        n9c.l(p40Var2, 1, i, this.K0);
        n9c.b(this.G1, i, this.K0, true);
        this.G1.setCastShadows(true);
        this.G1.setExtraHeight(cn.M(2.0f));
        this.G1.setBackButtonImage(R.drawable.ic_ab_back);
        this.G1.setActionBarMenuOnItemClick(new b56(this, (byte) 27));
        this.b.addView(this.G1, mgf.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        ((FrameLayout.LayoutParams) this.G1.getLayoutParams()).topMargin = (-this.u0) - cn.M(2.0f);
        cn.X3(this.G1, false, 1.0f, true, false);
        int i2 = this.z1;
        ArrayList arrayList = this.m1;
        if (((w29) arrayList.get(i2)).a == 14) {
            this.G1.setTitle(xo6.M0(2131743251, null));
            this.G1.requestLayout();
            return;
        }
        if (((w29) arrayList.get(this.z1)).a == 28) {
            this.G1.setTitle(xo6.M0(2131743698, null));
            this.G1.requestLayout();
            return;
        }
        byte b = ((w29) arrayList.get(this.z1)).a;
        p40 p40Var3 = this.G1;
        if (b == 40) {
            p40Var3.setTitle(xo6.M0(2131750760, null));
            this.G1.requestLayout();
        } else {
            p40Var3.setTitle(xo6.M0(2131751272, null));
            this.G1.requestLayout();
        }
    }

    @Override // i01, android.app.Dialog
    public final void show() {
        super.show();
        j38.e().k(j38.l1, 16);
    }

    public final void z0() {
        v19 v19Var;
        View m;
        View m2;
        int i = -1;
        int i2 = -1;
        int i3 = 0;
        while (true) {
            v19Var = this.q1;
            if (i3 >= v19Var.getChildCount()) {
                break;
            }
            y19 y19Var = (y19) v19Var.getChildAt(i3);
            int i4 = y19Var.a;
            ViewGroup viewGroup = y19Var.f;
            if (i4 == this.z1 && (viewGroup instanceof hj0) && ((m2 = ((hj0) viewGroup).c.m(0)) == null || (i = m2.getTop()) < 0)) {
                i = 0;
            }
            if (y19Var.a == this.A1 && (viewGroup instanceof hj0) && ((m = ((hj0) viewGroup).c.m(0)) == null || (i2 = m.getTop()) < 0)) {
                i2 = 0;
            }
            i3++;
        }
        int i5 = this.E1;
        if (i >= 0) {
            float f = 1.0f - this.B1;
            i5 = Math.min(i5, (int) rl4.z(1.0f, f, i5, i * f));
        }
        if (i2 >= 0) {
            float f2 = this.B1;
            i5 = Math.min(i5, (int) rl4.z(1.0f, f2, this.E1, i2 * f2));
        }
        float f3 = 1.0f - this.o1;
        FrameLayout frameLayout = this.t1;
        frameLayout.setAlpha(f3);
        if (this.n1 == 1.0f) {
            frameLayout.setVisibility(4);
        } else {
            frameLayout.setVisibility(0);
        }
        boolean z = this.p1;
        wga wgaVar = this.r1;
        wgaVar.setTranslationX((z ? wgaVar.getMeasuredWidth() : -wgaVar.getMeasuredWidth()) * this.o1);
        if (i5 != this.F1) {
            this.F1 = i5;
            for (int i6 = 0; i6 < v19Var.getChildCount(); i6++) {
                if (!((y19) v19Var.getChildAt(i6)).h) {
                    v19Var.getChildAt(i6).setTranslationY(this.F1);
                }
            }
            wgaVar.setTranslationY(this.F1);
            frameLayout.setTranslationY(this.F1);
            this.b.invalidate();
            cn.X3(this.G1, this.F1 < cn.M(this.w1 == 40 ? 5.0f : 30.0f), 1.0f, true, true);
        }
    }

    public z19(e eVar, int i, boolean z) {
        this(eVar, eVar.getContext(), eVar.getCurrentAccount(), false, i, z, null);
    }

    public z19(e eVar, Context context, int i, int i2, boolean z) {
        this(eVar, context, i, false, i2, z, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public z19(e eVar, Context context, int i, boolean z, int i2, boolean z2, x29 x29Var) {
        this(eVar, context, i, z, i2, z2, x29Var, r0);
        h8c h8cVar;
        if (eVar == null) {
            h8cVar = null;
        } else if (eVar.getLastStoryViewer() != null && !eVar.getLastStoryViewer().K0) {
            h8cVar = eVar.getLastStoryViewer().H;
        } else {
            h8cVar = eVar.getResourceProvider();
        }
    }

    public z19(int i, h8c h8cVar, Context context) {
        this(null, context, hwc.w0, false, i, true, null, h8cVar);
    }
}
