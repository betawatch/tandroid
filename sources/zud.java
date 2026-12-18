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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class zud implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public zud(qj0 qj0Var, ge9 ge9Var, String str) {
        this.a = (byte) 3;
        this.b = ge9Var;
        this.c = str;
        Objects.requireNonNull(qj0Var);
        this.d = qj0Var;
    }

    private final Object a() {
        lyd lydVar;
        int readInt;
        String str;
        qj0 qj0Var = (qj0) this.b;
        jx2 jx2Var = (jx2) this.c;
        ix2 ix2Var = (ix2) this.d;
        if (!qj0Var.n()) {
            bk0 bk0Var = s9e.h;
            qj0Var.x(2, 4, bk0Var);
            jx2Var.d(bk0Var);
            return null;
        }
        String str2 = ix2Var.a;
        try {
            z6e.g("BillingClient", "Consuming purchase with token: ".concat(str2));
            synchronized (qj0Var.a) {
                lydVar = qj0Var.i;
            }
            if (lydVar == null) {
                qj0Var.g(jx2Var, str2, s9e.h, v18.r1, "Service has been reset to null.", null);
                return null;
            }
            boolean z = qj0Var.n;
            Context context = qj0Var.g;
            if (z) {
                String packageName = context.getPackageName();
                boolean z2 = qj0Var.n;
                String str3 = qj0Var.c;
                String str4 = qj0Var.d;
                long longValue = qj0Var.A.longValue();
                Bundle bundle = new Bundle();
                if (z2) {
                    z6e.b(bundle, str3, str4, longValue);
                }
                Bundle Z = ((ayd) lydVar).Z(packageName, str2, bundle);
                readInt = Z.getInt("RESPONSE_CODE");
                str = z6e.f("BillingClient", Z);
            } else {
                String packageName2 = context.getPackageName();
                ayd aydVar = (ayd) lydVar;
                Parcel X = aydVar.X();
                X.writeInt(3);
                X.writeString(packageName2);
                X.writeString(str2);
                Parcel Y = aydVar.Y(X, 5);
                readInt = Y.readInt();
                Y.recycle();
                str = "";
            }
            bk0 a = s9e.a(readInt, str);
            if (readInt == 0) {
                z6e.g("BillingClient", "Successfully consumed purchase.");
                jx2Var.d(a);
                return null;
            }
            qj0Var.g(jx2Var, str2, a, 23, "Error consuming purchase with token. Response code: " + readInt, null);
            return null;
        } catch (DeadObjectException e) {
            qj0Var.g(jx2Var, str2, s9e.h, 29, "Error consuming purchase!", e);
            return null;
        } catch (Exception e2) {
            qj0Var.g(jx2Var, str2, s9e.f, 29, "Error consuming purchase!", e2);
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:98:0x00ab, code lost:
    
        r0 = r1.s(s9e.h, v18.r1, "Service has been reset to null.", r4);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object b() {
        lq lqVar;
        int i;
        lyd lydVar;
        int i2;
        int i3;
        qj0 qj0Var = (qj0) this.b;
        xh0 xh0Var = (xh0) this.c;
        d99 d99Var = (d99) this.d;
        Exception exc = null;
        if (!qj0Var.n()) {
            bk0 bk0Var = s9e.h;
            qj0Var.x(2, 7, bk0Var);
            u4e u4eVar = g5e.b;
            ((xj0) xh0Var.b).b(bk0Var, p7e.e);
            return null;
        }
        if (!qj0Var.r) {
            z6e.h("BillingClient", "Querying product details is not supported.");
            bk0 bk0Var2 = s9e.m;
            qj0Var.x(20, 7, bk0Var2);
            u4e u4eVar2 = g5e.b;
            ((xj0) xh0Var.b).b(bk0Var2, p7e.e);
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i4 = 0;
        String str = ((lg9) ((g5e) d99Var.b).get(0)).b;
        g5e g5eVar = (g5e) d99Var.b;
        int size = g5eVar.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size) {
                lqVar = new lq(0, "", arrayList, arrayList2);
                break;
            }
            int i6 = i5 + 20;
            ArrayList arrayList3 = new ArrayList(g5eVar.subList(i5, i6 > size ? size : i6));
            ArrayList<String> arrayList4 = new ArrayList<>();
            int size2 = arrayList3.size();
            for (int i7 = i4; i7 < size2; i7++) {
                arrayList4.add(((lg9) arrayList3.get(i7)).a);
            }
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("ITEM_ID_LIST", arrayList4);
            String str2 = qj0Var.c;
            bundle.putString("playBillingLibraryVersion", str2);
            try {
                synchronized (qj0Var.a) {
                    try {
                        lydVar = qj0Var.i;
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
                if (lydVar == null) {
                    break;
                }
                if (qj0Var.s) {
                    qj0Var.x.getClass();
                }
                qj0Var.g.getPackageName();
                qj0Var.g.getPackageName();
                qj0Var.g.getPackageName();
                qj0Var.g.getPackageName();
                i = 43;
                try {
                    Bundle e0 = ((ayd) lydVar).e0(true != qj0Var.t ? 17 : 20, qj0Var.g.getPackageName(), str, bundle, z6e.d(str2, qj0Var.d, arrayList3, new avd(), qj0Var.A.longValue()));
                    if (e0 == null) {
                        lqVar = qj0Var.s(s9e.n, 44, "queryProductDetailsAsync got empty product details response.", null);
                        break;
                    }
                    if (e0.containsKey("DETAILS_LIST")) {
                        ArrayList<String> stringArrayList = e0.getStringArrayList("DETAILS_LIST");
                        if (stringArrayList == null) {
                            lqVar = qj0Var.s(s9e.n, 46, "queryProductDetailsAsync got null response list", null);
                            break;
                        }
                        ArrayList arrayList5 = new ArrayList();
                        int size3 = stringArrayList.size();
                        int i8 = 0;
                        while (i8 < size3) {
                            try {
                                n49 n49Var = new n49(stringArrayList.get(i8));
                                z6e.g("BillingClient", "Got product details: ".concat(n49Var.toString()));
                                arrayList5.add(n49Var);
                                i8++;
                                g5eVar = g5eVar;
                            } catch (JSONException e) {
                                lqVar = qj0Var.s(s9e.a(6, "Error trying to decode SkuDetails."), 47, "Got a JSON exception trying to decode ProductDetails. \n Exception: ", e);
                            }
                        }
                        g5e g5eVar2 = g5eVar;
                        ArrayList<String> stringArrayList2 = e0.getStringArrayList("UNFETCHED_PRODUCT_LIST");
                        try {
                            ArrayList arrayList6 = new ArrayList();
                            if (stringArrayList2 != null) {
                                int size4 = stringArrayList2.size();
                                int i9 = 0;
                                while (i9 < size4) {
                                    String str3 = stringArrayList2.get(i9);
                                    i9++;
                                    dsc dscVar = new dsc(str3);
                                    z6e.g("BillingClient", "Got unfetchedProduct: ".concat(dscVar.toString()));
                                    arrayList6.add(dscVar);
                                }
                            } else {
                                int size5 = arrayList3.size();
                                int i10 = 0;
                                while (i10 < size5) {
                                    Object obj = arrayList3.get(i10);
                                    i10++;
                                    lg9 lg9Var = (lg9) obj;
                                    int size6 = arrayList5.size();
                                    int i11 = 0;
                                    while (true) {
                                        if (i11 >= size6) {
                                            i2 = size5;
                                            i3 = size;
                                            arrayList6.add(new dsc(new JSONObject().put("productId", lg9Var.a).put(TeXSymbolParser.TYPE_ATTR, lg9Var.b).put("statusCode", 0).toString()));
                                            break;
                                        }
                                        Object obj2 = arrayList5.get(i11);
                                        i11++;
                                        n49 n49Var2 = (n49) obj2;
                                        i2 = size5;
                                        i3 = size;
                                        if (!lg9Var.a.equals(n49Var2.c) || !lg9Var.b.equals(n49Var2.d)) {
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
                            g5eVar = g5eVar2;
                            size = size;
                            exc = null;
                            i4 = 0;
                        } catch (JSONException e2) {
                            lqVar = qj0Var.s(s9e.a(6, "Error trying to decode SkuDetails."), 47, "Got a JSON exception trying to decode UnfetchedProduct. \n Exception: ", e2);
                        }
                    } else {
                        int a = z6e.a("BillingClient", e0);
                        String f = z6e.f("BillingClient", e0);
                        lqVar = a != 0 ? qj0Var.s(s9e.a(a, f), 23, le9.l(a, "getSkuDetails() failed for queryProductDetailsAsync. Response code: "), null) : qj0Var.s(s9e.a(6, f), 45, "getSkuDetails() returned a bundle with neither an error nor a product detail list for queryProductDetailsAsync.", null);
                    }
                } catch (DeadObjectException e3) {
                    e = e3;
                    lqVar = qj0Var.s(s9e.h, i, "queryProductDetailsAsync got a remote exception (try to reconnect).", e);
                    ((xj0) xh0Var.b).b(s9e.a(lqVar.b, (String) lqVar.d), (ArrayList) lqVar.c);
                    return null;
                } catch (Exception e4) {
                    e = e4;
                    lqVar = qj0Var.s(s9e.f, i, "queryProductDetailsAsync got a remote exception (try to reconnect).", e);
                    ((xj0) xh0Var.b).b(s9e.a(lqVar.b, (String) lqVar.d), (ArrayList) lqVar.c);
                    return null;
                }
            } catch (DeadObjectException e5) {
                e = e5;
                i = 43;
            } catch (Exception e6) {
                e = e6;
            }
        }
        ((xj0) xh0Var.b).b(s9e.a(lqVar.b, (String) lqVar.d), (ArrayList) lqVar.c);
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x0092, code lost:
    
        r17 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0088, code lost:
    
        r0 = r2.w(s9e.h, v18.r1, "Service has been reset to null", r3);
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0168 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object c() {
        Exception exc;
        iga w;
        ArrayList arrayList;
        lyd lydVar;
        bk0 a;
        int i;
        qj0 qj0Var = (qj0) this.d;
        Exception exc2 = null;
        int i2 = 9;
        if (!qj0Var.n()) {
            bk0 bk0Var = s9e.h;
            qj0Var.x(2, 9, bk0Var);
            ge9 ge9Var = (ge9) this.b;
            u4e u4eVar = g5e.b;
            ge9Var.a(bk0Var, p7e.e);
            return null;
        }
        String str = (String) this.c;
        if (TextUtils.isEmpty(str)) {
            z6e.h("BillingClient", "Please provide a valid product type.");
            bk0 bk0Var2 = s9e.d;
            qj0Var.x(50, 9, bk0Var2);
            ge9 ge9Var2 = (ge9) this.b;
            u4e u4eVar2 = g5e.b;
            ge9Var2.a(bk0Var2, p7e.e);
            return null;
        }
        z6e.g("BillingClient", "Querying owned items, item type: ".concat(str));
        ArrayList arrayList2 = new ArrayList();
        boolean z = qj0Var.n;
        qj0Var.x.getClass();
        qj0Var.x.getClass();
        long longValue = qj0Var.A.longValue();
        Bundle bundle = new Bundle();
        z6e.b(bundle, qj0Var.c, qj0Var.d, longValue);
        if (z) {
            bundle.putBoolean("enablePendingPurchases", true);
        }
        String str2 = null;
        while (true) {
            try {
                synchronized (qj0Var.a) {
                    try {
                        lydVar = qj0Var.i;
                    } catch (Throwable th) {
                        th = th;
                        exc = exc2;
                        while (true) {
                            try {
                                try {
                                    throw th;
                                } catch (DeadObjectException e) {
                                    e = e;
                                    w = qj0Var.w(s9e.h, 52, "Got exception trying to get purchases try to reconnect", e);
                                    arrayList = (ArrayList) w.b;
                                    ge9 ge9Var3 = (ge9) this.b;
                                    bk0 bk0Var3 = (bk0) w.c;
                                    if (arrayList != null) {
                                    }
                                    return exc;
                                } catch (Exception e2) {
                                    e = e2;
                                    w = qj0Var.w(s9e.f, 52, "Got exception trying to get purchases try to reconnect", e);
                                    arrayList = (ArrayList) w.b;
                                    ge9 ge9Var32 = (ge9) this.b;
                                    bk0 bk0Var32 = (bk0) w.c;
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
                if (lydVar == null) {
                    break;
                }
                Bundle d0 = qj0Var.n ? ((ayd) lydVar).d0(qj0Var.w ? 26 : qj0Var.v ? 24 : qj0Var.s ? 19 : i2, qj0Var.g.getPackageName(), str, str2, bundle) : ((ayd) lydVar).c0(qj0Var.g.getPackageName(), str, str2);
                bk0 bk0Var4 = s9e.f;
                if (d0 == null) {
                    z6e.h("BillingClient", "getPurchase() got null owned items list");
                    i = 54;
                } else {
                    int a2 = z6e.a("BillingClient", d0);
                    String f = z6e.f("BillingClient", d0);
                    g1 a3 = bk0.a();
                    a3.a = a2;
                    a3.c = f;
                    a = a3.a();
                    if (a2 != 0) {
                        z6e.h("BillingClient", "getPurchase() failed. Response code: " + a2);
                        i = 23;
                    } else if (d0.containsKey("INAPP_PURCHASE_ITEM_LIST") && d0.containsKey("INAPP_PURCHASE_DATA_LIST") && d0.containsKey("INAPP_DATA_SIGNATURE_LIST")) {
                        ArrayList<String> stringArrayList = d0.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                        ArrayList<String> stringArrayList2 = d0.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                        ArrayList<String> stringArrayList3 = d0.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
                        if (stringArrayList == null) {
                            z6e.h("BillingClient", "Bundle returned from getPurchase() contains null SKUs list.");
                            i = 56;
                        } else if (stringArrayList2 == null) {
                            z6e.h("BillingClient", "Bundle returned from getPurchase() contains null purchases list.");
                            i = 57;
                        } else if (stringArrayList3 == null) {
                            z6e.h("BillingClient", "Bundle returned from getPurchase() contains null signatures list.");
                            i = 58;
                        } else {
                            a = s9e.g;
                            i = 1;
                        }
                    } else {
                        z6e.h("BillingClient", "Bundle returned from getPurchase() doesn't contain required fields.");
                        i = 55;
                    }
                    if (a == s9e.g) {
                        w = qj0Var.w(a, i, "Purchase bundle invalid", exc2);
                        break;
                    }
                    ArrayList<String> stringArrayList4 = d0.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                    ArrayList<String> stringArrayList5 = d0.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                    ArrayList<String> stringArrayList6 = d0.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
                    exc = exc2;
                    boolean z2 = false;
                    for (int i3 = 0; i3 < stringArrayList5.size(); i3++) {
                        String str3 = stringArrayList5.get(i3);
                        String str4 = stringArrayList6.get(i3);
                        z6e.g("BillingClient", "Sku is owned: ".concat(String.valueOf(stringArrayList4.get(i3))));
                        try {
                            Purchase purchase = new Purchase(str3, str4);
                            if (TextUtils.isEmpty(purchase.b())) {
                                z6e.h("BillingClient", "BUG: empty/null token!");
                                z2 = true;
                            }
                            arrayList2.add(purchase);
                        } catch (JSONException e3) {
                            w = qj0Var.w(s9e.f, 51, "Got an exception trying to decode the purchase!", e3);
                        }
                    }
                    if (z2) {
                        i2 = 9;
                        qj0Var.x(26, 9, bk0Var4);
                    } else {
                        i2 = 9;
                    }
                    str2 = d0.getString("INAPP_CONTINUATION_TOKEN");
                    z6e.g("BillingClient", "Continuation token: ".concat(String.valueOf(str2)));
                    if (TextUtils.isEmpty(str2)) {
                        w = new iga(s9e.g, arrayList2, false, (byte) 24);
                        break;
                    }
                    exc2 = exc;
                }
                a = bk0Var4;
                if (a == s9e.g) {
                }
            } catch (DeadObjectException e4) {
                e = e4;
                exc = exc2;
            } catch (Exception e5) {
                e = e5;
                exc = exc2;
            }
        }
        arrayList = (ArrayList) w.b;
        ge9 ge9Var322 = (ge9) this.b;
        bk0 bk0Var322 = (bk0) w.c;
        if (arrayList != null) {
            ge9Var322.a(bk0Var322, arrayList);
        } else {
            u4e u4eVar3 = g5e.b;
            ge9Var322.a(bk0Var322, p7e.e);
        }
        return exc;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Bundle c;
        lyd lydVar;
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
                qj0 qj0Var = (qj0) this.b;
                String str = (String) this.c;
                String str2 = (String) this.d;
                try {
                    synchronized (qj0Var.a) {
                        lydVar = qj0Var.i;
                    }
                    if (lydVar == null) {
                        return z6e.c(v18.r1, s9e.h);
                    }
                    return ((ayd) lydVar).a0(qj0Var.g.getPackageName(), str, str2);
                } catch (DeadObjectException e) {
                    bk0 bk0Var = s9e.h;
                    String a = a9e.a(e);
                    c = z6e.c(5, bk0Var);
                    if (a != null) {
                        c.putString("ADDITIONAL_LOG_DETAILS", a);
                    }
                    return c;
                } catch (Exception e2) {
                    bk0 bk0Var2 = s9e.f;
                    String a2 = a9e.a(e2);
                    c = z6e.c(5, bk0Var2);
                    if (a2 != null) {
                        c.putString("ADDITIONAL_LOG_DETAILS", a2);
                    }
                    return c;
                }
        }
    }

    public /* synthetic */ zud(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
