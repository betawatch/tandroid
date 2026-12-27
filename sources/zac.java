// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class zac extends p8c {
    private int flags;
    public e1c params;
    public boolean presentation;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updateGroupCallConnection";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.presentation = TLObject.hasFlag(readInt32, 1);
        this.params = e1c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(192428418);
        int flag = TLObject.setFlag(this.flags, 1, this.presentation);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.params.serializeToStream(outputSerializedData);
    }
}
