// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xhb implements zmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yhb b;

    public /* synthetic */ xhb(yhb yhbVar, byte b) {
        this.a = b;
        this.b = yhbVar;
    }

    @Override // zmc
    public final void a(Object obj) {
        byte b = this.a;
        yhb yhbVar = this.b;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
        switch (b) {
            case 0:
                yhbVar.d(tL_messages_stickerSet);
                break;
            default:
                yhbVar.b(tL_messages_stickerSet);
                break;
        }
    }
}
