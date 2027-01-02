// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class vqb extends nqb {
    public qnc thumb;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "decryptedMessageMediaExternalDocument";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.id = inputSerializedData.readInt64(z);
        this.access_hash = inputSerializedData.readInt64(z);
        this.date = inputSerializedData.readInt32(z);
        this.mime_type = inputSerializedData.readString(z);
        this.size = inputSerializedData.readInt32(z);
        this.thumb = qnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.dc_id = inputSerializedData.readInt32(z);
        this.attributes = Vector.deserialize(inputSerializedData, new fce((byte) 18), z);
        woe.a(this.thumb, 0L, this.id);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-90853155);
        outputSerializedData.writeInt64(this.id);
        outputSerializedData.writeInt64(this.access_hash);
        outputSerializedData.writeInt32(this.date);
        outputSerializedData.writeString(this.mime_type);
        outputSerializedData.writeInt32((int) this.size);
        this.thumb.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.dc_id);
        Vector.serialize(outputSerializedData, this.attributes);
    }
}
