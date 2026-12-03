// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class zb2 extends l06 {
    public final /* synthetic */ TLRPC.Chat x;
    public final /* synthetic */ ac2 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zb2(ac2 ac2Var, Context context, TLRPC.Chat chat, TLRPC.Chat chat2) {
        super(context, chat);
        this.y = ac2Var;
        this.x = chat2;
    }

    @Override // l06
    public final boolean a(boolean z, j06 j06Var) {
        dc2 dc2Var = this.y.d;
        if (dc2Var.Q) {
            return false;
        }
        dc2Var.Q = true;
        e(new yb2(this, j06Var, (byte) 2), new tg(this, this.x, z, (Runnable) j06Var, (byte) 11));
        return true;
    }

    @Override // l06
    public final boolean b(boolean z, k06 k06Var) {
        dc2 dc2Var = this.y.d;
        if (dc2Var.P) {
            return false;
        }
        dc2Var.P = true;
        e(new yb2(this, k06Var, (byte) 2), new tg(this, this.x, z, (Runnable) k06Var, (byte) 10));
        return true;
    }

    public final void e(yb2 yb2Var, Runnable runnable) {
        dc2 dc2Var = this.y.d;
        if (oe2.T(dc2Var.f)) {
            runnable.run();
        } else {
            dc2Var.getMessagesController().R(dc2Var.getParentActivity(), this.x.id, dc2Var, new f92((Object) this, (Object) runnable, (byte) 4), yb2Var);
        }
    }
}
