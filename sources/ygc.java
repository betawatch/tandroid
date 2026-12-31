// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class ygc extends TLObject {
    public boolean can_see_list;
    public int flags;
    public boolean min;
    public boolean reactions_as_tags;
    public ArrayList<rqc> results = new ArrayList<>();
    public ArrayList<rgc> recent_reactions = new ArrayList<>();
    public ArrayList<dhc> top_reactors = new ArrayList<>();

    public static ygc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tL_messageReactions_layer137;
        switch (i) {
            case TLRPC.TL_messageReactions_layer137.constructor /* -1199954735 */:
                tL_messageReactions_layer137 = new TLRPC.TL_messageReactions_layer137();
                break;
            case 142306870:
                tL_messageReactions_layer137 = new bhc();
                break;
            case ahc.constructor /* 171155211 */:
                tL_messageReactions_layer137 = new ahc();
                break;
            case 1328256121:
                tL_messageReactions_layer137 = new chc();
                break;
            default:
                tL_messageReactions_layer137 = null;
                break;
        }
        return (ygc) TLObject.TLdeserialize("MessageReactions", tL_messageReactions_layer137, inputSerializedData, i, z);
    }
}
