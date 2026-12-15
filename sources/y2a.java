// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class y2a extends z2a {
    public final /* synthetic */ TLRPC.Chat b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y2a(String str, TLRPC.Chat chat) {
        super(str);
        this.b = chat;
    }

    @Override // z2a
    public final String a() {
        return hi6.M0(2131754814, null);
    }

    @Override // z2a
    public final String b() {
        return this.b.title;
    }

    @Override // z2a
    public final void c(e eVar) {
        eVar.presentFragment(gw1.da(-this.b.id));
    }

    @Override // z2a
    public final void d(ImageReceiver imageReceiver) {
        ad0 ad0Var = new ad0((yxb) null);
        TLRPC.Chat chat = this.b;
        ad0Var.p(chat);
        imageReceiver.U(chat, ad0Var, null);
    }
}
