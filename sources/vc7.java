// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class vc7 implements jd9 {
    public final /* synthetic */ e a;
    public final /* synthetic */ cd7 b;

    public vc7(cd7 cd7Var, e eVar) {
        this.b = cd7Var;
        this.a = eVar;
    }

    @Override // jd9
    public final void m(View view, yd9 yd9Var, boolean z, boolean z2) {
        byte b;
        long j;
        boolean z3;
        e eVar;
        boolean z4;
        yd9 yd9Var2 = yd9Var;
        if (yd9Var2 != null) {
            cd7 cd7Var = this.b;
            uc7 uc7Var = cd7Var.e0;
            sc7 sc7Var = cd7Var.a0;
            int i = cd7Var.c;
            if (uc7Var != null) {
                boolean z5 = !glc.h(i).p() && yd9Var2.d;
                yd2 yd2Var = cd7Var.Q;
                if (yd2Var != null) {
                    bb7 messageObject = yd2Var.getMessageObject();
                    if (messageObject == null) {
                        return;
                    }
                    TLRPC.Message message = messageObject.k;
                    long j2 = message.effect;
                    long j3 = yd9Var2.c;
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
                        cd7Var.Q.B3(messageObject, cd7Var.j(messageObject), cd7Var.N.size() > 1, false, false, false);
                        cd7Var.e0.setSelectedReactionAnimated(z4 ? null : yd9Var2);
                        if (cd7Var.e0.getReactionsWindow() != null && cd7Var.e0.getReactionsWindow().m != null) {
                            v73 v73Var = cd7Var.e0.getReactionsWindow().m;
                            if (z4) {
                                yd9Var2 = null;
                            }
                            v73Var.setSelectedReaction(yd9Var2);
                            cd7Var.e0.getReactionsWindow().a.invalidate();
                        }
                    }
                    sc7Var.c();
                    if (!z4) {
                        sc7Var.n(cd7Var.Q, 0, false, false);
                    }
                    if (z5) {
                        TLRPC.Message message2 = messageObject.k;
                        message2.effect = j2;
                        if (j2 == 0) {
                            message2.flags2 &= -5;
                        }
                    }
                    tc7 tc7Var = cd7Var.X;
                    if (tc7Var != null) {
                        tc7Var.setEffect(messageObject.k.effect);
                    }
                    cd7Var.m(messageObject.k.effect);
                } else {
                    b = 4;
                    if (cd7Var.l0 != null) {
                        long j4 = yd9Var2.c;
                        if (j4 == cd7Var.I) {
                            cd7Var.I = 0L;
                            z3 = true;
                            j = 0;
                        } else {
                            cd7Var.I = j4;
                            j = j4;
                            z3 = false;
                        }
                        tc7 tc7Var2 = cd7Var.X;
                        if (tc7Var2 != null) {
                            tc7Var2.setEffect(j);
                        }
                        cd7Var.m(cd7Var.I);
                        if (!z5) {
                            TLRPC.TL_availableEffect Z0 = cd7Var.I == 0 ? null : mj7.s1(i).Z0(cd7Var.I);
                            om omVar = cd7Var.J;
                            if (omVar != null) {
                                if (cd7Var.I == 0 || Z0 == null) {
                                    omVar.g(null, true);
                                } else {
                                    omVar.g(ry3.g(Z0.emoticon), true);
                                }
                            }
                            cd7Var.e0.setSelectedReactionAnimated(z3 ? null : yd9Var2);
                            if (cd7Var.e0.getReactionsWindow() != null && cd7Var.e0.getReactionsWindow().m != null) {
                                v73 v73Var2 = cd7Var.e0.getReactionsWindow().m;
                                if (z3) {
                                    yd9Var2 = null;
                                }
                                v73Var2.setSelectedReaction(yd9Var2);
                                cd7Var.e0.getReactionsWindow().a.invalidate();
                            }
                        }
                        sc7Var.c();
                        if (!z3) {
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            long j5 = cd7Var.I;
                            tL_message.effect = j5;
                            if (j5 != 0) {
                                tL_message.flags2 |= 4;
                            }
                            cd7Var.a0.d(null, 0, null, new bb7(i, tL_message, false, false), 0, false, false, 0.0f, 0.0f, true);
                        }
                    }
                }
                if (z5 && (eVar = this.a) != null) {
                    new m41(cd7Var.G, cd7Var.b).Q(R.raw.star_premium_2, 36, bm.Q2(ii6.M0(2131754238, null), -1, 2, new hh0(eVar, b), null)).j();
                }
                cd7Var.H.invalidate();
            }
        }
    }

    @Override // jd9
    public final boolean n() {
        return true;
    }

    @Override // jd9
    public final boolean o() {
        return false;
    }

    @Override // jd9
    public final boolean y() {
        return false;
    }

    @Override // jd9
    public final void u() {
    }

    @Override // jd9
    public final void t(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
