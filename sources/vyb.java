// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class vyb extends TLObject {
    public int date;
    public boolean from_admin;
    public bnc from_id;
    public int id;
    public TLRPC.TL_textWithEntities message;
    public long paid_message_stars;

    public static vyb TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (vyb) TLObject.TLdeserialize("GroupCallMessage", i != -1870862194 ? i != 445316222 ? null : new wyb() : new TLRPC.TL_groupCallMessage_layer216(), inputSerializedData, i, z);
    }
}
