// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class yd7 implements gf9 {
    public final /* synthetic */ e a;
    public final /* synthetic */ fe7 b;

    public yd7(fe7 fe7Var, e eVar) {
        this.b = fe7Var;
        this.a = eVar;
    }

    @Override // gf9
    public final boolean B() {
        return false;
    }

    @Override // gf9
    public final void b(View view, vf9 vf9Var, boolean z, boolean z2) {
        byte b;
        long j;
        boolean z3;
        e eVar;
        boolean z4;
        vf9 vf9Var2 = vf9Var;
        if (vf9Var2 != null) {
            fe7 fe7Var = this.b;
            xd7 xd7Var = fe7Var.e0;
            vd7 vd7Var = fe7Var.a0;
            int i = fe7Var.c;
            if (xd7Var != null) {
                boolean z5 = !znc.h(i).p() && vf9Var2.d;
                yd2 yd2Var = fe7Var.Q;
                if (yd2Var != null) {
                    fc7 messageObject = yd2Var.getMessageObject();
                    if (messageObject == null) {
                        return;
                    }
                    TLRPC.Message message = messageObject.k;
                    long j2 = message.effect;
                    long j3 = vf9Var2.c;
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
                        fe7Var.Q.K3(messageObject, fe7Var.j(messageObject), fe7Var.N.size() > 1, false, false);
                        fe7Var.e0.setSelectedReactionAnimated(z4 ? null : vf9Var2);
                        if (fe7Var.e0.getReactionsWindow() != null && fe7Var.e0.getReactionsWindow().m != null) {
                            q73 q73Var = fe7Var.e0.getReactionsWindow().m;
                            if (z4) {
                                vf9Var2 = null;
                            }
                            q73Var.setSelectedReaction(vf9Var2);
                            fe7Var.e0.getReactionsWindow().a.invalidate();
                        }
                    }
                    vd7Var.c();
                    if (!z4) {
                        vd7Var.n(fe7Var.Q, 0, false, false);
                    }
                    if (z5) {
                        TLRPC.Message message2 = messageObject.k;
                        message2.effect = j2;
                        if (j2 == 0) {
                            message2.flags2 &= -5;
                        }
                    }
                    wd7 wd7Var = fe7Var.X;
                    if (wd7Var != null) {
                        wd7Var.setEffect(messageObject.k.effect);
                    }
                    fe7Var.m(messageObject.k.effect);
                } else {
                    b = 4;
                    if (fe7Var.l0 != null) {
                        long j4 = vf9Var2.c;
                        if (j4 == fe7Var.I) {
                            fe7Var.I = 0L;
                            z3 = true;
                            j = 0;
                        } else {
                            fe7Var.I = j4;
                            j = j4;
                            z3 = false;
                        }
                        wd7 wd7Var2 = fe7Var.X;
                        if (wd7Var2 != null) {
                            wd7Var2.setEffect(j);
                        }
                        fe7Var.m(fe7Var.I);
                        if (!z5) {
                            TLRPC.TL_availableEffect Z0 = fe7Var.I == 0 ? null : pk7.u1(i).Z0(fe7Var.I);
                            om omVar = fe7Var.J;
                            if (omVar != null) {
                                if (fe7Var.I == 0 || Z0 == null) {
                                    omVar.g(null, true);
                                } else {
                                    omVar.g(sy3.g(Z0.emoticon), true);
                                }
                            }
                            fe7Var.e0.setSelectedReactionAnimated(z3 ? null : vf9Var2);
                            if (fe7Var.e0.getReactionsWindow() != null && fe7Var.e0.getReactionsWindow().m != null) {
                                q73 q73Var2 = fe7Var.e0.getReactionsWindow().m;
                                if (z3) {
                                    vf9Var2 = null;
                                }
                                q73Var2.setSelectedReaction(vf9Var2);
                                fe7Var.e0.getReactionsWindow().a.invalidate();
                            }
                        }
                        vd7Var.c();
                        if (!z3) {
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            long j5 = fe7Var.I;
                            tL_message.effect = j5;
                            if (j5 != 0) {
                                tL_message.flags2 |= 4;
                            }
                            fe7Var.a0.d(null, 0, null, new fc7(i, tL_message, false, false), 0, false, false, 0.0f, 0.0f, true);
                        }
                    }
                }
                if (z5 && (eVar = this.a) != null) {
                    new j41(fe7Var.G, fe7Var.b).Q(R.raw.star_premium_2, 36, bm.R2(wi6.M0(2131754238, null), -1, 2, new hh0(eVar, b), null)).j();
                }
                fe7Var.H.invalidate();
            }
        }
    }

    @Override // gf9
    public final boolean c() {
        return true;
    }

    @Override // gf9
    public final boolean p() {
        return false;
    }

    @Override // gf9
    public final void y() {
    }

    @Override // gf9
    public final void w(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
