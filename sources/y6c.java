// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class y6c extends TLObject {
    public static final /* synthetic */ int a = 0;
    public long client_id;
    public int importers;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "popularContact";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.client_id = inputSerializedData.readInt64(z);
        this.importers = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1558266229);
        outputSerializedData.writeInt64(this.client_id);
        outputSerializedData.writeInt32(this.importers);
    }
}
