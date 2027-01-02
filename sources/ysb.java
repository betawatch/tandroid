// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class ysb extends TLObject {
    public pxb ai_style;
    public int date;
    public long effect;
    public ArrayList<wcc> entities = new ArrayList<>();
    public int flags;
    public String message;
    public boolean no_webpage;
    public v3c reply_to;
    public prc rich_message;
    public g1d suggested_post;

    public static ysb TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject etbVar;
        switch (i) {
            case -1763006997:
                etbVar = new etb();
                break;
            case zsb.constructor /* -1666067206 */:
                etbVar = new zsb();
                break;
            case -1169445179:
                etbVar = new btb((byte) 1);
                break;
            case TLRPC.TL_draftMessage_layer165.constructor /* -40996577 */:
                etbVar = new TLRPC.TL_draftMessage_layer165();
                break;
            case 453805082:
                etbVar = new btb((byte) 0);
                break;
            case 583289800:
                etbVar = new atb();
                break;
            case 761606687:
                etbVar = new dtb();
                break;
            case 1070397423:
                etbVar = new ctb();
                break;
            case 1627271828:
                etbVar = new ftb();
                break;
            default:
                etbVar = null;
                break;
        }
        return (ysb) TLObject.TLdeserialize("DraftMessage", etbVar, inputSerializedData, i, z);
    }
}
