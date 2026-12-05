// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class xa7 implements ya9 {
    public final /* synthetic */ e a;
    public final /* synthetic */ eb7 b;

    public xa7(eb7 eb7Var, e eVar) {
        this.b = eb7Var;
        this.a = eVar;
    }

    @Override // ya9
    public final void j(View view, nb9 nb9Var, boolean z, boolean z2) {
        long j;
        boolean z3;
        e eVar;
        boolean z4;
        long j2;
        nb9 nb9Var2 = nb9Var;
        if (nb9Var2 != null) {
            eb7 eb7Var = this.b;
            wa7 wa7Var = eb7Var.e0;
            ua7 ua7Var = eb7Var.a0;
            int i = eb7Var.c;
            if (wa7Var != null) {
                boolean z5 = !nic.h(i).p() && nb9Var2.d;
                ld2 ld2Var = eb7Var.Q;
                if (ld2Var != null) {
                    e97 messageObject = ld2Var.getMessageObject();
                    if (messageObject == null) {
                        return;
                    }
                    TLRPC.Message message = messageObject.k;
                    long j3 = message.effect;
                    long j4 = nb9Var2.c;
                    int i2 = message.flags2;
                    if (j4 == j3) {
                        message.flags2 = i2 & (-5);
                        message.effect = 0L;
                        z4 = true;
                    } else {
                        message.flags2 = i2 | 4;
                        message.effect = j4;
                        z4 = false;
                    }
                    if (z5) {
                        j2 = j3;
                    } else {
                        j2 = j3;
                        eb7Var.Q.z3(messageObject, eb7Var.j(messageObject), eb7Var.N.size() > 1, false, false, false);
                        eb7Var.e0.setSelectedReactionAnimated(z4 ? null : nb9Var2);
                        if (eb7Var.e0.getReactionsWindow() != null && eb7Var.e0.getReactionsWindow().m != null) {
                            z63 z63Var = eb7Var.e0.getReactionsWindow().m;
                            if (z4) {
                                nb9Var2 = null;
                            }
                            z63Var.setSelectedReaction(nb9Var2);
                            eb7Var.e0.getReactionsWindow().a.invalidate();
                        }
                    }
                    ua7Var.c();
                    if (!z4) {
                        ua7Var.n(eb7Var.Q, 0, false, false);
                    }
                    if (z5) {
                        TLRPC.Message message2 = messageObject.k;
                        message2.effect = j2;
                        if (j2 == 0) {
                            message2.flags2 &= -5;
                        }
                    }
                    va7 va7Var = eb7Var.X;
                    if (va7Var != null) {
                        va7Var.setEffect(messageObject.k.effect);
                    }
                    eb7Var.m(messageObject.k.effect);
                } else if (eb7Var.l0 != null) {
                    long j5 = nb9Var2.c;
                    if (j5 == eb7Var.I) {
                        eb7Var.I = 0L;
                        z3 = true;
                        j = 0;
                    } else {
                        eb7Var.I = j5;
                        j = j5;
                        z3 = false;
                    }
                    va7 va7Var2 = eb7Var.X;
                    if (va7Var2 != null) {
                        va7Var2.setEffect(j);
                    }
                    eb7Var.m(eb7Var.I);
                    if (!z5) {
                        TLRPC.TL_availableEffect Z0 = eb7Var.I == 0 ? null : kh7.s1(i).Z0(eb7Var.I);
                        cm cmVar = eb7Var.J;
                        if (cmVar != null) {
                            if (eb7Var.I == 0 || Z0 == null) {
                                cmVar.g(null, true);
                            } else {
                                cmVar.g(ux3.g(Z0.emoticon), true);
                            }
                        }
                        eb7Var.e0.setSelectedReactionAnimated(z3 ? null : nb9Var2);
                        if (eb7Var.e0.getReactionsWindow() != null && eb7Var.e0.getReactionsWindow().m != null) {
                            z63 z63Var2 = eb7Var.e0.getReactionsWindow().m;
                            if (z3) {
                                nb9Var2 = null;
                            }
                            z63Var2.setSelectedReaction(nb9Var2);
                            eb7Var.e0.getReactionsWindow().a.invalidate();
                        }
                    }
                    ua7Var.c();
                    if (!z3) {
                        TLRPC.TL_message tL_message = new TLRPC.TL_message();
                        long j6 = eb7Var.I;
                        tL_message.effect = j6;
                        if (j6 != 0) {
                            tL_message.flags2 |= 4;
                        }
                        eb7Var.a0.d(null, 0, null, new e97(i, tL_message, false, false), 0, false, false, 0.0f, 0.0f, true);
                    }
                }
                if (z5 && (eVar = this.a) != null) {
                    new c41(eb7Var.G, eb7Var.b).Q(R.raw.star_premium_2, 36, pl.P2(ag6.M0(2131754238, null), -1, 2, new ax1(eVar, (byte) 3), null)).j();
                }
                eb7Var.H.invalidate();
            }
        }
    }

    @Override // ya9
    public final boolean k() {
        return true;
    }

    @Override // ya9
    public final boolean m() {
        return false;
    }

    @Override // ya9
    public final boolean u() {
        return false;
    }

    @Override // ya9
    public final void s() {
    }

    @Override // ya9
    public final void q(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
