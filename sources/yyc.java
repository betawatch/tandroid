// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class yyc extends xyc {
    public final /* synthetic */ byte a;

    public /* synthetic */ yyc(byte b) {
        this.a = b;
    }

    @Override // xyc, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                int readInt32 = inputSerializedData.readInt32(z) & (-2147483633);
                this.flags = readInt32;
                this.refund = TLObject.hasFlag(readInt32, 8);
                this.id = inputSerializedData.readString(z);
                this.amount = xci.b(inputSerializedData.readInt64(z));
                this.date = inputSerializedData.readInt32(z);
                this.peer = oyc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                if (TLObject.hasFlag(this.flags, 1)) {
                    this.title = inputSerializedData.readString(z);
                }
                if (TLObject.hasFlag(this.flags, 2)) {
                    this.description = inputSerializedData.readString(z);
                }
                if (TLObject.hasFlag(this.flags, 4)) {
                    this.photo = scd.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                jdi.a(this);
                break;
            default:
                int readInt322 = inputSerializedData.readInt32(z) & (-2147483521);
                this.flags = readInt322;
                this.refund = TLObject.hasFlag(readInt322, 8);
                this.pending = TLObject.hasFlag(this.flags, 16);
                this.failed = TLObject.hasFlag(this.flags, 64);
                this.id = inputSerializedData.readString(z);
                this.amount = xci.b(inputSerializedData.readInt64(z));
                this.date = inputSerializedData.readInt32(z);
                this.peer = oyc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                if (TLObject.hasFlag(this.flags, 1)) {
                    this.title = inputSerializedData.readString(z);
                }
                if (TLObject.hasFlag(this.flags, 2)) {
                    this.description = inputSerializedData.readString(z);
                }
                if (TLObject.hasFlag(this.flags, 4)) {
                    this.photo = scd.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                if (TLObject.hasFlag(this.flags, 32)) {
                    this.transaction_date = inputSerializedData.readInt32(z);
                    this.transaction_url = inputSerializedData.readString(z);
                }
                jdi.a(this);
                break;
        }
    }
}
