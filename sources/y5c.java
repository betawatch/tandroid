// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class y5c extends TLObject {
    public static final /* synthetic */ int a = 0;
    public int max_id;
    public int min_id;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messageRange";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.min_id = inputSerializedData.readInt32(z);
        this.max_id = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(182649427);
        outputSerializedData.writeInt32(this.min_id);
        outputSerializedData.writeInt32(this.max_id);
    }
}
