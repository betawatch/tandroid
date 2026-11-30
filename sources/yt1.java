// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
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
                e31.b0(mu1Var.a).Q(R.raw.contact_check, 36, sc6.a0(null, null, 2131742459, chat.title)).k(true);
                break;
            case 1:
                mu1Var.n(chat);
                break;
            case 2:
                mu1Var.a(chat);
                break;
            default:
                mu1Var.a.Aa(chat);
                break;
        }
    }
}
