// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ylb extends rlb {
    @Override // rlb, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z) & (-513);
        this.flags = readInt32;
        this.has_preview_medias = TLObject.hasFlag(readInt32, 64);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.user_id = inputSerializedData.readInt64(z);
        }
        byte b = 2;
        if (TLObject.hasFlag(this.flags, 2)) {
            this.description = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.description_photo = TLRPC.Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.description_document = TLRPC.Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.commands = Vector.deserialize(inputSerializedData, new nkb(b), z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.menu_button = tmb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 128)) {
            this.privacy_policy_url = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 256)) {
            int readInt322 = inputSerializedData.readInt32(z);
            this.app_settings = (klb) TLObject.TLdeserialize("botAppSettings", -912582320 != readInt322 ? null : new klb(), inputSerializedData, readInt322, z);
        }
    }
}
