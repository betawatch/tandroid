// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class z6c extends TLObject {
    public String currency;
    public boolean email_requested;
    public boolean email_to_provider;
    public int flags;
    public boolean flexible;
    public long max_tip_amount;
    public boolean name_requested;
    public boolean phone_requested;
    public boolean phone_to_provider;
    public boolean recurring;
    public boolean shipping_address_requested;
    public int subscription_period;
    public String terms_url;
    public boolean test;
    public ArrayList<d8c> prices = new ArrayList<>();
    public ArrayList<Long> suggested_tip_amounts = new ArrayList<>();

    public static z6c a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (z6c) TLObject.TLdeserialize("Invoice", i != 77522308 ? i != 1048946971 ? i != 1572428309 ? null : new c7c() : new b7c() : new a7c(), inputSerializedData, i, z);
    }
}
