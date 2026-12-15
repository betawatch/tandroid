// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class wwa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLRPC.Document b;
    public final /* synthetic */ int c;
    public final /* synthetic */ xa7 d;
    public final /* synthetic */ yd2 e;
    public final /* synthetic */ TLRPC.TL_messages_stickerSet f;

    public /* synthetic */ wwa(TLRPC.Document document, int i, xa7 xa7Var, yd2 yd2Var, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, byte b) {
        this.a = b;
        this.b = document;
        this.c = i;
        this.d = xa7Var;
        this.e = yd2Var;
        this.f = tL_messages_stickerSet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.f;
        yd2 yd2Var = this.e;
        xa7 xa7Var = this.d;
        int i = this.c;
        TLRPC.Document document = this.b;
        switch (b) {
            case 0:
                it3.q(i).a(uf4.s(null, document), xa7Var, yd2Var);
                uf4.H(i).Z(document, tL_messages_stickerSet, 1, 1);
                break;
            default:
                it3.q(i).a(uf4.s(null, document), xa7Var, yd2Var);
                uf4.H(i).Z(document, tL_messages_stickerSet, 1, 1);
                break;
        }
    }
}
