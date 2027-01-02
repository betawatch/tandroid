// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class zdc extends TLObject {
    public String attachPath;
    public float downloadProgress;
    public float uploadProgress;

    public static zdc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (zdc) TLObject.TLdeserialize("MessageExtendedMedia", i != -1386050360 ? i != -297296796 ? null : new aec() : new bec(), inputSerializedData, i, z);
    }
}
