// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yu1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mv1 b;
    public final /* synthetic */ TLRPC.Chat c;

    public /* synthetic */ yu1(mv1 mv1Var, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = mv1Var;
        this.c = chat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.c;
        mv1 mv1Var = this.b;
        switch (b) {
            case 0:
                c41.b0(mv1Var.a).Q(R.raw.contact_check, 36, qf6.a0(null, null, 2131742377, chat.title)).k(true);
                break;
            case 1:
                mv1Var.m(chat);
                break;
            case 2:
                mv1Var.a(chat);
                break;
            default:
                mv1Var.a.Aa(chat);
                break;
        }
    }
}
