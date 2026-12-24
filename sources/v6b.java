// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v6b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLRPC.Document b;
    public final /* synthetic */ int c;
    public final /* synthetic */ fi7 d;
    public final /* synthetic */ eg2 e;
    public final /* synthetic */ TLRPC.TL_messages_stickerSet f;

    public /* synthetic */ v6b(TLRPC.Document document, int i, fi7 fi7Var, eg2 eg2Var, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, byte b) {
        this.a = b;
        this.b = document;
        this.c = i;
        this.d = fi7Var;
        this.e = eg2Var;
        this.f = tL_messages_stickerSet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.f;
        eg2 eg2Var = this.e;
        fi7 fi7Var = this.d;
        int i = this.c;
        TLRPC.Document document = this.b;
        switch (b) {
            case 0:
                ix3.q(i).a(ok4.t(null, document), fi7Var, eg2Var);
                ok4.I(i).a0(document, tL_messages_stickerSet, 1, 1);
                break;
            default:
                ix3.q(i).a(ok4.t(null, document), fi7Var, eg2Var);
                ok4.I(i).a0(document, tL_messages_stickerSet, 1, 1);
                break;
        }
    }
}
