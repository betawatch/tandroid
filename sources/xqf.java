// default package

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import com.android.billingclient.api.Purchase;
import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class xqf extends BroadcastReceiver {
    public boolean a;
    public final boolean b;
    public final /* synthetic */ pj0 c;

    public xqf(pj0 pj0Var, boolean z) {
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
        xqf xqfVar;
        try {
            try {
                if (this.a) {
                    return;
                }
                if (Build.VERSION.SDK_INT >= 33) {
                    xqfVar = this;
                    context.registerReceiver(xqfVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null, true != this.b ? 4 : 2);
                } else {
                    xqfVar = this;
                    context.registerReceiver(xqfVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null);
                }
                xqfVar.a = true;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public final void c(Bundle bundle, qj0 qj0Var, int i, tze tzeVar, long j, boolean z) {
        ede b;
        try {
            byte[] byteArray = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            pj0 pj0Var = this.c;
            if (byteArray == null) {
                ((qgc) pj0Var.d).D(qyd.b(23, i, qj0Var, null, tzeVar), j, z);
                return;
            }
            qgc qgcVar = (qgc) pj0Var.d;
            byte[] byteArray2 = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            int i2 = ede.a;
            synchronized (ede.class) {
                try {
                    int i3 = ede.a;
                    zpe zpeVar = zpe.c;
                    b = hfe.b();
                    int i4 = ede.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            qgcVar.D(vwe.n(byteArray2, b), j, z);
        } catch (Throwable unused) {
            owd.h("BillingBroadcastManager", "Failed parsing Api failure.");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0227  */
    @Override // android.content.BroadcastReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onReceive(Context context, Intent intent) {
        tze tzeVar;
        qj0 e;
        long j;
        ArrayList arrayList;
        qj0 qj0Var;
        int intValue;
        String action = intent.getAction();
        int hashCode = action.hashCode();
        tze tzeVar2 = tze.d;
        tze tzeVar3 = tze.c;
        tze tzeVar4 = tze.e;
        if (hashCode == -1484087650) {
            if (action.equals("com.android.vending.billing.PURCHASES_UPDATED")) {
                tzeVar = tzeVar3;
            }
            tzeVar = tze.b;
        } else if (hashCode != -337612916) {
            if (hashCode == 345207161 && action.equals("com.android.vending.billing.ALTERNATIVE_BILLING")) {
                tzeVar = tzeVar4;
            }
            tzeVar = tze.b;
        } else {
            if (action.equals("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED")) {
                tzeVar = tzeVar2;
            }
            tzeVar = tze.b;
        }
        int i = (tzeVar.equals(tzeVar2) || tzeVar.equals(tzeVar4)) ? 2 : tzeVar.equals(tzeVar3) ? 32 : 1;
        Bundle extras = intent.getExtras();
        pj0 pj0Var = this.c;
        if (extras == null) {
            owd.h("BillingBroadcastManager", "Bundle is null.");
            qgc qgcVar = (qgc) pj0Var.d;
            qj0 qj0Var2 = izd.f;
            qgcVar.B(qyd.b(11, i, qj0Var2, null, tzeVar));
            mj0 mj0Var = (mj0) pj0Var.c;
            if (mj0Var != null) {
                mj0Var.m(qj0Var2, null, null);
                return;
            }
            return;
        }
        if (i == 2) {
            int i2 = owd.a;
            h1 a = qj0.a();
            a.a = owd.a("BillingBroadcastManager", intent.getExtras());
            Bundle extras2 = intent.getExtras();
            if (extras2 == null) {
                owd.h("BillingBroadcastManager", "Unexpected null bundle received!");
            } else {
                Object obj = extras2.get("SUB_RESPONSE_CODE");
                if (obj == null) {
                    owd.g("BillingBroadcastManager", "getLaunchBillingFlowSubResponseCodeFromBundle() got null response code, assuming OK");
                } else if (obj instanceof Integer) {
                    intValue = ((Integer) obj).intValue();
                    a.b = intValue;
                    a.c = owd.f("BillingBroadcastManager", intent.getExtras());
                    e = a.a();
                } else {
                    owd.h("BillingBroadcastManager", "Unexpected type for bundle sub response code: ".concat(obj.getClass().getName()));
                }
            }
            intValue = 0;
            a.b = intValue;
            a.c = owd.f("BillingBroadcastManager", intent.getExtras());
            e = a.a();
        } else {
            e = owd.e("BillingBroadcastManager", intent);
        }
        long j2 = extras.getLong("billingClientTransactionId", 0L);
        boolean z = extras.getBoolean("wasServiceAutoReconnected", false);
        if (!tzeVar.equals(tzeVar3) && !tzeVar.equals(tzeVar2)) {
            if (tzeVar.equals(tzeVar4)) {
                if (e.a != 0) {
                    c(extras, e, i, tzeVar, j2, z);
                    mj0 mj0Var2 = (mj0) pj0Var.c;
                    kud kudVar = wud.b;
                    mj0Var2.m(e, exd.e, null);
                    return;
                }
                pj0Var.getClass();
                owd.h("BillingBroadcastManager", "AlternativeBillingListener and UserChoiceBillingListener is null.");
                qgc qgcVar2 = (qgc) pj0Var.d;
                qj0 qj0Var3 = izd.f;
                qgcVar2.D(qyd.b(77, i, qj0Var3, null, tzeVar), j2, z);
                mj0 mj0Var3 = (mj0) pj0Var.c;
                kud kudVar2 = wud.b;
                mj0Var3.m(qj0Var3, exd.e, null);
                return;
            }
            return;
        }
        ArrayList<String> stringArrayList = extras.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
        ArrayList<String> stringArrayList2 = extras.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
        ArrayList arrayList2 = new ArrayList();
        if (stringArrayList == null || stringArrayList2 == null) {
            j = 0;
            Purchase j3 = owd.j(extras.getString("INAPP_PURCHASE_DATA"), extras.getString("INAPP_DATA_SIGNATURE"));
            if (j3 == null) {
                owd.g("BillingHelper", "Couldn't find single purchase data as well.");
                arrayList = null;
                if (e.a != 0) {
                    qgc qgcVar3 = (qgc) pj0Var.d;
                    vxe c = qyd.c(i, tzeVar);
                    qgcVar3.getClass();
                    try {
                        dxe dxeVar = (dxe) c.g();
                        v2f v2fVar = (v2f) c.n().g();
                        v2fVar.b();
                        v3f.n((v3f) v2fVar.b, z);
                        dxeVar.b();
                        vxe.p((vxe) dxeVar.b, (v3f) v2fVar.a());
                        vxe vxeVar = (vxe) dxeVar.a();
                        b1f b1fVar = (b1f) qgcVar3.b;
                        if (j2 != j) {
                            q0f q0fVar = (q0f) b1fVar.g();
                            q0fVar.b();
                            b1f.r((b1f) q0fVar.b, j2);
                            b1fVar = (b1f) q0fVar.a();
                        }
                        qgcVar3.K(vxeVar, b1fVar);
                    } catch (Throwable th) {
                        owd.i("BillingLogger", "Unable to log.", th);
                    }
                    qj0Var = e;
                } else {
                    qj0Var = e;
                    c(extras, qj0Var, i, tzeVar, j2, z);
                }
                ((mj0) pj0Var.c).m(qj0Var, arrayList, null);
            }
            arrayList2.add(j3);
        } else {
            j = 0;
            owd.g("BillingHelper", "Found purchase list of " + stringArrayList.size() + " items");
            for (int i3 = 0; i3 < stringArrayList.size() && i3 < stringArrayList2.size(); i3++) {
                Purchase j4 = owd.j(stringArrayList.get(i3), stringArrayList2.get(i3));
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
