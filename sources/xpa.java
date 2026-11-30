// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xpa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLRPC.Document b;
    public final /* synthetic */ int c;
    public final /* synthetic */ y57 d;
    public final /* synthetic */ ec2 e;
    public final /* synthetic */ TLRPC.TL_messages_stickerSet f;

    public /* synthetic */ xpa(TLRPC.Document document, int i, y57 y57Var, ec2 ec2Var, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, byte b) {
        this.a = b;
        this.b = document;
        this.c = i;
        this.d = y57Var;
        this.e = ec2Var;
        this.f = tL_messages_stickerSet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.f;
        ec2 ec2Var = this.e;
        y57 y57Var = this.d;
        int i = this.c;
        TLRPC.Document document = this.b;
        switch (b) {
            case 0:
                vq3.q(i).a(tc4.s(null, document), y57Var, ec2Var);
                tc4.H(i).Y(document, tL_messages_stickerSet, 1, 1);
                break;
            default:
                vq3.q(i).a(tc4.s(null, document), y57Var, ec2Var);
                tc4.H(i).Y(document, tL_messages_stickerSet, 1, 1);
                break;
        }
    }
}
