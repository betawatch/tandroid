// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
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
                b41.b0(lv1Var.a).Q(R.raw.contact_check, 36, of6.a0(null, null, 2131742380, chat.title)).k(true);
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
