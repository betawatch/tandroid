// default package

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class x3b extends zy0 implements jr7 {
    public final uh2 O1;
    public final FrameLayout P1;
    public final TLRPC.User Q1;
    public final Runnable R1;
    public oec S1;
    public boolean T1;

    public x3b(Context context, ysb ysbVar, TLRPC.User user, Runnable runnable) {
        super(context, null, false, false, ysbVar);
        this.Q1 = user;
        this.R1 = runnable;
        this.q1 = 0.2f;
        nr7.f(this.a).b(this, nr7.x3);
        nr7.f(this.a).b(this, nr7.z3);
        G();
        tb9 tb9Var = this.j1;
        int i = this.s0;
        final byte b = 0;
        tb9Var.setPadding(i, 0, i, 0);
        this.j1.setOnItemClickListener(new k89(this, (byte) 12));
        fd3 fd3Var = new fd3();
        fd3Var.m = false;
        fd3Var.C = false;
        fd3Var.o(q53.h);
        fd3Var.n(350L);
        this.j1.setItemAnimator(fd3Var);
        p0(ctb.i5);
        uh2 uh2Var = new uh2(context, ysbVar, (byte) 6);
        this.O1 = uh2Var;
        ((TextView) uh2Var.c).setText(ve6.M0(2131749370, null));
        t96 t96Var = (t96) uh2Var.d;
        final byte b2 = 1;
        t96Var.setText(TextUtils.concat(gl.T2(ve6.a0(null, null, 2131749372, ogc.l(user))), " ", gl.E2(gl.Q2(ve6.M0(2131749371, null).replace(' ', (char) 160), new Runnable(this) { // from class: w3b
            public final /* synthetic */ x3b b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                e eVar;
                byte b3 = b;
                x3b x3bVar = this.b;
                switch (b3) {
                    case 0:
                        uva uvaVar = new uva(x3bVar.getContext());
                        if (!gl.P1() && !gl.t1(x3bVar.f1) && (eVar = x3bVar.f1) != null) {
                            uvaVar.U(eVar);
                        }
                        uvaVar.show();
                        break;
                    default:
                        y01.u(x3bVar.getContext(), ve6.M0(2131744615, null));
                        break;
                }
            }
        }), true)));
        t96Var.setMaxWidth(lj5.a(t96Var.getText(), t96Var.getPaint()) + 1);
        this.k1.setTitle(E0());
        bc0 bc0Var = new bc0((ysb) null);
        bc0Var.q(user);
        ((ne0) uh2Var.b).g(user, bc0Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.P1 = frameLayout;
        t96 t96Var2 = new t96(context, ysbVar);
        frameLayout.setPadding(0, gl.M(11.0f), 0, gl.M(11.0f));
        t96Var2.setTextSize(1, 12.0f);
        aub.X(t96Var2, ctb.B6, ysbVar);
        aub.G(t96Var2, ctb.Xc, ysbVar);
        t96Var2.setText(gl.O2(ve6.M0(2131744616, null), -1, 0, new Runnable(this) { // from class: w3b
            public final /* synthetic */ x3b b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                e eVar;
                byte b3 = b2;
                x3b x3bVar = this.b;
                switch (b3) {
                    case 0:
                        uva uvaVar = new uva(x3bVar.getContext());
                        if (!gl.P1() && !gl.t1(x3bVar.f1) && (eVar = x3bVar.f1) != null) {
                            uvaVar.U(eVar);
                        }
                        uvaVar.show();
                        break;
                    default:
                        y01.u(x3bVar.getContext(), ve6.M0(2131744615, null));
                        break;
                }
            }
        }, null));
        t96Var2.setGravity(17);
        t96Var2.setMaxWidth(lj5.a(t96Var2.getText(), t96Var2.getPaint()));
        frameLayout.addView(t96Var2, uxe.e(-2, -1, 17));
        aub.h(ctb.h5, ysbVar, frameLayout);
        this.b.addView(new sl4(getContext()), uxe.c(-1.0f, -1));
        oec oecVar = this.S1;
        if (oecVar != null) {
            oecVar.O(false);
        }
    }

    @Override // zy0
    public final sb9 B0(tb9 tb9Var) {
        oec oecVar = new oec(this.j1, getContext(), this.a, 0, true, new bn8(this, (byte) 26), this.H0);
        this.S1 = oecVar;
        return oecVar;
    }

    @Override // zy0
    public final CharSequence E0() {
        uh2 uh2Var = this.O1;
        if (uh2Var == null) {
            return null;
        }
        return ((TextView) uh2Var.c).getText();
    }

    @Override // yx0
    public final void F() {
        super.F();
        nr7.f(this.a).n(this, nr7.x3);
        nr7.f(this.a).n(this, nr7.z3);
    }

    public final void T0(fdc fdcVar, long j, Boolean bool, String str) {
        Runnable runnable;
        if (getContext() != null) {
            if ((bool.booleanValue() || str != null) && (runnable = this.R1) != null) {
                runnable.run();
            }
            super.dismiss();
            e S = LaunchActivity.S();
            b56 b56Var = LaunchActivity.H1.w0;
            if (S != null) {
                if (!bool.booleanValue()) {
                    if (str != null) {
                        p31.b0(S).Q(R.raw.error, 36, ve6.a0(null, null, 2131743525, str)).j();
                    }
                } else {
                    h31 L = p31.b0(S).L(R.raw.stars_send, ve6.M0(2131744749, null), gl.T2(ve6.G((int) fdcVar.C, "StarsGiftSentPopupInfo", ogc.l(this.Q1))), ve6.M0(2131743196, null), new x27((byte) 5, j));
                    L.j = 5000;
                    L.k(true);
                    if (b56Var != null) {
                        b56Var.c(true);
                    }
                    i2b.v(this.a, false).Q(true);
                }
            }
        }
    }

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        oec oecVar;
        if ((i == nr7.x3 || i == nr7.z3) && (oecVar = this.S1) != null) {
            oecVar.O(true);
        }
    }

    @Override // yx0, android.app.Dialog
    public final void show() {
        as1 as1Var;
        e Q = LaunchActivity.Q();
        if (Q instanceof ov1) {
            ov1 ov1Var = (ov1) Q;
            if (ov1Var.W7() && (as1Var = ov1Var.a0) != null) {
                as1Var.V();
            }
        }
        super.show();
    }
}
