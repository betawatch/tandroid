// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class zwa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLRPC.Document b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ab7 d;
    public final /* synthetic */ yd2 e;
    public final /* synthetic */ TLRPC.TL_messages_stickerSet f;

    public /* synthetic */ zwa(TLRPC.Document document, int i, ab7 ab7Var, yd2 yd2Var, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, byte b) {
        this.a = b;
        this.b = document;
        this.c = i;
        this.d = ab7Var;
        this.e = yd2Var;
        this.f = tL_messages_stickerSet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.f;
        yd2 yd2Var = this.e;
        ab7 ab7Var = this.d;
        int i = this.c;
        TLRPC.Document document = this.b;
        switch (b) {
            case 0:
                kt3.q(i).a(wf4.s(null, document), ab7Var, yd2Var);
                wf4.H(i).Z(document, tL_messages_stickerSet, 1, 1);
                break;
            default:
                kt3.q(i).a(wf4.s(null, document), ab7Var, yd2Var);
                wf4.H(i).Z(document, tL_messages_stickerSet, 1, 1);
                break;
        }
    }
}
