// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class zod extends TLObject {
    public int first_after_posts;
    public int flags;
    public int posts_between;
    public ArrayList<cwc> messages = new ArrayList<>();
    public ArrayList<iqb> chats = new ArrayList<>();
    public ArrayList<s8d> users = new ArrayList<>();

    public static zod a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (zod) TLObject.TLdeserialize("messages.SponsoredMessages", i != -1700475233 ? i != -2464403 ? i != 406407439 ? null : new bpd() : new cpd() : new apd(), inputSerializedData, i, z);
    }
}
