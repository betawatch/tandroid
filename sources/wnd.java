// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class wnd extends TLMethod {
    private int flags;
    public int limit;
    public String offset;
    public String provider;
    public String query;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        y4d y4dVar;
        if (852822840 != i) {
            y4dVar = null;
        } else {
            y4dVar = new y4d();
            y4dVar.models = new ArrayList<>();
        }
        return (y4d) TLObject.TLdeserialize("agent.models", y4dVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "agent.getModels";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-388683502);
        int flag = TLObject.setFlag(this.flags, 1, this.query != null);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.offset != null);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        outputSerializedData.writeString(this.provider);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.query);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.offset);
        }
        outputSerializedData.writeInt32(this.limit);
    }
}
