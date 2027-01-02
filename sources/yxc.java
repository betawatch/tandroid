// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class yxc extends jxc {
    public final /* synthetic */ byte a;

    public yxc(byte b) {
        this.a = b;
        switch (b) {
            case 7:
                this.auction_start_date = 0;
                break;
            default:
                this.sold_out_by_remains = true;
                break;
        }
    }

    @Override // jxc, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                int readInt32 = inputSerializedData.readInt32(z) & (-32767);
                this.flags = readInt32;
                this.limited = TLObject.hasFlag(readInt32, 1);
                this.id = inputSerializedData.readInt64(z);
                this.sticker = dsb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                this.stars = inputSerializedData.readInt64(z);
                if (TLObject.hasFlag(this.flags, 1)) {
                    this.availability_remains = inputSerializedData.readInt32(z);
                    this.availability_total = inputSerializedData.readInt32(z);
                }
                this.convert_stars = inputSerializedData.readInt64(z);
                vci.a(this);
                break;
            case 1:
                int readInt322 = inputSerializedData.readInt32(z) & (-32761);
                this.flags = readInt322;
                this.limited = TLObject.hasFlag(readInt322, 1);
                this.sold_out = TLObject.hasFlag(this.flags, 2);
                this.birthday = TLObject.hasFlag(this.flags, 4);
                this.id = inputSerializedData.readInt64(z);
                this.sticker = dsb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                this.stars = inputSerializedData.readInt64(z);
                if (TLObject.hasFlag(this.flags, 1)) {
                    this.availability_remains = inputSerializedData.readInt32(z);
                    this.availability_total = inputSerializedData.readInt32(z);
                }
                this.convert_stars = inputSerializedData.readInt64(z);
                if (TLObject.hasFlag(this.flags, 2)) {
                    this.first_sale_date = inputSerializedData.readInt32(z);
                    this.last_sale_date = inputSerializedData.readInt32(z);
                }
                vci.a(this);
                break;
            case 2:
                int readInt323 = inputSerializedData.readInt32(z) & (-32753);
                this.flags = readInt323;
                this.limited = TLObject.hasFlag(readInt323, 1);
                this.sold_out = TLObject.hasFlag(this.flags, 2);
                this.birthday = TLObject.hasFlag(this.flags, 4);
                this.id = inputSerializedData.readInt64(z);
                this.sticker = dsb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                this.stars = inputSerializedData.readInt64(z);
                if (TLObject.hasFlag(this.flags, 1)) {
                    this.availability_remains = inputSerializedData.readInt32(z);
                    this.availability_total = inputSerializedData.readInt32(z);
                }
                this.convert_stars = inputSerializedData.readInt64(z);
                if (TLObject.hasFlag(this.flags, 2)) {
                    this.first_sale_date = inputSerializedData.readInt32(z);
                    this.last_sale_date = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 8)) {
                    this.upgrade_stars = inputSerializedData.readInt64(z);
                }
                vci.a(this);
                break;
            case 3:
                int readInt324 = inputSerializedData.readInt32(z) & (-32705);
                this.flags = readInt324;
                this.limited = TLObject.hasFlag(readInt324, 1);
                this.sold_out = TLObject.hasFlag(this.flags, 2);
                this.birthday = TLObject.hasFlag(this.flags, 4);
                this.id = inputSerializedData.readInt64(z);
                this.sticker = dsb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                this.stars = inputSerializedData.readInt64(z);
                if (TLObject.hasFlag(this.flags, 1)) {
                    this.availability_remains = inputSerializedData.readInt32(z);
                    this.availability_total = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 16)) {
                    this.availability_resale = inputSerializedData.readInt64(z);
                }
                this.convert_stars = inputSerializedData.readInt64(z);
                if (TLObject.hasFlag(this.flags, 2)) {
                    this.first_sale_date = inputSerializedData.readInt32(z);
                    this.last_sale_date = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 8)) {
                    this.upgrade_stars = inputSerializedData.readInt64(z);
                }
                if (TLObject.hasFlag(this.flags, 16)) {
                    this.resell_min_stars = inputSerializedData.readInt64(z);
                }
                if (TLObject.hasFlag(this.flags, 32)) {
                    this.title = inputSerializedData.readString(z);
                }
                vci.a(this);
                break;
            case 4:
                int readInt325 = inputSerializedData.readInt32(z) & (-32641);
                this.flags = readInt325;
                this.limited = TLObject.hasFlag(readInt325, 1);
                this.sold_out = TLObject.hasFlag(this.flags, 2);
                this.birthday = TLObject.hasFlag(this.flags, 4);
                this.id = inputSerializedData.readInt64(z);
                this.sticker = dsb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                this.stars = inputSerializedData.readInt64(z);
                if (TLObject.hasFlag(this.flags, 1)) {
                    this.availability_remains = inputSerializedData.readInt32(z);
                    this.availability_total = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 16)) {
                    this.availability_resale = inputSerializedData.readInt64(z);
                }
                this.convert_stars = inputSerializedData.readInt64(z);
                if (TLObject.hasFlag(this.flags, 2)) {
                    this.first_sale_date = inputSerializedData.readInt32(z);
                    this.last_sale_date = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 8)) {
                    this.upgrade_stars = inputSerializedData.readInt64(z);
                }
                if (TLObject.hasFlag(this.flags, 16)) {
                    this.resell_min_stars = inputSerializedData.readInt64(z);
                }
                if (TLObject.hasFlag(this.flags, 32)) {
                    this.title = inputSerializedData.readString(z);
                }
                if (TLObject.hasFlag(this.flags, 64)) {
                    this.released_by = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                vci.a(this);
                break;
            case 5:
                int readInt326 = inputSerializedData.readInt32(z) & (-32257);
                this.flags = readInt326;
                this.limited = TLObject.hasFlag(readInt326, 1);
                this.sold_out = TLObject.hasFlag(this.flags, 2);
                this.birthday = TLObject.hasFlag(this.flags, 4);
                this.require_premium = TLObject.hasFlag(this.flags, 128);
                this.limited_per_user = TLObject.hasFlag(this.flags, 256);
                this.id = inputSerializedData.readInt64(z);
                this.sticker = dsb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                this.stars = inputSerializedData.readInt64(z);
                if (TLObject.hasFlag(this.flags, 1)) {
                    this.availability_remains = inputSerializedData.readInt32(z);
                    this.availability_total = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 16)) {
                    this.availability_resale = inputSerializedData.readInt64(z);
                }
                this.convert_stars = inputSerializedData.readInt64(z);
                if (TLObject.hasFlag(this.flags, 2)) {
                    this.first_sale_date = inputSerializedData.readInt32(z);
                    this.last_sale_date = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 8)) {
                    this.upgrade_stars = inputSerializedData.readInt64(z);
                }
                if (TLObject.hasFlag(this.flags, 16)) {
                    this.resell_min_stars = inputSerializedData.readInt64(z);
                }
                if (TLObject.hasFlag(this.flags, 32)) {
                    this.title = inputSerializedData.readString(z);
                }
                if (TLObject.hasFlag(this.flags, 64)) {
                    this.released_by = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                if (TLObject.hasFlag(this.flags, 256)) {
                    this.per_user_total = inputSerializedData.readInt32(z);
                    this.per_user_remains = inputSerializedData.readInt32(z);
                }
                vci.a(this);
                break;
            case 6:
                int readInt327 = inputSerializedData.readInt32(z) & (-30721);
                this.flags = readInt327;
                this.limited = TLObject.hasFlag(readInt327, 1);
                this.sold_out = TLObject.hasFlag(this.flags, 2);
                this.birthday = TLObject.hasFlag(this.flags, 4);
                this.require_premium = TLObject.hasFlag(this.flags, 128);
                this.limited_per_user = TLObject.hasFlag(this.flags, 256);
                this.peer_color_available = TLObject.hasFlag(this.flags, 1024);
                this.id = inputSerializedData.readInt64(z);
                this.sticker = dsb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                this.stars = inputSerializedData.readInt64(z);
                if (TLObject.hasFlag(this.flags, 1)) {
                    this.availability_remains = inputSerializedData.readInt32(z);
                    this.availability_total = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 16)) {
                    this.availability_resale = inputSerializedData.readInt64(z);
                }
                this.convert_stars = inputSerializedData.readInt64(z);
                if (TLObject.hasFlag(this.flags, 2)) {
                    this.first_sale_date = inputSerializedData.readInt32(z);
                    this.last_sale_date = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 8)) {
                    this.upgrade_stars = inputSerializedData.readInt64(z);
                }
                if (TLObject.hasFlag(this.flags, 16)) {
                    this.resell_min_stars = inputSerializedData.readInt64(z);
                }
                if (TLObject.hasFlag(this.flags, 32)) {
                    this.title = inputSerializedData.readString(z);
                }
                if (TLObject.hasFlag(this.flags, 64)) {
                    this.released_by = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                if (TLObject.hasFlag(this.flags, 256)) {
                    this.per_user_total = inputSerializedData.readInt32(z);
                    this.per_user_remains = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 512)) {
                    this.locked_until_date = inputSerializedData.readInt32(z);
                }
                vci.a(this);
                break;
            default:
                int readInt328 = inputSerializedData.readInt32(z) & (-28673);
                this.flags = readInt328;
                this.limited = TLObject.hasFlag(readInt328, 1);
                this.sold_out = TLObject.hasFlag(this.flags, 2);
                this.birthday = TLObject.hasFlag(this.flags, 4);
                this.require_premium = TLObject.hasFlag(this.flags, 128);
                this.limited_per_user = TLObject.hasFlag(this.flags, 256);
                this.peer_color_available = TLObject.hasFlag(this.flags, 1024);
                this.auction = TLObject.hasFlag(this.flags, 2048);
                this.id = inputSerializedData.readInt64(z);
                this.sticker = dsb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                this.stars = inputSerializedData.readInt64(z);
                if (TLObject.hasFlag(this.flags, 1)) {
                    this.availability_remains = inputSerializedData.readInt32(z);
                    this.availability_total = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 16)) {
                    this.availability_resale = inputSerializedData.readInt64(z);
                }
                this.convert_stars = inputSerializedData.readInt64(z);
                if (TLObject.hasFlag(this.flags, 2)) {
                    this.first_sale_date = inputSerializedData.readInt32(z);
                    this.last_sale_date = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 8)) {
                    this.upgrade_stars = inputSerializedData.readInt64(z);
                }
                if (TLObject.hasFlag(this.flags, 16)) {
                    this.resell_min_stars = inputSerializedData.readInt64(z);
                }
                if (TLObject.hasFlag(this.flags, 32)) {
                    this.title = inputSerializedData.readString(z);
                }
                if (TLObject.hasFlag(this.flags, 64)) {
                    this.released_by = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                if (TLObject.hasFlag(this.flags, 256)) {
                    this.per_user_total = inputSerializedData.readInt32(z);
                    this.per_user_remains = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 512)) {
                    this.locked_until_date = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 2048)) {
                    this.auction_slug = inputSerializedData.readString(z);
                    this.gifts_per_round = inputSerializedData.readInt32(z);
                }
                vci.a(this);
                break;
        }
    }

    public /* synthetic */ yxc(byte b, boolean z) {
        this.a = b;
    }
}
