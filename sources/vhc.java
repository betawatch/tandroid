// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class vhc extends TLObject {
    public static final /* synthetic */ int a = 0;
    public int cooldown_until_date;
    public int date;
    public int expires;
    private int flags;
    public ylc peer;
    public int slot;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "myBoost";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.slot = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.peer = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.date = inputSerializedData.readInt32(z);
        this.expires = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.cooldown_until_date = inputSerializedData.readInt32(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1001897636);
        int flag = TLObject.setFlag(this.flags, 1, this.peer != null);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeInt32(this.slot);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.peer.serializeToStream(outputSerializedData);
        }
        outputSerializedData.writeInt32(this.date);
        outputSerializedData.writeInt32(this.expires);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeInt32(this.cooldown_until_date);
        }
    }
}
