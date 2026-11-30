// default package

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class w5b {
    public final ul a;
    public jn2 b;

    public w5b(int i, View view) {
        this.a = new ul(hl.M(i), view);
    }

    public final ul a(TLObject tLObject, int i, boolean z) {
        return tLObject instanceof TLRPC.User ? b((TLRPC.User) tLObject, null, i, z) : tLObject instanceof TLRPC.Chat ? b(null, (TLRPC.Chat) tLObject, i, z) : b(null, null, i, z);
    }

    public final ul b(TLRPC.User user, TLRPC.Chat chat, int i, boolean z) {
        ul ulVar = this.a;
        if (chat != null) {
            if (chat.verified) {
                jn2 jn2Var = this.b;
                if (jn2Var == null) {
                    jn2Var = new jn2(xrb.e1, xrb.i1);
                }
                this.b = jn2Var;
                ulVar.g(jn2Var, z);
                ulVar.k(null);
                return ulVar;
            }
            if (ig3.f(chat.emoji_status) != 0) {
                ulVar.j(ig3.f(chat.emoji_status), z);
                ulVar.k(Integer.valueOf(i));
                return ulVar;
            }
        }
        if (user != null) {
            if (user.verified) {
                jn2 jn2Var2 = this.b;
                if (jn2Var2 == null) {
                    jn2Var2 = new jn2(xrb.e1, xrb.i1);
                }
                this.b = jn2Var2;
                ulVar.g(jn2Var2, z);
                ulVar.k(null);
                return ulVar;
            }
            if (ig3.f(user.emoji_status) != 0) {
                ulVar.j(ig3.f(user.emoji_status), z);
                ulVar.k(Integer.valueOf(i));
                return ulVar;
            }
            if (user.premium) {
                ulVar.g(mo8.d().e, z);
                ulVar.k(Integer.valueOf(i));
                return ulVar;
            }
        }
        ulVar.g(null, z);
        ulVar.k(null);
        return ulVar;
    }

    public w5b(FrameLayout frameLayout) {
        this(18, frameLayout);
    }
}
