// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class xba extends yba {
    public final /* synthetic */ TLRPC.Chat b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xba(String str, TLRPC.Chat chat) {
        super(str);
        this.b = chat;
    }

    @Override // yba
    public final String a() {
        return qo6.M0(2131754814, null);
    }

    @Override // yba
    public final String b() {
        return this.b.title;
    }

    @Override // yba
    public final void c(e eVar) {
        eVar.presentFragment(rx1.ra(-this.b.id));
    }

    @Override // yba
    public final void d(ImageReceiver imageReceiver) {
        je0 je0Var = new je0((krd) null);
        TLRPC.Chat chat = this.b;
        je0Var.p(chat);
        imageReceiver.T(chat, je0Var, null);
    }
}
