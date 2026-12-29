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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class vag implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public vag(uj0 uj0Var, o89 o89Var, String str) {
        this.a = (byte) 3;
        this.b = o89Var;
        this.c = str;
        Objects.requireNonNull(uj0Var);
        this.d = uj0Var;
    }

    private final Object a() {
        heg hegVar;
        int readInt;
        String str;
        uj0 uj0Var = (uj0) this.b;
        nv2 nv2Var = (nv2) this.c;
        mv2 mv2Var = (mv2) this.d;
        if (!uj0Var.n()) {
            fk0 fk0Var = qpg.h;
            uj0Var.x(2, 4, fk0Var);
            nv2Var.b(fk0Var);
            return null;
        }
        String str2 = mv2Var.b;
        try {
            xmg.g("BillingClient", "Consuming purchase with token: ".concat(str2));
            synchronized (uj0Var.a) {
                hegVar = uj0Var.i;
            }
            if (hegVar == null) {
                uj0Var.g(nv2Var, str2, qpg.h, ex7.r1, "Service has been reset to null.", null);
                return null;
            }
            boolean z = uj0Var.n;
            Context context = uj0Var.g;
            if (z) {
                String packageName = context.getPackageName();
                boolean z2 = uj0Var.n;
                String str3 = uj0Var.c;
                String str4 = uj0Var.d;
                long longValue = uj0Var.A.longValue();
                Bundle bundle = new Bundle();
                if (z2) {
                    xmg.b(bundle, str3, str4, longValue);
                }
                Bundle Z = ((wdg) hegVar).Z(packageName, str2, bundle);
                readInt = Z.getInt("RESPONSE_CODE");
                str = xmg.f("BillingClient", Z);
            } else {
                String packageName2 = context.getPackageName();
                wdg wdgVar = (wdg) hegVar;
                Parcel X = wdgVar.X();
                X.writeInt(3);
                X.writeString(packageName2);
                X.writeString(str2);
                Parcel Y = wdgVar.Y(X, 5);
                readInt = Y.readInt();
                Y.recycle();
                str = "";
            }
            fk0 a = qpg.a(readInt, str);
            if (readInt == 0) {
                xmg.g("BillingClient", "Successfully consumed purchase.");
                nv2Var.b(a);
                return null;
            }
            uj0Var.g(nv2Var, str2, a, 23, "Error consuming purchase with token. Response code: " + readInt, null);
            return null;
        } catch (DeadObjectException e) {
            uj0Var.g(nv2Var, str2, qpg.h, 29, "Error consuming purchase!", e);
            return null;
        } catch (Exception e2) {
            uj0Var.g(nv2Var, str2, qpg.f, 29, "Error consuming purchase!", e2);
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:98:0x00ab, code lost:
    
        r0 = r1.s(qpg.h, ex7.r1, "Service has been reset to null.", r4);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object b() {
        wq wqVar;
        int i;
        heg hegVar;
        int i2;
        int i3;
        uj0 uj0Var = (uj0) this.b;
        ag0 ag0Var = (ag0) this.c;
        h39 h39Var = (h39) this.d;
        Exception exc = null;
        if (!uj0Var.n()) {
            fk0 fk0Var = qpg.h;
            uj0Var.x(2, 7, fk0Var);
            rkg rkgVar = elg.b;
            ((bk0) ag0Var.b).e(fk0Var, nng.e);
            return null;
        }
        if (!uj0Var.r) {
            xmg.h("BillingClient", "Querying product details is not supported.");
            fk0 fk0Var2 = qpg.m;
            uj0Var.x(20, 7, fk0Var2);
            rkg rkgVar2 = elg.b;
            ((bk0) ag0Var.b).e(fk0Var2, nng.e);
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i4 = 0;
        String str = ((ta9) ((elg) h39Var.b).get(0)).b;
        elg elgVar = (elg) h39Var.b;
        int size = elgVar.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size) {
                wqVar = new wq(0, "", arrayList, arrayList2);
                break;
            }
            int i6 = i5 + 20;
            ArrayList arrayList3 = new ArrayList(elgVar.subList(i5, i6 > size ? size : i6));
            ArrayList<String> arrayList4 = new ArrayList<>();
            int size2 = arrayList3.size();
            for (int i7 = i4; i7 < size2; i7++) {
                arrayList4.add(((ta9) arrayList3.get(i7)).a);
            }
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("ITEM_ID_LIST", arrayList4);
            String str2 = uj0Var.c;
            bundle.putString("playBillingLibraryVersion", str2);
            try {
                synchronized (uj0Var.a) {
                    try {
                        hegVar = uj0Var.i;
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
                if (hegVar == null) {
                    break;
                }
                if (uj0Var.s) {
                    uj0Var.x.getClass();
                }
                uj0Var.g.getPackageName();
                uj0Var.g.getPackageName();
                uj0Var.g.getPackageName();
                uj0Var.g.getPackageName();
                i = 43;
                try {
                    Bundle e0 = ((wdg) hegVar).e0(true != uj0Var.t ? 17 : 20, uj0Var.g.getPackageName(), str, bundle, xmg.d(str2, uj0Var.d, arrayList3, new jif(), uj0Var.A.longValue()));
                    if (e0 == null) {
                        wqVar = uj0Var.s(qpg.n, 44, "queryProductDetailsAsync got empty product details response.", null);
                        break;
                    }
                    if (e0.containsKey("DETAILS_LIST")) {
                        ArrayList<String> stringArrayList = e0.getStringArrayList("DETAILS_LIST");
                        if (stringArrayList == null) {
                            wqVar = uj0Var.s(qpg.n, 46, "queryProductDetailsAsync got null response list", null);
                            break;
                        }
                        ArrayList arrayList5 = new ArrayList();
                        int size3 = stringArrayList.size();
                        int i8 = 0;
                        while (i8 < size3) {
                            try {
                                zy8 zy8Var = new zy8(stringArrayList.get(i8));
                                xmg.g("BillingClient", "Got product details: ".concat(zy8Var.toString()));
                                arrayList5.add(zy8Var);
                                i8++;
                                elgVar = elgVar;
                            } catch (JSONException e) {
                                wqVar = uj0Var.s(qpg.a(6, "Error trying to decode SkuDetails."), 47, "Got a JSON exception trying to decode ProductDetails. \n Exception: ", e);
                            }
                        }
                        elg elgVar2 = elgVar;
                        ArrayList<String> stringArrayList2 = e0.getStringArrayList("UNFETCHED_PRODUCT_LIST");
                        try {
                            ArrayList arrayList6 = new ArrayList();
                            if (stringArrayList2 != null) {
                                int size4 = stringArrayList2.size();
                                int i9 = 0;
                                while (i9 < size4) {
                                    String str3 = stringArrayList2.get(i9);
                                    i9++;
                                    y7f y7fVar = new y7f(str3);
                                    xmg.g("BillingClient", "Got unfetchedProduct: ".concat(y7fVar.toString()));
                                    arrayList6.add(y7fVar);
                                }
                            } else {
                                int size5 = arrayList3.size();
                                int i10 = 0;
                                while (i10 < size5) {
                                    Object obj = arrayList3.get(i10);
                                    i10++;
                                    ta9 ta9Var = (ta9) obj;
                                    int size6 = arrayList5.size();
                                    int i11 = 0;
                                    while (true) {
                                        if (i11 >= size6) {
                                            i2 = size5;
                                            i3 = size;
                                            arrayList6.add(new y7f(new JSONObject().put("productId", ta9Var.a).put(TeXSymbolParser.TYPE_ATTR, ta9Var.b).put("statusCode", 0).toString()));
                                            break;
                                        }
                                        Object obj2 = arrayList5.get(i11);
                                        i11++;
                                        zy8 zy8Var2 = (zy8) obj2;
                                        i2 = size5;
                                        i3 = size;
                                        if (!ta9Var.a.equals(zy8Var2.c) || !ta9Var.b.equals(zy8Var2.d)) {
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
                            elgVar = elgVar2;
                            size = size;
                            exc = null;
                            i4 = 0;
                        } catch (JSONException e2) {
                            wqVar = uj0Var.s(qpg.a(6, "Error trying to decode SkuDetails."), 47, "Got a JSON exception trying to decode UnfetchedProduct. \n Exception: ", e2);
                        }
                    } else {
                        int a = xmg.a("BillingClient", e0);
                        String f = xmg.f("BillingClient", e0);
                        wqVar = a != 0 ? uj0Var.s(qpg.a(a, f), 23, mob.j(a, "getSkuDetails() failed for queryProductDetailsAsync. Response code: "), null) : uj0Var.s(qpg.a(6, f), 45, "getSkuDetails() returned a bundle with neither an error nor a product detail list for queryProductDetailsAsync.", null);
                    }
                } catch (DeadObjectException e3) {
                    e = e3;
                    wqVar = uj0Var.s(qpg.h, i, "queryProductDetailsAsync got a remote exception (try to reconnect).", e);
                    ((bk0) ag0Var.b).e(qpg.a(wqVar.b, (String) wqVar.d), (ArrayList) wqVar.c);
                    return null;
                } catch (Exception e4) {
                    e = e4;
                    wqVar = uj0Var.s(qpg.f, i, "queryProductDetailsAsync got a remote exception (try to reconnect).", e);
                    ((bk0) ag0Var.b).e(qpg.a(wqVar.b, (String) wqVar.d), (ArrayList) wqVar.c);
                    return null;
                }
            } catch (DeadObjectException e5) {
                e = e5;
                i = 43;
            } catch (Exception e6) {
                e = e6;
            }
        }
        ((bk0) ag0Var.b).e(qpg.a(wqVar.b, (String) wqVar.d), (ArrayList) wqVar.c);
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:93:0x0088, code lost:
    
        r0 = r2.w(qpg.h, ex7.r1, "Service has been reset to null", r3);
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
        uk9 w;
        ArrayList arrayList;
        heg hegVar;
        Bundle d0;
        fk0 a;
        int i;
        uj0 uj0Var = (uj0) this.d;
        Exception exc2 = null;
        int i2 = 9;
        if (!uj0Var.n()) {
            fk0 fk0Var = qpg.h;
            uj0Var.x(2, 9, fk0Var);
            o89 o89Var = (o89) this.b;
            rkg rkgVar = elg.b;
            o89Var.a(fk0Var, nng.e);
            return null;
        }
        String str = (String) this.c;
        if (TextUtils.isEmpty(str)) {
            xmg.h("BillingClient", "Please provide a valid product type.");
            fk0 fk0Var2 = qpg.d;
            uj0Var.x(50, 9, fk0Var2);
            o89 o89Var2 = (o89) this.b;
            rkg rkgVar2 = elg.b;
            o89Var2.a(fk0Var2, nng.e);
            return null;
        }
        xmg.g("BillingClient", "Querying owned items, item type: ".concat(str));
        ArrayList arrayList2 = new ArrayList();
        boolean z = uj0Var.n;
        uj0Var.x.getClass();
        uj0Var.x.getClass();
        long longValue = uj0Var.A.longValue();
        Bundle bundle = new Bundle();
        xmg.b(bundle, uj0Var.c, uj0Var.d, longValue);
        int i3 = 1;
        if (z) {
            bundle.putBoolean("enablePendingPurchases", true);
        }
        String str2 = null;
        while (true) {
            try {
                synchronized (uj0Var.a) {
                    try {
                        hegVar = uj0Var.i;
                    } catch (Throwable th) {
                        th = th;
                        exc = exc2;
                        while (true) {
                            try {
                                try {
                                    throw th;
                                } catch (DeadObjectException e) {
                                    e = e;
                                    w = uj0Var.w(qpg.h, 52, "Got exception trying to get purchases try to reconnect", e);
                                    arrayList = (ArrayList) w.b;
                                    o89 o89Var3 = (o89) this.b;
                                    fk0 fk0Var3 = (fk0) w.c;
                                    if (arrayList != null) {
                                    }
                                    return exc;
                                } catch (Exception e2) {
                                    e = e2;
                                    w = uj0Var.w(qpg.f, 52, "Got exception trying to get purchases try to reconnect", e);
                                    arrayList = (ArrayList) w.b;
                                    o89 o89Var32 = (o89) this.b;
                                    fk0 fk0Var32 = (fk0) w.c;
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
                if (hegVar == null) {
                    break;
                }
                if (uj0Var.n) {
                    d0 = ((wdg) hegVar).d0(uj0Var.w ? 26 : uj0Var.v ? 24 : uj0Var.s ? 19 : i2, uj0Var.g.getPackageName(), str, str2, bundle);
                } else {
                    d0 = ((wdg) hegVar).c0(uj0Var.g.getPackageName(), str, str2);
                }
                fk0 fk0Var4 = qpg.f;
                if (d0 == null) {
                    xmg.h("BillingClient", "getPurchase() got null owned items list");
                    i = 54;
                } else {
                    int a2 = xmg.a("BillingClient", d0);
                    String f = xmg.f("BillingClient", d0);
                    g1 a3 = fk0.a();
                    a3.a = a2;
                    a3.c = f;
                    a = a3.a();
                    if (a2 != 0) {
                        xmg.h("BillingClient", "getPurchase() failed. Response code: " + a2);
                        i = 23;
                    } else if (d0.containsKey("INAPP_PURCHASE_ITEM_LIST") && d0.containsKey("INAPP_PURCHASE_DATA_LIST") && d0.containsKey("INAPP_DATA_SIGNATURE_LIST")) {
                        ArrayList<String> stringArrayList = d0.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                        ArrayList<String> stringArrayList2 = d0.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                        ArrayList<String> stringArrayList3 = d0.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
                        if (stringArrayList == null) {
                            xmg.h("BillingClient", "Bundle returned from getPurchase() contains null SKUs list.");
                            i = 56;
                        } else if (stringArrayList2 == null) {
                            xmg.h("BillingClient", "Bundle returned from getPurchase() contains null purchases list.");
                            i = 57;
                        } else if (stringArrayList3 == null) {
                            xmg.h("BillingClient", "Bundle returned from getPurchase() contains null signatures list.");
                            i = 58;
                        } else {
                            a = qpg.g;
                            i = i3;
                        }
                    } else {
                        xmg.h("BillingClient", "Bundle returned from getPurchase() doesn't contain required fields.");
                        i = 55;
                    }
                    if (a == qpg.g) {
                        w = uj0Var.w(a, i, "Purchase bundle invalid", exc2);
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
                        xmg.g("BillingClient", "Sku is owned: ".concat(String.valueOf(stringArrayList4.get(i4))));
                        try {
                            Purchase purchase = new Purchase(str3, str4);
                            if (TextUtils.isEmpty(purchase.b())) {
                                xmg.h("BillingClient", "BUG: empty/null token!");
                                z2 = true;
                            }
                            arrayList2.add(purchase);
                            i4++;
                            stringArrayList4 = arrayList3;
                        } catch (JSONException e3) {
                            w = uj0Var.w(qpg.f, 51, "Got an exception trying to decode the purchase!", e3);
                        }
                    }
                    if (z2) {
                        i2 = 9;
                        uj0Var.x(26, 9, fk0Var4);
                    } else {
                        i2 = 9;
                    }
                    str2 = d0.getString("INAPP_CONTINUATION_TOKEN");
                    xmg.g("BillingClient", "Continuation token: ".concat(String.valueOf(str2)));
                    if (TextUtils.isEmpty(str2)) {
                        w = new uk9(qpg.g, arrayList2, (byte) 27);
                        break;
                    }
                    exc2 = exc;
                    i3 = 1;
                }
                a = fk0Var4;
                if (a == qpg.g) {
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
        arrayList = (ArrayList) w.b;
        o89 o89Var322 = (o89) this.b;
        fk0 fk0Var322 = (fk0) w.c;
        if (arrayList != null) {
            o89Var322.a(fk0Var322, arrayList);
        } else {
            rkg rkgVar3 = elg.b;
            o89Var322.a(fk0Var322, nng.e);
        }
        return exc;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Bundle c;
        heg hegVar;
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
                uj0 uj0Var = (uj0) this.b;
                String str = (String) this.c;
                String str2 = (String) this.d;
                try {
                    synchronized (uj0Var.a) {
                        hegVar = uj0Var.i;
                    }
                    if (hegVar == null) {
                        return xmg.c(ex7.r1, qpg.h);
                    }
                    return ((wdg) hegVar).a0(uj0Var.g.getPackageName(), str, str2);
                } catch (DeadObjectException e) {
                    fk0 fk0Var = qpg.h;
                    String a = yog.a(e);
                    c = xmg.c(5, fk0Var);
                    if (a != null) {
                        c.putString("ADDITIONAL_LOG_DETAILS", a);
                    }
                    return c;
                } catch (Exception e2) {
                    fk0 fk0Var2 = qpg.f;
                    String a2 = yog.a(e2);
                    c = xmg.c(5, fk0Var2);
                    if (a2 != null) {
                        c.putString("ADDITIONAL_LOG_DETAILS", a2);
                    }
                    return c;
                }
        }
    }

    public /* synthetic */ vag(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
