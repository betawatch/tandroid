// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class xpb extends TLObject {
    public static xpb a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (xpb) TLObject.TLdeserialize("ChannelLocation", i != -1078612597 ? i != 547062491 ? null : new ypb() : new zpb(), inputSerializedData, i, z);
    }
}
