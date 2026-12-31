// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class ykd extends TLObject {
    public static ykd a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (ykd) TLObject.TLdeserialize("messages.AllStickers", i != -843329861 ? i != -395967805 ? null : new ald() : new zkd(), inputSerializedData, i, z);
    }
}
