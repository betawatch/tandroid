// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class y1a extends z1a {
    public final /* synthetic */ TLRPC.Chat b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y1a(String str, TLRPC.Chat chat) {
        super(str);
        this.b = chat;
    }

    @Override // z1a
    public final String a() {
        return kh6.M0(2131754814, null);
    }

    @Override // z1a
    public final String b() {
        return this.b.title;
    }

    @Override // z1a
    public final void c(e eVar) {
        eVar.presentFragment(kw1.ga(-this.b.id));
    }

    @Override // z1a
    public final void d(ImageReceiver imageReceiver) {
        zc0 zc0Var = new zc0((iwb) null);
        TLRPC.Chat chat = this.b;
        zc0Var.p(chat);
        imageReceiver.U(chat, zc0Var, null);
    }
}
