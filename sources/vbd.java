// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class vbd extends pbd {
    public long amount;
    public String counterparty_address;
    public int expires_at;
    public int flags;
    public String offer_address;
    public long price;
    public long service_fee;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "walletOnchainGiftActionOfferCreate";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.offer_address = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.counterparty_address = inputSerializedData.readString(z);
        }
        this.price = inputSerializedData.readInt64(z);
        this.amount = inputSerializedData.readInt64(z);
        this.service_fee = inputSerializedData.readInt64(z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.expires_at = inputSerializedData.readInt32(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-451948018);
        int flag = TLObject.setFlag(this.flags, 1, this.counterparty_address != null);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeString(this.offer_address);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.counterparty_address);
        }
        outputSerializedData.writeInt64(this.price);
        outputSerializedData.writeInt64(this.amount);
        outputSerializedData.writeInt64(this.service_fee);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeInt32(this.expires_at);
        }
    }
}
