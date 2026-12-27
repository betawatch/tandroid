// default package

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import com.android.billingclient.api.Purchase;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class zmh extends BroadcastReceiver {
    public boolean a;
    public final boolean b;
    public final /* synthetic */ xk0 c;

    public zmh(xk0 xk0Var, boolean z) {
        this.c = xk0Var;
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
        zmh zmhVar;
        try {
            try {
                if (this.a) {
                    return;
                }
                if (Build.VERSION.SDK_INT >= 33) {
                    zmhVar = this;
                    context.registerReceiver(zmhVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null, true != this.b ? 4 : 2);
                } else {
                    zmhVar = this;
                    context.registerReceiver(zmhVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null);
                }
                zmhVar.a = true;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public final void c(Bundle bundle, yk0 yk0Var, int i, xvg xvgVar, long j, boolean z) {
        j9g b;
        try {
            byte[] byteArray = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            xk0 xk0Var = this.c;
            if (byteArray == null) {
                ((l8b) xk0Var.d).K(xuf.b(23, i, yk0Var, null, xvgVar), j, z);
                return;
            }
            l8b l8bVar = (l8b) xk0Var.d;
            byte[] byteArray2 = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            int i2 = j9g.a;
            synchronized (j9g.class) {
                try {
                    int i3 = j9g.a;
                    dmg dmgVar = dmg.c;
                    b = mbg.b();
                    int i4 = j9g.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            l8bVar.K(zsg.n(byteArray2, b), j, z);
        } catch (Throwable unused) {
            vsf.h("BillingBroadcastManager", "Failed parsing Api failure.");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0227  */
    @Override // android.content.BroadcastReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onReceive(Context context, Intent intent) {
        xvg xvgVar;
        yk0 e;
        long j;
        ArrayList arrayList;
        yk0 yk0Var;
        int intValue;
        String action = intent.getAction();
        int hashCode = action.hashCode();
        xvg xvgVar2 = xvg.d;
        xvg xvgVar3 = xvg.c;
        xvg xvgVar4 = xvg.e;
        if (hashCode == -1484087650) {
            if (action.equals("com.android.vending.billing.PURCHASES_UPDATED")) {
                xvgVar = xvgVar3;
            }
            xvgVar = xvg.b;
        } else if (hashCode != -337612916) {
            if (hashCode == 345207161 && action.equals("com.android.vending.billing.ALTERNATIVE_BILLING")) {
                xvgVar = xvgVar4;
            }
            xvgVar = xvg.b;
        } else {
            if (action.equals("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED")) {
                xvgVar = xvgVar2;
            }
            xvgVar = xvg.b;
        }
        int i = (xvgVar.equals(xvgVar2) || xvgVar.equals(xvgVar4)) ? 2 : xvgVar.equals(xvgVar3) ? 32 : 1;
        Bundle extras = intent.getExtras();
        xk0 xk0Var = this.c;
        if (extras == null) {
            vsf.h("BillingBroadcastManager", "Bundle is null.");
            l8b l8bVar = (l8b) xk0Var.d;
            yk0 yk0Var2 = pvf.f;
            l8bVar.I(xuf.b(11, i, yk0Var2, null, xvgVar));
            vk0 vk0Var = (vk0) xk0Var.c;
            if (vk0Var != null) {
                vk0Var.m(yk0Var2, null, null);
                return;
            }
            return;
        }
        if (i == 2) {
            int i2 = vsf.a;
            g1 a = yk0.a();
            a.a = vsf.a("BillingBroadcastManager", intent.getExtras());
            Bundle extras2 = intent.getExtras();
            if (extras2 == null) {
                vsf.h("BillingBroadcastManager", "Unexpected null bundle received!");
            } else {
                Object obj = extras2.get("SUB_RESPONSE_CODE");
                if (obj == null) {
                    vsf.g("BillingBroadcastManager", "getLaunchBillingFlowSubResponseCodeFromBundle() got null response code, assuming OK");
                } else if (obj instanceof Integer) {
                    intValue = ((Integer) obj).intValue();
                    a.b = intValue;
                    a.c = vsf.f("BillingBroadcastManager", intent.getExtras());
                    e = a.a();
                } else {
                    vsf.h("BillingBroadcastManager", "Unexpected type for bundle sub response code: ".concat(obj.getClass().getName()));
                }
            }
            intValue = 0;
            a.b = intValue;
            a.c = vsf.f("BillingBroadcastManager", intent.getExtras());
            e = a.a();
        } else {
            e = vsf.e("BillingBroadcastManager", intent);
        }
        long j2 = extras.getLong("billingClientTransactionId", 0L);
        boolean z = extras.getBoolean("wasServiceAutoReconnected", false);
        if (!xvgVar.equals(xvgVar3) && !xvgVar.equals(xvgVar2)) {
            if (xvgVar.equals(xvgVar4)) {
                if (e.a != 0) {
                    c(extras, e, i, xvgVar, j2, z);
                    vk0 vk0Var2 = (vk0) xk0Var.c;
                    qqf qqfVar = crf.b;
                    vk0Var2.m(e, ltf.e, null);
                    return;
                }
                xk0Var.getClass();
                vsf.h("BillingBroadcastManager", "AlternativeBillingListener and UserChoiceBillingListener is null.");
                l8b l8bVar2 = (l8b) xk0Var.d;
                yk0 yk0Var3 = pvf.f;
                l8bVar2.K(xuf.b(77, i, yk0Var3, null, xvgVar), j2, z);
                vk0 vk0Var3 = (vk0) xk0Var.c;
                qqf qqfVar2 = crf.b;
                vk0Var3.m(yk0Var3, ltf.e, null);
                return;
            }
            return;
        }
        ArrayList<String> stringArrayList = extras.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
        ArrayList<String> stringArrayList2 = extras.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
        ArrayList arrayList2 = new ArrayList();
        if (stringArrayList == null || stringArrayList2 == null) {
            j = 0;
            Purchase j3 = vsf.j(extras.getString("INAPP_PURCHASE_DATA"), extras.getString("INAPP_DATA_SIGNATURE"));
            if (j3 == null) {
                vsf.g("BillingHelper", "Couldn't find single purchase data as well.");
                arrayList = null;
                if (e.a != 0) {
                    l8b l8bVar3 = (l8b) xk0Var.d;
                    ztg c = xuf.c(i, xvgVar);
                    l8bVar3.getClass();
                    try {
                        htg htgVar = (htg) c.g();
                        zyg zygVar = (zyg) c.n().g();
                        zygVar.b();
                        zzg.n((zzg) zygVar.b, z);
                        htgVar.b();
                        ztg.p((ztg) htgVar.b, (zzg) zygVar.a());
                        ztg ztgVar = (ztg) htgVar.a();
                        fxg fxgVar = (fxg) l8bVar3.b;
                        if (j2 != j) {
                            uwg uwgVar = (uwg) fxgVar.g();
                            uwgVar.b();
                            fxg.r((fxg) uwgVar.b, j2);
                            fxgVar = (fxg) uwgVar.a();
                        }
                        l8bVar3.R(ztgVar, fxgVar);
                    } catch (Throwable th) {
                        vsf.i("BillingLogger", "Unable to log.", th);
                    }
                    yk0Var = e;
                } else {
                    yk0Var = e;
                    c(extras, yk0Var, i, xvgVar, j2, z);
                }
                ((vk0) xk0Var.c).m(yk0Var, arrayList, null);
            }
            arrayList2.add(j3);
        } else {
            j = 0;
            vsf.g("BillingHelper", "Found purchase list of " + stringArrayList.size() + " items");
            for (int i3 = 0; i3 < stringArrayList.size() && i3 < stringArrayList2.size(); i3++) {
                Purchase j4 = vsf.j(stringArrayList.get(i3), stringArrayList2.get(i3));
                if (j4 != null) {
                    arrayList2.add(j4);
                }
            }
        }
        arrayList = arrayList2;
        if (e.a != 0) {
        }
        ((vk0) xk0Var.c).m(yk0Var, arrayList, null);
    }
}
