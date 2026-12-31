// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class xhc extends whc {
    public final /* synthetic */ byte a;

    public /* synthetic */ xhc(byte b) {
        this.a = b;
    }

    @Override // whc, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                int readInt32 = inputSerializedData.readInt32(z) & (-303038977);
                this.flags = readInt32;
                this.out = TLObject.hasFlag(readInt32, 2);
                this.mentioned = TLObject.hasFlag(this.flags, 16);
                this.media_unread = TLObject.hasFlag(this.flags, 32);
                this.silent = TLObject.hasFlag(this.flags, TLObject.FLAG_13);
                this.post = TLObject.hasFlag(this.flags, TLObject.FLAG_14);
                this.legacy = TLObject.hasFlag(this.flags, TLObject.FLAG_19);
                this.id = inputSerializedData.readInt32(z);
                if (TLObject.hasFlag(this.flags, 256)) {
                    this.from_id = ubi.b(inputSerializedData.readInt32(z));
                }
                this.peer_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                if (TLObject.hasFlag(this.flags, 8)) {
                    int readInt322 = inputSerializedData.readInt32(z);
                    jhc jhcVar = new jhc();
                    jhcVar.flags |= 16;
                    jhcVar.reply_to_msg_id = readInt322;
                    this.reply_to = jhcVar;
                }
                this.date = inputSerializedData.readInt32(z);
                this.action = gac.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                break;
            case 1:
                int readInt323 = inputSerializedData.readInt32(z) & (-303038977);
                this.flags = readInt323;
                this.out = TLObject.hasFlag(readInt323, 2);
                this.mentioned = TLObject.hasFlag(this.flags, 16);
                this.media_unread = TLObject.hasFlag(this.flags, 32);
                this.silent = TLObject.hasFlag(this.flags, TLObject.FLAG_13);
                this.post = TLObject.hasFlag(this.flags, TLObject.FLAG_14);
                this.legacy = TLObject.hasFlag(this.flags, TLObject.FLAG_19);
                this.id = inputSerializedData.readInt32(z);
                if (TLObject.hasFlag(this.flags, 256)) {
                    this.from_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                this.peer_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                if (TLObject.hasFlag(this.flags, 8)) {
                    this.reply_to = ihc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                this.date = inputSerializedData.readInt32(z);
                this.action = gac.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                break;
            case 2:
                int readInt324 = inputSerializedData.readInt32(z) & (-269484545);
                this.flags = readInt324;
                this.out = TLObject.hasFlag(readInt324, 2);
                this.mentioned = TLObject.hasFlag(this.flags, 16);
                this.media_unread = TLObject.hasFlag(this.flags, 32);
                this.silent = TLObject.hasFlag(this.flags, TLObject.FLAG_13);
                this.post = TLObject.hasFlag(this.flags, TLObject.FLAG_14);
                this.legacy = TLObject.hasFlag(this.flags, TLObject.FLAG_19);
                this.id = inputSerializedData.readInt32(z);
                if (TLObject.hasFlag(this.flags, 256)) {
                    this.from_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                this.peer_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                if (TLObject.hasFlag(this.flags, 8)) {
                    this.reply_to = ihc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                this.date = inputSerializedData.readInt32(z);
                this.action = gac.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                if (TLObject.hasFlag(this.flags, 33554432)) {
                    this.ttl_period = inputSerializedData.readInt32(z);
                    break;
                }
                break;
            case 3:
                int readInt325 = inputSerializedData.readInt32(z) & (-268435457);
                this.flags = readInt325;
                this.out = TLObject.hasFlag(readInt325, 2);
                this.mentioned = TLObject.hasFlag(this.flags, 16);
                this.media_unread = TLObject.hasFlag(this.flags, 32);
                this.reactions_are_possible = TLObject.hasFlag(this.flags, 512);
                this.silent = TLObject.hasFlag(this.flags, TLObject.FLAG_13);
                this.post = TLObject.hasFlag(this.flags, TLObject.FLAG_14);
                this.legacy = TLObject.hasFlag(this.flags, TLObject.FLAG_19);
                this.id = inputSerializedData.readInt32(z);
                if (TLObject.hasFlag(this.flags, 256)) {
                    this.from_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                this.peer_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                if (TLObject.hasFlag(this.flags, 8)) {
                    this.reply_to = ihc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                this.date = inputSerializedData.readInt32(z);
                this.action = gac.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                if (TLObject.hasFlag(this.flags, TLObject.FLAG_20)) {
                    this.reactions = ygc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                if (TLObject.hasFlag(this.flags, 33554432)) {
                    this.ttl_period = inputSerializedData.readInt32(z);
                    break;
                }
                break;
            default:
                int readInt326 = inputSerializedData.readInt32(z) & (-303563274);
                this.flags = readInt326;
                this.out = TLObject.hasFlag(readInt326, 2);
                this.mentioned = TLObject.hasFlag(this.flags, 16);
                this.media_unread = TLObject.hasFlag(this.flags, 32);
                this.silent = TLObject.hasFlag(this.flags, TLObject.FLAG_13);
                this.post = TLObject.hasFlag(this.flags, TLObject.FLAG_14);
                this.id = inputSerializedData.readInt32(z);
                if (TLObject.hasFlag(this.flags, 256)) {
                    this.from_id = ubi.b(inputSerializedData.readInt32(z));
                }
                this.peer_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                this.date = inputSerializedData.readInt32(z);
                this.action = gac.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                break;
        }
    }
}
