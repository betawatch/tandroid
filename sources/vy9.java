// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class vy9 extends wy9 {
    public final /* synthetic */ TLRPC.Chat b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vy9(String str, TLRPC.Chat chat) {
        super(str);
        this.b = chat;
    }

    @Override // wy9
    public final String a() {
        return ue6.M0(2131754814, null);
    }

    @Override // wy9
    public final String b() {
        return this.b.title;
    }

    @Override // wy9
    public final void c(e eVar) {
        eVar.presentFragment(ov1.ga(-this.b.id));
    }

    @Override // wy9
    public final void d(ImageReceiver imageReceiver) {
        bc0 bc0Var = new bc0((atb) null);
        TLRPC.Chat chat = this.b;
        bc0Var.p(chat);
        imageReceiver.U(chat, bc0Var, null);
    }
}
