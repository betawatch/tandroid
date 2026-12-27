// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class vmc extends TLObject {
    public long bot_id;
    public String credentials_title;
    public String currency;
    public int date;
    public String description;
    public TLRPC.TL_paymentRequestedInfo info;
    public TLRPC.TL_invoice invoice;
    public TLRPC.WebDocument photo;
    public long provider_id;
    public m7c shipping;
    public long tip_amount;
    public String title;
    public long total_amount;
    public String transaction_id;
    public ArrayList<TLRPC.User> users = new ArrayList<>();
}
