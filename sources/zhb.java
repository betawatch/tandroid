// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zhb implements cnc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ aib b;

    public /* synthetic */ zhb(aib aibVar, byte b) {
        this.a = b;
        this.b = aibVar;
    }

    @Override // cnc
    public final void a(Object obj) {
        byte b = this.a;
        aib aibVar = this.b;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
        switch (b) {
            case 0:
                aibVar.d(tL_messages_stickerSet);
                break;
            default:
                aibVar.b(tL_messages_stickerSet);
                break;
        }
    }
}
