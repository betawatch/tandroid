// default package

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class v7b {
    public final bm a;
    public po2 b;

    public v7b(int i, View view) {
        this.a = new bm(ol.M(i), view);
    }

    public final bm a(TLObject tLObject, int i, boolean z) {
        return tLObject instanceof TLRPC.User ? b((TLRPC.User) tLObject, null, i, z) : tLObject instanceof TLRPC.Chat ? b(null, (TLRPC.Chat) tLObject, i, z) : b(null, null, i, z);
    }

    public final bm b(TLRPC.User user, TLRPC.Chat chat, int i, boolean z) {
        bm bmVar = this.a;
        if (chat != null) {
            if (chat.verified) {
                po2 po2Var = this.b;
                if (po2Var == null) {
                    po2Var = new po2(xtb.e1, xtb.i1);
                }
                this.b = po2Var;
                bmVar.g(po2Var, z);
                bmVar.k(null);
                return bmVar;
            }
            if (uh3.f(chat.emoji_status) != 0) {
                bmVar.j(uh3.f(chat.emoji_status), z);
                bmVar.k(Integer.valueOf(i));
                return bmVar;
            }
        }
        if (user != null) {
            if (user.verified) {
                po2 po2Var2 = this.b;
                if (po2Var2 == null) {
                    po2Var2 = new po2(xtb.e1, xtb.i1);
                }
                this.b = po2Var2;
                bmVar.g(po2Var2, z);
                bmVar.k(null);
                return bmVar;
            }
            if (uh3.f(user.emoji_status) != 0) {
                bmVar.j(uh3.f(user.emoji_status), z);
                bmVar.k(Integer.valueOf(i));
                return bmVar;
            }
            if (user.premium) {
                bmVar.g(hq8.d().e, z);
                bmVar.k(Integer.valueOf(i));
                return bmVar;
            }
        }
        bmVar.g(null, z);
        bmVar.k(null);
        return bmVar;
    }

    public v7b(FrameLayout frameLayout) {
        this(18, frameLayout);
    }
}
