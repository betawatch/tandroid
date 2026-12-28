// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class ved extends TLObject {
    public static ved TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (ved) TLObject.TLdeserialize("payments.GiveawayInfo", i != -512366993 ? i != 13456752 ? i != 1130879648 ? null : new wed() : new TLRPC.TL_payments_giveawayInfoResults_layer186() : new xed(), inputSerializedData, i, z);
    }
}
