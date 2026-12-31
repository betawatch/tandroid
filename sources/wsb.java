// default package

import android.graphics.drawable.BitmapDrawable;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class wsb extends TLObject {
    public int dc_id;
    public int flags;
    public boolean has_video;
    public TLRPC.FileLocation photo_big;
    public long photo_id;
    public TLRPC.FileLocation photo_small;
    public BitmapDrawable strippedBitmap;
    public byte[] stripped_thumb;

    public static wsb TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tL_chatPhoto_layer126;
        switch (i) {
            case TLRPC.TL_chatPhoto_layer126.constructor /* -770990276 */:
                tL_chatPhoto_layer126 = new TLRPC.TL_chatPhoto_layer126();
                break;
            case xsb.constructor /* 476978193 */:
                tL_chatPhoto_layer126 = new xsb();
                break;
            case 935395612:
                tL_chatPhoto_layer126 = new ysb();
                break;
            case TLRPC.TL_chatPhoto_layer115.constructor /* 1197267925 */:
                tL_chatPhoto_layer126 = new TLRPC.TL_chatPhoto_layer115();
                break;
            case TLRPC.TL_chatPhoto_layer127.constructor /* 1200680453 */:
                tL_chatPhoto_layer126 = new TLRPC.TL_chatPhoto_layer127();
                break;
            case TLRPC.TL_chatPhoto_layer97.constructor /* 1632839530 */:
                tL_chatPhoto_layer126 = new TLRPC.TL_chatPhoto_layer97();
                break;
            default:
                tL_chatPhoto_layer126 = null;
                break;
        }
        return (wsb) TLObject.TLdeserialize("ChatPhoto", tL_chatPhoto_layer126, inputSerializedData, i, z);
    }
}
