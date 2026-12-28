// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class x7c extends TLObject {
    public long access_hash;
    public long id;
    public String short_name;

    public static x7c TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject h8cVar;
        switch (i) {
            case -2044933984:
                h8cVar = new h8c();
                break;
            case -1645763991:
                h8cVar = new f8c();
                break;
            case -930399486:
                h8cVar = new g8c();
                break;
            case z7c.constructor /* -427863538 */:
                h8cVar = new z7c();
                break;
            case -4838507:
                h8cVar = new e8c();
                break;
            case 42402760:
                h8cVar = new y7c();
                break;
            case 80008398:
                h8cVar = new d8c();
                break;
            case 485912992:
                h8cVar = new i8c();
                break;
            case 701560302:
                h8cVar = new b8c();
                break;
            case 1153562857:
                h8cVar = new c8c();
                break;
            case 1232373075:
                h8cVar = new a8c();
                break;
            case TLRPC.TL_inputStickerSetDice_layer111.constructor /* 2044861011 */:
                h8cVar = new TLRPC.TL_inputStickerSetDice_layer111();
                break;
            default:
                h8cVar = null;
                break;
        }
        return (x7c) TLObject.TLdeserialize("InputStickerSet", h8cVar, inputSerializedData, i, z);
    }
}
