// default package

import android.os.Parcel;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class wpf {
    public byte a;
    public Object b;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ wpf(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public final String a(lhh lhhVar) {
        usf usfVar = (usf) this.b;
        byte b = this.a;
        try {
            if (usfVar.E == null) {
                throw null;
            }
            lkf lkfVar = usfVar.E;
            String packageName = usfVar.C.getPackageName();
            String str = b != 2 ? b != 3 ? b != 4 ? b != 5 ? b != 6 ? "QUERY_PRODUCT_DETAILS_ASYNC" : "START_CONNECTION" : "IS_FEATURE_SUPPORTED" : "CONSUME_ASYNC" : "ACKNOWLEDGE_PURCHASE" : "LAUNCH_BILLING_FLOW";
            esf esfVar = new esf(lhhVar);
            pjf pjfVar = (pjf) lkfVar;
            Parcel X = pjfVar.X();
            X.writeString(packageName);
            X.writeString(str);
            int i = njf.a;
            X.writeStrongBinder(esfVar);
            try {
                pjfVar.b.transact(1, X, null, 1);
                X.recycle();
                return "billingOverrideService.getBillingOverride";
            } catch (Throwable th) {
                X.recycle();
                throw th;
            }
        } catch (Exception e) {
            usfVar.E(95, 28, auf.p);
            grf.i("BillingClientTesting", "An error occurred while retrieving billing override.", e);
            lhhVar.a(0);
            return "billingOverrideService.getBillingOverride";
        }
    }
}
