// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class wnc extends qnc {
    public ArrayList<Integer> sizes = new ArrayList<>();

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "photoSizeProgressive";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.type = inputSerializedData.readString(z);
        this.w = inputSerializedData.readInt32(z);
        this.h = inputSerializedData.readInt32(z);
        ArrayList<Integer> deserializeInt = Vector.deserializeInt(inputSerializedData, z);
        this.sizes = deserializeInt;
        if (deserializeInt.isEmpty()) {
            return;
        }
        this.size = ((Integer) b50.g(1, this.sizes)).intValue();
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-96535659);
        outputSerializedData.writeString(this.type);
        outputSerializedData.writeInt32(this.w);
        outputSerializedData.writeInt32(this.h);
        Vector.serializeInt(outputSerializedData, this.sizes);
    }
}
