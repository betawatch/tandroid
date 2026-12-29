// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class whb implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xhb b;

    public /* synthetic */ whb(xhb xhbVar, byte b) {
        this.a = b;
        this.b = xhbVar;
    }

    @Override // ubf
    public final void a(Object obj) {
        byte b = this.a;
        xhb xhbVar = this.b;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
        switch (b) {
            case 0:
                xhbVar.d(tL_messages_stickerSet);
                break;
            default:
                xhbVar.b(tL_messages_stickerSet);
                break;
        }
    }
}
