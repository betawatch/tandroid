// default package

import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import java.io.Serializable;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ys2 implements ohe, s78, phe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ it2 b;

    public /* synthetic */ ys2(it2 it2Var, byte b) {
        this.a = b;
        this.b = it2Var;
    }

    @Override // s78
    public final w9f D1(View view, w9f w9fVar) {
        t9f t9fVar = w9fVar.a;
        t26 f = t9fVar.f(527);
        it2 it2Var = this.b;
        it2Var.M1 = f;
        it2Var.N1 = t9fVar.f(519);
        it2Var.y1.j(an.M(56.0f) + it2Var.M1.b, it2Var.M1.d, false);
        it2Var.A1.invalidate();
        return w9f.b;
    }

    @Override // phe
    public final Boolean e(lce lceVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        long j;
        boolean z2;
        boolean z3;
        int i = it2.O1;
        Object obj = lceVar.H;
        boolean z4 = obj instanceof TLRPC.Chat;
        it2 it2Var = this.b;
        boolean z5 = true;
        if (!z4) {
            if (obj instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) obj;
                long j2 = user.id;
                boolean v = zfe.v(user);
                TLRPC.Chat chat = it2Var.o1;
                z = chat != null && ((user.bot && user.bot_can_edit) || yg2.y(27, chat));
                j = j2;
                z2 = v;
                z3 = false;
            }
            z5 = false;
            return Boolean.valueOf(z5);
        }
        TLRPC.Chat chat2 = (TLRPC.Chat) obj;
        long j3 = -chat2.id;
        boolean V = yg2.V(chat2);
        TLRPC.Chat chat3 = it2Var.o1;
        z = chat3 != null && (chat2.creator || yg2.y(27, chat3));
        j = j3;
        z3 = V;
        z2 = false;
        if (z) {
            y66 I = y66.I(it2Var.c, null, view);
            I.b(R.drawable.msg_cancel, qo6.M0(2131751838, null), new yo1(it2Var, z2, z3, j, (byte) 2), true);
            I.Z(it2Var.t1.d.c1(view, true));
            I.c0();
            return Boolean.valueOf(z5);
        }
        z5 = false;
        return Boolean.valueOf(z5);
    }

    @Override // ohe
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        long j;
        TLRPC.Chat chat;
        byte b = this.a;
        it2 it2Var = this.b;
        lce lceVar = (lce) obj;
        View view = (View) obj2;
        switch (b) {
            case 0:
                it2Var.C0(lceVar);
                break;
            case 1:
            default:
                int i = it2.O1;
                it2Var.z0(lceVar);
                break;
            case 2:
                int i2 = it2.O1;
                it2Var.C0(lceVar);
                break;
            case 3:
                int i3 = it2.O1;
                e eVar = it2Var.s1;
                if (!it2Var.z0(lceVar)) {
                    int i4 = lceVar.d;
                    boolean z = false;
                    if (i4 != 101) {
                        if (i4 != 100) {
                            Object obj3 = lceVar.H;
                            if (obj3 instanceof TLRPC.Chat) {
                                TLRPC.Chat chat2 = (TLRPC.Chat) obj3;
                                z = yg2.V(chat2);
                                j = -chat2.id;
                                chat = chat2;
                            } else if (obj3 instanceof TLRPC.User) {
                                j = ((TLRPC.User) obj3).id;
                                chat = null;
                            }
                            int b2 = rt2.b(it2Var.a, j);
                            if (b2 != 1 && b2 != 2) {
                                if (b2 != 3) {
                                    if (b2 == 4) {
                                        sw2.v(null, z ? 2131751853 : 2131751850, new x51((FrameLayout) it2Var.b, it2Var.K0), R.raw.e_hand_2, 36);
                                        break;
                                    }
                                } else {
                                    d96 d96Var = new d96(it2Var.getContext(), chat, null, it2Var.s1, it2Var.K0);
                                    d96Var.r1 = new x51((FrameLayout) it2Var.b, it2Var.K0);
                                    d96Var.show();
                                    break;
                                }
                            } else {
                                if (eVar instanceof rx1) {
                                    rx1 rx1Var = (rx1) eVar;
                                    TLRPC.Chat chat3 = rx1Var.e;
                                    TLRPC.User j2 = rx1Var.j();
                                    if ((chat3 != null && chat3.id == (-j)) || (j2 != null && j2.id == j)) {
                                        it2Var.dismiss();
                                        break;
                                    }
                                }
                                Bundle bundle = new Bundle();
                                if (j > 0) {
                                    bundle.putLong("user_id", j);
                                } else {
                                    bundle.putLong("chat_id", -j);
                                }
                                if (!yg2.c0(chat)) {
                                    eVar.presentFragment(new rx1(bundle));
                                } else if (yg2.a(chat)) {
                                    rx1 rx1Var2 = new rx1(bundle);
                                    jx4.a(rx1Var2, zs7.a(j, kq7.w1(it2Var.a).d4.getLong(qz6.m(chat.id, "forumlasttopic"), 1L)));
                                    eVar.presentFragment(rx1Var2);
                                } else {
                                    eVar.presentFragment(new u3e(bundle));
                                }
                                it2Var.dismiss();
                                break;
                            }
                        } else {
                            it2Var.m1.E(1);
                            it2Var.F1.e();
                            break;
                        }
                    } else {
                        it2Var.p1 = !it2Var.p1;
                        kq7.w1(it2Var.a).z5(it2Var.n1, it2Var.p1);
                        if (!(view instanceof kod)) {
                            it2Var.t1.d.j3.O(false);
                            break;
                        } else {
                            ((kod) view).getCheckBox().c(it2Var.p1, true);
                            break;
                        }
                    }
                }
                break;
        }
    }
}
