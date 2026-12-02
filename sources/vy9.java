// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
