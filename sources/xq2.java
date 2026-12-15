// default package

import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import java.io.Serializable;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xq2 implements vmc, vz7, wmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ir2 b;

    public /* synthetic */ xq2(ir2 ir2Var, byte b) {
        this.a = b;
        this.b = ir2Var;
    }

    @Override // wmc
    public final Boolean i(gic gicVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        long j;
        boolean z2;
        boolean z3;
        int i = ir2.L1;
        Object obj = gicVar.H;
        boolean z4 = obj instanceof TLRPC.Chat;
        ir2 ir2Var = this.b;
        boolean z5 = true;
        if (!z4) {
            if (obj instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) obj;
                long j2 = user.id;
                boolean v = rlc.v(user);
                TLRPC.Chat chat = ir2Var.l1;
                z = chat != null && ((user.bot && user.bot_can_edit) || bf2.y(27, chat));
                j = j2;
                z2 = v;
                z3 = false;
            }
            z5 = false;
            return Boolean.valueOf(z5);
        }
        TLRPC.Chat chat2 = (TLRPC.Chat) obj;
        long j3 = -chat2.id;
        boolean V = bf2.V(chat2);
        TLRPC.Chat chat3 = ir2Var.l1;
        z = chat3 != null && (chat2.creator || bf2.y(27, chat3));
        j = j3;
        z3 = V;
        z2 = false;
        if (z) {
            s06 I = s06.I(ir2Var.c, null, view);
            I.b(R.drawable.msg_cancel, hi6.M0(2131751874, null), new kn1(ir2Var, z2, z3, j, (byte) 2), true);
            I.Z(ir2Var.q1.d.b1(view, true));
            I.c0();
            return Boolean.valueOf(z5);
        }
        z5 = false;
        return Boolean.valueOf(z5);
    }

    @Override // vmc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        long j;
        TLRPC.Chat chat;
        byte b = this.a;
        ir2 ir2Var = this.b;
        gic gicVar = (gic) obj;
        View view = (View) obj2;
        switch (b) {
            case 0:
                ir2Var.B0(gicVar);
                break;
            case 1:
            default:
                int i = ir2.L1;
                ir2Var.y0(gicVar);
                break;
            case 2:
                int i2 = ir2.L1;
                ir2Var.B0(gicVar);
                break;
            case 3:
                int i3 = ir2.L1;
                e eVar = ir2Var.p1;
                if (!ir2Var.y0(gicVar)) {
                    int i4 = gicVar.d;
                    boolean z = false;
                    if (i4 != 101) {
                        if (i4 != 100) {
                            Object obj3 = gicVar.H;
                            if (obj3 instanceof TLRPC.Chat) {
                                TLRPC.Chat chat2 = (TLRPC.Chat) obj3;
                                z = bf2.V(chat2);
                                j = -chat2.id;
                                chat = chat2;
                            } else if (obj3 instanceof TLRPC.User) {
                                j = ((TLRPC.User) obj3).id;
                                chat = null;
                            }
                            int b2 = rr2.b(ir2Var.a, j);
                            if (b2 != 1 && b2 != 2) {
                                if (b2 != 3) {
                                    if (b2 == 4) {
                                        zu2.u(null, z ? 2131751889 : 2131751886, new m41((FrameLayout) ir2Var.b, ir2Var.H0), R.raw.e_hand_2, 36);
                                        break;
                                    }
                                } else {
                                    v26 v26Var = new v26(ir2Var.getContext(), chat, null, ir2Var.p1, ir2Var.H0);
                                    v26Var.o1 = new m41((FrameLayout) ir2Var.b, ir2Var.H0);
                                    v26Var.show();
                                    break;
                                }
                            } else {
                                if (eVar instanceof gw1) {
                                    gw1 gw1Var = (gw1) eVar;
                                    TLRPC.Chat chat3 = gw1Var.e;
                                    TLRPC.User h = gw1Var.h();
                                    if ((chat3 != null && chat3.id == (-j)) || (h != null && h.id == j)) {
                                        ir2Var.dismiss();
                                        break;
                                    }
                                }
                                Bundle bundle = new Bundle();
                                if (j > 0) {
                                    bundle.putLong("user_id", j);
                                } else {
                                    bundle.putLong("chat_id", -j);
                                }
                                if (!bf2.c0(chat)) {
                                    eVar.presentFragment(new gw1(bundle));
                                } else if (bf2.a(chat)) {
                                    gw1 gw1Var2 = new gw1(bundle);
                                    os4.a(gw1Var2, yl7.a(j, lj7.s1(ir2Var.a).a4.getLong(d37.n(chat.id, "forumlasttopic"), 1L)));
                                    eVar.presentFragment(gw1Var2);
                                } else {
                                    eVar.presentFragment(new z9c(bundle));
                                }
                                ir2Var.dismiss();
                                break;
                            }
                        } else {
                            ir2Var.j1.E(1);
                            ir2Var.C1.e();
                            break;
                        }
                    } else {
                        ir2Var.m1 = !ir2Var.m1;
                        lj7.s1(ir2Var.a).t5(ir2Var.k1, ir2Var.m1);
                        if (!(view instanceof zub)) {
                            ir2Var.q1.d.h3.O(false);
                            break;
                        } else {
                            ((zub) view).getCheckBox().c(ir2Var.m1, true);
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // vz7
    public final ndd r1(View view, ndd nddVar) {
        kdd kddVar = nddVar.a;
        uw5 f = kddVar.f(527);
        ir2 ir2Var = this.b;
        ir2Var.J1 = f;
        ir2Var.K1 = kddVar.f(519);
        ir2Var.v1.j(bm.M(56.0f) + ir2Var.J1.b, ir2Var.J1.d, false);
        ir2Var.x1.invalidate();
        return ndd.b;
    }
}
