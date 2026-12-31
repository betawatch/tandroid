// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class wud extends TLObject {
    public String address;
    public ArrayList<vud> attributes = new ArrayList<>();
    public String collection_address;
    public ocd content_url;
    public String description;
    public nub extra;
    private int flags;
    public fwc gift;
    public ocd image;
    public ocd image_small;
    public String index;
    public ocd lottie;
    public String name;
    public String owner_address;

    public static wud a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (wud) TLObject.TLdeserialize("wallet.nftItem", 389937907 != i ? null : new wud(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "wallet.nftItem";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        if (TLObject.hasFlag(readInt32, 1)) {
            this.collection_address = inputSerializedData.readString(z);
        }
        this.address = inputSerializedData.readString(z);
        this.owner_address = inputSerializedData.readString(z);
        this.index = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.name = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.description = inputSerializedData.readString(z);
        }
        byte b = 8;
        if (TLObject.hasFlag(this.flags, 8)) {
            this.image = ocd.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.image_small = ocd.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.content_url = ocd.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            this.lottie = ocd.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 128)) {
            this.attributes = Vector.deserialize(inputSerializedData, new ctd(b), z);
        }
        if (TLObject.hasFlag(this.flags, 256)) {
            this.extra = nub.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 512)) {
            this.gift = fwc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(389937907);
        int flag = TLObject.setFlag(this.flags, 1, this.collection_address != null);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.name != null);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.description != null);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 8, this.image != null);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 16, this.image_small != null);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, 32, this.content_url != null);
        this.flags = flag6;
        int flag7 = TLObject.setFlag(flag6, 64, this.lottie != null);
        this.flags = flag7;
        ArrayList<vud> arrayList = this.attributes;
        int flag8 = TLObject.setFlag(flag7, 128, (arrayList == null || arrayList.isEmpty()) ? false : true);
        this.flags = flag8;
        int flag9 = TLObject.setFlag(flag8, 256, this.extra != null);
        this.flags = flag9;
        int flag10 = TLObject.setFlag(flag9, 512, this.gift != null);
        this.flags = flag10;
        outputSerializedData.writeInt32(flag10);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.collection_address);
        }
        outputSerializedData.writeString(this.address);
        outputSerializedData.writeString(this.owner_address);
        outputSerializedData.writeString(this.index);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.name);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeString(this.description);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.image.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.image_small.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.content_url.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            this.lottie.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 128)) {
            Vector.serialize(outputSerializedData, this.attributes);
        }
        if (TLObject.hasFlag(this.flags, 256)) {
            this.extra.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 512)) {
            this.gift.serializeToStream(outputSerializedData);
        }
    }
}
