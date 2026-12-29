// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class wtb extends TLObject {
    public long bot_id;
    public TLRPC.TL_textWithEntities description;
    public long icon;

    public static wtb TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (wtb) TLObject.TLdeserialize("BotVerification", i != -147976487 ? i != -113453988 ? null : new TL_bots.botVerification_layer229() : new xtb(), inputSerializedData, i, z);
    }
}
