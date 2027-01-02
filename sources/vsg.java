// default package

import android.os.Parcel;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class vsg {
    public byte a;
    public Object b;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ vsg(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public final String a(iki ikiVar) {
        tvg tvgVar = (tvg) this.b;
        byte b = this.a;
        try {
            if (tvgVar.E == null) {
                throw null;
            }
            mng mngVar = tvgVar.E;
            String packageName = tvgVar.C.getPackageName();
            String str = b != 2 ? b != 3 ? b != 4 ? b != 5 ? b != 6 ? "QUERY_PRODUCT_DETAILS_ASYNC" : "START_CONNECTION" : "IS_FEATURE_SUPPORTED" : "CONSUME_ASYNC" : "ACKNOWLEDGE_PURCHASE" : "LAUNCH_BILLING_FLOW";
            dvg dvgVar = new dvg(ikiVar);
            qmg qmgVar = (qmg) mngVar;
            Parcel X = qmgVar.X();
            X.writeString(packageName);
            X.writeString(str);
            int i = omg.a;
            X.writeStrongBinder(dvgVar);
            try {
                qmgVar.b.transact(1, X, null, 1);
                X.recycle();
                return "billingOverrideService.getBillingOverride";
            } catch (Throwable th) {
                X.recycle();
                throw th;
            }
        } catch (Exception e) {
            tvgVar.E(95, 28, xwg.p);
            fug.i("BillingClientTesting", "An error occurred while retrieving billing override.", e);
            ikiVar.a(0);
            return "billingOverrideService.getBillingOverride";
        }
    }
}
