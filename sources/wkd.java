// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class wkd extends TLObject {
    public int hash;
    public ArrayList<p1d> timezones = new ArrayList<>();

    public static wkd a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (wkd) TLObject.TLdeserialize("help.TimezonesList", i != -1761146676 ? i != 2071260529 ? null : new xkd() : new ykd(), inputSerializedData, i, z);
    }
}
