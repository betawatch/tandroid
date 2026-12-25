// default package

import android.os.Parcel;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class v6e {
    public byte a;
    public Object b;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ v6e(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public final String a(lyf lyfVar) {
        t9e t9eVar = (t9e) this.b;
        byte b = this.a;
        try {
            if (t9eVar.E == null) {
                throw null;
            }
            k1e k1eVar = t9eVar.E;
            String packageName = t9eVar.C.getPackageName();
            String str = b != 2 ? b != 3 ? b != 4 ? b != 5 ? b != 6 ? "QUERY_PRODUCT_DETAILS_ASYNC" : "START_CONNECTION" : "IS_FEATURE_SUPPORTED" : "CONSUME_ASYNC" : "ACKNOWLEDGE_PURCHASE" : "LAUNCH_BILLING_FLOW";
            d9e d9eVar = new d9e(lyfVar);
            o0e o0eVar = (o0e) k1eVar;
            Parcel X = o0eVar.X();
            X.writeString(packageName);
            X.writeString(str);
            int i = m0e.a;
            X.writeStrongBinder(d9eVar);
            try {
                o0eVar.b.transact(1, X, null, 1);
                X.recycle();
                return "billingOverrideService.getBillingOverride";
            } catch (Throwable th) {
                X.recycle();
                throw th;
            }
        } catch (Exception e) {
            t9eVar.E(95, 28, zae.p);
            f8e.i("BillingClientTesting", "An error occurred while retrieving billing override.", e);
            lyfVar.a(0);
            return "billingOverrideService.getBillingOverride";
        }
    }
}
