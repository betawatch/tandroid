// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xu1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lv1 b;
    public final /* synthetic */ TLRPC.Chat c;

    public /* synthetic */ xu1(lv1 lv1Var, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = lv1Var;
        this.c = chat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.c;
        lv1 lv1Var = this.b;
        switch (b) {
            case 0:
                b41.b0(lv1Var.a).Q(R.raw.contact_check, 36, pf6.a0(null, null, 2131742380, chat.title)).k(true);
                break;
            case 1:
                lv1Var.m(chat);
                break;
            case 2:
                lv1Var.a(chat);
                break;
            default:
                lv1Var.a.Aa(chat);
                break;
        }
    }
}
