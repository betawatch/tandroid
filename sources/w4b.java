// default package

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class w4b {
    public final um a;
    public go2 b;

    public w4b(int i, View view) {
        this.a = new um(hm.L(i), view);
    }

    public final um a(TLObject tLObject, int i, boolean z) {
        return tLObject instanceof TLRPC.User ? b((TLRPC.User) tLObject, null, i, z) : tLObject instanceof TLRPC.Chat ? b(null, (TLRPC.Chat) tLObject, i, z) : b(null, null, i, z);
    }

    public final um b(TLRPC.User user, TLRPC.Chat chat, int i, boolean z) {
        um umVar = this.a;
        if (chat != null) {
            if (chat.verified) {
                go2 go2Var = this.b;
                if (go2Var == null) {
                    go2Var = new go2(brb.e1, brb.i1);
                }
                this.b = go2Var;
                umVar.g(go2Var, z);
                umVar.k(null);
                return umVar;
            }
            if (fh3.f(chat.emoji_status) != 0) {
                umVar.j(fh3.f(chat.emoji_status), z);
                umVar.k(Integer.valueOf(i));
                return umVar;
            }
        }
        if (user != null) {
            if (user.verified) {
                go2 go2Var2 = this.b;
                if (go2Var2 == null) {
                    go2Var2 = new go2(brb.e1, brb.i1);
                }
                this.b = go2Var2;
                umVar.g(go2Var2, z);
                umVar.k(null);
                return umVar;
            }
            if (fh3.f(user.emoji_status) != 0) {
                umVar.j(fh3.f(user.emoji_status), z);
                umVar.k(Integer.valueOf(i));
                return umVar;
            }
            if (user.premium) {
                umVar.g(nn8.d().e, z);
                umVar.k(Integer.valueOf(i));
                return umVar;
            }
        }
        umVar.g(null, z);
        umVar.k(null);
        return umVar;
    }

    public w4b(FrameLayout frameLayout) {
        this(18, frameLayout);
    }
}
