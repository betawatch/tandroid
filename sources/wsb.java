// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class wsb extends TLObject {
    public TL_bots.botAppSettings app_settings;
    public ArrayList<tsb> commands = new ArrayList<>();
    public String description;
    public TLRPC.Document description_document;
    public TLRPC.Photo description_photo;
    public int flags;
    public boolean has_preview_medias;
    public rtb menu_button;
    public String privacy_policy_url;
    public long user_id;
    public TL_bots.BotVerifierSettings verifier_settings;

    public static wsb TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject zsbVar;
        switch (i) {
            case -2109505932:
                zsbVar = new zsb();
                break;
            case -1892676777:
                zsbVar = new ysb();
                break;
            case TL_bots.TL_botInfo_layer131.constructor /* -1729618630 */:
                zsbVar = new TL_bots.TL_botInfo_layer131();
                break;
            case TL_bots.TL_botInfoEmpty_layer48.constructor /* -1154598962 */:
                zsbVar = new TL_bots.TL_botInfoEmpty_layer48();
                break;
            case TL_bots.TL_botInfo_layer140.constructor /* -468280483 */:
                zsbVar = new TL_bots.TL_botInfo_layer140();
                break;
            case TL_bots.TL_botInfo_layer48.constructor /* 164583517 */:
                zsbVar = new TL_bots.TL_botInfo_layer48();
                break;
            case TL_bots.TL_botInfo_layer139.constructor /* 460632885 */:
                zsbVar = new TL_bots.TL_botInfo_layer139();
                break;
            case 912290611:
                zsbVar = new atb();
                break;
            case xsb.constructor /* 1300890265 */:
                zsbVar = new xsb();
                break;
            default:
                zsbVar = null;
                break;
        }
        return (wsb) TLObject.TLdeserialize("BotInfo", zsbVar, inputSerializedData, i, z);
    }
}
