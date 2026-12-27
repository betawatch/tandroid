// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class z4c extends x4c {
    public byte[] file_hash;
    public long id;
    public String md5_checksum;
    public int parts;
    public byte[] secret;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "inputSecureFileUploaded";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.id = inputSerializedData.readInt64(z);
        this.parts = inputSerializedData.readInt32(z);
        this.md5_checksum = inputSerializedData.readString(z);
        this.file_hash = inputSerializedData.readByteArray(z);
        this.secret = inputSerializedData.readByteArray(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(859091184);
        outputSerializedData.writeInt64(this.id);
        outputSerializedData.writeInt32(this.parts);
        outputSerializedData.writeString(this.md5_checksum);
        outputSerializedData.writeByteArray(this.file_hash);
        outputSerializedData.writeByteArray(this.secret);
    }
}
