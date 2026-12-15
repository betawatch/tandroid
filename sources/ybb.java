// default package

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ybb {
    public final om a;
    public lp2 b;

    public ybb(int i, View view) {
        this.a = new om(bm.M(i), view);
    }

    public final om a(TLObject tLObject, int i, boolean z) {
        return tLObject instanceof TLRPC.User ? b((TLRPC.User) tLObject, null, i, z) : tLObject instanceof TLRPC.Chat ? b(null, (TLRPC.Chat) tLObject, i, z) : b(null, null, i, z);
    }

    public final om b(TLRPC.User user, TLRPC.Chat chat, int i, boolean z) {
        om omVar = this.a;
        if (chat != null) {
            if (chat.verified) {
                lp2 lp2Var = this.b;
                if (lp2Var == null) {
                    lp2Var = new lp2(cyb.c1, cyb.g1);
                }
                this.b = lp2Var;
                omVar.g(lp2Var, z);
                omVar.k(null);
                return omVar;
            }
            if (si3.f(chat.emoji_status) != 0) {
                omVar.j(si3.f(chat.emoji_status), z);
                omVar.k(Integer.valueOf(i));
                return omVar;
            }
        }
        if (user != null) {
            if (user.verified) {
                lp2 lp2Var2 = this.b;
                if (lp2Var2 == null) {
                    lp2Var2 = new lp2(cyb.c1, cyb.g1);
                }
                this.b = lp2Var2;
                omVar.g(lp2Var2, z);
                omVar.k(null);
                return omVar;
            }
            if (si3.f(user.emoji_status) != 0) {
                omVar.j(si3.f(user.emoji_status), z);
                omVar.k(Integer.valueOf(i));
                return omVar;
            }
            if (user.premium) {
                omVar.g(vt8.d().e, z);
                omVar.k(Integer.valueOf(i));
                return omVar;
            }
        }
        omVar.g(null, z);
        omVar.k(null);
        return omVar;
    }

    public ybb(FrameLayout frameLayout) {
        this(18, frameLayout);
    }
}
