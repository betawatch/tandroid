// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class ymd extends TLObject {
    public static ymd a(InputSerializedData inputSerializedData, int i, boolean z) {
        ymd ymdVar;
        if (i != -1103615738) {
            ymdVar = i != -958657434 ? null : new and();
        } else {
            zmd zmdVar = new zmd();
            zmdVar.sets = new ArrayList<>();
            zmdVar.unread = new ArrayList<>();
            ymdVar = zmdVar;
        }
        return (ymd) TLObject.TLdeserialize("messages.FeaturedStickers", ymdVar, inputSerializedData, i, z);
    }
}
