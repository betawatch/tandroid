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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ys8 extends vy0 implements zu7 {
    public static final /* synthetic */ int E1 = 0;
    public int A1;
    public int B1;
    public int C1;
    public f30 D1;
    public final e h1;
    public final ps8 i1;
    public final ArrayList j1;
    public float k1;
    public float l1;
    public boolean m1;
    public final us8 n1;
    public final pu o1;
    public int p1;
    public final FrameLayout q1;
    public boolean r1;
    public final tob s1;
    public final byte t1;
    public final boolean u1;
    public boolean v1;
    public int w1;
    public int x1;
    public float y1;
    public final vt8 z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ys8(e eVar, Context context, int i, boolean z, int i2, boolean z2, vt8 vt8Var, iwb iwbVar) {
        super(1, iwbVar, context, false);
        final byte b = 0;
        ArrayList arrayList = new ArrayList();
        this.j1 = arrayList;
        this.A1 = dv7.d4;
        this.h1 = eVar;
        this.z1 = vt8Var;
        I(nwb.h5);
        this.t1 = i2;
        this.u1 = z2;
        this.s1 = uob.h(bm.y2(null, R.raw.star_loader));
        i46 i46Var = new i46((byte) 14, getContext(), this);
        if (z || i2 == 35) {
            PremiumPreviewFragment.q0(i, arrayList, false);
            PremiumPreviewFragment.q0(i, arrayList, true);
        } else {
            PremiumPreviewFragment.r0(i, arrayList);
        }
        if (i2 == 40) {
            arrayList.clear();
            arrayList.add(new ut8(40, R.drawable.gift, kh6.M0(2131750795, null), kh6.M0(2131750794, null)));
        }
        int i3 = 0;
        while (true) {
            if (i3 >= this.j1.size()) {
                i3 = 0;
                break;
            } else if (((ut8) this.j1.get(i3)).a == i2) {
                break;
            } else {
                i3++;
            }
        }
        if (z2) {
            ut8 ut8Var = (ut8) this.j1.get(i3);
            this.j1.clear();
            this.j1.add(ut8Var);
            i3 = 0;
        }
        ut8 ut8Var2 = (ut8) this.j1.get(i3);
        this.t0 = false;
        this.u0 = false;
        this.R0 = false;
        bt8 bt8Var = new bt8(nwb.Pk, nwb.Qk, nwb.Rk, -1, null);
        bt8Var.o = 1.1f;
        bt8Var.p = 1.5f;
        bt8Var.q = -0.2f;
        bt8Var.m = true;
        pu puVar = new pu(this, getContext(), bt8Var, (byte) 22);
        this.o1 = puVar;
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.q1 = frameLayout;
        frameLayout.setContentDescription(kh6.M0(2131751999, null));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(R.drawable.msg_close);
        int M = bm.M(12.0f);
        int o = vo2.o(-1, 40);
        int o2 = vo2.o(-1, 100);
        imageView.setBackground(nwb.i0(M, M, M, M, o, o2, o2));
        frameLayout.addView(imageView, k1f.e(24, 24, 17));
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: qs8
            public final /* synthetic */ ys8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                ys8 ys8Var = this.b;
                switch (b2) {
                    case 0:
                        ys8Var.dismiss();
                        break;
                    default:
                        ys8Var.dismiss();
                        break;
                }
            }
        });
        i46Var.addView(puVar, k1f.t(-1, -2, 1, 0, 16, 0, 0));
        us8 us8Var = new us8(this, getContext());
        this.n1 = us8Var;
        us8Var.setOverScrollMode(2);
        us8Var.setOffscreenPageLimit(0);
        us8Var.setAdapter(new tg5(this, (byte) 2));
        this.w1 = i3;
        us8Var.setCurrentItem(i3);
        i46Var.addView(us8Var, k1f.d(-1, 100.0f, 0, 0.0f, 18.0f, 0.0f, 0.0f));
        i46Var.addView(frameLayout, k1f.d(52, 52.0f, 53, 0.0f, 24.0f, 0.0f, 0.0f));
        hy0 hy0Var = new hy0(getContext(), us8Var, this.j1.size());
        us8Var.b(new vs8(this, hy0Var, b));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.addView(i46Var);
        linearLayout.setOrientation(1);
        int i4 = nwb.V8;
        int i5 = nwb.P9;
        hy0Var.n = i4;
        hy0Var.r = i5;
        if (!z2) {
            linearLayout.addView(hy0Var, k1f.t(this.j1.size() * 11, 5, 1, 0, 0, 0, 10));
        }
        final byte b2 = 1;
        ps8 ps8Var = new ps8(iwbVar, getContext(), true);
        this.i1 = ps8Var;
        ps8Var.w.setOnClickListener(new n93(this, eVar, z2, ut8Var2, (byte) 6));
        ps8Var.h.setOnClickListener(new View.OnClickListener(this) { // from class: qs8
            public final /* synthetic */ ys8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                ys8 ys8Var = this.b;
                switch (b22) {
                    case 0:
                        ys8Var.dismiss();
                        break;
                    default:
                        ys8Var.dismiss();
                        break;
                }
            }
        });
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        frameLayout2.addView(ps8Var, k1f.d(-1, 48.0f, 16, 16.0f, 0.0f, 16.0f, 0.0f));
        lxb.h(nwb.h5, iwbVar, frameLayout2);
        linearLayout.addView(frameLayout2, k1f.r(-1, 68, 80));
        if (i2 == 40) {
            ps8Var.c(h3b.f2(kh6.M0(2131743476, null)), true, false);
        } else if (njc.h(i).p()) {
            ps8Var.c(kh6.M0(2131747497, null), false, false);
        }
        ScrollView scrollView = new ScrollView(getContext());
        scrollView.addView(linearLayout);
        this.N = scrollView;
        dy6.d0(i).q1();
        z0();
        this.S0 = (byte) 83;
        ws8 ws8Var = new ws8(this, getContext(), scrollView, getContext().getDrawable(R.drawable.header_shadow).mutate());
        this.b = ws8Var;
        int i6 = this.s0;
        ws8Var.setPadding(i6, this.r0 - 1, i6, 0);
    }

    @Override // vy0
    public final boolean A() {
        int i = 0;
        while (true) {
            us8 us8Var = this.n1;
            if (i >= us8Var.getChildCount()) {
                return true;
            }
            xs8 xs8Var = (xs8) us8Var.getChildAt(i);
            if (xs8Var.a == this.w1) {
                if (xs8Var.f instanceof uh0) {
                    return !((uh0) r1).b.canScrollVertically(-1);
                }
            }
            i++;
        }
    }

    public final void A0() {
        this.v1 = true;
        ps8 ps8Var = this.i1;
        ps8Var.r = false;
        ps8Var.d(true);
        z0();
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.o5 || i == dv7.l5) {
            z0();
            return;
        }
        if (i == dv7.k5) {
            boolean p = njc.h(this.a).p();
            ps8 ps8Var = this.i1;
            if (p) {
                ps8Var.c(kh6.M0(2131747497, null), false, true);
            } else {
                ps8Var.r = false;
                ps8Var.d(true);
            }
        }
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, ih0
    public final void dismiss() {
        super.dismiss();
        dv7.e().n(this, dv7.o5);
        dv7.f(this.a).n(this, dv7.l5);
        dv7.f(this.a).n(this, dv7.k5);
        dv7.e().k(dv7.m1, 16);
    }

    @Override // vy0
    public final boolean f0() {
        us8 us8Var = this.n1;
        if (us8Var.getChildCount() > 0) {
            ViewGroup viewGroup = ((xs8) us8Var.getChildAt(0)).f;
            if (viewGroup instanceof ms8) {
                ms8 ms8Var = (ms8) viewGroup;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(r0.getMeasuredWidth(), 0.0f);
                ms8Var.setOffset(r0.getMeasuredWidth());
                this.r1 = true;
                ofFloat.addUpdateListener(new kf0(ms8Var, (byte) 11));
                ofFloat.addListener(new qj8((Object) this, (Object) ms8Var, (byte) 2));
                ofFloat.setDuration(500L);
                ofFloat.setStartDelay(100L);
                ofFloat.setInterpolator(t63.h);
                ofFloat.start();
            }
        }
        return false;
    }

    @Override // vy0, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        dv7.e().b(this, dv7.o5);
        dv7.f(this.a).b(this, dv7.l5);
        dv7.f(this.a).b(this, dv7.k5);
        f30 f30Var = new f30((byte) 4, getContext(), this);
        this.D1 = f30Var;
        lxb.h(nwb.h5, this.H0, f30Var);
        lxb.l(this.D1, 5, nwb.G6, this.H0);
        lxb.l(this.D1, 3, nwb.z8, this.H0);
        f30 f30Var2 = this.D1;
        int i = nwb.y8;
        lxb.l(f30Var2, 1, i, this.H0);
        lxb.b(this.D1, i, this.H0, true);
        this.D1.setCastShadows(true);
        this.D1.setExtraHeight(bm.M(2.0f));
        this.D1.setBackButtonImage(R.drawable.ic_ab_back);
        this.D1.setActionBarMenuOnItemClick(new rx5(this, (byte) 26));
        this.b.addView(this.D1, k1f.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        ((FrameLayout.LayoutParams) this.D1.getLayoutParams()).topMargin = (-this.r0) - bm.M(2.0f);
        bm.W3(this.D1, false, 1.0f, true, false);
        int i2 = this.w1;
        ArrayList arrayList = this.j1;
        if (((ut8) arrayList.get(i2)).a == 14) {
            this.D1.setTitle(kh6.M0(2131743393, null));
            this.D1.requestLayout();
            return;
        }
        if (((ut8) arrayList.get(this.w1)).a == 28) {
            this.D1.setTitle(kh6.M0(2131743838, null));
            this.D1.requestLayout();
            return;
        }
        byte b = ((ut8) arrayList.get(this.w1)).a;
        f30 f30Var3 = this.D1;
        if (b == 40) {
            f30Var3.setTitle(kh6.M0(2131750795, null));
            this.D1.requestLayout();
        } else {
            f30Var3.setTitle(kh6.M0(2131751307, null));
            this.D1.requestLayout();
        }
    }

    @Override // vy0, android.app.Dialog
    public final void show() {
        super.show();
        dv7.e().k(dv7.l1, 16);
    }

    public final void y0() {
        us8 us8Var;
        View m;
        View m2;
        int i = -1;
        int i2 = -1;
        int i3 = 0;
        while (true) {
            us8Var = this.n1;
            if (i3 >= us8Var.getChildCount()) {
                break;
            }
            xs8 xs8Var = (xs8) us8Var.getChildAt(i3);
            int i4 = xs8Var.a;
            ViewGroup viewGroup = xs8Var.f;
            if (i4 == this.w1 && (viewGroup instanceof uh0) && ((m2 = ((uh0) viewGroup).c.m(0)) == null || (i = m2.getTop()) < 0)) {
                i = 0;
            }
            if (xs8Var.a == this.x1 && (viewGroup instanceof uh0) && ((m = ((uh0) viewGroup).c.m(0)) == null || (i2 = m.getTop()) < 0)) {
                i2 = 0;
            }
            i3++;
        }
        int i5 = this.B1;
        if (i >= 0) {
            float f = 1.0f - this.y1;
            i5 = Math.min(i5, (int) bh4.A(1.0f, f, i5, i * f));
        }
        if (i2 >= 0) {
            float f2 = this.y1;
            i5 = Math.min(i5, (int) bh4.A(1.0f, f2, this.B1, i2 * f2));
        }
        float f3 = 1.0f - this.l1;
        FrameLayout frameLayout = this.q1;
        frameLayout.setAlpha(f3);
        if (this.k1 == 1.0f) {
            frameLayout.setVisibility(4);
        } else {
            frameLayout.setVisibility(0);
        }
        boolean z = this.m1;
        pu puVar = this.o1;
        puVar.setTranslationX((z ? puVar.getMeasuredWidth() : -puVar.getMeasuredWidth()) * this.l1);
        if (i5 != this.C1) {
            this.C1 = i5;
            for (int i6 = 0; i6 < us8Var.getChildCount(); i6++) {
                if (!((xs8) us8Var.getChildAt(i6)).h) {
                    us8Var.getChildAt(i6).setTranslationY(this.C1);
                }
            }
            puVar.setTranslationY(this.C1);
            frameLayout.setTranslationY(this.C1);
            this.b.invalidate();
            bm.W3(this.D1, this.C1 < bm.M(this.t1 == 40 ? 5.0f : 30.0f), 1.0f, true, true);
        }
    }

    public final void z0() {
        boolean z = this.v1;
        ps8 ps8Var = this.i1;
        if (z) {
            ps8Var.f.setText(kh6.M0(2131754938, null));
            return;
        }
        if (!this.u1) {
            ps8Var.f.setText(PremiumPreviewFragment.s0(this.a, this.z1));
            return;
        }
        byte b = this.t1;
        if (b == 4) {
            ps8Var.f.setText(kh6.M0(2131743447, null));
            ps8Var.setIcon(R.raw.unlock_icon);
        } else if (b != 10) {
            ps8Var.f.setText(kh6.M0(2131754938, null));
        } else {
            ps8Var.f.setText(kh6.M0(2131743448, null));
            ps8Var.setIcon(R.raw.unlock_icon);
        }
    }

    public ys8(e eVar, int i, boolean z) {
        this(eVar, eVar.getContext(), eVar.getCurrentAccount(), false, i, z, null);
    }

    public ys8(e eVar, Context context, int i, int i2, boolean z) {
        this(eVar, context, i, false, i2, z, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ys8(e eVar, Context context, int i, boolean z, int i2, boolean z2, vt8 vt8Var) {
        this(eVar, context, i, z, i2, z2, vt8Var, r0);
        iwb iwbVar;
        if (eVar == null) {
            iwbVar = null;
        } else if (eVar.getLastStoryViewer() != null && !eVar.getLastStoryViewer().H0) {
            iwbVar = eVar.getLastStoryViewer().E;
        } else {
            iwbVar = eVar.getResourceProvider();
        }
    }

    public ys8(int i, iwb iwbVar, Context context) {
        this(null, context, njc.t0, false, i, true, null, iwbVar);
    }
}
