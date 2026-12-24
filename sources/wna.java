// default package

import org.telegram.tgnet.tl.TL_update;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class wna implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eqa b;
    public final /* synthetic */ TL_update.TL_updateNewMessage c;

    public /* synthetic */ wna(eqa eqaVar, TL_update.TL_updateNewMessage tL_updateNewMessage, byte b) {
        this.a = b;
        this.b = eqaVar;
        this.c = tL_updateNewMessage;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TL_update.TL_updateNewMessage tL_updateNewMessage = this.c;
        eqa eqaVar = this.b;
        switch (b) {
            case 0:
                eqaVar.getMessagesController().b4(tL_updateNewMessage.pts, -1, tL_updateNewMessage.pts_count);
                break;
            case 1:
                eqaVar.getMessagesController().b4(tL_updateNewMessage.pts, -1, tL_updateNewMessage.pts_count);
                break;
            default:
                eqaVar.getMessagesController().b4(tL_updateNewMessage.pts, -1, tL_updateNewMessage.pts_count);
                break;
        }
    }
}
