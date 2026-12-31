// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class wcc extends gac {
    public int button_id;
    public ArrayList<bnc> peers = new ArrayList<>();

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messageActionRequestedPeer";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.button_id = inputSerializedData.readInt32(z);
        this.peers = Vector.deserialize(inputSerializedData, new u27((byte) 26), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(827428507);
        outputSerializedData.writeInt32(this.button_id);
        Vector.serialize(outputSerializedData, this.peers);
    }
}
