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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class w19 extends d01 implements a38 {
    public static final /* synthetic */ int H1 = 0;
    public int A1;
    public float B1;
    public final t29 C1;
    public int D1;
    public int E1;
    public int F1;
    public n40 G1;
    public final e k1;
    public final n19 l1;
    public final ArrayList m1;
    public float n1;
    public float o1;
    public boolean p1;
    public final s19 q1;
    public final pga r1;
    public int s1;
    public final FrameLayout t1;
    public boolean u1;
    public final j0c v1;
    public final byte w1;
    public final boolean x1;
    public boolean y1;
    public int z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public w19(e eVar, Context context, int i, boolean z, int i2, boolean z2, t29 t29Var, krd krdVar) {
        super(1, krdVar, context, false);
        final byte b = 0;
        ArrayList arrayList = new ArrayList();
        this.m1 = arrayList;
        this.D1 = e38.d4;
        this.k1 = eVar;
        this.C1 = t29Var;
        G(ord.b5);
        this.w1 = i2;
        this.x1 = z2;
        this.v1 = k0c.h(an.z2(null, R.raw.star_loader));
        af6 af6Var = new af6((byte) 13, getContext(), this);
        if (z || i2 == 35) {
            PremiumPreviewFragment.y0(i, arrayList, false);
            PremiumPreviewFragment.y0(i, arrayList, true);
        } else {
            PremiumPreviewFragment.z0(i, arrayList);
        }
        if (i2 == 40) {
            arrayList.clear();
            arrayList.add(new s29(40, R.drawable.gift, qo6.M0(2131750760, null), qo6.M0(2131750759, null)));
        }
        int i3 = 0;
        while (true) {
            if (i3 >= this.m1.size()) {
                i3 = 0;
                break;
            } else if (((s29) this.m1.get(i3)).a == i2) {
                break;
            } else {
                i3++;
            }
        }
        if (z2) {
            s29 s29Var = (s29) this.m1.get(i3);
            this.m1.clear();
            this.m1.add(s29Var);
            i3 = 0;
        }
        s29 s29Var2 = (s29) this.m1.get(i3);
        this.w0 = false;
        this.x0 = false;
        this.U0 = false;
        z19 z19Var = new z19(ord.Jk, ord.Kk, ord.Lk, -1, null);
        z19Var.o = 1.1f;
        z19Var.p = 1.5f;
        z19Var.q = -0.2f;
        z19Var.m = true;
        pga pgaVar = new pga(this, getContext(), z19Var, (byte) 23);
        this.r1 = pgaVar;
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.t1 = frameLayout;
        frameLayout.setContentDescription(qo6.M0(2131751964, null));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(R.drawable.msg_close);
        int M = an.M(12.0f);
        int p = gr2.p(-1, 40);
        int p2 = gr2.p(-1, 100);
        imageView.setBackground(ord.h0(M, M, M, M, p, p2, p2));
        frameLayout.addView(imageView, tzg.e(24, 24, 17));
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: o19
            public final /* synthetic */ w19 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                w19 w19Var = this.b;
                switch (b2) {
                    case 0:
                        w19Var.dismiss();
                        break;
                    default:
                        w19Var.dismiss();
                        break;
                }
            }
        });
        af6Var.addView(pgaVar, tzg.t(-1, -2, 1, 0, 16, 0, 0));
        s19 s19Var = new s19(this, getContext());
        this.q1 = s19Var;
        s19Var.setOverScrollMode(2);
        s19Var.setOffscreenPageLimit(0);
        s19Var.setAdapter(new kn5(this, (byte) 2));
        this.z1 = i3;
        s19Var.setCurrentItem(i3);
        af6Var.addView(s19Var, tzg.d(-1, 100.0f, 0, 0.0f, 18.0f, 0.0f, 0.0f));
        af6Var.addView(frameLayout, tzg.d(52, 52.0f, 53, 0.0f, 24.0f, 0.0f, 0.0f));
        pz0 pz0Var = new pz0(getContext(), s19Var, this.m1.size());
        s19Var.b(new t19(this, pz0Var, b));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.addView(af6Var);
        linearLayout.setOrientation(1);
        int i4 = ord.P8;
        int i5 = ord.J9;
        pz0Var.n = i4;
        pz0Var.r = i5;
        if (!z2) {
            linearLayout.addView(pz0Var, tzg.t(this.m1.size() * 11, 5, 1, 0, 0, 0, 10));
        }
        final byte b2 = 1;
        n19 n19Var = new n19(krdVar, getContext(), true);
        this.l1 = n19Var;
        n19Var.y.setOnClickListener(new bc3(this, eVar, z2, s29Var2, (byte) 6));
        n19Var.r.setOnClickListener(new View.OnClickListener(this) { // from class: o19
            public final /* synthetic */ w19 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                w19 w19Var = this.b;
                switch (b22) {
                    case 0:
                        w19Var.dismiss();
                        break;
                    default:
                        w19Var.dismiss();
                        break;
                }
            }
        });
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        frameLayout2.addView(n19Var, tzg.d(-1, 48.0f, 16, 16.0f, 0.0f, 16.0f, 0.0f));
        qsd.h(ord.b5, krdVar, frameLayout2);
        linearLayout.addView(frameLayout2, tzg.r(-1, 68, 80));
        if (i2 == 40) {
            n19Var.c(geb.k2(qo6.M0(2131743337, null)), true, false);
        } else if (mfe.h(i).p()) {
            n19Var.c(qo6.M0(2131747396, null), false, false);
        }
        ScrollView scrollView = new ScrollView(getContext());
        scrollView.addView(linearLayout);
        this.Q = scrollView;
        q57.e0(i).r1();
        A0();
        this.V0 = (byte) 83;
        u19 u19Var = new u19(this, getContext(), scrollView, getContext().getDrawable(R.drawable.header_shadow).mutate());
        this.b = u19Var;
        int i6 = this.v0;
        u19Var.setPadding(i6, this.u0 - 1, i6, 0);
    }

    public final void A0() {
        boolean z = this.y1;
        n19 n19Var = this.l1;
        if (z) {
            n19Var.n.setText(qo6.M0(2131754938, null));
            return;
        }
        if (!this.x1) {
            n19Var.n.setText(PremiumPreviewFragment.A0(this.a, this.C1));
            return;
        }
        byte b = this.w1;
        if (b == 4) {
            n19Var.n.setText(qo6.M0(2131743308, null));
            n19Var.setIcon(R.raw.unlock_icon);
        } else if (b != 10) {
            n19Var.n.setText(qo6.M0(2131754938, null));
        } else {
            n19Var.n.setText(qo6.M0(2131743309, null));
            n19Var.setIcon(R.raw.unlock_icon);
        }
    }

    public final void B0() {
        this.y1 = true;
        n19 n19Var = this.l1;
        n19Var.w = false;
        n19Var.d(true);
        A0();
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.s5 || i == e38.p5) {
            A0();
            return;
        }
        if (i == e38.o5) {
            boolean p = mfe.h(this.a).p();
            n19 n19Var = this.l1;
            if (p) {
                n19Var.c(qo6.M0(2131747396, null), false, true);
            } else {
                n19Var.w = false;
                n19Var.d(true);
            }
        }
    }

    @Override // d01, android.app.Dialog, android.content.DialogInterface, si0
    public final void dismiss() {
        super.dismiss();
        e38.e().n(this, e38.s5);
        e38.f(this.a).n(this, e38.p5);
        e38.f(this.a).n(this, e38.o5);
        e38.e().k(e38.m1, 16);
    }

    @Override // d01
    public final boolean g0() {
        s19 s19Var = this.q1;
        if (s19Var.getChildCount() > 0) {
            ViewGroup viewGroup = ((v19) s19Var.getChildAt(0)).f;
            if (viewGroup instanceof j19) {
                j19 j19Var = (j19) viewGroup;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(r0.getMeasuredWidth(), 0.0f);
                j19Var.setOffset(r0.getMeasuredWidth());
                this.u1 = true;
                ofFloat.addUpdateListener(new ug0(j19Var, (byte) 10));
                ofFloat.addListener(new ah8((Object) this, (Object) j19Var, (byte) 3));
                ofFloat.setDuration(500L);
                ofFloat.setStartDelay(100L);
                ofFloat.setInterpolator(d93.h);
                ofFloat.start();
            }
        }
        return false;
    }

    @Override // d01, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        e38.e().b(this, e38.s5);
        e38.f(this.a).b(this, e38.p5);
        e38.f(this.a).b(this, e38.o5);
        n40 n40Var = new n40((byte) 4, getContext(), this);
        this.G1 = n40Var;
        qsd.h(ord.b5, this.K0, n40Var);
        qsd.l(this.G1, 5, ord.A6, this.K0);
        qsd.l(this.G1, 3, ord.t8, this.K0);
        n40 n40Var2 = this.G1;
        int i = ord.s8;
        qsd.l(n40Var2, 1, i, this.K0);
        qsd.b(this.G1, i, this.K0, true);
        this.G1.setCastShadows(true);
        this.G1.setExtraHeight(an.M(2.0f));
        this.G1.setBackButtonImage(R.drawable.ic_ab_back);
        this.G1.setActionBarMenuOnItemClick(new t46(this, (byte) 27));
        this.b.addView(this.G1, tzg.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        ((FrameLayout.LayoutParams) this.G1.getLayoutParams()).topMargin = (-this.u0) - an.M(2.0f);
        an.Y3(this.G1, false, 1.0f, true, false);
        int i2 = this.z1;
        ArrayList arrayList = this.m1;
        if (((s29) arrayList.get(i2)).a == 14) {
            this.G1.setTitle(qo6.M0(2131743254, null));
            this.G1.requestLayout();
            return;
        }
        if (((s29) arrayList.get(this.z1)).a == 28) {
            this.G1.setTitle(qo6.M0(2131743701, null));
            this.G1.requestLayout();
            return;
        }
        byte b = ((s29) arrayList.get(this.z1)).a;
        n40 n40Var3 = this.G1;
        if (b == 40) {
            n40Var3.setTitle(qo6.M0(2131750760, null));
            this.G1.requestLayout();
        } else {
            n40Var3.setTitle(qo6.M0(2131751272, null));
            this.G1.requestLayout();
        }
    }

    @Override // d01, android.app.Dialog
    public final void show() {
        super.show();
        e38.e().k(e38.l1, 16);
    }

    @Override // d01
    public final boolean z() {
        int i = 0;
        while (true) {
            s19 s19Var = this.q1;
            if (i >= s19Var.getChildCount()) {
                return true;
            }
            v19 v19Var = (v19) s19Var.getChildAt(i);
            if (v19Var.a == this.z1) {
                if (v19Var.f instanceof ej0) {
                    return !((ej0) r1).b.canScrollVertically(-1);
                }
            }
            i++;
        }
    }

    public final void z0() {
        s19 s19Var;
        View m;
        View m2;
        int i = -1;
        int i2 = -1;
        int i3 = 0;
        while (true) {
            s19Var = this.q1;
            if (i3 >= s19Var.getChildCount()) {
                break;
            }
            v19 v19Var = (v19) s19Var.getChildAt(i3);
            int i4 = v19Var.a;
            ViewGroup viewGroup = v19Var.f;
            if (i4 == this.z1 && (viewGroup instanceof ej0) && ((m2 = ((ej0) viewGroup).c.m(0)) == null || (i = m2.getTop()) < 0)) {
                i = 0;
            }
            if (v19Var.a == this.A1 && (viewGroup instanceof ej0) && ((m = ((ej0) viewGroup).c.m(0)) == null || (i2 = m.getTop()) < 0)) {
                i2 = 0;
            }
            i3++;
        }
        int i5 = this.E1;
        if (i >= 0) {
            float f = 1.0f - this.B1;
            i5 = Math.min(i5, (int) kl4.z(1.0f, f, i5, i * f));
        }
        if (i2 >= 0) {
            float f2 = this.B1;
            i5 = Math.min(i5, (int) kl4.z(1.0f, f2, this.E1, i2 * f2));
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
        pga pgaVar = this.r1;
        pgaVar.setTranslationX((z ? pgaVar.getMeasuredWidth() : -pgaVar.getMeasuredWidth()) * this.o1);
        if (i5 != this.F1) {
            this.F1 = i5;
            for (int i6 = 0; i6 < s19Var.getChildCount(); i6++) {
                if (!((v19) s19Var.getChildAt(i6)).h) {
                    s19Var.getChildAt(i6).setTranslationY(this.F1);
                }
            }
            pgaVar.setTranslationY(this.F1);
            frameLayout.setTranslationY(this.F1);
            this.b.invalidate();
            an.Y3(this.G1, this.F1 < an.M(this.w1 == 40 ? 5.0f : 30.0f), 1.0f, true, true);
        }
    }

    public w19(e eVar, int i, boolean z) {
        this(eVar, eVar.getContext(), eVar.getCurrentAccount(), false, i, z, null);
    }

    public w19(e eVar, Context context, int i, int i2, boolean z) {
        this(eVar, context, i, false, i2, z, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public w19(e eVar, Context context, int i, boolean z, int i2, boolean z2, t29 t29Var) {
        this(eVar, context, i, z, i2, z2, t29Var, r0);
        krd krdVar;
        if (eVar == null) {
            krdVar = null;
        } else if (eVar.getLastStoryViewer() != null && !eVar.getLastStoryViewer().K0) {
            krdVar = eVar.getLastStoryViewer().H;
        } else {
            krdVar = eVar.getResourceProvider();
        }
    }

    public w19(int i, krd krdVar, Context context) {
        this(null, context, mfe.w0, false, i, true, null, krdVar);
    }
}
