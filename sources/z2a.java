// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class z2a extends a3a {
    public final /* synthetic */ TLRPC.Chat b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z2a(String str, TLRPC.Chat chat) {
        super(str);
        this.b = chat;
    }

    @Override // a3a
    public final String a() {
        return ii6.M0(2131754814, null);
    }

    @Override // a3a
    public final String b() {
        return this.b.title;
    }

    @Override // a3a
    public final void c(e eVar) {
        eVar.presentFragment(gw1.da(-this.b.id));
    }

    @Override // a3a
    public final void d(ImageReceiver imageReceiver) {
        ad0 ad0Var = new ad0((ayb) null);
        TLRPC.Chat chat = this.b;
        ad0Var.p(chat);
        imageReceiver.U(chat, ad0Var, null);
    }
}
