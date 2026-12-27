// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class yaa extends zaa {
    public final /* synthetic */ TLRPC.Chat b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yaa(String str, TLRPC.Chat chat) {
        super(str);
        this.b = chat;
    }

    @Override // zaa
    public final String a() {
        return oo6.M0(2131754814, null);
    }

    @Override // zaa
    public final String b() {
        return this.b.title;
    }

    @Override // zaa
    public final void c(e eVar) {
        eVar.presentFragment(qx1.ra(-this.b.id));
    }

    @Override // zaa
    public final void d(ImageReceiver imageReceiver) {
        je0 je0Var = new je0((bqd) null);
        TLRPC.Chat chat = this.b;
        je0Var.p(chat);
        imageReceiver.T(chat, je0Var, null);
    }
}
