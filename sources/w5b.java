// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class w5b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLRPC.Document b;
    public final /* synthetic */ int c;
    public final /* synthetic */ qh7 d;
    public final /* synthetic */ dg2 e;
    public final /* synthetic */ TLRPC.TL_messages_stickerSet f;

    public /* synthetic */ w5b(TLRPC.Document document, int i, qh7 qh7Var, dg2 dg2Var, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, byte b) {
        this.a = b;
        this.b = document;
        this.c = i;
        this.d = qh7Var;
        this.e = dg2Var;
        this.f = tL_messages_stickerSet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.f;
        dg2 dg2Var = this.e;
        qh7 qh7Var = this.d;
        int i = this.c;
        TLRPC.Document document = this.b;
        switch (b) {
            case 0:
                gx3.q(i).a(mk4.t(null, document), qh7Var, dg2Var);
                mk4.I(i).a0(document, tL_messages_stickerSet, 1, 1);
                break;
            default:
                gx3.q(i).a(mk4.t(null, document), qh7Var, dg2Var);
                mk4.I(i).a0(document, tL_messages_stickerSet, 1, 1);
                break;
        }
    }
}
