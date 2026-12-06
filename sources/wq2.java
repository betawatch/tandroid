// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class wq2 extends xfc {
    static {
        xfc.h(new wq2());
    }

    public static yfc i(vg7 vg7Var, oh3 oh3Var) {
        TLRPC.User user = vg7Var.c;
        if (user != null) {
            yfc L = yfc.L(wq2.class);
            long j = user.id;
            L.C = j;
            L.d = (int) (j ^ (j >>> 32));
            L.H = user;
            L.I = oh3Var;
            return L;
        }
        TLRPC.Chat chat = vg7Var.b;
        yfc L2 = yfc.L(wq2.class);
        long j2 = chat != null ? -chat.id : 0L;
        L2.C = j2;
        L2.d = (int) (j2 ^ (j2 >>> 32));
        L2.H = chat;
        L2.I = oh3Var;
        return L2;
    }

    @Override // xfc
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        sh3 sh3Var = (sh3) view;
        sh3Var.setDialogCellDelegate((oh3) yfcVar.I);
        Object obj = yfcVar.H;
        if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            sh3Var.Q0 = se2.e0(uic.t0, chat);
            TLRPC.Dialog S0 = qh7.s1(uic.t0).S0(-chat.id);
            sh3Var.P0 = S0 == null;
            if (S0 != null) {
                sh3Var.setCustomMessageWithoutRebuild(null);
                sh3Var.f0(S0, 0, 0);
                return;
            } else {
                sh3Var.setCustomMessageWithoutRebuild(fg6.G(chat.participants_count, "Members", new Object[0]));
                sh3Var.e0(-chat.id, null, 0, false, false);
                return;
            }
        }
        if (obj instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) obj;
            sh3Var.Q0 = se2.f0(uic.t0, user);
            TLRPC.Dialog S02 = qh7.s1(uic.t0).S0(user.id);
            sh3Var.P0 = S02 == null;
            if (S02 != null) {
                sh3Var.setCustomMessageWithoutRebuild(null);
                sh3Var.f0(S02, 0, 0);
            } else {
                sh3Var.setCustomMessageWithoutRebuild(fg6.M0(2131753142, null));
                sh3Var.e0(user.id, null, 0, false, false);
            }
        }
    }

    @Override // xfc
    public final boolean c(yfc yfcVar, yfc yfcVar2) {
        return yfcVar.d == yfcVar2.d;
    }

    @Override // xfc
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        sh3 sh3Var = new sh3(null, context, false, i, nvbVar);
        sh3Var.O0 = true;
        return sh3Var;
    }

    @Override // xfc
    public final boolean e(yfc yfcVar, yfc yfcVar2) {
        return yfcVar.d == yfcVar2.d;
    }
}
