// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class vbc extends gac {
    public boolean stars;
    public int unclaimed_count;
    public int winners_count;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messageActionGiveawayResults";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.stars = TLObject.hasFlag(readInt32, 1);
        this.winners_count = inputSerializedData.readInt32(z);
        this.unclaimed_count = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2015170219);
        int flag = TLObject.setFlag(this.flags, 1, this.stars);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeInt32(this.winners_count);
        outputSerializedData.writeInt32(this.unclaimed_count);
    }
}
