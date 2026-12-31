// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class xgc extends ugc {
    public ArrayList<byte[]> options;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messagePeerVoteMultiple";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.peer = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.options = Vector.deserializeByteArray(inputSerializedData, z);
        this.date = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1177089766);
        this.peer.serializeToStream(outputSerializedData);
        Vector.serializeByteArray(outputSerializedData, this.options);
        outputSerializedData.writeInt32(this.date);
    }
}
