// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class xud extends TLMethod {
    public String path;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        x8d x8dVar;
        if (i == 1722786150) {
            x8dVar = new x8d();
        } else if (i != 1783556146) {
            x8dVar = null;
        } else {
            w8d w8dVar = new w8d();
            w8dVar.entities = new ArrayList<>();
            x8dVar = w8dVar;
        }
        return (v8d) TLObject.TLdeserialize("help.DeepLinkInfo", x8dVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "help.getDeepLinkInfo";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1072547679);
        outputSerializedData.writeString(this.path);
    }
}
