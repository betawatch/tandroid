// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class ymb extends TLObject {
    public long bot_id;
    public TLRPC.TL_textWithEntities description;
    public long icon;

    public static ymb a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (ymb) TLObject.TLdeserialize("BotVerification", i != -147976487 ? i != -113453988 ? null : new anb() : new zmb(), inputSerializedData, i, z);
    }
}
