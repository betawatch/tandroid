// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class v4b extends lz0 implements zr7 {
    public final FrameLayout O1;
    public kfc P1;
    public boolean Q1;

    public v4b(Context context, rtb rtbVar) {
        super(context, null, false, false, rtbVar);
        lc9 lc9Var = this.j1;
        int i = this.s0;
        lc9Var.setPadding(i, 0, i, 0);
        this.j1.setOnItemClickListener(new c99(this, (byte) 14));
        yd3 yd3Var = new yd3();
        yd3Var.m = false;
        yd3Var.C = false;
        yd3Var.o(j63.h);
        yd3Var.n(350L);
        this.j1.setItemAnimator(yd3Var);
        int i2 = wtb.d6;
        p0(i2);
        I(i2);
        this.k1.setTitle(of6.M0(2131744794, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.O1 = frameLayout;
        ma6 ma6Var = new ma6(context, rtbVar);
        frameLayout.setPadding(0, ol.M(11.0f), 0, ol.M(11.0f));
        ma6Var.setTextSize(1, 12.0f);
        uub.X(ma6Var, wtb.B6, rtbVar);
        uub.G(ma6Var, wtb.Xc, rtbVar);
        ma6Var.setText(ol.O2(of6.M0(2131744610, null), -1, 0, new eoa((Object) this, (byte) 18), null));
        ma6Var.setGravity(17);
        ma6Var.setMaxWidth(ek5.a(ma6Var.getText(), ma6Var.getPaint()));
        frameLayout.addView(ma6Var, sye.e(-2, -1, 17));
        uub.h(wtb.h5, rtbVar, frameLayout);
        this.b.addView(new lm4(getContext()), sye.c(-1.0f, -1));
        kfc kfcVar = this.P1;
        if (kfcVar != null) {
            kfcVar.O(false);
        }
    }

    @Override // lz0
    public final kc9 B0(lc9 lc9Var) {
        kfc kfcVar = new kfc(this.j1, getContext(), this.a, 0, true, new qn8(this, (byte) 28), this.H0);
        this.P1 = kfcVar;
        kfcVar.r = false;
        return kfcVar;
    }

    @Override // ky0
    public final void E() {
        super.E();
        ds7.f(this.a).n(this, ds7.w3);
        ds7.f(this.a).n(this, ds7.z3);
    }

    @Override // lz0
    public final CharSequence E0() {
        return of6.M0(2131744794, null);
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        kfc kfcVar;
        if ((i == ds7.w3 || i == ds7.z3) && (kfcVar = this.P1) != null) {
            kfcVar.O(true);
        }
    }

    @Override // ky0, android.app.Dialog
    public final void show() {
        ns1 ns1Var;
        long j = b3b.v(this.a, false).m().amount;
        e Q = LaunchActivity.Q();
        if (Q instanceof bw1) {
            bw1 bw1Var = (bw1) Q;
            if (bw1Var.X7() && (ns1Var = bw1Var.a0) != null) {
                ns1Var.V();
            }
        }
        super.show();
        ds7.f(this.a).b(this, ds7.w3);
        ds7.f(this.a).b(this, ds7.z3);
    }
}
