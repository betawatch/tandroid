// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class vm7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kq7 b;
    public final /* synthetic */ TLRPC.Chat c;

    public /* synthetic */ vm7(kq7 kq7Var, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = kq7Var;
        this.c = chat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.c;
        kq7 kq7Var = this.b;
        switch (b) {
            case 0:
                kq7Var.getNotificationCenter().k(93, chat);
                break;
            case 1:
                kq7Var.E(chat.id, true);
                break;
            case 2:
                kq7Var.getNotificationCenter().k(93, chat);
                break;
            case 3:
                kq7Var.getNotificationCenter().k(e38.A5, Long.valueOf(chat.id), Boolean.valueOf(chat.forum), Boolean.valueOf(chat.forum_tabs), Boolean.valueOf(chat.forum_sidebar));
                break;
            case 4:
                kq7Var.o5(null);
                kq7Var.getNotificationCenter().k(e38.c6, Long.valueOf(chat.id), Boolean.valueOf(chat.collapsed_in_dialogs));
                kq7Var.getNotificationCenter().k(3, new Object[0]);
                break;
            default:
                kq7Var.g(chat);
                break;
        }
    }
}
