// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class y4b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLRPC.Document b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ug7 d;
    public final /* synthetic */ bf2 e;
    public final /* synthetic */ TLRPC.TL_messages_stickerSet f;

    public /* synthetic */ y4b(TLRPC.Document document, int i, ug7 ug7Var, bf2 bf2Var, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, byte b) {
        this.a = b;
        this.b = document;
        this.c = i;
        this.d = ug7Var;
        this.e = bf2Var;
        this.f = tL_messages_stickerSet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.f;
        bf2 bf2Var = this.e;
        ug7 ug7Var = this.d;
        int i = this.c;
        TLRPC.Document document = this.b;
        switch (b) {
            case 0:
                bw3.q(i).a(kj4.s(null, document), ug7Var, bf2Var);
                kj4.H(i).Z(document, tL_messages_stickerSet, 1, 1);
                break;
            default:
                bw3.q(i).a(kj4.s(null, document), ug7Var, bf2Var);
                kj4.H(i).Z(document, tL_messages_stickerSet, 1, 1);
                break;
        }
    }
}
