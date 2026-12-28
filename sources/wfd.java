// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class wfd extends vfd {
    private int flags;
    public ArrayList<ufd> gasless_messages;
    public ArrayList<ufd> messages;
    public String sale_address;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "payments.starGiftOnchainFixedSalePayload";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.sale_address = inputSerializedData.readString(z);
        byte b = 18;
        this.messages = Vector.deserialize(inputSerializedData, new ncd(b), z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.gasless_messages = Vector.deserialize(inputSerializedData, new ncd(b), z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2097560905);
        int flag = TLObject.setFlag(this.flags, 1, this.gasless_messages != null);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeString(this.sale_address);
        Vector.serialize(outputSerializedData, this.messages);
        if (TLObject.hasFlag(this.flags, 1)) {
            Vector.serialize(outputSerializedData, this.gasless_messages);
        }
    }
}
