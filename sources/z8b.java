// default package

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class z8b extends wz0 implements ov7 {
    public final long O1;
    public final ms0 P1;
    public final FrameLayout Q1;
    public final rn4 R1;
    public Runnable S1;
    public final TLRPC.InputPeer T1;
    public final boolean U1;
    public tjc V1;
    public boolean W1;

    /* JADX WARN: Code restructure failed: missing block: B:49:0x0103, code lost:
    
        if ((r8.startsWith("LOC_ERR") ? null : r8) != null) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public z8b(Context context, ayb aybVar, long j, int i, String str, Runnable runnable, long j2) {
        super(context, null, false, false, aybVar);
        String str2;
        this.q1 = 0.2f;
        this.S1 = runnable;
        TLRPC.InputPeer j1 = j2 == 0 ? null : mj7.s1(this.a).j1(j2);
        this.T1 = j1;
        byte b = 0;
        boolean j3 = (j1 == null || !mj7.s1(e7b.v(this.a, false).a).n4.u0.f) ? true : mj0.h().j();
        this.U1 = j3;
        G();
        eg9 eg9Var = this.j1;
        int i2 = this.s0;
        eg9Var.setPadding(i2, 0, i2, 0);
        this.j1.setOnItemClickListener(new hc9(this, (byte) 14));
        this.j1.y1();
        ve3 ve3Var = new ve3();
        ve3Var.m = false;
        ve3Var.C = false;
        ve3Var.o(f73.h);
        ve3Var.n(350L);
        this.j1.setItemAnimator(ve3Var);
        p0(eyb.c5);
        this.O1 = j;
        ms0 ms0Var = new ms0(this.a, aybVar, context);
        TextView textView = (TextView) ms0Var.e;
        this.P1 = ms0Var;
        ((TextView) ms0Var.b).setText(ii6.G((int) Math.max(0L, j - e7b.v(this.a, false).m().amount), "StarsNeededTitle", new Object[0]));
        if (i == 1) {
            str2 = "StarsNeededTextBuySubscription";
        } else {
            String str3 = "StarsNeededTextKeepSubscription";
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
                        String N0 = ii6.N0(str3);
                    } else {
                        str2 = i == 5 ? "StarsNeededTextReactions" : i == 6 ? "StarsNeededTextGift" : i == 12 ? "StarsNeededTextGiftChannel" : i == 13 ? "StarsNeededTextPrivateMessage" : i == 10 ? "StarsNeededTextGiftUpgrade" : i == 11 ? "StarsNeededTextGiftTransfer" : i == 9 ? "StarsNeededBizText" : i == 14 ? "StarsNeededTextGiftBuyResale" : i == 15 ? "StarsNeededTextSearch" : i == 16 ? "StarsNeededRemoveGiftDescription" : i == 17 ? "StarsNeededLiveComments" : "StarsNeededText";
                    }
                }
            }
            str2 = str3;
        }
        if (TextUtils.isEmpty(str2)) {
            textView.setText("");
        } else {
            String a0 = ii6.a0(str2, null, 0, str);
            a0 = a0.startsWith("LOC_ERR") ? null : a0;
            textView.setText(bm.V2(a0 == null ? ii6.N0(str2) : a0));
            textView.setMaxWidth(vm5.a(textView.getText(), textView.getPaint()));
        }
        this.k1.setTitle(E0());
        FrameLayout frameLayout = new FrameLayout(context);
        this.Q1 = frameLayout;
        gd6 gd6Var = new gd6(context, aybVar);
        frameLayout.setPadding(0, bm.M(11.0f), 0, bm.M(11.0f));
        gd6Var.setTextSize(1, 12.0f);
        gzb.X(gd6Var, eyb.v6, aybVar);
        gzb.G(gd6Var, eyb.Rc, aybVar);
        if (j3) {
            gd6Var.setText(bm.Q2(ii6.M0(2131744527, null), -1, 0, new y8b(this, b), null));
        } else {
            gd6Var.setText(bm.V2(ii6.M0(2131744609, null)));
        }
        gd6Var.setGravity(17);
        gd6Var.setMaxWidth(vm5.a(gd6Var.getText(), gd6Var.getPaint()));
        frameLayout.addView(gd6Var, j3f.e(-2, -1, 17));
        gzb.h(eyb.b5, aybVar, frameLayout);
        rn4 rn4Var = new rn4(getContext());
        this.R1 = rn4Var;
        this.b.addView(rn4Var, j3f.c(-1.0f, -1));
        tjc tjcVar = this.V1;
        if (tjcVar != null) {
            tjcVar.O(false);
        }
    }

    @Override // wz0
    public final dg9 B0(eg9 eg9Var) {
        tjc tjcVar = new tjc(this.j1, getContext(), this.a, 0, true, new gr8(this, (byte) 28), this.H0);
        this.V1 = tjcVar;
        return tjcVar;
    }

    @Override // wz0
    public final CharSequence E0() {
        ms0 ms0Var = this.P1;
        if (ms0Var == null) {
            return null;
        }
        return ((TextView) ms0Var.b).getText();
    }

    @Override // vy0
    public final void F() {
        super.F();
        sv7.f(this.a).n(this, sv7.y3);
        sv7.f(this.a).n(this, sv7.B3);
    }

    @Override // ov7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Runnable runnable;
        if (i == sv7.y3 || i == sv7.B3) {
            tjc tjcVar = this.V1;
            if (tjcVar != null) {
                tjcVar.O(true);
            }
            long j = e7b.v(this.a, false).m().amount;
            TextView textView = (TextView) this.P1.b;
            long j2 = this.O1;
            textView.setText(ii6.H(',', "StarsNeededTitle", (int) (j2 - j)));
            sz0 sz0Var = this.k1;
            if (sz0Var != null) {
                sz0Var.setTitle(E0());
            }
            if (j < j2 || (runnable = this.S1) == null) {
                return;
            }
            runnable.run();
            this.S1 = null;
            dismiss();
        }
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        super.dismiss();
        ms0 ms0Var = this.P1;
        if (ms0Var != null) {
            ((hx4) ms0Var.c).setPaused(true);
        }
    }

    @Override // vy0, android.app.Dialog
    public final void show() {
        ws1 ws1Var;
        if (!this.U1) {
            zu2.u(null, 2131747039, new m41(x21.a(getContext()), this.H0), R.raw.stars_topup, 36);
            return;
        }
        if (e7b.v(this.a, false).m().amount >= this.O1) {
            Runnable runnable = this.S1;
            if (runnable != null) {
                runnable.run();
                this.S1 = null;
                return;
            }
            return;
        }
        e Q = LaunchActivity.Q();
        if (Q instanceof gw1) {
            gw1 gw1Var = (gw1) Q;
            if (gw1Var.U7() && (ws1Var = gw1Var.a0) != null) {
                ws1Var.V();
            }
        }
        super.show();
        sv7.f(this.a).b(this, sv7.y3);
        sv7.f(this.a).b(this, sv7.B3);
    }
}
