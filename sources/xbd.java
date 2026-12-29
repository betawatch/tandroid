// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class xbd extends TLObject {
    /* JADX WARN: Multi-variable type inference failed */
    public static xbd a(InputSerializedData inputSerializedData, int i, boolean z) {
        zbd zbdVar;
        if (i == 639736408) {
            zbd zbdVar2 = new zbd();
            zbdVar2.colors = new ArrayList<>();
            zbdVar = zbdVar2;
        } else if (i != 1987928555) {
            zbdVar = null;
        } else {
            ybd ybdVar = new ybd();
            ybdVar.palette_colors = new ArrayList<>();
            ybdVar.bg_colors = new ArrayList<>();
            ybdVar.story_colors = new ArrayList<>();
            zbdVar = ybdVar;
        }
        return (xbd) TLObject.TLdeserialize("help.PeerColorSet", zbdVar, inputSerializedData, i, z);
    }
}
