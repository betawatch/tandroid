// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class xmb extends TLObject {
    public boolean background_query;
    public boolean can_query;
    public String chat_data;
    private int flags;
    public byte[] payload;
    public String public_data;
    public long public_data_hash;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "botProfileWidget";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.can_query = TLObject.hasFlag(readInt32, 1);
        this.background_query = TLObject.hasFlag(this.flags, 2);
        this.payload = inputSerializedData.readByteArray(z);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.public_data = inputSerializedData.readString(z);
            this.public_data_hash = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.chat_data = inputSerializedData.readString(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2082111522);
        int flag = TLObject.setFlag(this.flags, 1, this.can_query);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.background_query);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.public_data != null);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 8, this.chat_data != null);
        this.flags = flag4;
        outputSerializedData.writeInt32(flag4);
        outputSerializedData.writeByteArray(this.payload);
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeString(this.public_data);
            outputSerializedData.writeInt64(this.public_data_hash);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeString(this.chat_data);
        }
    }
}
