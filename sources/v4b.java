// default package

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class v4b extends mz0 implements as7 {
    public final long O1;
    public final bs0 P1;
    public final FrameLayout Q1;
    public final mm4 R1;
    public Runnable S1;
    public final TLRPC.InputPeer T1;
    public final boolean U1;
    public lfc V1;
    public boolean W1;

    /* JADX WARN: Code restructure failed: missing block: B:49:0x0103, code lost:
    
        if ((r8.startsWith("LOC_ERR") ? null : r8) != null) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public v4b(Context context, stb stbVar, long j, int i, String str, Runnable runnable, long j2) {
        super(context, null, false, false, stbVar);
        String str2;
        this.q1 = 0.2f;
        this.S1 = runnable;
        TLRPC.InputPeer j1 = j2 == 0 ? null : ah7.s1(this.a).j1(j2);
        this.T1 = j1;
        boolean j3 = (j1 == null || !ah7.s1(c3b.v(this.a, false).a).n4.u0.f) ? true : bj0.h().j();
        this.U1 = j3;
        F();
        mc9 mc9Var = this.j1;
        int i2 = this.s0;
        mc9Var.setPadding(i2, 0, i2, 0);
        this.j1.setOnItemClickListener(new d99(this, (byte) 13));
        this.j1.y1();
        zd3 zd3Var = new zd3();
        zd3Var.m = false;
        zd3Var.C = false;
        zd3Var.o(k63.h);
        zd3Var.n(350L);
        this.j1.setItemAnimator(zd3Var);
        p0(wtb.i5);
        this.O1 = j;
        bs0 bs0Var = new bs0(this.a, stbVar, context);
        TextView textView = (TextView) bs0Var.e;
        this.P1 = bs0Var;
        ((TextView) bs0Var.b).setText(qf6.G((int) Math.max(0L, j - c3b.v(this.a, false).m().amount), "StarsNeededTitle", new Object[0]));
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
                        String N0 = qf6.N0(str3);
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
            String a0 = qf6.a0(str2, null, 0, str);
            a0 = a0.startsWith("LOC_ERR") ? null : a0;
            textView.setText(pl.U2(a0 == null ? qf6.N0(str2) : a0));
            textView.setMaxWidth(gk5.a(textView.getText(), textView.getPaint()));
        }
        this.k1.setTitle(E0());
        FrameLayout frameLayout = new FrameLayout(context);
        this.Q1 = frameLayout;
        oa6 oa6Var = new oa6(context, stbVar);
        frameLayout.setPadding(0, pl.M(11.0f), 0, pl.M(11.0f));
        oa6Var.setTextSize(1, 12.0f);
        uub.X(oa6Var, wtb.B6, stbVar);
        uub.G(oa6Var, wtb.Xc, stbVar);
        if (j3) {
            oa6Var.setText(pl.P2(qf6.M0(2131744608, null), -1, 0, new doa((Object) this, (byte) 18), null));
        } else {
            oa6Var.setText(pl.U2(qf6.M0(2131744690, null)));
        }
        oa6Var.setGravity(17);
        oa6Var.setMaxWidth(gk5.a(oa6Var.getText(), oa6Var.getPaint()));
        frameLayout.addView(oa6Var, sye.e(-2, -1, 17));
        uub.h(wtb.h5, stbVar, frameLayout);
        mm4 mm4Var = new mm4(getContext());
        this.R1 = mm4Var;
        this.b.addView(mm4Var, sye.c(-1.0f, -1));
        lfc lfcVar = this.V1;
        if (lfcVar != null) {
            lfcVar.O(false);
        }
    }

    @Override // mz0
    public final lc9 B0(mc9 mc9Var) {
        lfc lfcVar = new lfc(this.j1, getContext(), this.a, 0, true, new rn8(this, (byte) 27), this.H0);
        this.V1 = lfcVar;
        return lfcVar;
    }

    @Override // ly0
    public final void E() {
        super.E();
        es7.f(this.a).n(this, es7.w3);
        es7.f(this.a).n(this, es7.z3);
    }

    @Override // mz0
    public final CharSequence E0() {
        bs0 bs0Var = this.P1;
        if (bs0Var == null) {
            return null;
        }
        return ((TextView) bs0Var.b).getText();
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Runnable runnable;
        if (i == es7.w3 || i == es7.z3) {
            lfc lfcVar = this.V1;
            if (lfcVar != null) {
                lfcVar.O(true);
            }
            long j = c3b.v(this.a, false).m().amount;
            TextView textView = (TextView) this.P1.b;
            long j2 = this.O1;
            textView.setText(qf6.H(',', "StarsNeededTitle", (int) (j2 - j)));
            iz0 iz0Var = this.k1;
            if (iz0Var != null) {
                iz0Var.setTitle(E0());
            }
            if (j < j2 || (runnable = this.S1) == null) {
                return;
            }
            runnable.run();
            this.S1 = null;
            dismiss();
        }
    }

    @Override // ly0, android.app.Dialog, android.content.DialogInterface, yg0
    public final void dismiss() {
        super.dismiss();
        bs0 bs0Var = this.P1;
        if (bs0Var != null) {
            ((bw4) bs0Var.c).setPaused(true);
        }
    }

    @Override // ly0, android.app.Dialog
    public final void show() {
        os1 os1Var;
        if (!this.U1) {
            zt2.v(null, 2131747111, new c41(n21.a(getContext()), this.H0), R.raw.stars_topup, 36);
            return;
        }
        if (c3b.v(this.a, false).m().amount >= this.O1) {
            Runnable runnable = this.S1;
            if (runnable != null) {
                runnable.run();
                this.S1 = null;
                return;
            }
            return;
        }
        e Q = LaunchActivity.Q();
        if (Q instanceof cw1) {
            cw1 cw1Var = (cw1) Q;
            if (cw1Var.X7() && (os1Var = cw1Var.a0) != null) {
                os1Var.V();
            }
        }
        super.show();
        es7.f(this.a).b(this, es7.w3);
        es7.f(this.a).b(this, es7.z3);
    }
}
