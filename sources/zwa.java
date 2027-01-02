// default package

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class zwa extends nz0 implements fq7 {
    public final fg2 R1;
    public final FrameLayout S1;
    public final w8d T1;
    public final Runnable U1;
    public jgf V1;
    public boolean W1;

    public zwa(Context context, ave aveVar, w8d w8dVar, Runnable runnable) {
        super(context, (e) null, false, false, aveVar);
        this.T1 = w8dVar;
        this.U1 = runnable;
        this.t1 = 0.2f;
        jq7.f(this.a).b(this, jq7.C3);
        jq7.f(this.a).b(this, jq7.E3);
        D();
        a89 a89Var = this.m1;
        int i = this.v0;
        final byte b = 0;
        a89Var.setPadding(i, 0, i, 0);
        this.m1.setOnItemClickListener(new k09(this, (byte) 14));
        wb3 wb3Var = new wb3();
        wb3Var.m = false;
        wb3Var.C = false;
        wb3Var.o(q33.h);
        wb3Var.n(350L);
        this.m1.setItemAnimator(wb3Var);
        q0(eve.c5);
        fg2 fg2Var = new fg2(context, aveVar, (byte) 6);
        this.R1 = fg2Var;
        ((TextView) fg2Var.c).setText(md6.M0(2131749278, null));
        x76 x76Var = (x76) fg2Var.d;
        final byte b2 = 1;
        x76Var.setText(TextUtils.concat(pm.X2(md6.a0(null, null, 2131749280, hif.l(w8dVar))), " ", pm.I2(pm.U2(md6.M0(2131749279, null).replace(' ', (char) 160), new Runnable(this) { // from class: ywa
            public final /* synthetic */ zwa b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                e eVar;
                byte b3 = b;
                zwa zwaVar = this.b;
                switch (b3) {
                    case 0:
                        dpa dpaVar = new dpa(zwaVar.getContext());
                        if (!pm.S1() && !pm.w1(zwaVar.i1) && (eVar = zwaVar.i1) != null) {
                            dpaVar.U(eVar);
                        }
                        dpaVar.show();
                        break;
                    default:
                        i4h.u(zwaVar.getContext(), md6.M0(2131744380, null));
                        break;
                }
            }
        }), true)));
        x76Var.setMaxWidth(yh5.a(x76Var.getText(), x76Var.getPaint()) + 1);
        this.n1.setTitle(F0());
        md0 md0Var = new md0((ave) null);
        md0Var.p(w8dVar);
        ((vf0) fg2Var.b).h(w8dVar, md0Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.S1 = frameLayout;
        x76 x76Var2 = new x76(context, aveVar);
        frameLayout.setPadding(0, pm.M(11.0f), 0, pm.M(11.0f));
        x76Var2.setTextSize(1, 12.0f);
        fwe.X(x76Var2, eve.v6, aveVar);
        fwe.G(x76Var2, eve.Rc, aveVar);
        x76Var2.setText(pm.S2(md6.M0(2131744381, null), -1, 0, new Runnable(this) { // from class: ywa
            public final /* synthetic */ zwa b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                e eVar;
                byte b3 = b2;
                zwa zwaVar = this.b;
                switch (b3) {
                    case 0:
                        dpa dpaVar = new dpa(zwaVar.getContext());
                        if (!pm.S1() && !pm.w1(zwaVar.i1) && (eVar = zwaVar.i1) != null) {
                            dpaVar.U(eVar);
                        }
                        dpaVar.show();
                        break;
                    default:
                        i4h.u(zwaVar.getContext(), md6.M0(2131744380, null));
                        break;
                }
            }
        }, null));
        x76Var2.setGravity(17);
        x76Var2.setMaxWidth(yh5.a(x76Var2.getText(), x76Var2.getPaint()));
        frameLayout.addView(x76Var2, f2i.e(-2, -1, 17));
        fwe.h(eve.b5, aveVar, frameLayout);
        this.b.addView(new gk4(getContext()), f2i.c(-1.0f, -1));
        jgf jgfVar = this.V1;
        if (jgfVar != null) {
            jgfVar.O(false);
        }
    }

    @Override // ny0
    public final void C() {
        super.C();
        jq7.f(this.a).n(this, jq7.C3);
        jq7.f(this.a).n(this, jq7.E3);
    }

    @Override // nz0
    public final z79 C0(a89 a89Var) {
        jgf jgfVar = new jgf(this.m1, getContext(), this.a, 0, true, new uk8(this, (byte) 27), this.K0);
        this.V1 = jgfVar;
        return jgfVar;
    }

    @Override // nz0
    public final CharSequence F0() {
        fg2 fg2Var = this.R1;
        if (fg2Var == null) {
            return null;
        }
        return ((TextView) fg2Var.c).getText();
    }

    public final void U0(zef zefVar, long j, Boolean bool, String str) {
        Runnable runnable;
        if (getContext() != null) {
            if ((bool.booleanValue() || str != null) && (runnable = this.U1) != null) {
                runnable.run();
            }
            super.dismiss();
            e T = LaunchActivity.T();
            h36 h36Var = LaunchActivity.N1.z0;
            if (T != null) {
                if (!bool.booleanValue()) {
                    if (str != null) {
                        d41.b0(T).Q(R.raw.error, 36, md6.a0(null, null, 2131743229, str)).j();
                    }
                } else {
                    w31 L = d41.b0(T).L(R.raw.stars_send, md6.M0(2131744517, null), pm.X2(md6.G((int) zefVar.C, "StarsGiftSentPopupInfo", hif.l(this.T1))), md6.M0(2131742899, null), new uc6((byte) 5, j));
                    L.j = 5000;
                    L.k(true);
                    if (h36Var != null) {
                        h36Var.c(true);
                    }
                    nva.v(this.a, false).Q(true);
                }
            }
        }
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        jgf jgfVar;
        if ((i == jq7.C3 || i == jq7.E3) && (jgfVar = this.V1) != null) {
            jgfVar.O(true);
        }
    }

    @Override // ny0, android.app.Dialog
    public final void show() {
        pr1 pr1Var;
        e R = LaunchActivity.R();
        if (R instanceof ku1) {
            ku1 ku1Var = (ku1) R;
            if (ku1Var.g8() && (pr1Var = ku1Var.e0) != null) {
                pr1Var.W();
            }
        }
        super.show();
    }
}
