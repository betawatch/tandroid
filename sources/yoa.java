// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_stickers_createStickerSet;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class yoa implements RequestDelegate {
    public final /* synthetic */ TLMethod_stickers_createStickerSet a;
    public final /* synthetic */ zoa b;

    public yoa(zoa zoaVar, TLMethod_stickers_createStickerSet tLMethod_stickers_createStickerSet) {
        this.b = zoaVar;
        this.a = tLMethod_stickers_createStickerSet;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        cn.g3(new r59(this, tL_error, this.a, tLObject, (byte) 19));
    }
}
