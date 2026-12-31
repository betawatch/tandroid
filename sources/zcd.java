// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class zcd extends ucd {
    public int id;
    public bnc peer;
    public e0d storyItem;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "webPageAttributeStory";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.peer = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.id = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.storyItem = e0d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(781501415);
        outputSerializedData.writeInt32(this.flags);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.id);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.storyItem.serializeToStream(outputSerializedData);
        }
    }
}
