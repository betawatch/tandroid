// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class wjc extends oic {
    public dwb geo;
    public int h;
    public int w;
    public int zoom;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "pageBlockMap";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.geo = dwb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.zoom = inputSerializedData.readInt32(z);
        this.w = inputSerializedData.readInt32(z);
        this.h = inputSerializedData.readInt32(z);
        this.caption = rkc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1538310410);
        this.geo.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.zoom);
        outputSerializedData.writeInt32(this.w);
        outputSerializedData.writeInt32(this.h);
        this.caption.serializeToStream(outputSerializedData);
    }
}
