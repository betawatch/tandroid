// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class w1c extends TLObject {
    public static final /* synthetic */ int a = 0;
    public int folder_id;
    public h4c peer;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "inputFolderPeer";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.peer = h4c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.folder_id = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-70073706);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.folder_id);
    }
}
