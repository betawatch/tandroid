// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yj3 implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ zu7 c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ TLObject f;
    public final /* synthetic */ Object g;

    public /* synthetic */ yj3(bm3 bm3Var, de deVar, TLRPC.User user, TLRPC.Chat chat, long j, TLRPC.TL_messages_checkHistoryImportPeer tL_messages_checkHistoryImportPeer) {
        this.c = bm3Var;
        this.d = deVar;
        this.e = user;
        this.f = chat;
        this.b = j;
        this.g = tL_messages_checkHistoryImportPeer;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.g;
        TLObject tLObject2 = this.f;
        Object obj2 = this.d;
        Object obj3 = this.e;
        zu7 zu7Var = this.c;
        switch (b) {
            case 0:
                bm.f3(new nj3((bm3) zu7Var, (de) obj2, tLObject, (TLRPC.User) obj3, (TLRPC.Chat) tLObject2, this.b, tL_error, (TLRPC.TL_messages_checkHistoryImportPeer) obj));
                break;
            case 1:
                xi7 xi7Var = (xi7) zu7Var;
                Runnable runnable = (Runnable) obj2;
                e eVar = (e) obj3;
                TLRPC.TL_messages_editChatAdmin tL_messages_editChatAdmin = (TLRPC.TL_messages_editChatAdmin) tLObject2;
                ji7 ji7Var = (ji7) obj;
                if (tL_error != null) {
                    bm.f3(new nf7(xi7Var, tL_error, eVar, tL_messages_editChatAdmin, (byte) 3));
                    if (ji7Var != null) {
                        bm.f3(new qg7(ji7Var, tL_error, (byte) 0));
                        break;
                    }
                } else {
                    bm.g3(new pg7(xi7Var, this.b, runnable, (byte) 0), 1000L);
                    break;
                }
                break;
            default:
                h3b h3bVar = (h3b) zu7Var;
                h3bVar.getClass();
                bm.f3(new nj3(h3bVar, (u11) obj3, (de) obj2, tLObject, (TL_stars.TL_starGiftUnique) tLObject2, tL_error, this.b, (CharSequence) obj));
                break;
        }
    }

    public /* synthetic */ yj3(xi7 xi7Var, long j, Runnable runnable, e eVar, TLRPC.TL_messages_editChatAdmin tL_messages_editChatAdmin, ji7 ji7Var) {
        this.c = xi7Var;
        this.b = j;
        this.d = runnable;
        this.e = eVar;
        this.f = tL_messages_editChatAdmin;
        this.g = ji7Var;
    }

    public /* synthetic */ yj3(h3b h3bVar, u11 u11Var, de deVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, CharSequence charSequence) {
        this.c = h3bVar;
        this.e = u11Var;
        this.d = deVar;
        this.f = tL_starGiftUnique;
        this.b = j;
        this.g = charSequence;
    }
}
