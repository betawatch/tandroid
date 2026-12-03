// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Parcel;
import android.text.TextUtils;
import com.android.billingclient.api.Purchase;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class yfd implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public yfd(si0 si0Var, q39 q39Var, String str) {
        this.a = (byte) 3;
        this.b = q39Var;
        this.c = str;
        Objects.requireNonNull(si0Var);
        this.d = si0Var;
    }

    private final Object a() {
        ojd ojdVar;
        int readInt;
        String str;
        si0 si0Var = (si0) this.b;
        jv2 jv2Var = (jv2) this.c;
        iv2 iv2Var = (iv2) this.d;
        if (!si0Var.n()) {
            ej0 ej0Var = zud.h;
            si0Var.y(2, 4, ej0Var);
            jv2Var.d(ej0Var);
            return null;
        }
        String str2 = iv2Var.a;
        try {
            gsd.g("BillingClient", "Consuming purchase with token: ".concat(str2));
            synchronized (si0Var.a) {
                ojdVar = si0Var.i;
            }
            if (ojdVar == null) {
                si0Var.g(jv2Var, str2, zud.h, ds7.r1, "Service has been reset to null.", null);
                return null;
            }
            boolean z = si0Var.n;
            Context context = si0Var.g;
            if (z) {
                String packageName = context.getPackageName();
                boolean z2 = si0Var.n;
                String str3 = si0Var.c;
                String str4 = si0Var.d;
                long longValue = si0Var.A.longValue();
                Bundle bundle = new Bundle();
                if (z2) {
                    gsd.b(bundle, str3, str4, longValue);
                }
                Bundle Z = ((djd) ojdVar).Z(packageName, str2, bundle);
                readInt = Z.getInt("RESPONSE_CODE");
                str = gsd.f("BillingClient", Z);
            } else {
                String packageName2 = context.getPackageName();
                djd djdVar = (djd) ojdVar;
                Parcel X = djdVar.X();
                X.writeInt(3);
                X.writeString(packageName2);
                X.writeString(str2);
                Parcel Y = djdVar.Y(X, 5);
                readInt = Y.readInt();
                Y.recycle();
                str = "";
            }
            ej0 a = zud.a(readInt, str);
            if (readInt == 0) {
                gsd.g("BillingClient", "Successfully consumed purchase.");
                jv2Var.d(a);
                return null;
            }
            si0Var.g(jv2Var, str2, a, 23, "Error consuming purchase with token. Response code: " + readInt, null);
            return null;
        } catch (DeadObjectException e) {
            si0Var.g(jv2Var, str2, zud.h, 29, "Error consuming purchase!", e);
            return null;
        } catch (Exception e2) {
            si0Var.g(jv2Var, str2, zud.f, 29, "Error consuming purchase!", e2);
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:98:0x00ab, code lost:
    
        r0 = r1.s(zud.h, ds7.r1, "Service has been reset to null.", r4);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object b() {
        wp wpVar;
        int i;
        ojd ojdVar;
        int i2;
        int i3;
        si0 si0Var = (si0) this.b;
        ah0 ah0Var = (ah0) this.c;
        u59 u59Var = (u59) this.d;
        Exception exc = null;
        if (!si0Var.n()) {
            ej0 ej0Var = zud.h;
            si0Var.y(2, 7, ej0Var);
            cqd cqdVar = oqd.b;
            ((zi0) ah0Var.b).f(ej0Var, wsd.e);
            return null;
        }
        if (!si0Var.r) {
            gsd.h("BillingClient", "Querying product details is not supported.");
            ej0 ej0Var2 = zud.m;
            si0Var.y(20, 7, ej0Var2);
            cqd cqdVar2 = oqd.b;
            ((zi0) ah0Var.b).f(ej0Var2, wsd.e);
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i4 = 0;
        String str = ((t59) ((oqd) u59Var.b).get(0)).b;
        oqd oqdVar = (oqd) u59Var.b;
        int size = oqdVar.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size) {
                wpVar = new wp(0, "", arrayList, arrayList2);
                break;
            }
            int i6 = i5 + 20;
            ArrayList arrayList3 = new ArrayList(oqdVar.subList(i5, i6 > size ? size : i6));
            ArrayList<String> arrayList4 = new ArrayList<>();
            int size2 = arrayList3.size();
            for (int i7 = i4; i7 < size2; i7++) {
                arrayList4.add(((t59) arrayList3.get(i7)).a);
            }
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("ITEM_ID_LIST", arrayList4);
            String str2 = si0Var.c;
            bundle.putString("playBillingLibraryVersion", str2);
            try {
                synchronized (si0Var.a) {
                    try {
                        ojdVar = si0Var.i;
                    } finally {
                        th = th;
                        i = 43;
                        while (true) {
                            try {
                            } catch (Throwable th) {
                                th = th;
                            }
                        }
                    }
                }
                if (ojdVar == null) {
                    break;
                }
                if (si0Var.s) {
                    si0Var.x.getClass();
                }
                si0Var.g.getPackageName();
                si0Var.g.getPackageName();
                si0Var.g.getPackageName();
                si0Var.g.getPackageName();
                i = 43;
                try {
                    Bundle e0 = ((djd) ojdVar).e0(true != si0Var.t ? 17 : 20, si0Var.g.getPackageName(), str, bundle, gsd.d(str2, si0Var.d, arrayList3, new zfd(), si0Var.A.longValue()));
                    if (e0 == null) {
                        wpVar = si0Var.s(zud.n, 44, "queryProductDetailsAsync got empty product details response.", null);
                        break;
                    }
                    if (e0.containsKey("DETAILS_LIST")) {
                        ArrayList<String> stringArrayList = e0.getStringArrayList("DETAILS_LIST");
                        if (stringArrayList == null) {
                            wpVar = si0Var.s(zud.n, 46, "queryProductDetailsAsync got null response list", null);
                            break;
                        }
                        ArrayList arrayList5 = new ArrayList();
                        int size3 = stringArrayList.size();
                        int i8 = 0;
                        while (i8 < size3) {
                            try {
                                fu8 fu8Var = new fu8(stringArrayList.get(i8));
                                gsd.g("BillingClient", "Got product details: ".concat(fu8Var.toString()));
                                arrayList5.add(fu8Var);
                                i8++;
                                oqdVar = oqdVar;
                            } catch (JSONException e) {
                                wpVar = si0Var.s(zud.a(6, "Error trying to decode SkuDetails."), 47, "Got a JSON exception trying to decode ProductDetails. \n Exception: ", e);
                            }
                        }
                        oqd oqdVar2 = oqdVar;
                        ArrayList<String> stringArrayList2 = e0.getStringArrayList("UNFETCHED_PRODUCT_LIST");
                        try {
                            ArrayList arrayList6 = new ArrayList();
                            if (stringArrayList2 != null) {
                                int size4 = stringArrayList2.size();
                                int i9 = 0;
                                while (i9 < size4) {
                                    String str3 = stringArrayList2.get(i9);
                                    i9++;
                                    dfc dfcVar = new dfc(str3);
                                    gsd.g("BillingClient", "Got unfetchedProduct: ".concat(dfcVar.toString()));
                                    arrayList6.add(dfcVar);
                                }
                            } else {
                                int size5 = arrayList3.size();
                                int i10 = 0;
                                while (i10 < size5) {
                                    Object obj = arrayList3.get(i10);
                                    i10++;
                                    t59 t59Var = (t59) obj;
                                    int size6 = arrayList5.size();
                                    int i11 = 0;
                                    while (true) {
                                        if (i11 >= size6) {
                                            i2 = size5;
                                            i3 = size;
                                            arrayList6.add(new dfc(new JSONObject().put("productId", t59Var.a).put(TeXSymbolParser.TYPE_ATTR, t59Var.b).put("statusCode", 0).toString()));
                                            break;
                                        }
                                        Object obj2 = arrayList5.get(i11);
                                        i11++;
                                        fu8 fu8Var2 = (fu8) obj2;
                                        i2 = size5;
                                        i3 = size;
                                        if (!t59Var.a.equals(fu8Var2.c) || !t59Var.b.equals(fu8Var2.d)) {
                                            size5 = i2;
                                            size = i3;
                                        }
                                    }
                                    size5 = i2;
                                    size = i3;
                                }
                            }
                            arrayList.addAll(arrayList5);
                            arrayList2.addAll(arrayList6);
                            i5 = i6;
                            oqdVar = oqdVar2;
                            size = size;
                            exc = null;
                            i4 = 0;
                        } catch (JSONException e2) {
                            wpVar = si0Var.s(zud.a(6, "Error trying to decode SkuDetails."), 47, "Got a JSON exception trying to decode UnfetchedProduct. \n Exception: ", e2);
                        }
                    } else {
                        int a = gsd.a("BillingClient", e0);
                        String f = gsd.f("BillingClient", e0);
                        wpVar = a != 0 ? si0Var.s(zud.a(a, f), 23, cn9.k(a, "getSkuDetails() failed for queryProductDetailsAsync. Response code: "), null) : si0Var.s(zud.a(6, f), 45, "getSkuDetails() returned a bundle with neither an error nor a product detail list for queryProductDetailsAsync.", null);
                    }
                } catch (DeadObjectException e3) {
                    e = e3;
                    wpVar = si0Var.s(zud.h, i, "queryProductDetailsAsync got a remote exception (try to reconnect).", e);
                    ((zi0) ah0Var.b).f(zud.a(wpVar.b, (String) wpVar.d), (ArrayList) wpVar.c);
                    return null;
                } catch (Exception e4) {
                    e = e4;
                    wpVar = si0Var.s(zud.f, i, "queryProductDetailsAsync got a remote exception (try to reconnect).", e);
                    ((zi0) ah0Var.b).f(zud.a(wpVar.b, (String) wpVar.d), (ArrayList) wpVar.c);
                    return null;
                }
            } catch (DeadObjectException e5) {
                e = e5;
                i = 43;
            } catch (Exception e6) {
                e = e6;
            }
        }
        ((zi0) ah0Var.b).f(zud.a(wpVar.b, (String) wpVar.d), (ArrayList) wpVar.c);
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:93:0x0088, code lost:
    
        r0 = r2.x(zud.h, ds7.r1, "Service has been reset to null", r3);
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0168 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object c() {
        Exception exc;
        pib x;
        ArrayList arrayList;
        ojd ojdVar;
        Bundle d0;
        ej0 a;
        int i;
        si0 si0Var = (si0) this.d;
        Exception exc2 = null;
        int i2 = 9;
        if (!si0Var.n()) {
            ej0 ej0Var = zud.h;
            si0Var.y(2, 9, ej0Var);
            q39 q39Var = (q39) this.b;
            cqd cqdVar = oqd.b;
            q39Var.a(ej0Var, wsd.e);
            return null;
        }
        String str = (String) this.c;
        if (TextUtils.isEmpty(str)) {
            gsd.h("BillingClient", "Please provide a valid product type.");
            ej0 ej0Var2 = zud.d;
            si0Var.y(50, 9, ej0Var2);
            q39 q39Var2 = (q39) this.b;
            cqd cqdVar2 = oqd.b;
            q39Var2.a(ej0Var2, wsd.e);
            return null;
        }
        gsd.g("BillingClient", "Querying owned items, item type: ".concat(str));
        ArrayList arrayList2 = new ArrayList();
        boolean z = si0Var.n;
        si0Var.x.getClass();
        si0Var.x.getClass();
        long longValue = si0Var.A.longValue();
        Bundle bundle = new Bundle();
        gsd.b(bundle, si0Var.c, si0Var.d, longValue);
        int i3 = 1;
        if (z) {
            bundle.putBoolean("enablePendingPurchases", true);
        }
        String str2 = null;
        while (true) {
            try {
                synchronized (si0Var.a) {
                    try {
                        ojdVar = si0Var.i;
                    } catch (Throwable th) {
                        th = th;
                        exc = exc2;
                        while (true) {
                            try {
                                try {
                                    throw th;
                                } catch (DeadObjectException e) {
                                    e = e;
                                    x = si0Var.x(zud.h, 52, "Got exception trying to get purchases try to reconnect", e);
                                    arrayList = (ArrayList) x.b;
                                    q39 q39Var3 = (q39) this.b;
                                    ej0 ej0Var3 = (ej0) x.c;
                                    if (arrayList != null) {
                                    }
                                    return exc;
                                } catch (Exception e2) {
                                    e = e2;
                                    x = si0Var.x(zud.f, 52, "Got exception trying to get purchases try to reconnect", e);
                                    arrayList = (ArrayList) x.b;
                                    q39 q39Var32 = (q39) this.b;
                                    ej0 ej0Var32 = (ej0) x.c;
                                    if (arrayList != null) {
                                    }
                                    return exc;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        }
                    }
                }
                if (ojdVar == null) {
                    break;
                }
                if (si0Var.n) {
                    d0 = ((djd) ojdVar).d0(si0Var.w ? 26 : si0Var.v ? 24 : si0Var.s ? 19 : i2, si0Var.g.getPackageName(), str, str2, bundle);
                } else {
                    d0 = ((djd) ojdVar).c0(si0Var.g.getPackageName(), str, str2);
                }
                ej0 ej0Var4 = zud.f;
                if (d0 == null) {
                    gsd.h("BillingClient", "getPurchase() got null owned items list");
                    i = 54;
                } else {
                    int a2 = gsd.a("BillingClient", d0);
                    String f = gsd.f("BillingClient", d0);
                    h1 a3 = ej0.a();
                    a3.a = a2;
                    a3.c = f;
                    a = a3.a();
                    if (a2 != 0) {
                        gsd.h("BillingClient", "getPurchase() failed. Response code: " + a2);
                        i = 23;
                    } else if (d0.containsKey("INAPP_PURCHASE_ITEM_LIST") && d0.containsKey("INAPP_PURCHASE_DATA_LIST") && d0.containsKey("INAPP_DATA_SIGNATURE_LIST")) {
                        ArrayList<String> stringArrayList = d0.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                        ArrayList<String> stringArrayList2 = d0.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                        ArrayList<String> stringArrayList3 = d0.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
                        if (stringArrayList == null) {
                            gsd.h("BillingClient", "Bundle returned from getPurchase() contains null SKUs list.");
                            i = 56;
                        } else if (stringArrayList2 == null) {
                            gsd.h("BillingClient", "Bundle returned from getPurchase() contains null purchases list.");
                            i = 57;
                        } else if (stringArrayList3 == null) {
                            gsd.h("BillingClient", "Bundle returned from getPurchase() contains null signatures list.");
                            i = 58;
                        } else {
                            a = zud.g;
                            i = i3;
                        }
                    } else {
                        gsd.h("BillingClient", "Bundle returned from getPurchase() doesn't contain required fields.");
                        i = 55;
                    }
                    if (a == zud.g) {
                        x = si0Var.x(a, i, "Purchase bundle invalid", exc2);
                        break;
                    }
                    ArrayList<String> stringArrayList4 = d0.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                    ArrayList<String> stringArrayList5 = d0.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                    ArrayList<String> stringArrayList6 = d0.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
                    int i4 = 0;
                    exc = exc2;
                    boolean z2 = false;
                    while (i4 < stringArrayList5.size()) {
                        String str3 = stringArrayList5.get(i4);
                        String str4 = stringArrayList6.get(i4);
                        ArrayList<String> arrayList3 = stringArrayList4;
                        gsd.g("BillingClient", "Sku is owned: ".concat(String.valueOf(stringArrayList4.get(i4))));
                        try {
                            Purchase purchase = new Purchase(str3, str4);
                            if (TextUtils.isEmpty(purchase.b())) {
                                gsd.h("BillingClient", "BUG: empty/null token!");
                                z2 = true;
                            }
                            arrayList2.add(purchase);
                            i4++;
                            stringArrayList4 = arrayList3;
                        } catch (JSONException e3) {
                            x = si0Var.x(zud.f, 51, "Got an exception trying to decode the purchase!", e3);
                        }
                    }
                    if (z2) {
                        i2 = 9;
                        si0Var.y(26, 9, ej0Var4);
                    } else {
                        i2 = 9;
                    }
                    str2 = d0.getString("INAPP_CONTINUATION_TOKEN");
                    gsd.g("BillingClient", "Continuation token: ".concat(String.valueOf(str2)));
                    if (TextUtils.isEmpty(str2)) {
                        x = new pib(zud.g, arrayList2, (byte) 18);
                        break;
                    }
                    exc2 = exc;
                    i3 = 1;
                }
                a = ej0Var4;
                if (a == zud.g) {
                }
            } catch (DeadObjectException e4) {
                e = e4;
                exc = exc2;
            } catch (Exception e5) {
                e = e5;
                exc = exc2;
            }
        }
        exc = exc2;
        arrayList = (ArrayList) x.b;
        q39 q39Var322 = (q39) this.b;
        ej0 ej0Var322 = (ej0) x.c;
        if (arrayList != null) {
            q39Var322.a(ej0Var322, arrayList);
        } else {
            cqd cqdVar3 = oqd.b;
            q39Var322.a(ej0Var322, wsd.e);
        }
        return exc;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Bundle c;
        ojd ojdVar;
        switch (this.a) {
            case 0:
                return Boolean.valueOf(((SharedPreferences) this.b).getBoolean((String) this.c, ((Boolean) this.d).booleanValue()));
            case 1:
                return a();
            case 2:
                return b();
            case 3:
                return c();
            case 4:
                return Integer.valueOf(((SharedPreferences) this.b).getInt((String) this.c, ((Integer) this.d).intValue()));
            case 5:
                return Long.valueOf(((SharedPreferences) this.b).getLong((String) this.c, ((Long) this.d).longValue()));
            case 6:
                return ((SharedPreferences) this.b).getString((String) this.c, (String) this.d);
            default:
                si0 si0Var = (si0) this.b;
                String str = (String) this.c;
                String str2 = (String) this.d;
                try {
                    synchronized (si0Var.a) {
                        ojdVar = si0Var.i;
                    }
                    if (ojdVar == null) {
                        return gsd.c(zud.h, ds7.r1);
                    }
                    return ((djd) ojdVar).a0(si0Var.g.getPackageName(), str, str2);
                } catch (DeadObjectException e) {
                    ej0 ej0Var = zud.h;
                    String a = hud.a(e);
                    c = gsd.c(ej0Var, 5);
                    if (a != null) {
                        c.putString("ADDITIONAL_LOG_DETAILS", a);
                    }
                    return c;
                } catch (Exception e2) {
                    ej0 ej0Var2 = zud.f;
                    String a2 = hud.a(e2);
                    c = gsd.c(ej0Var2, 5);
                    if (a2 != null) {
                        c.putString("ADDITIONAL_LOG_DETAILS", a2);
                    }
                    return c;
                }
        }
    }

    public /* synthetic */ yfd(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
