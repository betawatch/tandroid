// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class xnc extends wnc {
    @Override // wnc, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.type = inputSerializedData.readString(z);
        this.location = TLRPC.FileLocation.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.w = inputSerializedData.readInt32(z);
        this.h = inputSerializedData.readInt32(z);
        ArrayList<Integer> deserializeInt = Vector.deserializeInt(inputSerializedData, z);
        this.sizes = deserializeInt;
        if (deserializeInt.isEmpty()) {
            return;
        }
        this.size = ((Integer) b50.g(1, this.sizes)).intValue();
    }

    @Override // wnc, org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1520986705);
        outputSerializedData.writeString(this.type);
        this.location.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.w);
        outputSerializedData.writeInt32(this.h);
        Vector.serializeInt(outputSerializedData, this.sizes);
    }
}
