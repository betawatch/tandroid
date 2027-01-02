// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class ykb extends TLObject {
    public static ykb a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (ykb) TLObject.TLdeserialize("ChannelLocation", i != -1078612597 ? i != 547062491 ? null : new zkb() : new alb(), inputSerializedData, i, z);
    }
}
