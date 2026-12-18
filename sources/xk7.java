// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class xk7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ep7 b;
    public final /* synthetic */ TLRPC.Chat c;

    public /* synthetic */ xk7(ep7 ep7Var, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = ep7Var;
        this.c = chat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.c;
        ep7 ep7Var = this.b;
        switch (b) {
            case 0:
                ep7Var.getNotificationCenter().k(93, chat);
                break;
            case 1:
                ep7Var.E(chat.id, true);
                break;
            case 2:
                ep7Var.getNotificationCenter().k(93, chat);
                break;
            case 3:
                ep7Var.getNotificationCenter().k(v18.w5, Long.valueOf(chat.id), Boolean.valueOf(chat.forum), Boolean.valueOf(chat.forum_tabs), Boolean.valueOf(chat.forum_sidebar));
                break;
            case 4:
                ep7Var.i5(null);
                ep7Var.getNotificationCenter().k(v18.Y5, Long.valueOf(chat.id), Boolean.valueOf(chat.collapsed_in_dialogs));
                ep7Var.getNotificationCenter().k(3, new Object[0]);
                break;
            default:
                ep7Var.g(chat);
                break;
        }
    }
}
