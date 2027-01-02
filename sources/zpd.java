// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public abstract class zpd extends TLObject {
    public int period;

    public static zpd a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (zpd) TLObject.TLdeserialize("messages.WidgetPublicData", i != -1189515689 ? i != 71908351 ? null : new aqd() : new bqd(), inputSerializedData, i, z);
    }
}
