// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.VectorLegacy;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class xsb extends rsb {
    @Override // rsb, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags |= 1;
        this.id = inputSerializedData.readInt64(z);
        this.access_hash = inputSerializedData.readInt64(z);
        this.file_reference = inputSerializedData.readByteArray(z);
        this.date = inputSerializedData.readInt32(z);
        this.mime_type = inputSerializedData.readString(z);
        this.size = inputSerializedData.readInt32(z);
        this.thumbs = VectorLegacy.ofSingle(qnc.a(inputSerializedData, inputSerializedData.readInt32(z), z));
        this.dc_id = inputSerializedData.readInt32(z);
        this.attributes = Vector.deserialize(inputSerializedData, new fce((byte) 18), z);
        gci.a(this);
    }
}
