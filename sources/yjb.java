// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yjb implements cqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zjb b;

    public /* synthetic */ yjb(zjb zjbVar, byte b) {
        this.a = b;
        this.b = zjbVar;
    }

    @Override // cqc
    public final void a(Object obj) {
        byte b = this.a;
        zjb zjbVar = this.b;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
        switch (b) {
            case 0:
                zjbVar.d(tL_messages_stickerSet);
                break;
            default:
                zjbVar.b(tL_messages_stickerSet);
                break;
        }
    }
}
