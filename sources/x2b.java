// default package

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class x2b extends oy0 implements hq7 {
    public final long S1;
    public final dr0 T1;
    public final FrameLayout U1;
    public final uk4 V1;
    public Runnable W1;
    public final TLRPC.InputPeer X1;
    public final boolean Y1;
    public jdc Z1;
    public boolean a2;

    public x2b(Context context, trb trbVar, long j, int i, String str, Runnable runnable, long j2) {
        super(context, null, false, false, trbVar);
        String str2;
        String str3;
        this.u1 = 0.2f;
        this.W1 = runnable;
        TLRPC.InputPeer j1 = j2 == 0 ? null : ef7.s1(this.a).j1(j2);
        this.X1 = j1;
        boolean j3 = (j1 == null || !ef7.s1(e1b.v(this.a, false).a).l4.t0.f) ? true : di0.h().j();
        this.Y1 = j3;
        J();
        ra9 ra9Var = this.n1;
        int i2 = this.u0;
        ra9Var.setPadding(i2, 0, i2, 0);
        this.n1.setOnItemClickListener(new h79(this, (byte) 13));
        this.n1.u1();
        lc3 lc3Var = new lc3();
        lc3Var.m = false;
        lc3Var.C = false;
        lc3Var.o(v43.h);
        lc3Var.n(350L);
        this.n1.setItemAnimator(lc3Var);
        u0(xrb.i5);
        this.S1 = j;
        dr0 dr0Var = new dr0(this.a, trbVar, context);
        TextView textView = (TextView) dr0Var.e;
        this.T1 = dr0Var;
        ((TextView) dr0Var.b).setText(xd6.G((int) Math.max(0L, j - e1b.v(this.a, false).m().amount), "StarsNeededTitle", new Object[0]));
        byte b = 15;
        if (i == 1) {
            str2 = "StarsNeededTextBuySubscription";
        } else {
            if (i != 2) {
                if (i == 7) {
                    str2 = "StarsNeededTextKeepBotSubscription";
                } else if (i == 8) {
                    str2 = "StarsNeededTextKeepBizSubscription";
                } else if (i != 3) {
                    if (i == 4) {
                        str2 = "StarsNeededTextLink";
                        if (str == null) {
                            str3 = "StarsNeededTextLink";
                        } else {
                            str3 = "StarsNeededTextLink_" + str.toLowerCase();
                        }
                        String N0 = xd6.N0(str3);
                        if ((N0.startsWith("LOC_ERR") ? null : N0) != null) {
                            str2 = str3;
                        }
                    } else {
                        str2 = i == 5 ? "StarsNeededTextReactions" : i == 6 ? "StarsNeededTextGift" : i == 12 ? "StarsNeededTextGiftChannel" : i == 13 ? "StarsNeededTextPrivateMessage" : i == 10 ? "StarsNeededTextGiftUpgrade" : i == 11 ? "StarsNeededTextGiftTransfer" : i == 9 ? "StarsNeededBizText" : i == 14 ? "StarsNeededTextGiftBuyResale" : i == 15 ? "StarsNeededTextSearch" : i == 16 ? "StarsNeededRemoveGiftDescription" : i == 17 ? "StarsNeededLiveComments" : "StarsNeededText";
                    }
                }
            }
            str2 = "StarsNeededTextKeepSubscription";
        }
        if (TextUtils.isEmpty(str2)) {
            textView.setText("");
        } else {
            String a0 = xd6.a0(str2, null, 0, str);
            a0 = a0.startsWith("LOC_ERR") ? null : a0;
            textView.setText(hl.T2(a0 == null ? xd6.N0(str2) : a0));
            textView.setMaxWidth(ni5.a(textView.getText(), textView.getPaint()));
        }
        this.o1.setTitle(K0());
        FrameLayout frameLayout = new FrameLayout(context);
        this.U1 = frameLayout;
        v86 v86Var = new v86(context, trbVar);
        frameLayout.setPadding(0, hl.M(11.0f), 0, hl.M(11.0f));
        v86Var.setTextSize(1, 12.0f);
        vsb.X(v86Var, xrb.B6, trbVar);
        vsb.G(v86Var, xrb.Xc, trbVar);
        if (j3) {
            v86Var.setText(hl.O2(xd6.M0(2131744616, null), -1, 0, new lqa(this, b), null));
        } else {
            v86Var.setText(hl.T2(xd6.M0(2131744698, null)));
        }
        v86Var.setGravity(17);
        v86Var.setMaxWidth(ni5.a(v86Var.getText(), v86Var.getPaint()));
        frameLayout.addView(v86Var, rwe.e(-2, -1, 17));
        vsb.h(xrb.h5, trbVar, frameLayout);
        uk4 uk4Var = new uk4(getContext());
        this.V1 = uk4Var;
        this.b.addView(uk4Var, rwe.c(-1.0f, -1));
        jdc jdcVar = this.Z1;
        if (jdcVar != null) {
            jdcVar.O(false);
        }
    }

    @Override // nx0
    public final void H() {
        super.H();
        lq7.f(this.a).n(this, lq7.w3);
        lq7.f(this.a).n(this, lq7.z3);
    }

    @Override // oy0
    public final qa9 H0(ra9 ra9Var) {
        jdc jdcVar = new jdc(this.n1, getContext(), this.a, 0, true, new wl8(this, (byte) 27), this.J0);
        this.Z1 = jdcVar;
        return jdcVar;
    }

    @Override // oy0
    public final CharSequence K0() {
        dr0 dr0Var = this.T1;
        if (dr0Var == null) {
            return null;
        }
        return ((TextView) dr0Var.b).getText();
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Runnable runnable;
        if (i == lq7.w3 || i == lq7.z3) {
            jdc jdcVar = this.Z1;
            if (jdcVar != null) {
                jdcVar.O(true);
            }
            long j = e1b.v(this.a, false).m().amount;
            TextView textView = (TextView) this.T1.b;
            long j2 = this.S1;
            textView.setText(xd6.H(',', "StarsNeededTitle", (int) (j2 - j)));
            ky0 ky0Var = this.o1;
            if (ky0Var != null) {
                ky0Var.setTitle(K0());
            }
            if (j < j2 || (runnable = this.W1) == null) {
                return;
            }
            runnable.run();
            this.W1 = null;
            dismiss();
        }
    }

    @Override // nx0, android.app.Dialog, android.content.DialogInterface, ag0
    public final void dismiss() {
        super.dismiss();
        dr0 dr0Var = this.T1;
        if (dr0Var != null) {
            ((ku4) dr0Var.c).setPaused(true);
        }
    }

    @Override // nx0, android.app.Dialog
    public final void show() {
        pr1 pr1Var;
        if (!this.Y1) {
            ls2.u(null, 2131747116, new e31(p11.a(getContext()), this.J0), R.raw.stars_topup, 36);
            return;
        }
        if (e1b.v(this.a, false).m().amount >= this.S1) {
            Runnable runnable = this.W1;
            if (runnable != null) {
                runnable.run();
                this.W1 = null;
                return;
            }
            return;
        }
        e Q = LaunchActivity.Q();
        if (Q instanceof cv1) {
            cv1 cv1Var = (cv1) Q;
            if (cv1Var.W7() && (pr1Var = cv1Var.a0) != null) {
                pr1Var.U();
            }
        }
        super.show();
        lq7.f(this.a).b(this, lq7.w3);
        lq7.f(this.a).b(this, lq7.z3);
    }
}
