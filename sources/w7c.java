// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class w7c extends TLObject {
    public ArrayList<v7c> buttons = new ArrayList<>();

    public static w7c a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (w7c) TLObject.TLdeserialize("KeyboardInlineButtonRow", i != 423758582 ? i != 2002815875 ? null : new x7c() : new y7c(), inputSerializedData, i, z);
    }
}
