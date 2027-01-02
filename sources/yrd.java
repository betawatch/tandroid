// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class yrd extends TLObject {
    public int flags;
    public String next_offset;
    public long subscriptions_missing_balance;
    public String subscriptions_next_offset;
    public ayc balance = xci.b(0);
    public ArrayList<iyc> subscriptions = new ArrayList<>();
    public ArrayList<nyc> history = new ArrayList<>();
    public ArrayList<jlb> chats = new ArrayList<>();
    public ArrayList<w8d> users = new ArrayList<>();

    public static yrd a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (yrd) TLObject.TLdeserialize("payments.StarsStatus", i != -1141231252 ? i != 1822222573 ? null : new zrd() : new asd(), inputSerializedData, i, z);
    }
}
