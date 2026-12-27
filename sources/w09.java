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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class w09 extends d01 implements m28 {
    public static final /* synthetic */ int H1 = 0;
    public int A1;
    public float B1;
    public final t19 C1;
    public int D1;
    public int E1;
    public int F1;
    public n40 G1;
    public final e k1;
    public final n09 l1;
    public final ArrayList m1;
    public float n1;
    public float o1;
    public boolean p1;
    public final s09 q1;
    public final qfa r1;
    public int s1;
    public final FrameLayout t1;
    public boolean u1;
    public final czb v1;
    public final byte w1;
    public final boolean x1;
    public boolean y1;
    public int z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public w09(e eVar, Context context, int i, boolean z, int i2, boolean z2, t19 t19Var, bqd bqdVar) {
        super(1, bqdVar, context, false);
        final byte b = 0;
        ArrayList arrayList = new ArrayList();
        this.m1 = arrayList;
        this.D1 = q28.d4;
        this.k1 = eVar;
        this.C1 = t19Var;
        G(fqd.b5);
        this.w1 = i2;
        this.x1 = z2;
        this.v1 = dzb.h(an.z2(null, R.raw.star_loader));
        ye6 ye6Var = new ye6((byte) 13, getContext(), this);
        if (z || i2 == 35) {
            PremiumPreviewFragment.y0(i, arrayList, false);
            PremiumPreviewFragment.y0(i, arrayList, true);
        } else {
            PremiumPreviewFragment.z0(i, arrayList);
        }
        if (i2 == 40) {
            arrayList.clear();
            arrayList.add(new s19(40, R.drawable.gift, oo6.M0(2131750760, null), oo6.M0(2131750759, null)));
        }
        int i3 = 0;
        while (true) {
            if (i3 >= this.m1.size()) {
                i3 = 0;
                break;
            } else if (((s19) this.m1.get(i3)).a == i2) {
                break;
            } else {
                i3++;
            }
        }
        if (z2) {
            s19 s19Var = (s19) this.m1.get(i3);
            this.m1.clear();
            this.m1.add(s19Var);
            i3 = 0;
        }
        s19 s19Var2 = (s19) this.m1.get(i3);
        this.w0 = false;
        this.x0 = false;
        this.U0 = false;
        z09 z09Var = new z09(fqd.Jk, fqd.Kk, fqd.Lk, -1, null);
        z09Var.o = 1.1f;
        z09Var.p = 1.5f;
        z09Var.q = -0.2f;
        z09Var.m = true;
        qfa qfaVar = new qfa(this, getContext(), z09Var, (byte) 23);
        this.r1 = qfaVar;
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.t1 = frameLayout;
        frameLayout.setContentDescription(oo6.M0(2131751964, null));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(R.drawable.msg_close);
        int M = an.M(12.0f);
        int p = fr2.p(-1, 40);
        int p2 = fr2.p(-1, 100);
        imageView.setBackground(fqd.h0(M, M, M, M, p, p2, p2));
        frameLayout.addView(imageView, hyg.e(24, 24, 17));
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: o09
            public final /* synthetic */ w09 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                w09 w09Var = this.b;
                switch (b2) {
                    case 0:
                        w09Var.dismiss();
                        break;
                    default:
                        w09Var.dismiss();
                        break;
                }
            }
        });
        ye6Var.addView(qfaVar, hyg.t(-1, -2, 1, 0, 16, 0, 0));
        s09 s09Var = new s09(this, getContext());
        this.q1 = s09Var;
        s09Var.setOverScrollMode(2);
        s09Var.setOffscreenPageLimit(0);
        s09Var.setAdapter(new in5(this, (byte) 2));
        this.z1 = i3;
        s09Var.setCurrentItem(i3);
        ye6Var.addView(s09Var, hyg.d(-1, 100.0f, 0, 0.0f, 18.0f, 0.0f, 0.0f));
        ye6Var.addView(frameLayout, hyg.d(52, 52.0f, 53, 0.0f, 24.0f, 0.0f, 0.0f));
        pz0 pz0Var = new pz0(getContext(), s09Var, this.m1.size());
        s09Var.b(new t09(this, pz0Var, b));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.addView(ye6Var);
        linearLayout.setOrientation(1);
        int i4 = fqd.P8;
        int i5 = fqd.J9;
        pz0Var.n = i4;
        pz0Var.r = i5;
        if (!z2) {
            linearLayout.addView(pz0Var, hyg.t(this.m1.size() * 11, 5, 1, 0, 0, 0, 10));
        }
        final byte b2 = 1;
        n09 n09Var = new n09(bqdVar, getContext(), true);
        this.l1 = n09Var;
        n09Var.y.setOnClickListener(new ac3(this, eVar, z2, s19Var2, (byte) 6));
        n09Var.r.setOnClickListener(new View.OnClickListener(this) { // from class: o09
            public final /* synthetic */ w09 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                w09 w09Var = this.b;
                switch (b22) {
                    case 0:
                        w09Var.dismiss();
                        break;
                    default:
                        w09Var.dismiss();
                        break;
                }
            }
        });
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        frameLayout2.addView(n09Var, hyg.d(-1, 48.0f, 16, 16.0f, 0.0f, 16.0f, 0.0f));
        hrd.h(fqd.b5, bqdVar, frameLayout2);
        linearLayout.addView(frameLayout2, hyg.r(-1, 68, 80));
        if (i2 == 40) {
            n09Var.c(hdb.k2(oo6.M0(2131743337, null)), true, false);
        } else if (aee.h(i).p()) {
            n09Var.c(oo6.M0(2131747396, null), false, false);
        }
        ScrollView scrollView = new ScrollView(getContext());
        scrollView.addView(linearLayout);
        this.Q = scrollView;
        c57.e0(i).r1();
        A0();
        this.V0 = (byte) 83;
        u09 u09Var = new u09(this, getContext(), scrollView, getContext().getDrawable(R.drawable.header_shadow).mutate());
        this.b = u09Var;
        int i6 = this.v0;
        u09Var.setPadding(i6, this.u0 - 1, i6, 0);
    }

    public final void A0() {
        boolean z = this.y1;
        n09 n09Var = this.l1;
        if (z) {
            n09Var.n.setText(oo6.M0(2131754938, null));
            return;
        }
        if (!this.x1) {
            n09Var.n.setText(PremiumPreviewFragment.A0(this.a, this.C1));
            return;
        }
        byte b = this.w1;
        if (b == 4) {
            n09Var.n.setText(oo6.M0(2131743308, null));
            n09Var.setIcon(R.raw.unlock_icon);
        } else if (b != 10) {
            n09Var.n.setText(oo6.M0(2131754938, null));
        } else {
            n09Var.n.setText(oo6.M0(2131743309, null));
            n09Var.setIcon(R.raw.unlock_icon);
        }
    }

    public final void B0() {
        this.y1 = true;
        n09 n09Var = this.l1;
        n09Var.w = false;
        n09Var.d(true);
        A0();
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.s5 || i == q28.p5) {
            A0();
            return;
        }
        if (i == q28.o5) {
            boolean p = aee.h(this.a).p();
            n09 n09Var = this.l1;
            if (p) {
                n09Var.c(oo6.M0(2131747396, null), false, true);
            } else {
                n09Var.w = false;
                n09Var.d(true);
            }
        }
    }

    @Override // d01, android.app.Dialog, android.content.DialogInterface, si0
    public final void dismiss() {
        super.dismiss();
        q28.e().n(this, q28.s5);
        q28.f(this.a).n(this, q28.p5);
        q28.f(this.a).n(this, q28.o5);
        q28.e().k(q28.m1, 16);
    }

    @Override // d01
    public final boolean g0() {
        s09 s09Var = this.q1;
        if (s09Var.getChildCount() > 0) {
            ViewGroup viewGroup = ((v09) s09Var.getChildAt(0)).f;
            if (viewGroup instanceof j09) {
                j09 j09Var = (j09) viewGroup;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(r0.getMeasuredWidth(), 0.0f);
                j09Var.setOffset(r0.getMeasuredWidth());
                this.u1 = true;
                ofFloat.addUpdateListener(new ug0(j09Var, (byte) 10));
                ofFloat.addListener(new ag8((Object) this, (Object) j09Var, (byte) 3));
                ofFloat.setDuration(500L);
                ofFloat.setStartDelay(100L);
                ofFloat.setInterpolator(c93.h);
                ofFloat.start();
            }
        }
        return false;
    }

    @Override // d01, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        q28.e().b(this, q28.s5);
        q28.f(this.a).b(this, q28.p5);
        q28.f(this.a).b(this, q28.o5);
        n40 n40Var = new n40((byte) 4, getContext(), this);
        this.G1 = n40Var;
        hrd.h(fqd.b5, this.K0, n40Var);
        hrd.l(this.G1, 5, fqd.A6, this.K0);
        hrd.l(this.G1, 3, fqd.t8, this.K0);
        n40 n40Var2 = this.G1;
        int i = fqd.s8;
        hrd.l(n40Var2, 1, i, this.K0);
        hrd.b(this.G1, i, this.K0, true);
        this.G1.setCastShadows(true);
        this.G1.setExtraHeight(an.M(2.0f));
        this.G1.setBackButtonImage(R.drawable.ic_ab_back);
        this.G1.setActionBarMenuOnItemClick(new r46(this, (byte) 26));
        this.b.addView(this.G1, hyg.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        ((FrameLayout.LayoutParams) this.G1.getLayoutParams()).topMargin = (-this.u0) - an.M(2.0f);
        an.Y3(this.G1, false, 1.0f, true, false);
        int i2 = this.z1;
        ArrayList arrayList = this.m1;
        if (((s19) arrayList.get(i2)).a == 14) {
            this.G1.setTitle(oo6.M0(2131743254, null));
            this.G1.requestLayout();
            return;
        }
        if (((s19) arrayList.get(this.z1)).a == 28) {
            this.G1.setTitle(oo6.M0(2131743701, null));
            this.G1.requestLayout();
            return;
        }
        byte b = ((s19) arrayList.get(this.z1)).a;
        n40 n40Var3 = this.G1;
        if (b == 40) {
            n40Var3.setTitle(oo6.M0(2131750760, null));
            this.G1.requestLayout();
        } else {
            n40Var3.setTitle(oo6.M0(2131751272, null));
            this.G1.requestLayout();
        }
    }

    @Override // d01, android.app.Dialog
    public final void show() {
        super.show();
        q28.e().k(q28.l1, 16);
    }

    @Override // d01
    public final boolean z() {
        int i = 0;
        while (true) {
            s09 s09Var = this.q1;
            if (i >= s09Var.getChildCount()) {
                return true;
            }
            v09 v09Var = (v09) s09Var.getChildAt(i);
            if (v09Var.a == this.z1) {
                if (v09Var.f instanceof ej0) {
                    return !((ej0) r1).b.canScrollVertically(-1);
                }
            }
            i++;
        }
    }

    public final void z0() {
        s09 s09Var;
        View m;
        View m2;
        int i = -1;
        int i2 = -1;
        int i3 = 0;
        while (true) {
            s09Var = this.q1;
            if (i3 >= s09Var.getChildCount()) {
                break;
            }
            v09 v09Var = (v09) s09Var.getChildAt(i3);
            int i4 = v09Var.a;
            ViewGroup viewGroup = v09Var.f;
            if (i4 == this.z1 && (viewGroup instanceof ej0) && ((m2 = ((ej0) viewGroup).c.m(0)) == null || (i = m2.getTop()) < 0)) {
                i = 0;
            }
            if (v09Var.a == this.A1 && (viewGroup instanceof ej0) && ((m = ((ej0) viewGroup).c.m(0)) == null || (i2 = m.getTop()) < 0)) {
                i2 = 0;
            }
            i3++;
        }
        int i5 = this.E1;
        if (i >= 0) {
            float f = 1.0f - this.B1;
            i5 = Math.min(i5, (int) jl4.z(1.0f, f, i5, i * f));
        }
        if (i2 >= 0) {
            float f2 = this.B1;
            i5 = Math.min(i5, (int) jl4.z(1.0f, f2, this.E1, i2 * f2));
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
        qfa qfaVar = this.r1;
        qfaVar.setTranslationX((z ? qfaVar.getMeasuredWidth() : -qfaVar.getMeasuredWidth()) * this.o1);
        if (i5 != this.F1) {
            this.F1 = i5;
            for (int i6 = 0; i6 < s09Var.getChildCount(); i6++) {
                if (!((v09) s09Var.getChildAt(i6)).h) {
                    s09Var.getChildAt(i6).setTranslationY(this.F1);
                }
            }
            qfaVar.setTranslationY(this.F1);
            frameLayout.setTranslationY(this.F1);
            this.b.invalidate();
            an.Y3(this.G1, this.F1 < an.M(this.w1 == 40 ? 5.0f : 30.0f), 1.0f, true, true);
        }
    }

    public w09(e eVar, int i, boolean z) {
        this(eVar, eVar.getContext(), eVar.getCurrentAccount(), false, i, z, null);
    }

    public w09(e eVar, Context context, int i, int i2, boolean z) {
        this(eVar, context, i, false, i2, z, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public w09(e eVar, Context context, int i, boolean z, int i2, boolean z2, t19 t19Var) {
        this(eVar, context, i, z, i2, z2, t19Var, r0);
        bqd bqdVar;
        if (eVar == null) {
            bqdVar = null;
        } else if (eVar.getLastStoryViewer() != null && !eVar.getLastStoryViewer().K0) {
            bqdVar = eVar.getLastStoryViewer().H;
        } else {
            bqdVar = eVar.getResourceProvider();
        }
    }

    public w09(int i, bqd bqdVar, Context context) {
        this(null, context, aee.w0, false, i, true, null, bqdVar);
    }
}
