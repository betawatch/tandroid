// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class yyb extends wyb {
    public byte[] A;
    public byte[] M1;
    public long srp_id;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "inputCheckPasswordSRP";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.srp_id = inputSerializedData.readInt64(z);
        this.A = inputSerializedData.readByteArray(z);
        this.M1 = inputSerializedData.readByteArray(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-763367294);
        outputSerializedData.writeInt64(this.srp_id);
        outputSerializedData.writeByteArray(this.A);
        outputSerializedData.writeByteArray(this.M1);
    }
}
