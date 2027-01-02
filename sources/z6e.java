// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class z6e extends TLMethod {
    public String path;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        yjd yjdVar;
        if (i == 1722786150) {
            yjdVar = new yjd();
        } else if (i != 1783556146) {
            yjdVar = null;
        } else {
            xjd xjdVar = new xjd();
            xjdVar.entities = new ArrayList<>();
            yjdVar = xjdVar;
        }
        return (wjd) TLObject.TLdeserialize("help.DeepLinkInfo", yjdVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "help.getDeepLinkInfo";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1072547679);
        outputSerializedData.writeString(this.path);
    }
}
