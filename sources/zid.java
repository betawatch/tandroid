// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class zid extends TLObject {
    public static zid a(InputSerializedData inputSerializedData, int i, boolean z) {
        zid zidVar;
        if (i != -323604576) {
            zidVar = i != 2043617685 ? null : new bjd();
        } else {
            ajd ajdVar = new ajd();
            ajdVar.categories = new ArrayList<>();
            ajdVar.selected = new ArrayList<>();
            zidVar = ajdVar;
        }
        return (zid) TLObject.TLdeserialize("feed.InterestCategories", zidVar, inputSerializedData, i, z);
    }
}
