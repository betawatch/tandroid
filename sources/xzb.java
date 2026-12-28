// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class xzb extends TLObject {
    public long admin_id;
    public int date;
    public int expire_date;
    public boolean expired;
    public int flags;
    public ArrayList<qzc> importers;
    public String link;
    public boolean permanent;
    public boolean request_needed;
    public int requested;
    public boolean revoked;
    public int start_date;
    public int subscription_expired;
    public rqc subscription_pricing;
    public String title;
    public int usage;
    public int usage_limit;

    public static xzb TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject yzbVar;
        switch (i) {
            case yzb.constructor /* -1574126186 */:
                yzbVar = new yzb();
                break;
            case -1316944408:
                yzbVar = new zzb((byte) 1);
                break;
            case -317687113:
                yzbVar = new a0c();
                break;
            case TLRPC.TL_chatInviteExported_layer122.constructor /* -64092740 */:
                yzbVar = new TLRPC.TL_chatInviteExported_layer122();
                break;
            case 179611673:
                yzbVar = new zzb((byte) 2);
                break;
            case TLRPC.TL_chatInviteEmpty_layer122.constructor /* 1776236393 */:
                yzbVar = new TLRPC.TL_chatInviteEmpty_layer122();
                break;
            case 1847917725:
                yzbVar = new zzb((byte) 0);
                break;
            default:
                yzbVar = null;
                break;
        }
        return (xzb) TLObject.TLdeserialize("ExportedChatInvite", yzbVar, inputSerializedData, i, z);
    }
}
