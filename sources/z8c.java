// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class z8c extends m8c {
    public int color;
    public String emoji;
    public double temperature_c;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "mediaAreaWeather";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.coordinates = n8c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.emoji = inputSerializedData.readString(z);
        this.temperature_c = inputSerializedData.readDouble(z);
        this.color = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1235637404);
        this.coordinates.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.emoji);
        outputSerializedData.writeDouble(this.temperature_c);
        outputSerializedData.writeInt32(this.color);
    }
}
