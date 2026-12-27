// default package

import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import java.io.Serializable;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xs2 implements cge, v68, dge {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ht2 b;

    public /* synthetic */ xs2(ht2 ht2Var, byte b) {
        this.a = b;
        this.b = ht2Var;
    }

    @Override // v68
    public final h8f C1(View view, h8f h8fVar) {
        e8f e8fVar = h8fVar.a;
        r26 f = e8fVar.f(527);
        ht2 ht2Var = this.b;
        ht2Var.M1 = f;
        ht2Var.N1 = e8fVar.f(519);
        ht2Var.y1.j(an.M(56.0f) + ht2Var.M1.b, ht2Var.M1.d, false);
        ht2Var.A1.invalidate();
        return h8f.b;
    }

    @Override // dge
    public final Boolean e(zae zaeVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        long j;
        boolean z2;
        boolean z3;
        int i = ht2.O1;
        Object obj = zaeVar.H;
        boolean z4 = obj instanceof TLRPC.Chat;
        ht2 ht2Var = this.b;
        boolean z5 = true;
        if (!z4) {
            if (obj instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) obj;
                long j2 = user.id;
                boolean v = nee.v(user);
                TLRPC.Chat chat = ht2Var.o1;
                z = chat != null && ((user.bot && user.bot_can_edit) || xg2.y(27, chat));
                j = j2;
                z2 = v;
                z3 = false;
            }
            z5 = false;
            return Boolean.valueOf(z5);
        }
        TLRPC.Chat chat2 = (TLRPC.Chat) obj;
        long j3 = -chat2.id;
        boolean V = xg2.V(chat2);
        TLRPC.Chat chat3 = ht2Var.o1;
        z = chat3 != null && (chat2.creator || xg2.y(27, chat3));
        j = j3;
        z3 = V;
        z2 = false;
        if (z) {
            w66 I = w66.I(ht2Var.c, null, view);
            I.b(R.drawable.msg_cancel, oo6.M0(2131751838, null), new xo1(ht2Var, z2, z3, j, (byte) 2), true);
            I.Z(ht2Var.t1.d.c1(view, true));
            I.c0();
            return Boolean.valueOf(z5);
        }
        z5 = false;
        return Boolean.valueOf(z5);
    }

    @Override // cge
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        long j;
        TLRPC.Chat chat;
        byte b = this.a;
        ht2 ht2Var = this.b;
        zae zaeVar = (zae) obj;
        View view = (View) obj2;
        switch (b) {
            case 0:
                ht2Var.C0(zaeVar);
                break;
            case 1:
            default:
                int i = ht2.O1;
                ht2Var.z0(zaeVar);
                break;
            case 2:
                int i2 = ht2.O1;
                ht2Var.C0(zaeVar);
                break;
            case 3:
                int i3 = ht2.O1;
                e eVar = ht2Var.s1;
                if (!ht2Var.z0(zaeVar)) {
                    int i4 = zaeVar.d;
                    boolean z = false;
                    if (i4 != 101) {
                        if (i4 != 100) {
                            Object obj3 = zaeVar.H;
                            if (obj3 instanceof TLRPC.Chat) {
                                TLRPC.Chat chat2 = (TLRPC.Chat) obj3;
                                z = xg2.V(chat2);
                                j = -chat2.id;
                                chat = chat2;
                            } else if (obj3 instanceof TLRPC.User) {
                                j = ((TLRPC.User) obj3).id;
                                chat = null;
                            }
                            int b2 = qt2.b(ht2Var.a, j);
                            if (b2 != 1 && b2 != 2) {
                                if (b2 != 3) {
                                    if (b2 == 4) {
                                        rw2.v(null, z ? 2131751853 : 2131751850, new w51((FrameLayout) ht2Var.b, ht2Var.K0), R.raw.e_hand_2, 36);
                                        break;
                                    }
                                } else {
                                    b96 b96Var = new b96(ht2Var.getContext(), chat, null, ht2Var.s1, ht2Var.K0);
                                    b96Var.r1 = new w51((FrameLayout) ht2Var.b, ht2Var.K0);
                                    b96Var.show();
                                    break;
                                }
                            } else {
                                if (eVar instanceof qx1) {
                                    qx1 qx1Var = (qx1) eVar;
                                    TLRPC.Chat chat3 = qx1Var.e;
                                    TLRPC.User j2 = qx1Var.j();
                                    if ((chat3 != null && chat3.id == (-j)) || (j2 != null && j2.id == j)) {
                                        ht2Var.dismiss();
                                        break;
                                    }
                                }
                                Bundle bundle = new Bundle();
                                if (j > 0) {
                                    bundle.putLong("user_id", j);
                                } else {
                                    bundle.putLong("chat_id", -j);
                                }
                                if (!xg2.c0(chat)) {
                                    eVar.presentFragment(new qx1(bundle));
                                } else if (xg2.a(chat)) {
                                    qx1 qx1Var2 = new qx1(bundle);
                                    ix4.a(qx1Var2, ls7.a(j, wp7.w1(ht2Var.a).d4.getLong(cz6.m(chat.id, "forumlasttopic"), 1L)));
                                    eVar.presentFragment(qx1Var2);
                                } else {
                                    eVar.presentFragment(new h2e(bundle));
                                }
                                ht2Var.dismiss();
                                break;
                            }
                        } else {
                            ht2Var.m1.E(1);
                            ht2Var.F1.e();
                            break;
                        }
                    } else {
                        ht2Var.p1 = !ht2Var.p1;
                        wp7.w1(ht2Var.a).z5(ht2Var.n1, ht2Var.p1);
                        if (!(view instanceof bnd)) {
                            ht2Var.t1.d.j3.O(false);
                            break;
                        } else {
                            ((bnd) view).getCheckBox().c(ht2Var.p1, true);
                            break;
                        }
                    }
                }
                break;
        }
    }
}
