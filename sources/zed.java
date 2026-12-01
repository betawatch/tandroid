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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class zed implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public zed(fi0 fi0Var, z29 z29Var, String str) {
        this.a = (byte) 3;
        this.b = z29Var;
        this.c = str;
        Objects.requireNonNull(fi0Var);
        this.d = fi0Var;
    }

    private final Object a() {
        pid pidVar;
        int readInt;
        String str;
        fi0 fi0Var = (fi0) this.b;
        qu2 qu2Var = (qu2) this.c;
        pu2 pu2Var = (pu2) this.d;
        if (!fi0Var.n()) {
            ri0 ri0Var = aud.h;
            fi0Var.y(2, 4, ri0Var);
            qu2Var.d(ri0Var);
            return null;
        }
        String str2 = pu2Var.a;
        try {
            grd.g("BillingClient", "Consuming purchase with token: ".concat(str2));
            synchronized (fi0Var.a) {
                pidVar = fi0Var.i;
            }
            if (pidVar == null) {
                fi0Var.g(qu2Var, str2, aud.h, nr7.r1, "Service has been reset to null.", null);
                return null;
            }
            boolean z = fi0Var.n;
            Context context = fi0Var.g;
            if (z) {
                String packageName = context.getPackageName();
                boolean z2 = fi0Var.n;
                String str3 = fi0Var.c;
                String str4 = fi0Var.d;
                long longValue = fi0Var.A.longValue();
                Bundle bundle = new Bundle();
                if (z2) {
                    grd.b(bundle, str3, str4, longValue);
                }
                Bundle Z = ((eid) pidVar).Z(packageName, str2, bundle);
                readInt = Z.getInt("RESPONSE_CODE");
                str = grd.f("BillingClient", Z);
            } else {
                String packageName2 = context.getPackageName();
                eid eidVar = (eid) pidVar;
                Parcel X = eidVar.X();
                X.writeInt(3);
                X.writeString(packageName2);
                X.writeString(str2);
                Parcel Y = eidVar.Y(X, 5);
                readInt = Y.readInt();
                Y.recycle();
                str = "";
            }
            ri0 a = aud.a(readInt, str);
            if (readInt == 0) {
                grd.g("BillingClient", "Successfully consumed purchase.");
                qu2Var.d(a);
                return null;
            }
            fi0Var.g(qu2Var, str2, a, 23, "Error consuming purchase with token. Response code: " + readInt, null);
            return null;
        } catch (DeadObjectException e) {
            fi0Var.g(qu2Var, str2, aud.h, 29, "Error consuming purchase!", e);
            return null;
        } catch (Exception e2) {
            fi0Var.g(qu2Var, str2, aud.f, 29, "Error consuming purchase!", e2);
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:98:0x00ab, code lost:
    
        r0 = r1.s(aud.h, nr7.r1, "Service has been reset to null.", r4);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object b() {
        jp jpVar;
        int i;
        pid pidVar;
        int i2;
        int i3;
        fi0 fi0Var = (fi0) this.b;
        ng0 ng0Var = (ng0) this.c;
        qu8 qu8Var = (qu8) this.d;
        Exception exc = null;
        if (!fi0Var.n()) {
            ri0 ri0Var = aud.h;
            fi0Var.y(2, 7, ri0Var);
            cpd cpdVar = opd.b;
            ((mi0) ng0Var.b).b(ri0Var, wrd.e);
            return null;
        }
        if (!fi0Var.r) {
            grd.h("BillingClient", "Querying product details is not supported.");
            ri0 ri0Var2 = aud.m;
            fi0Var.y(20, 7, ri0Var2);
            cpd cpdVar2 = opd.b;
            ((mi0) ng0Var.b).b(ri0Var2, wrd.e);
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i4 = 0;
        String str = ((b59) ((opd) qu8Var.b).get(0)).b;
        opd opdVar = (opd) qu8Var.b;
        int size = opdVar.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size) {
                jpVar = new jp(0, "", arrayList, arrayList2);
                break;
            }
            int i6 = i5 + 20;
            ArrayList arrayList3 = new ArrayList(opdVar.subList(i5, i6 > size ? size : i6));
            ArrayList<String> arrayList4 = new ArrayList<>();
            int size2 = arrayList3.size();
            for (int i7 = i4; i7 < size2; i7++) {
                arrayList4.add(((b59) arrayList3.get(i7)).a);
            }
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("ITEM_ID_LIST", arrayList4);
            String str2 = fi0Var.c;
            bundle.putString("playBillingLibraryVersion", str2);
            try {
                synchronized (fi0Var.a) {
                    try {
                        pidVar = fi0Var.i;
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
                if (pidVar == null) {
                    break;
                }
                if (fi0Var.s) {
                    fi0Var.x.getClass();
                }
                fi0Var.g.getPackageName();
                fi0Var.g.getPackageName();
                fi0Var.g.getPackageName();
                fi0Var.g.getPackageName();
                i = 43;
                try {
                    Bundle e0 = ((eid) pidVar).e0(true != fi0Var.t ? 17 : 20, fi0Var.g.getPackageName(), str, bundle, grd.d(str2, fi0Var.d, arrayList3, new afd(), fi0Var.A.longValue()));
                    if (e0 == null) {
                        jpVar = fi0Var.s(aud.n, 44, "queryProductDetailsAsync got empty product details response.", null);
                        break;
                    }
                    if (e0.containsKey("DETAILS_LIST")) {
                        ArrayList<String> stringArrayList = e0.getStringArrayList("DETAILS_LIST");
                        if (stringArrayList == null) {
                            jpVar = fi0Var.s(aud.n, 46, "queryProductDetailsAsync got null response list", null);
                            break;
                        }
                        ArrayList arrayList5 = new ArrayList();
                        int size3 = stringArrayList.size();
                        int i8 = 0;
                        while (i8 < size3) {
                            try {
                                ot8 ot8Var = new ot8(stringArrayList.get(i8));
                                grd.g("BillingClient", "Got product details: ".concat(ot8Var.toString()));
                                arrayList5.add(ot8Var);
                                i8++;
                                opdVar = opdVar;
                            } catch (JSONException e) {
                                jpVar = fi0Var.s(aud.a(6, "Error trying to decode SkuDetails."), 47, "Got a JSON exception trying to decode ProductDetails. \n Exception: ", e);
                            }
                        }
                        opd opdVar2 = opdVar;
                        ArrayList<String> stringArrayList2 = e0.getStringArrayList("UNFETCHED_PRODUCT_LIST");
                        try {
                            ArrayList arrayList6 = new ArrayList();
                            if (stringArrayList2 != null) {
                                int size4 = stringArrayList2.size();
                                int i9 = 0;
                                while (i9 < size4) {
                                    String str3 = stringArrayList2.get(i9);
                                    i9++;
                                    hec hecVar = new hec(str3);
                                    grd.g("BillingClient", "Got unfetchedProduct: ".concat(hecVar.toString()));
                                    arrayList6.add(hecVar);
                                }
                            } else {
                                int size5 = arrayList3.size();
                                int i10 = 0;
                                while (i10 < size5) {
                                    Object obj = arrayList3.get(i10);
                                    i10++;
                                    b59 b59Var = (b59) obj;
                                    int size6 = arrayList5.size();
                                    int i11 = 0;
                                    while (true) {
                                        if (i11 >= size6) {
                                            i2 = size5;
                                            i3 = size;
                                            arrayList6.add(new hec(new JSONObject().put("productId", b59Var.a).put(TeXSymbolParser.TYPE_ATTR, b59Var.b).put("statusCode", 0).toString()));
                                            break;
                                        }
                                        Object obj2 = arrayList5.get(i11);
                                        i11++;
                                        ot8 ot8Var2 = (ot8) obj2;
                                        i2 = size5;
                                        i3 = size;
                                        if (!b59Var.a.equals(ot8Var2.c) || !b59Var.b.equals(ot8Var2.d)) {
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
                            opdVar = opdVar2;
                            size = size;
                            exc = null;
                            i4 = 0;
                        } catch (JSONException e2) {
                            jpVar = fi0Var.s(aud.a(6, "Error trying to decode SkuDetails."), 47, "Got a JSON exception trying to decode UnfetchedProduct. \n Exception: ", e2);
                        }
                    } else {
                        int a = grd.a("BillingClient", e0);
                        String f = grd.f("BillingClient", e0);
                        jpVar = a != 0 ? fi0Var.s(aud.a(a, f), 23, mm9.j(a, "getSkuDetails() failed for queryProductDetailsAsync. Response code: "), null) : fi0Var.s(aud.a(6, f), 45, "getSkuDetails() returned a bundle with neither an error nor a product detail list for queryProductDetailsAsync.", null);
                    }
                } catch (DeadObjectException e3) {
                    e = e3;
                    jpVar = fi0Var.s(aud.h, i, "queryProductDetailsAsync got a remote exception (try to reconnect).", e);
                    ((mi0) ng0Var.b).b(aud.a(jpVar.b, (String) jpVar.d), (ArrayList) jpVar.c);
                    return null;
                } catch (Exception e4) {
                    e = e4;
                    jpVar = fi0Var.s(aud.f, i, "queryProductDetailsAsync got a remote exception (try to reconnect).", e);
                    ((mi0) ng0Var.b).b(aud.a(jpVar.b, (String) jpVar.d), (ArrayList) jpVar.c);
                    return null;
                }
            } catch (DeadObjectException e5) {
                e = e5;
                i = 43;
            } catch (Exception e6) {
                e = e6;
            }
        }
        ((mi0) ng0Var.b).b(aud.a(jpVar.b, (String) jpVar.d), (ArrayList) jpVar.c);
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:93:0x0088, code lost:
    
        r0 = r2.x(aud.h, nr7.r1, "Service has been reset to null", r3);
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
        pob x;
        ArrayList arrayList;
        pid pidVar;
        Bundle d0;
        ri0 a;
        int i;
        fi0 fi0Var = (fi0) this.d;
        Exception exc2 = null;
        int i2 = 9;
        if (!fi0Var.n()) {
            ri0 ri0Var = aud.h;
            fi0Var.y(2, 9, ri0Var);
            z29 z29Var = (z29) this.b;
            cpd cpdVar = opd.b;
            z29Var.a(ri0Var, wrd.e);
            return null;
        }
        String str = (String) this.c;
        if (TextUtils.isEmpty(str)) {
            grd.h("BillingClient", "Please provide a valid product type.");
            ri0 ri0Var2 = aud.d;
            fi0Var.y(50, 9, ri0Var2);
            z29 z29Var2 = (z29) this.b;
            cpd cpdVar2 = opd.b;
            z29Var2.a(ri0Var2, wrd.e);
            return null;
        }
        grd.g("BillingClient", "Querying owned items, item type: ".concat(str));
        ArrayList arrayList2 = new ArrayList();
        boolean z = fi0Var.n;
        fi0Var.x.getClass();
        fi0Var.x.getClass();
        long longValue = fi0Var.A.longValue();
        Bundle bundle = new Bundle();
        grd.b(bundle, fi0Var.c, fi0Var.d, longValue);
        int i3 = 1;
        if (z) {
            bundle.putBoolean("enablePendingPurchases", true);
        }
        String str2 = null;
        while (true) {
            try {
                synchronized (fi0Var.a) {
                    try {
                        pidVar = fi0Var.i;
                    } catch (Throwable th) {
                        th = th;
                        exc = exc2;
                        while (true) {
                            try {
                                try {
                                    throw th;
                                } catch (DeadObjectException e) {
                                    e = e;
                                    x = fi0Var.x(aud.h, 52, "Got exception trying to get purchases try to reconnect", e);
                                    arrayList = (ArrayList) x.b;
                                    z29 z29Var3 = (z29) this.b;
                                    ri0 ri0Var3 = (ri0) x.c;
                                    if (arrayList != null) {
                                    }
                                    return exc;
                                } catch (Exception e2) {
                                    e = e2;
                                    x = fi0Var.x(aud.f, 52, "Got exception trying to get purchases try to reconnect", e);
                                    arrayList = (ArrayList) x.b;
                                    z29 z29Var32 = (z29) this.b;
                                    ri0 ri0Var32 = (ri0) x.c;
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
                if (pidVar == null) {
                    break;
                }
                if (fi0Var.n) {
                    d0 = ((eid) pidVar).d0(fi0Var.w ? 26 : fi0Var.v ? 24 : fi0Var.s ? 19 : i2, fi0Var.g.getPackageName(), str, str2, bundle);
                } else {
                    d0 = ((eid) pidVar).c0(fi0Var.g.getPackageName(), str, str2);
                }
                ri0 ri0Var4 = aud.f;
                if (d0 == null) {
                    grd.h("BillingClient", "getPurchase() got null owned items list");
                    i = 54;
                } else {
                    int a2 = grd.a("BillingClient", d0);
                    String f = grd.f("BillingClient", d0);
                    h1 a3 = ri0.a();
                    a3.a = a2;
                    a3.c = f;
                    a = a3.a();
                    if (a2 != 0) {
                        grd.h("BillingClient", "getPurchase() failed. Response code: " + a2);
                        i = 23;
                    } else if (d0.containsKey("INAPP_PURCHASE_ITEM_LIST") && d0.containsKey("INAPP_PURCHASE_DATA_LIST") && d0.containsKey("INAPP_DATA_SIGNATURE_LIST")) {
                        ArrayList<String> stringArrayList = d0.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                        ArrayList<String> stringArrayList2 = d0.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                        ArrayList<String> stringArrayList3 = d0.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
                        if (stringArrayList == null) {
                            grd.h("BillingClient", "Bundle returned from getPurchase() contains null SKUs list.");
                            i = 56;
                        } else if (stringArrayList2 == null) {
                            grd.h("BillingClient", "Bundle returned from getPurchase() contains null purchases list.");
                            i = 57;
                        } else if (stringArrayList3 == null) {
                            grd.h("BillingClient", "Bundle returned from getPurchase() contains null signatures list.");
                            i = 58;
                        } else {
                            a = aud.g;
                            i = i3;
                        }
                    } else {
                        grd.h("BillingClient", "Bundle returned from getPurchase() doesn't contain required fields.");
                        i = 55;
                    }
                    if (a == aud.g) {
                        x = fi0Var.x(a, i, "Purchase bundle invalid", exc2);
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
                        grd.g("BillingClient", "Sku is owned: ".concat(String.valueOf(stringArrayList4.get(i4))));
                        try {
                            Purchase purchase = new Purchase(str3, str4);
                            if (TextUtils.isEmpty(purchase.b())) {
                                grd.h("BillingClient", "BUG: empty/null token!");
                                z2 = true;
                            }
                            arrayList2.add(purchase);
                            i4++;
                            stringArrayList4 = arrayList3;
                        } catch (JSONException e3) {
                            x = fi0Var.x(aud.f, 51, "Got an exception trying to decode the purchase!", e3);
                        }
                    }
                    if (z2) {
                        i2 = 9;
                        fi0Var.y(26, 9, ri0Var4);
                    } else {
                        i2 = 9;
                    }
                    str2 = d0.getString("INAPP_CONTINUATION_TOKEN");
                    grd.g("BillingClient", "Continuation token: ".concat(String.valueOf(str2)));
                    if (TextUtils.isEmpty(str2)) {
                        x = new pob(aud.g, arrayList2, (byte) 16);
                        break;
                    }
                    exc2 = exc;
                    i3 = 1;
                }
                a = ri0Var4;
                if (a == aud.g) {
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
        z29 z29Var322 = (z29) this.b;
        ri0 ri0Var322 = (ri0) x.c;
        if (arrayList != null) {
            z29Var322.a(ri0Var322, arrayList);
        } else {
            cpd cpdVar3 = opd.b;
            z29Var322.a(ri0Var322, wrd.e);
        }
        return exc;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Bundle c;
        pid pidVar;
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
                fi0 fi0Var = (fi0) this.b;
                String str = (String) this.c;
                String str2 = (String) this.d;
                try {
                    synchronized (fi0Var.a) {
                        pidVar = fi0Var.i;
                    }
                    if (pidVar == null) {
                        return grd.c(aud.h, nr7.r1);
                    }
                    return ((eid) pidVar).a0(fi0Var.g.getPackageName(), str, str2);
                } catch (DeadObjectException e) {
                    ri0 ri0Var = aud.h;
                    String a = itd.a(e);
                    c = grd.c(ri0Var, 5);
                    if (a != null) {
                        c.putString("ADDITIONAL_LOG_DETAILS", a);
                    }
                    return c;
                } catch (Exception e2) {
                    ri0 ri0Var2 = aud.f;
                    String a2 = itd.a(e2);
                    c = grd.c(ri0Var2, 5);
                    if (a2 != null) {
                        c.putString("ADDITIONAL_LOG_DETAILS", a2);
                    }
                    return c;
                }
        }
    }

    public /* synthetic */ zed(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
