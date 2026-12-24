// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zn0 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ TLRPC.Chat b;

    public /* synthetic */ zn0(o6b o6bVar, TLRPC.Chat chat) {
        this.b = chat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.b;
        switch (b) {
            case 0:
                if (chat != null) {
                    kh0 kh0Var = new kh0();
                    kh0Var.a = true;
                    LaunchActivity.R().showAsSheet(new sp0(-chat.id), kh0Var);
                    break;
                }
                break;
            default:
                o6b.h2(pdb.e0(chat, true));
                break;
        }
    }

    public /* synthetic */ zn0(TLRPC.Chat chat) {
        this.b = chat;
    }
}
