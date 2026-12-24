// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class v4a extends w4a {
    public final /* synthetic */ TLRPC.Chat b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v4a(String str, TLRPC.Chat chat) {
        super(str);
        this.b = chat;
    }

    @Override // w4a
    public final String a() {
        return wi6.M0(2131754814, null);
    }

    @Override // w4a
    public final String b() {
        return this.b.title;
    }

    @Override // w4a
    public final void c(e eVar) {
        eVar.presentFragment(zv1.fa(-this.b.id));
    }

    @Override // w4a
    public final void d(ImageReceiver imageReceiver) {
        ad0 ad0Var = new ad0((k0c) null);
        TLRPC.Chat chat = this.b;
        ad0Var.p(chat);
        imageReceiver.S(chat, ad0Var, null);
    }
}
