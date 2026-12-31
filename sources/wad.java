// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class wad extends TLObject {
    public static final /* synthetic */ int a = 0;
    public xad data;
    private int flags;
    public boolean instant;
    public long pts;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "videoMessageTrackEvent";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        TLObject abdVar;
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.instant = TLObject.hasFlag(readInt32, 1);
        this.pts = inputSerializedData.readInt64(z);
        int readInt322 = inputSerializedData.readInt32(z);
        switch (readInt322) {
            case -789430660:
                abdVar = new abd();
                break;
            case -324598041:
                abdVar = new cbd();
                break;
            case 395493234:
                abdVar = new bbd();
                break;
            case 606318265:
                abdVar = new zad();
                break;
            case 1444392330:
                abdVar = new yad();
                break;
            default:
                abdVar = null;
                break;
        }
        this.data = (xad) TLObject.TLdeserialize("VideoMessageTrackEventData", abdVar, inputSerializedData, readInt322, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1083010565);
        int flag = TLObject.setFlag(this.flags, 1, this.instant);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeInt64(this.pts);
        this.data.serializeToStream(outputSerializedData);
    }
}
