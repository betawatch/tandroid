// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class y5c extends TLObject {
    public static y5c a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (y5c) TLObject.TLdeserialize("InputSavedStarGift", i != -251549057 ? i != 545636920 ? i != 1764202389 ? null : new b6c() : new a6c() : new z5c(), inputSerializedData, i, z);
    }
}
