// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vv1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jw1 b;
    public final /* synthetic */ TLRPC.Chat c;

    public /* synthetic */ vv1(jw1 jw1Var, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = jw1Var;
        this.c = chat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.c;
        jw1 jw1Var = this.b;
        switch (b) {
            case 0:
                d51.b0(jw1Var.a).Q(R.raw.contact_check, 36, on6.a0(null, null, 2131742255, chat.title)).k(true);
                break;
            case 1:
                jw1Var.j(chat);
                break;
            case 2:
                jw1Var.a(chat);
                break;
            default:
                jw1Var.a.Ea(chat);
                break;
        }
    }
}
