// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class xnb extends TLObject {
    public long admin_id;
    public long chat_id;
    public ArrayList<qnb> participants = new ArrayList<>();
    public qnb self_participant;
    public int version;

    public static xnb TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject znbVar;
        switch (i) {
            case -2023500831:
                znbVar = new znb();
                break;
            case -57668565:
                znbVar = new aob((byte) 0);
                break;
            case 265468810:
                znbVar = new aob((byte) 1);
                break;
            case ynb.constructor /* 1018991608 */:
                znbVar = new ynb();
                break;
            case 1061556205:
                znbVar = new bob();
                break;
            case TLRPC.TL_chatParticipants_old.constructor /* 2017571861 */:
                znbVar = new TLRPC.TL_chatParticipants_old();
                break;
            default:
                znbVar = null;
                break;
        }
        return (xnb) TLObject.TLdeserialize("ChatParticipants", znbVar, inputSerializedData, i, z);
    }
}
