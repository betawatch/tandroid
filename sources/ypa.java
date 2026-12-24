// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_stickers_createStickerSet;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ypa implements RequestDelegate {
    public final /* synthetic */ TLMethod_stickers_createStickerSet a;
    public final /* synthetic */ zpa b;

    public ypa(zpa zpaVar, TLMethod_stickers_createStickerSet tLMethod_stickers_createStickerSet) {
        this.b = zpaVar;
        this.a = tLMethod_stickers_createStickerSet;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        cn.g3(new q69(this, tL_error, this.a, tLObject, (byte) 19));
    }
}
