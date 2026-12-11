// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class wb7 implements dc9 {
    public final /* synthetic */ e a;
    public final /* synthetic */ dc7 b;

    public wb7(dc7 dc7Var, e eVar) {
        this.b = dc7Var;
        this.a = eVar;
    }

    @Override // dc9
    public final void l(View view, sc9 sc9Var, boolean z, boolean z2) {
        byte b;
        long j;
        boolean z3;
        e eVar;
        boolean z4;
        sc9 sc9Var2 = sc9Var;
        if (sc9Var2 != null) {
            dc7 dc7Var = this.b;
            vb7 vb7Var = dc7Var.e0;
            tb7 tb7Var = dc7Var.a0;
            int i = dc7Var.c;
            if (vb7Var != null) {
                boolean z5 = !djc.h(i).p() && sc9Var2.d;
                td2 td2Var = dc7Var.Q;
                if (td2Var != null) {
                    ca7 messageObject = td2Var.getMessageObject();
                    if (messageObject == null) {
                        return;
                    }
                    TLRPC.Message message = messageObject.k;
                    long j2 = message.effect;
                    long j3 = sc9Var2.c;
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
                        dc7Var.Q.A3(messageObject, dc7Var.j(messageObject), dc7Var.N.size() > 1, false, false, false);
                        dc7Var.e0.setSelectedReactionAnimated(z4 ? null : sc9Var2);
                        if (dc7Var.e0.getReactionsWindow() != null && dc7Var.e0.getReactionsWindow().m != null) {
                            h73 h73Var = dc7Var.e0.getReactionsWindow().m;
                            if (z4) {
                                sc9Var2 = null;
                            }
                            h73Var.setSelectedReaction(sc9Var2);
                            dc7Var.e0.getReactionsWindow().a.invalidate();
                        }
                    }
                    tb7Var.c();
                    if (!z4) {
                        tb7Var.n(dc7Var.Q, 0, false, false);
                    }
                    if (z5) {
                        TLRPC.Message message2 = messageObject.k;
                        message2.effect = j2;
                        if (j2 == 0) {
                            message2.flags2 &= -5;
                        }
                    }
                    ub7 ub7Var = dc7Var.X;
                    if (ub7Var != null) {
                        ub7Var.setEffect(messageObject.k.effect);
                    }
                    dc7Var.m(messageObject.k.effect);
                } else {
                    b = 4;
                    if (dc7Var.l0 != null) {
                        long j4 = sc9Var2.c;
                        if (j4 == dc7Var.I) {
                            dc7Var.I = 0L;
                            z3 = true;
                            j = 0;
                        } else {
                            dc7Var.I = j4;
                            j = j4;
                            z3 = false;
                        }
                        ub7 ub7Var2 = dc7Var.X;
                        if (ub7Var2 != null) {
                            ub7Var2.setEffect(j);
                        }
                        dc7Var.m(dc7Var.I);
                        if (!z5) {
                            TLRPC.TL_availableEffect Z0 = dc7Var.I == 0 ? null : li7.s1(i).Z0(dc7Var.I);
                            nm nmVar = dc7Var.J;
                            if (nmVar != null) {
                                if (dc7Var.I == 0 || Z0 == null) {
                                    nmVar.g(null, true);
                                } else {
                                    nmVar.g(ay3.g(Z0.emoticon), true);
                                }
                            }
                            dc7Var.e0.setSelectedReactionAnimated(z3 ? null : sc9Var2);
                            if (dc7Var.e0.getReactionsWindow() != null && dc7Var.e0.getReactionsWindow().m != null) {
                                h73 h73Var2 = dc7Var.e0.getReactionsWindow().m;
                                if (z3) {
                                    sc9Var2 = null;
                                }
                                h73Var2.setSelectedReaction(sc9Var2);
                                dc7Var.e0.getReactionsWindow().a.invalidate();
                            }
                        }
                        tb7Var.c();
                        if (!z3) {
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            long j5 = dc7Var.I;
                            tL_message.effect = j5;
                            if (j5 != 0) {
                                tL_message.flags2 |= 4;
                            }
                            dc7Var.a0.d(null, 0, null, new ca7(i, tL_message, false, false), 0, false, false, 0.0f, 0.0f, true);
                        }
                    }
                }
                if (z5 && (eVar = this.a) != null) {
                    new m41(dc7Var.G, dc7Var.b).Q(R.raw.star_premium_2, 36, am.Q2(jh6.M0(2131754238, null), -1, 2, new hh0(eVar, b), null)).j();
                }
                dc7Var.H.invalidate();
            }
        }
    }

    @Override // dc9
    public final boolean n() {
        return true;
    }

    @Override // dc9
    public final boolean o() {
        return false;
    }

    @Override // dc9
    public final boolean y() {
        return false;
    }

    @Override // dc9
    public final void t() {
    }

    @Override // dc9
    public final void r(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
