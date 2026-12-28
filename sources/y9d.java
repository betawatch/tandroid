// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class y9d extends TLObject {
    public static y9d a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (y9d) TLObject.TLdeserialize("messages.AllStickers", i != -843329861 ? i != -395967805 ? null : new aad() : new z9d(), inputSerializedData, i, z);
    }
}
