// default package

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class v4b extends lz0 implements as7 {
    public final long O1;
    public final as0 P1;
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
        TLRPC.InputPeer j1 = j2 == 0 ? null : zg7.s1(this.a).j1(j2);
        this.T1 = j1;
        boolean j3 = (j1 == null || !zg7.s1(c3b.v(this.a, false).a).l4.t0.f) ? true : aj0.h().j();
        this.U1 = j3;
        F();
        mc9 mc9Var = this.j1;
        int i2 = this.s0;
        mc9Var.setPadding(i2, 0, i2, 0);
        this.j1.setOnItemClickListener(new d99(this, (byte) 13));
        this.j1.y1();
        yd3 yd3Var = new yd3();
        yd3Var.m = false;
        yd3Var.C = false;
        yd3Var.o(j63.h);
        yd3Var.n(350L);
        this.j1.setItemAnimator(yd3Var);
        p0(xtb.i5);
        this.O1 = j;
        as0 as0Var = new as0(this.a, stbVar, context);
        TextView textView = (TextView) as0Var.e;
        this.P1 = as0Var;
        ((TextView) as0Var.b).setText(pf6.G((int) Math.max(0L, j - c3b.v(this.a, false).m().amount), "StarsNeededTitle", new Object[0]));
        byte b = 17;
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
                        String N0 = pf6.N0(str3);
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
            String a0 = pf6.a0(str2, null, 0, str);
            a0 = a0.startsWith("LOC_ERR") ? null : a0;
            textView.setText(ol.T2(a0 == null ? pf6.N0(str2) : a0));
            textView.setMaxWidth(fk5.a(textView.getText(), textView.getPaint()));
        }
        this.k1.setTitle(E0());
        FrameLayout frameLayout = new FrameLayout(context);
        this.Q1 = frameLayout;
        na6 na6Var = new na6(context, stbVar);
        frameLayout.setPadding(0, ol.M(11.0f), 0, ol.M(11.0f));
        na6Var.setTextSize(1, 12.0f);
        vub.X(na6Var, xtb.B6, stbVar);
        vub.G(na6Var, xtb.Xc, stbVar);
        if (j3) {
            na6Var.setText(ol.O2(pf6.M0(2131744610, null), -1, 0, new foa(this, b), null));
        } else {
            na6Var.setText(ol.T2(pf6.M0(2131744692, null)));
        }
        na6Var.setGravity(17);
        na6Var.setMaxWidth(fk5.a(na6Var.getText(), na6Var.getPaint()));
        frameLayout.addView(na6Var, tye.e(-2, -1, 17));
        vub.h(xtb.h5, stbVar, frameLayout);
        mm4 mm4Var = new mm4(getContext());
        this.R1 = mm4Var;
        this.b.addView(mm4Var, tye.c(-1.0f, -1));
        lfc lfcVar = this.V1;
        if (lfcVar != null) {
            lfcVar.O(false);
        }
    }

    @Override // lz0
    public final lc9 B0(mc9 mc9Var) {
        lfc lfcVar = new lfc(this.j1, getContext(), this.a, 0, true, new rn8(this, (byte) 27), this.H0);
        this.V1 = lfcVar;
        return lfcVar;
    }

    @Override // ky0
    public final void E() {
        super.E();
        es7.f(this.a).n(this, es7.w3);
        es7.f(this.a).n(this, es7.z3);
    }

    @Override // lz0
    public final CharSequence E0() {
        as0 as0Var = this.P1;
        if (as0Var == null) {
            return null;
        }
        return ((TextView) as0Var.b).getText();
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
            textView.setText(pf6.H(',', "StarsNeededTitle", (int) (j2 - j)));
            hz0 hz0Var = this.k1;
            if (hz0Var != null) {
                hz0Var.setTitle(E0());
            }
            if (j < j2 || (runnable = this.S1) == null) {
                return;
            }
            runnable.run();
            this.S1 = null;
            dismiss();
        }
    }

    @Override // ky0, android.app.Dialog, android.content.DialogInterface, xg0
    public final void dismiss() {
        super.dismiss();
        as0 as0Var = this.P1;
        if (as0Var != null) {
            ((aw4) as0Var.c).setPaused(true);
        }
    }

    @Override // ky0, android.app.Dialog
    public final void show() {
        ns1 ns1Var;
        if (!this.U1) {
            wt2.v(null, 2131747111, new b41(m21.a(getContext()), this.H0), R.raw.stars_topup, 36);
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
        if (Q instanceof bw1) {
            bw1 bw1Var = (bw1) Q;
            if (bw1Var.X7() && (ns1Var = bw1Var.a0) != null) {
                ns1Var.V();
            }
        }
        super.show();
        es7.f(this.a).b(this, es7.w3);
        es7.f(this.a).b(this, es7.z3);
    }
}
