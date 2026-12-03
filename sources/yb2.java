// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class yb2 extends k06 {
    public final /* synthetic */ TLRPC.Chat x;
    public final /* synthetic */ zb2 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yb2(zb2 zb2Var, Context context, TLRPC.Chat chat, TLRPC.Chat chat2) {
        super(context, chat);
        this.y = zb2Var;
        this.x = chat2;
    }

    @Override // k06
    public final boolean a(boolean z, i06 i06Var) {
        cc2 cc2Var = this.y.d;
        if (cc2Var.Q) {
            return false;
        }
        cc2Var.Q = true;
        e(new xb2(this, i06Var, (byte) 2), new sg(this, this.x, z, (Runnable) i06Var, (byte) 11));
        return true;
    }

    @Override // k06
    public final boolean b(boolean z, j06 j06Var) {
        cc2 cc2Var = this.y.d;
        if (cc2Var.P) {
            return false;
        }
        cc2Var.P = true;
        e(new xb2(this, j06Var, (byte) 2), new sg(this, this.x, z, (Runnable) j06Var, (byte) 10));
        return true;
    }

    public final void e(xb2 xb2Var, Runnable runnable) {
        cc2 cc2Var = this.y.d;
        if (ne2.T(cc2Var.f)) {
            runnable.run();
        } else {
            cc2Var.getMessagesController().R(cc2Var.getParentActivity(), this.x.id, cc2Var, new e92((Object) this, (Object) runnable, (byte) 4), xb2Var);
        }
    }
}
