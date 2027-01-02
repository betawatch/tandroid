// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class xxc extends kxc {
    @Override // kxc, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z) & (-4194305);
        this.flags = readInt32;
        this.require_premium = TLObject.hasFlag(readInt32, 64);
        this.resale_ton_only = TLObject.hasFlag(this.flags, 128);
        this.theme_available = TLObject.hasFlag(this.flags, 512);
        this.burned = TLObject.hasFlag(this.flags, TLObject.FLAG_14);
        this.crafted = TLObject.hasFlag(this.flags, 32768);
        this.onchain_sale = TLObject.hasFlag(this.flags, 131072);
        this.fixed_sale = TLObject.hasFlag(this.flags, TLObject.FLAG_19);
        this.my_sale = TLObject.hasFlag(this.flags, TLObject.FLAG_21);
        if (TLObject.hasFlag(this.flags, 262144)) {
            this.offer_min_amount = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_20)) {
            this.fee_bps = inputSerializedData.readInt32(z);
        }
        this.id = inputSerializedData.readInt64(z);
        this.gift_id = inputSerializedData.readInt64(z);
        this.title = inputSerializedData.readString(z);
        this.slug = inputSerializedData.readString(z);
        this.num = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.owner_id = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.owner_name = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.owner_address = inputSerializedData.readString(z);
        }
        this.attributes = Vector.deserialize(inputSerializedData, new tbc((byte) 23), z);
        this.availability_issued = inputSerializedData.readInt32(z);
        this.availability_total = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 8)) {
            this.gift_address = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.resell_amount = Vector.deserialize(inputSerializedData, new tbc((byte) 24), z);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.released_by = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 256)) {
            this.value_amount = inputSerializedData.readInt64(z);
            this.value_currency = inputSerializedData.readString(z);
            this.value_usd_amount = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 1024)) {
            this.theme_peer = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 2048)) {
            this.peer_color = amc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_12)) {
            this.host_id = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_13)) {
            this.offer_min_stars = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 65536)) {
            this.craft_chance_permille = inputSerializedData.readInt32(z);
        }
    }
}
