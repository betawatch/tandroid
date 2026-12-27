// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_agent;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class xgc extends wgc {
    public long hash;
    public ArrayList<TL_agent.agentProvider> providers;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "agent.providers";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.hash = inputSerializedData.readInt64(z);
        this.providers = Vector.deserialize(inputSerializedData, new uzb((byte) 21), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2027776014);
        outputSerializedData.writeInt64(this.hash);
        Vector.serialize(outputSerializedData, this.providers);
    }
}
