// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class xc7 implements ld9 {
    public final /* synthetic */ e a;
    public final /* synthetic */ ed7 b;

    public xc7(ed7 ed7Var, e eVar) {
        this.b = ed7Var;
        this.a = eVar;
    }

    @Override // ld9
    public final void m(View view, ae9 ae9Var, boolean z, boolean z2) {
        byte b;
        long j;
        boolean z3;
        e eVar;
        boolean z4;
        ae9 ae9Var2 = ae9Var;
        if (ae9Var2 != null) {
            ed7 ed7Var = this.b;
            wc7 wc7Var = ed7Var.e0;
            uc7 uc7Var = ed7Var.a0;
            int i = ed7Var.c;
            if (wc7Var != null) {
                boolean z5 = !ilc.h(i).p() && ae9Var2.d;
                yd2 yd2Var = ed7Var.Q;
                if (yd2Var != null) {
                    db7 messageObject = yd2Var.getMessageObject();
                    if (messageObject == null) {
                        return;
                    }
                    TLRPC.Message message = messageObject.k;
                    long j2 = message.effect;
                    long j3 = ae9Var2.c;
                    b = 4;
                    int i2 = message.flags2;
                    if (j3 == j2) {
                        message.flags2 = i2 & (-5);
                        message.effect = 0L;
                        z4 = true;
                    } else {
                        message.flags2 = i2 | 4;
                        message.effect = j3;
                        z4 = false;
                    }
                    if (!z5) {
                        ed7Var.Q.B3(messageObject, ed7Var.j(messageObject), ed7Var.N.size() > 1, false, false, false);
                        ed7Var.e0.setSelectedReactionAnimated(z4 ? null : ae9Var2);
                        if (ed7Var.e0.getReactionsWindow() != null && ed7Var.e0.getReactionsWindow().m != null) {
                            v73 v73Var = ed7Var.e0.getReactionsWindow().m;
                            if (z4) {
                                ae9Var2 = null;
                            }
                            v73Var.setSelectedReaction(ae9Var2);
                            ed7Var.e0.getReactionsWindow().a.invalidate();
                        }
                    }
                    uc7Var.c();
                    if (!z4) {
                        uc7Var.n(ed7Var.Q, 0, false, false);
                    }
                    if (z5) {
                        TLRPC.Message message2 = messageObject.k;
                        message2.effect = j2;
                        if (j2 == 0) {
                            message2.flags2 &= -5;
                        }
                    }
                    vc7 vc7Var = ed7Var.X;
                    if (vc7Var != null) {
                        vc7Var.setEffect(messageObject.k.effect);
                    }
                    ed7Var.m(messageObject.k.effect);
                } else {
                    b = 4;
                    if (ed7Var.l0 != null) {
                        long j4 = ae9Var2.c;
                        if (j4 == ed7Var.I) {
                            ed7Var.I = 0L;
                            z3 = true;
                            j = 0;
                        } else {
                            ed7Var.I = j4;
                            j = j4;
                            z3 = false;
                        }
                        vc7 vc7Var2 = ed7Var.X;
                        if (vc7Var2 != null) {
                            vc7Var2.setEffect(j);
                        }
                        ed7Var.m(ed7Var.I);
                        if (!z5) {
                            TLRPC.TL_availableEffect Z0 = ed7Var.I == 0 ? null : oj7.s1(i).Z0(ed7Var.I);
                            om omVar = ed7Var.J;
                            if (omVar != null) {
                                if (ed7Var.I == 0 || Z0 == null) {
                                    omVar.g(null, true);
                                } else {
                                    omVar.g(ry3.g(Z0.emoticon), true);
                                }
                            }
                            ed7Var.e0.setSelectedReactionAnimated(z3 ? null : ae9Var2);
                            if (ed7Var.e0.getReactionsWindow() != null && ed7Var.e0.getReactionsWindow().m != null) {
                                v73 v73Var2 = ed7Var.e0.getReactionsWindow().m;
                                if (z3) {
                                    ae9Var2 = null;
                                }
                                v73Var2.setSelectedReaction(ae9Var2);
                                ed7Var.e0.getReactionsWindow().a.invalidate();
                            }
                        }
                        uc7Var.c();
                        if (!z3) {
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            long j5 = ed7Var.I;
                            tL_message.effect = j5;
                            if (j5 != 0) {
                                tL_message.flags2 |= 4;
                            }
                            ed7Var.a0.d(null, 0, null, new db7(i, tL_message, false, false), 0, false, false, 0.0f, 0.0f, true);
                        }
                    }
                }
                if (z5 && (eVar = this.a) != null) {
                    new m41(ed7Var.G, ed7Var.b).Q(R.raw.star_premium_2, 36, bm.Q2(ki6.M0(2131754238, null), -1, 2, new hh0(eVar, b), null)).j();
                }
                ed7Var.H.invalidate();
            }
        }
    }

    @Override // ld9
    public final boolean n() {
        return true;
    }

    @Override // ld9
    public final boolean o() {
        return false;
    }

    @Override // ld9
    public final boolean y() {
        return false;
    }

    @Override // ld9
    public final void u() {
    }

    @Override // ld9
    public final void t(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
