// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class yac extends p8c {
    public ArrayList<byte[]> blocks;
    public TLRPC.InputGroupCall call;
    public int next_offset;
    public int sub_chain_id;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updateGroupCallChainBlocks";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.call = TLRPC.InputGroupCall.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.sub_chain_id = inputSerializedData.readInt32(z);
        this.blocks = Vector.deserializeByteArray(inputSerializedData, z);
        this.next_offset = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1535694705);
        this.call.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.sub_chain_id);
        Vector.serializeByteArray(outputSerializedData, this.blocks);
        outputSerializedData.writeInt32(this.next_offset);
    }
}
