// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class wod extends TLObject {
    public static wod a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (wod) TLObject.TLdeserialize("messages.SavedReactionTags", i != -2003084817 ? i != 844731658 ? null : new xod() : new yod(), inputSerializedData, i, z);
    }
}
