// default package

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class yjd extends e11 implements m28 {
    public final hl R1;
    public final yk2 S1;
    public final FrameLayout T1;
    public Runnable U1;
    public int V1;
    public kce W1;

    public yjd(Context context, bqd bqdVar, hl hlVar, Runnable runnable) {
        super(context, (e) null, false, false, bqdVar);
        this.t1 = 0.2f;
        this.U1 = runnable;
        D();
        pn9 pn9Var = this.m1;
        int i = this.v0;
        pn9Var.setPadding(i, 0, i, 0);
        this.m1.setOnItemClickListener(new if9(this, (byte) 22));
        kh3 kh3Var = new kh3();
        kh3Var.m = false;
        kh3Var.C = false;
        kh3Var.o(c93.h);
        kh3Var.n(350L);
        this.m1.setItemAnimator(kh3Var);
        p0(fqd.u0(fqd.b5, bqdVar));
        this.R1 = hlVar;
        yk2 yk2Var = new yk2(context, bqdVar, (byte) 7);
        this.S1 = yk2Var;
        ((TextView) yk2Var.c).setText(oo6.a0(null, null, 2131743492, hl.j(hlVar.b - tfb.v(this.a, true).p().b, il.b).d()));
        ((TextView) yk2Var.d).setVisibility(8);
        this.n1.setTitle(F0());
        FrameLayout frameLayout = new FrameLayout(context);
        this.T1 = frameLayout;
        y71 y71Var = new y71(this.K0, getContext(), true);
        y71Var.setRoundRadius(24);
        frameLayout.addView(y71Var, hyg.t(-1, 48, 17, 20, 24, 20, 20));
        y71Var.i(oo6.M0(2131751964, null), false, true);
        y71Var.setOnClickListener(new nsa(this, (byte) 24));
        kce kceVar = this.W1;
        if (kceVar != null) {
            kceVar.O(false);
        }
    }

    @Override // d01
    public final void C() {
        super.C();
        q28.f(this.a).n(this, q28.B3);
        q28.f(this.a).n(this, q28.E3);
    }

    @Override // e11
    public final on9 C0(pn9 pn9Var) {
        kce kceVar = new kce(this.m1, getContext(), this.a, 0, true, new thb(this, (byte) 6), this.K0);
        this.W1 = kceVar;
        return kceVar;
    }

    @Override // e11
    public final CharSequence F0() {
        yk2 yk2Var = this.S1;
        if (yk2Var == null) {
            return null;
        }
        return ((TextView) yk2Var.c).getText();
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Runnable runnable;
        if (i == q28.B3 || i == q28.E3) {
            kce kceVar = this.W1;
            if (kceVar != null) {
                kceVar.O(true);
            }
            hl p = tfb.v(this.a, true).p();
            TextView textView = (TextView) this.S1.c;
            hl hlVar = this.R1;
            textView.setText(oo6.a0(null, null, 2131743492, hl.j(hlVar.b - p.b, il.b).d()));
            a11 a11Var = this.n1;
            if (a11Var != null) {
                a11Var.setTitle(F0());
            }
            if (p.b < hlVar.b || (runnable = this.U1) == null) {
                return;
            }
            runnable.run();
            this.U1 = null;
            dismiss();
        }
    }

    @Override // d01, android.app.Dialog, android.content.DialogInterface, si0
    public final void dismiss() {
        super.dismiss();
        yk2 yk2Var = this.S1;
        if (yk2Var != null) {
            ((gxe) yk2Var.b).setPaused(true);
        }
    }

    @Override // d01
    public final void m0() {
        super.m0();
        try {
            int u0 = fqd.u0(fqd.b5, this.K0);
            if (u0 != this.V1) {
                this.V1 = u0;
                p0(u0);
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // d01, android.app.Dialog
    public final void show() {
        du1 du1Var;
        if (tfb.v(this.a, true).p().b >= this.R1.b) {
            Runnable runnable = this.U1;
            if (runnable != null) {
                runnable.run();
                this.U1 = null;
                return;
            }
            return;
        }
        e R = LaunchActivity.R();
        if (R instanceof qx1) {
            qx1 qx1Var = (qx1) R;
            if (qx1Var.g8() && (du1Var = qx1Var.e0) != null) {
                du1Var.W();
            }
        }
        super.show();
        q28.f(this.a).b(this, q28.B3);
        q28.f(this.a).b(this, q28.E3);
    }
}
