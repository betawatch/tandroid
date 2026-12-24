// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vu1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jv1 b;
    public final /* synthetic */ TLRPC.Chat c;

    public /* synthetic */ vu1(jv1 jv1Var, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = jv1Var;
        this.c = chat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.c;
        jv1 jv1Var = this.b;
        switch (b) {
            case 0:
                j41.b0(jv1Var.a).Q(R.raw.contact_check, 36, wi6.a0(null, null, 2131742210, chat.title)).k(true);
                break;
            case 1:
                jv1Var.j(chat);
                break;
            case 2:
                jv1Var.a(chat);
                break;
            default:
                jv1Var.a.za(chat);
                break;
        }
    }
}
