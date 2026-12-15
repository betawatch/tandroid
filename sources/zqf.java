// default package

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import com.android.billingclient.api.Purchase;
import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class zqf extends BroadcastReceiver {
    public boolean a;
    public final boolean b;
    public final /* synthetic */ pj0 c;

    public zqf(pj0 pj0Var, boolean z) {
        this.c = pj0Var;
        this.b = z;
    }

    public final synchronized void a(Context context, IntentFilter intentFilter) {
        if (!this.a) {
            if (Build.VERSION.SDK_INT >= 33) {
                context.registerReceiver(this, intentFilter, true != this.b ? 4 : 2);
            } else {
                context.registerReceiver(this, intentFilter);
            }
            this.a = true;
        }
    }

    public final synchronized void b(Context context, IntentFilter intentFilter) {
        zqf zqfVar;
        try {
            try {
                if (this.a) {
                    return;
                }
                if (Build.VERSION.SDK_INT >= 33) {
                    zqfVar = this;
                    context.registerReceiver(zqfVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null, true != this.b ? 4 : 2);
                } else {
                    zqfVar = this;
                    context.registerReceiver(zqfVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null);
                }
                zqfVar.a = true;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public final void c(Bundle bundle, qj0 qj0Var, int i, vze vzeVar, long j, boolean z) {
        gde b;
        try {
            byte[] byteArray = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            pj0 pj0Var = this.c;
            if (byteArray == null) {
                ((sgc) pj0Var.d).D(syd.b(23, i, qj0Var, null, vzeVar), j, z);
                return;
            }
            sgc sgcVar = (sgc) pj0Var.d;
            byte[] byteArray2 = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            int i2 = gde.a;
            synchronized (gde.class) {
                try {
                    int i3 = gde.a;
                    bqe bqeVar = bqe.c;
                    b = jfe.b();
                    int i4 = gde.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            sgcVar.D(xwe.n(byteArray2, b), j, z);
        } catch (Throwable unused) {
            qwd.h("BillingBroadcastManager", "Failed parsing Api failure.");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0227  */
    @Override // android.content.BroadcastReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onReceive(Context context, Intent intent) {
        vze vzeVar;
        qj0 e;
        long j;
        ArrayList arrayList;
        qj0 qj0Var;
        int intValue;
        String action = intent.getAction();
        int hashCode = action.hashCode();
        vze vzeVar2 = vze.d;
        vze vzeVar3 = vze.c;
        vze vzeVar4 = vze.e;
        if (hashCode == -1484087650) {
            if (action.equals("com.android.vending.billing.PURCHASES_UPDATED")) {
                vzeVar = vzeVar3;
            }
            vzeVar = vze.b;
        } else if (hashCode != -337612916) {
            if (hashCode == 345207161 && action.equals("com.android.vending.billing.ALTERNATIVE_BILLING")) {
                vzeVar = vzeVar4;
            }
            vzeVar = vze.b;
        } else {
            if (action.equals("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED")) {
                vzeVar = vzeVar2;
            }
            vzeVar = vze.b;
        }
        int i = (vzeVar.equals(vzeVar2) || vzeVar.equals(vzeVar4)) ? 2 : vzeVar.equals(vzeVar3) ? 32 : 1;
        Bundle extras = intent.getExtras();
        pj0 pj0Var = this.c;
        if (extras == null) {
            qwd.h("BillingBroadcastManager", "Bundle is null.");
            sgc sgcVar = (sgc) pj0Var.d;
            qj0 qj0Var2 = kzd.f;
            sgcVar.B(syd.b(11, i, qj0Var2, null, vzeVar));
            mj0 mj0Var = (mj0) pj0Var.c;
            if (mj0Var != null) {
                mj0Var.m(qj0Var2, null, null);
                return;
            }
            return;
        }
        if (i == 2) {
            int i2 = qwd.a;
            h1 a = qj0.a();
            a.a = qwd.a("BillingBroadcastManager", intent.getExtras());
            Bundle extras2 = intent.getExtras();
            if (extras2 == null) {
                qwd.h("BillingBroadcastManager", "Unexpected null bundle received!");
            } else {
                Object obj = extras2.get("SUB_RESPONSE_CODE");
                if (obj == null) {
                    qwd.g("BillingBroadcastManager", "getLaunchBillingFlowSubResponseCodeFromBundle() got null response code, assuming OK");
                } else if (obj instanceof Integer) {
                    intValue = ((Integer) obj).intValue();
                    a.b = intValue;
                    a.c = qwd.f("BillingBroadcastManager", intent.getExtras());
                    e = a.a();
                } else {
                    qwd.h("BillingBroadcastManager", "Unexpected type for bundle sub response code: ".concat(obj.getClass().getName()));
                }
            }
            intValue = 0;
            a.b = intValue;
            a.c = qwd.f("BillingBroadcastManager", intent.getExtras());
            e = a.a();
        } else {
            e = qwd.e("BillingBroadcastManager", intent);
        }
        long j2 = extras.getLong("billingClientTransactionId", 0L);
        boolean z = extras.getBoolean("wasServiceAutoReconnected", false);
        if (!vzeVar.equals(vzeVar3) && !vzeVar.equals(vzeVar2)) {
            if (vzeVar.equals(vzeVar4)) {
                if (e.a != 0) {
                    c(extras, e, i, vzeVar, j2, z);
                    mj0 mj0Var2 = (mj0) pj0Var.c;
                    mud mudVar = yud.b;
                    mj0Var2.m(e, gxd.e, null);
                    return;
                }
                pj0Var.getClass();
                qwd.h("BillingBroadcastManager", "AlternativeBillingListener and UserChoiceBillingListener is null.");
                sgc sgcVar2 = (sgc) pj0Var.d;
                qj0 qj0Var3 = kzd.f;
                sgcVar2.D(syd.b(77, i, qj0Var3, null, vzeVar), j2, z);
                mj0 mj0Var3 = (mj0) pj0Var.c;
                mud mudVar2 = yud.b;
                mj0Var3.m(qj0Var3, gxd.e, null);
                return;
            }
            return;
        }
        ArrayList<String> stringArrayList = extras.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
        ArrayList<String> stringArrayList2 = extras.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
        ArrayList arrayList2 = new ArrayList();
        if (stringArrayList == null || stringArrayList2 == null) {
            j = 0;
            Purchase j3 = qwd.j(extras.getString("INAPP_PURCHASE_DATA"), extras.getString("INAPP_DATA_SIGNATURE"));
            if (j3 == null) {
                qwd.g("BillingHelper", "Couldn't find single purchase data as well.");
                arrayList = null;
                if (e.a != 0) {
                    sgc sgcVar3 = (sgc) pj0Var.d;
                    xxe c = syd.c(i, vzeVar);
                    sgcVar3.getClass();
                    try {
                        fxe fxeVar = (fxe) c.g();
                        x2f x2fVar = (x2f) c.n().g();
                        x2fVar.b();
                        x3f.n((x3f) x2fVar.b, z);
                        fxeVar.b();
                        xxe.p((xxe) fxeVar.b, (x3f) x2fVar.a());
                        xxe xxeVar = (xxe) fxeVar.a();
                        d1f d1fVar = (d1f) sgcVar3.b;
                        if (j2 != j) {
                            s0f s0fVar = (s0f) d1fVar.g();
                            s0fVar.b();
                            d1f.r((d1f) s0fVar.b, j2);
                            d1fVar = (d1f) s0fVar.a();
                        }
                        sgcVar3.K(xxeVar, d1fVar);
                    } catch (Throwable th) {
                        qwd.i("BillingLogger", "Unable to log.", th);
                    }
                    qj0Var = e;
                } else {
                    qj0Var = e;
                    c(extras, qj0Var, i, vzeVar, j2, z);
                }
                ((mj0) pj0Var.c).m(qj0Var, arrayList, null);
            }
            arrayList2.add(j3);
        } else {
            j = 0;
            qwd.g("BillingHelper", "Found purchase list of " + stringArrayList.size() + " items");
            for (int i3 = 0; i3 < stringArrayList.size() && i3 < stringArrayList2.size(); i3++) {
                Purchase j4 = qwd.j(stringArrayList.get(i3), stringArrayList2.get(i3));
                if (j4 != null) {
                    arrayList2.add(j4);
                }
            }
        }
        arrayList = arrayList2;
        if (e.a != 0) {
        }
        ((mj0) pj0Var.c).m(qj0Var, arrayList, null);
    }
}
