// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class xzc extends vzc {
    public ArrayList<tzc> packs = new ArrayList<>();
    public ArrayList<szc> keywords = new ArrayList<>();
    public ArrayList<dsb> documents = new ArrayList<>();

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "stickerSetFullCovered";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.set = uzc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.packs = Vector.deserialize(inputSerializedData, new tbc((byte) 27), z);
        this.keywords = Vector.deserialize(inputSerializedData, new tbc((byte) 28), z);
        this.documents = Vector.deserialize(inputSerializedData, new fce((byte) 19), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1087454222);
        this.set.serializeToStream(outputSerializedData);
        Vector.serialize(outputSerializedData, this.packs);
        Vector.serialize(outputSerializedData, this.keywords);
        Vector.serialize(outputSerializedData, this.documents);
    }
}
