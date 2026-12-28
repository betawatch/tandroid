// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class zzb extends yzb {
    public final /* synthetic */ byte a;

    public /* synthetic */ zzb(byte b) {
        this.a = b;
    }

    @Override // yzb, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                int readInt32 = inputSerializedData.readInt32(z) & (-1985);
                this.flags = readInt32;
                this.revoked = TLObject.hasFlag(readInt32, 1);
                this.permanent = TLObject.hasFlag(this.flags, 32);
                this.link = inputSerializedData.readString(z);
                this.admin_id = inputSerializedData.readInt32(z);
                this.date = inputSerializedData.readInt32(z);
                if (TLObject.hasFlag(this.flags, 16)) {
                    this.start_date = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 2)) {
                    this.expire_date = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 4)) {
                    this.usage_limit = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 8)) {
                    this.usage = inputSerializedData.readInt32(z);
                    break;
                }
                break;
            case 1:
                int readInt322 = inputSerializedData.readInt32(z) & (-1985);
                this.flags = readInt322;
                this.revoked = TLObject.hasFlag(readInt322, 1);
                this.permanent = TLObject.hasFlag(this.flags, 32);
                this.link = inputSerializedData.readString(z);
                this.admin_id = inputSerializedData.readInt64(z);
                this.date = inputSerializedData.readInt32(z);
                if (TLObject.hasFlag(this.flags, 16)) {
                    this.start_date = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 2)) {
                    this.expire_date = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 4)) {
                    this.usage_limit = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 8)) {
                    this.usage = inputSerializedData.readInt32(z);
                    break;
                }
                break;
            default:
                int readInt323 = inputSerializedData.readInt32(z) & (-1537);
                this.flags = readInt323;
                this.revoked = TLObject.hasFlag(readInt323, 1);
                this.permanent = TLObject.hasFlag(this.flags, 32);
                this.request_needed = TLObject.hasFlag(this.flags, 64);
                this.link = inputSerializedData.readString(z);
                this.admin_id = inputSerializedData.readInt64(z);
                this.date = inputSerializedData.readInt32(z);
                if (TLObject.hasFlag(this.flags, 16)) {
                    this.start_date = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 2)) {
                    this.expire_date = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 4)) {
                    this.usage_limit = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 8)) {
                    this.usage = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 128)) {
                    this.requested = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 256)) {
                    this.title = inputSerializedData.readString(z);
                    break;
                }
                break;
        }
    }
}
