// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class voc extends TLObject {
    public int can_craft_at;
    public int can_export_at;
    public int can_resell_at;
    public int can_transfer_at;
    public boolean can_upgrade;
    public ArrayList<Integer> collection_id = new ArrayList<>();
    public long convert_stars;
    public int date;
    public long drop_original_details_stars;
    public int flags;
    public ukc from_id;
    public TL_stars.StarGift gift;
    public int gift_num;
    public TLRPC.TL_textWithEntities message;
    public int msg_id;
    public boolean name_hidden;
    public boolean pinned_to_top;
    public String prepaid_upgrade_hash;
    public boolean refunded;
    public long saved_id;
    public long transfer_stars;
    public boolean unsaved;
    public boolean upgrade_separate;
    public long upgrade_stars;

    public static voc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject bpcVar;
        switch (i) {
            case -1987861422:
                bpcVar = new bpc();
                break;
            case -539360103:
                bpcVar = new yoc();
                break;
            case -355041186:
                bpcVar = new cpc();
                break;
            case 430552434:
                bpcVar = new apc();
                break;
            case 514213599:
                bpcVar = new zoc();
                break;
            case TL_stars.TL_savedStarGift_layer221_2.constructor /* 949728281 */:
                bpcVar = new TL_stars.TL_savedStarGift_layer221_2();
                break;
            case woc.constructor /* 1105150972 */:
                bpcVar = new woc();
                break;
            case 1616305061:
                bpcVar = new xoc();
                break;
            default:
                bpcVar = null;
                break;
        }
        return (voc) TLObject.TLdeserialize("SavedStarGift", bpcVar, inputSerializedData, i, z);
    }
}
