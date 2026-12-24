// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class yj7 implements am9 {
    public final /* synthetic */ e a;
    public final /* synthetic */ fk7 b;

    public yj7(fk7 fk7Var, e eVar) {
        this.b = fk7Var;
        this.a = eVar;
    }

    @Override // am9
    public final boolean A() {
        return false;
    }

    @Override // am9
    public final boolean Q() {
        return false;
    }

    @Override // am9
    public final void y(View view, pm9 pm9Var, boolean z, boolean z2) {
        byte b;
        long j;
        boolean z3;
        e eVar;
        boolean z4;
        pm9 pm9Var2 = pm9Var;
        if (pm9Var2 != null) {
            fk7 fk7Var = this.b;
            xj7 xj7Var = fk7Var.h0;
            vj7 vj7Var = fk7Var.d0;
            int i = fk7Var.c;
            if (xj7Var != null) {
                boolean z5 = !hwc.h(i).p() && pm9Var2.d;
                eg2 eg2Var = fk7Var.T;
                if (eg2Var != null) {
                    fi7 messageObject = eg2Var.getMessageObject();
                    if (messageObject == null) {
                        return;
                    }
                    TLRPC.Message message = messageObject.k;
                    long j2 = message.effect;
                    long j3 = pm9Var2.c;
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
                        fk7Var.T.L3(messageObject, fk7Var.j(messageObject), fk7Var.Q.size() > 1, false, false);
                        fk7Var.h0.setSelectedReactionAnimated(z4 ? null : pm9Var2);
                        if (fk7Var.h0.getReactionsWindow() != null && fk7Var.h0.getReactionsWindow().m != null) {
                            ca3 ca3Var = fk7Var.h0.getReactionsWindow().m;
                            if (z4) {
                                pm9Var2 = null;
                            }
                            ca3Var.setSelectedReaction(pm9Var2);
                            fk7Var.h0.getReactionsWindow().a.invalidate();
                        }
                    }
                    vj7Var.c();
                    if (!z4) {
                        vj7Var.n(fk7Var.T, 0, false, false);
                    }
                    if (z5) {
                        TLRPC.Message message2 = messageObject.k;
                        message2.effect = j2;
                        if (j2 == 0) {
                            message2.flags2 &= -5;
                        }
                    }
                    wj7 wj7Var = fk7Var.a0;
                    if (wj7Var != null) {
                        wj7Var.setEffect(messageObject.k.effect);
                    }
                    fk7Var.m(messageObject.k.effect);
                } else {
                    b = 4;
                    if (fk7Var.o0 != null) {
                        long j4 = pm9Var2.c;
                        if (j4 == fk7Var.L) {
                            fk7Var.L = 0L;
                            z3 = true;
                            j = 0;
                        } else {
                            fk7Var.L = j4;
                            j = j4;
                            z3 = false;
                        }
                        wj7 wj7Var2 = fk7Var.a0;
                        if (wj7Var2 != null) {
                            wj7Var2.setEffect(j);
                        }
                        fk7Var.m(fk7Var.L);
                        if (!z5) {
                            TLRPC.TL_availableEffect a1 = fk7Var.L == 0 ? null : pq7.v1(i).a1(fk7Var.L);
                            pn pnVar = fk7Var.M;
                            if (pnVar != null) {
                                if (fk7Var.L == 0 || a1 == null) {
                                    pnVar.g(null, true);
                                } else {
                                    pnVar.g(u24.g(a1.emoticon), true);
                                }
                            }
                            fk7Var.h0.setSelectedReactionAnimated(z3 ? null : pm9Var2);
                            if (fk7Var.h0.getReactionsWindow() != null && fk7Var.h0.getReactionsWindow().m != null) {
                                ca3 ca3Var2 = fk7Var.h0.getReactionsWindow().m;
                                if (z3) {
                                    pm9Var2 = null;
                                }
                                ca3Var2.setSelectedReaction(pm9Var2);
                                fk7Var.h0.getReactionsWindow().a.invalidate();
                            }
                        }
                        vj7Var.c();
                        if (!z3) {
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            long j5 = fk7Var.L;
                            tL_message.effect = j5;
                            if (j5 != 0) {
                                tL_message.flags2 |= 4;
                            }
                            fk7Var.d0.d(null, 0, null, new fi7(i, tL_message, false, false), 0, false, false, 0.0f, 0.0f, true);
                        }
                    }
                }
                if (z5 && (eVar = this.a) != null) {
                    new d61(fk7Var.J, fk7Var.b).Q(R.raw.star_premium_2, 36, cn.R2(xo6.M0(2131754206, null), -1, 2, new ti0(eVar, b), null)).j();
                }
                fk7Var.K.invalidate();
            }
        }
    }

    @Override // am9
    public final boolean z() {
        return true;
    }

    @Override // am9
    public final void M() {
    }

    @Override // am9
    public final void H(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
