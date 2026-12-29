// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class xrc extends TLObject {
    public String name;
    public dsc rarity;

    public static xrc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject stargiftattributebackdrop_layer202;
        switch (i) {
            case TL_stars.starGiftAttributeBackdrop_layer202.constructor /* -1809377438 */:
                stargiftattributebackdrop_layer202 = new TL_stars.starGiftAttributeBackdrop_layer202();
                break;
            case jsc.constructor /* -1624963868 */:
                stargiftattributebackdrop_layer202 = new jsc();
                break;
            case -1070837941:
                stargiftattributebackdrop_layer202 = new osc();
                break;
            case -650279524:
                stargiftattributebackdrop_layer202 = new ksc();
                break;
            case -524291476:
                stargiftattributebackdrop_layer202 = new nsc();
                break;
            case 330104601:
                stargiftattributebackdrop_layer202 = new qsc();
                break;
            case 970559507:
                stargiftattributebackdrop_layer202 = new msc();
                break;
            case 1315997162:
                stargiftattributebackdrop_layer202 = new psc();
                break;
            case 1448235490:
                stargiftattributebackdrop_layer202 = new lsc();
                break;
            default:
                stargiftattributebackdrop_layer202 = null;
                break;
        }
        return (xrc) TLObject.TLdeserialize("StarGiftAttribute", stargiftattributebackdrop_layer202, inputSerializedData, i, z);
    }
}
