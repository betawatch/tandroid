// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class ycd extends TLObject {
    public int flags;

    public static ycd TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        switch (i) {
            case -1818605967:
                tLObject = new edd();
                break;
            case -814781000:
                tLObject = new gdd();
                break;
            case add.constructor /* 29770178 */:
                tLObject = new add();
                break;
            case TLRPC.TL_webPageAttributeStarGiftAuction_layer219.constructor /* 55150251 */:
                tLObject = new TLRPC.TL_webPageAttributeStarGiftAuction_layer219();
                break;
            case 781501415:
                tLObject = new ddd();
                break;
            case 835375875:
                bdd bddVar = new bdd();
                bddVar.icons = new ArrayList<>();
                tLObject = bddVar;
                break;
            case 1355547603:
                cdd cddVar = new cdd();
                cddVar.stickers = new ArrayList<>();
                tLObject = cddVar;
                break;
            case 1421174295:
                tLObject = new fdd();
                break;
            case 2005007896:
                tLObject = new zcd();
                break;
            default:
                tLObject = null;
                break;
        }
        return (ycd) TLObject.TLdeserialize("WebPageAttribute", tLObject, inputSerializedData, i, z);
    }
}
