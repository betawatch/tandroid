// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yt1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mu1 b;
    public final /* synthetic */ TLRPC.Chat c;

    public /* synthetic */ yt1(mu1 mu1Var, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = mu1Var;
        this.c = chat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.c;
        mu1 mu1Var = this.b;
        switch (b) {
            case 0:
                e31.b0(mu1Var.a).Q(R.raw.contact_check, 36, xd6.a0(null, null, 2131742386, chat.title)).k(true);
                break;
            case 1:
                mu1Var.n(chat);
                break;
            case 2:
                mu1Var.a(chat);
                break;
            default:
                mu1Var.a.za(chat);
                break;
        }
    }
}
