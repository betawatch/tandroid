// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class vn0 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ TLRPC.Chat b;

    public /* synthetic */ vn0(m2b m2bVar, TLRPC.Chat chat) {
        this.b = chat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.b;
        switch (b) {
            case 0:
                if (chat != null) {
                    eh0 eh0Var = new eh0();
                    eh0Var.a = true;
                    LaunchActivity.Q().showAsSheet(new op0(-chat.id), eh0Var);
                    break;
                }
                break;
            default:
                m2b.b2(l9b.e0(chat, true));
                break;
        }
    }

    public /* synthetic */ vn0(TLRPC.Chat chat) {
        this.b = chat;
    }
}
