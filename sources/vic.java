// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class vic extends oic {
    public qrc caption_text;
    public boolean collapsed;
    int flags;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "pageBlockBlockquote";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.collapsed = TLObject.hasFlag(readInt32, 1);
        this.text = qrc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.caption_text = qrc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1724999435);
        int flag = TLObject.setFlag(this.flags, 1, this.collapsed);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.text.serializeToStream(outputSerializedData);
        this.caption_text.serializeToStream(outputSerializedData);
    }
}
