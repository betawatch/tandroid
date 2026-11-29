// default package

import android.app.Activity;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.android.billingclient.api.ProxyBillingActivity;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class vi0 {
    public final Long A;
    public final oid B;
    public final String c;
    public final String d;
    public volatile fj0 f;
    public final Context g;
    public final nmb h;
    public volatile ggd i;
    public volatile wkd j;
    public boolean k;
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public final dee x;
    public final boolean y;
    public ExecutorService z;
    public final Object a = new Object();
    public volatile byte b = 0;
    public final Handler e = new Handler(Looper.getMainLooper());
    public int l = 0;

    public vi0(dee deeVar, Context context, dj0 dj0Var, tk tkVar) {
        long nextLong = new Random().nextLong();
        this.A = Long.valueOf(nextLong);
        this.B = cjd.a;
        this.c = "8.0.0";
        String v = v();
        this.d = v;
        this.g = context.getApplicationContext();
        ate x = lte.x();
        x.b();
        lte.v((lte) x.b);
        if (v != null) {
            x.b();
            lte.w((lte) x.b, v);
        }
        String packageName = this.g.getPackageName();
        x.b();
        lte.t((lte) x.b, packageName);
        x.b();
        lte.q((lte) x.b, nextLong);
        x.b();
        lte.u((lte) x.b);
        int i = Build.VERSION.SDK_INT;
        x.b();
        lte.n((lte) x.b, i);
        x.c();
        try {
            int i2 = this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode;
            x.b();
            lte.o((lte) x.b, i2);
        } catch (Throwable th) {
            xod.i("BillingClient", "Error getting app version code.", th);
        }
        this.h = new nmb(this.g, (lte) x.a());
        if (dj0Var == null) {
            xod.h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        }
        this.f = new fj0(this.g, dj0Var, this.h);
        this.x = deeVar;
        this.y = false;
        this.g.getPackageName();
    }

    public static Future f(Callable callable, long j, Runnable runnable, Handler handler, ExecutorService executorService) {
        try {
            Future submit = executorService.submit(callable);
            handler.postDelayed(new ttd(submit, runnable, (byte) 14), (long) (j * 0.95d));
            return submit;
        } catch (Exception e) {
            xod.i("BillingClient", "Async task throws exception!", e);
            return null;
        }
    }

    public static void p(vi0 vi0Var, int i) {
        if (i != 0) {
            vi0Var.k(0);
            return;
        }
        synchronized (vi0Var.a) {
            if (vi0Var.b == 3) {
                return;
            }
            vi0Var.k(2);
            fj0 fj0Var = vi0Var.f != null ? vi0Var.f : null;
            if (fj0Var != null) {
                boolean z = vi0Var.u;
                IntentFilter intentFilter = new IntentFilter("com.android.vending.billing.PURCHASES_UPDATED");
                IntentFilter intentFilter2 = new IntentFilter("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
                intentFilter2.addAction("com.android.vending.billing.ALTERNATIVE_BILLING");
                fj0Var.b = z;
                gjf gjfVar = (gjf) fj0Var.f;
                Context context = (Context) fj0Var.a;
                gjfVar.a(context, intentFilter2);
                boolean z2 = fj0Var.b;
                gjf gjfVar2 = (gjf) fj0Var.e;
                if (z2) {
                    gjfVar2.b(context, intentFilter);
                } else {
                    gjfVar2.a(context, intentFilter);
                }
            }
        }
    }

    public static /* bridge */ /* synthetic */ boolean q(vi0 vi0Var) {
        boolean z;
        synchronized (vi0Var.a) {
            z = vi0Var.b == 1;
        }
        return z;
    }

    public static String v() {
        try {
            return (String) Class.forName("com.android.billingclient.ktx.BuildConfig").getField("VERSION_NAME").get(null);
        } catch (Exception unused) {
            return null;
        }
    }

    public final void A(int i, gj0 gj0Var, long j, boolean z) {
        try {
            int i2 = yqd.a;
            try {
                this.h.w(yqd.b(i, 2, gj0Var, null, dse.b), this.l, j, z);
            } catch (Throwable th) {
                xod.i("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            xod.i("BillingClient", "Unable to log.", th2);
        }
    }

    public final void B(int i, gj0 gj0Var, String str, long j, boolean z) {
        try {
            int i2 = yqd.a;
            try {
                this.h.w(yqd.b(i, 2, gj0Var, str, dse.b), this.l, j, z);
            } catch (Throwable th) {
                xod.i("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            xod.i("BillingClient", "Unable to log.", th2);
        }
    }

    public final void C(gj0 gj0Var) {
        if (Thread.interrupted()) {
            return;
        }
        this.e.post(new zt4((Object) this, (Object) gj0Var, (byte) 16));
    }

    public void a(ru2 ru2Var, su2 su2Var) {
        if (f(new qcd(this, su2Var, ru2Var, (byte) 1), 30000L, new zt4(this, su2Var, ru2Var), r(), e()) == null) {
            gj0 u = u();
            x(25, 4, u);
            su2Var.d(u);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0682  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0688 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x02df  */
    /* JADX WARN: Type inference failed for: r4v26, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v60, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v40, types: [android.os.BaseBundle, android.os.Bundle] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public gj0 b(Activity activity, final fj0 fj0Var) {
        String str;
        long j;
        String str2;
        gj0 gj0Var;
        hr8 hr8Var;
        gj0 gj0Var2;
        HashSet hashSet;
        gj0 a;
        long j2;
        boolean z;
        Future f;
        long j3;
        Object obj;
        int d;
        int i;
        boolean z2;
        int i2;
        long j4;
        String str3;
        boolean z3;
        String str4;
        boolean z4;
        long nextLong = new Random().nextLong();
        if (this.f == null || ((dj0) this.f.c) == null) {
            gj0 gj0Var3 = qrd.o;
            y(12, gj0Var3, nextLong);
            return gj0Var3;
        }
        try {
            xod.g("BillingClient", "Already connected or not opted into auto reconnection.");
            gj0 gj0Var4 = qrd.g;
            TimeUnit.MILLISECONDS.getClass();
            int i3 = gj0Var4.a;
            if (i3 == 0) {
                xod.g("BillingClient", "Reconnection succeeded with result: " + i3);
            } else {
                xod.h("BillingClient", "Reconnection failed with result: " + i3);
            }
        } catch (Exception e) {
            if (e instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            xod.i("BillingClient", "Error during reconnection attempt: ", e);
        }
        if (!o()) {
            gj0 gj0Var5 = qrd.h;
            y(2, gj0Var5, nextLong);
            C(gj0Var5);
            return gj0Var5;
        }
        synchronized (this.a) {
            if (this.j != null) {
                this.j.getClass();
            }
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll((ArrayList) fj0Var.f);
        end endVar = (end) fj0Var.e;
        Iterator it = arrayList.iterator();
        if ((it.hasNext() ? it.next() : null) != null) {
            xjc.d();
            return null;
        }
        smd smdVar = (smd) endVar.iterator();
        ej0 ej0Var = (ej0) (smdVar.hasNext() ? smdVar.next() : null);
        kr8 kr8Var = ej0Var.a;
        String str5 = kr8Var.c;
        String str6 = kr8Var.d;
        if (str6.equals("subs") && !this.k) {
            xod.h("BillingClient", "Current client doesn't support subscriptions.");
            gj0 gj0Var6 = qrd.j;
            A(9, gj0Var6, nextLong, false);
            C(gj0Var6);
            return gj0Var6;
        }
        if (((String) fj0Var.a) == null && ((String) fj0Var.c) == null) {
            nnd nndVar = (nnd) fj0Var.d;
            nndVar.getClass();
            if (nndVar.a == 0 && !fj0Var.b) {
                end endVar2 = (end) fj0Var.e;
                if (endVar2 != null) {
                    int size = endVar2.size();
                    for (int i4 = 0; i4 < size; i4++) {
                    }
                }
                if (arrayList.size() <= 1 && !this.q) {
                    xod.h("BillingClient", "Current client doesn't support multi-item purchases.");
                    gj0 gj0Var7 = qrd.k;
                    A(19, gj0Var7, nextLong, false);
                    C(gj0Var7);
                    return gj0Var7;
                }
                if (endVar.isEmpty() && !this.r) {
                    xod.h("BillingClient", "Current client doesn't support purchases with ProductDetails.");
                    gj0 gj0Var8 = qrd.m;
                    A(20, gj0Var8, nextLong, false);
                    C(gj0Var8);
                    return gj0Var8;
                }
                if (((end) fj0Var.e).isEmpty()) {
                    ej0 ej0Var2 = (ej0) ((end) fj0Var.e).get(0);
                    int i5 = 1;
                    while (i5 < ((end) fj0Var.e).size()) {
                        ej0 ej0Var3 = (ej0) ((end) fj0Var.e).get(i5);
                        str = str5;
                        if (ej0Var3.a.d.equals(ej0Var2.a.d) || ej0Var3.a.d.equals("play_pass_subs")) {
                            i5++;
                            str5 = str;
                        } else {
                            a = qrd.a(5, "All products should have same ProductType.");
                        }
                    }
                    str = str5;
                    kr8 kr8Var2 = ej0Var2.a;
                    String optString = kr8Var2.b.optString("packageName");
                    HashMap hashMap = new HashMap();
                    HashSet hashSet2 = new HashSet();
                    j = nextLong;
                    end endVar3 = (end) fj0Var.e;
                    int size2 = endVar3.size();
                    str2 = str6;
                    int i6 = 0;
                    while (true) {
                        if (i6 < size2) {
                            end endVar4 = endVar3;
                            ej0 ej0Var4 = (ej0) endVar3.get(i6);
                            int i7 = size2;
                            kr8 kr8Var3 = ej0Var4.a;
                            int i8 = i6;
                            ArrayList arrayList2 = kr8Var3.h;
                            String str7 = kr8Var3.c;
                            if (arrayList2 != null) {
                                hashSet = hashSet2;
                                if (ej0Var4.b == null) {
                                    gj0Var = qrd.a(5, "offerToken is required for constructing ProductDetailsParams for subscriptions. Missing value for product id: " + str7);
                                    break;
                                }
                            } else {
                                hashSet = hashSet2;
                            }
                            if (hashMap.containsKey(str7)) {
                                gj0Var = qrd.a(5, "ProductId can not be duplicated. Invalid product id: " + kr8Var3.c + ".");
                                break;
                            }
                            hashMap.put(kr8Var3.c, ej0Var4);
                            if (!kr8Var2.d.equals("play_pass_subs") && !kr8Var3.d.equals("play_pass_subs") && !optString.equals(kr8Var3.b.optString("packageName"))) {
                                gj0Var = qrd.a(5, "All products must have the same package name.");
                                break;
                            }
                            i6 = i8 + 1;
                            size2 = i7;
                            endVar3 = endVar4;
                            hashSet2 = hashSet;
                        } else {
                            Iterator it2 = hashSet2.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    String str8 = (String) it2.next();
                                    if (hashMap.containsKey(str8)) {
                                        gj0Var = qrd.a(5, "OldProductId must not be one of the products to be purchased. Invalid old product id: " + str8 + ".");
                                        break;
                                    }
                                } else {
                                    ArrayList arrayList3 = kr8Var2.i;
                                    String str9 = ej0Var2.b;
                                    if (str9 != null && arrayList3 != null) {
                                        int size3 = arrayList3.size();
                                        int i9 = 0;
                                        while (true) {
                                            if (i9 >= size3) {
                                                hr8Var = null;
                                                break;
                                            }
                                            Object obj2 = arrayList3.get(i9);
                                            i9++;
                                            hr8Var = (hr8) obj2;
                                            if (str9.equals(hr8Var.d)) {
                                                break;
                                            }
                                        }
                                        if (hr8Var != null && hr8Var.g != null) {
                                            gj0Var = qrd.a(5, "Both autoPayDetails and autoPayBalanceThreshold is required for constructing ProductDetailsParams for autopay.");
                                        }
                                    }
                                    gj0Var = qrd.g;
                                }
                            }
                        }
                    }
                    gj0Var2 = gj0Var;
                    if (gj0Var2 != qrd.g) {
                        A(op7.s1, gj0Var2, j, false);
                        C(gj0Var2);
                        return gj0Var2;
                    }
                    boolean z5 = false;
                    long j5 = j;
                    if (this.m) {
                        boolean z6 = this.n;
                        this.x.getClass();
                        this.x.getClass();
                        boolean z7 = this.y;
                        String str10 = this.c;
                        String str11 = this.d;
                        long longValue = this.A.longValue();
                        this.g.getPackageName();
                        int i10 = xod.a;
                        z = false;
                        final ?? bundle = new Bundle();
                        xod.b(bundle, str10, str11, longValue);
                        bundle.putLong("billingClientTransactionId", j5);
                        byte b = ((nnd) fj0Var.d).a;
                        if (b != 0) {
                            bundle.putInt("prorationMode", b);
                        }
                        if (!TextUtils.isEmpty((String) fj0Var.a)) {
                            bundle.putString("accountId", (String) fj0Var.a);
                        }
                        if (!TextUtils.isEmpty((String) fj0Var.c)) {
                            bundle.putString("obfuscatedProfileId", (String) fj0Var.c);
                        }
                        if (!TextUtils.isEmpty((String) ((nnd) fj0Var.d).b)) {
                            bundle.putString("oldSkuPurchaseToken", (String) ((nnd) fj0Var.d).b);
                        }
                        ((nnd) fj0Var.d).getClass();
                        if (z6) {
                            z3 = true;
                            bundle.putBoolean("enablePendingPurchases", true);
                        } else {
                            z3 = true;
                        }
                        if (z7) {
                            bundle.putBoolean("enableAlternativeBilling", z3);
                        }
                        ArrayList arrayList4 = new ArrayList();
                        smd listIterator = ((end) fj0Var.e).listIterator(0);
                        while (listIterator.hasNext()) {
                        }
                        if (!arrayList4.isEmpty()) {
                            qxd n = xxd.n();
                            n.b();
                            xxd.o((xxd) n.b, arrayList4);
                            bundle.putByteArray("subscriptionProductReplacementParamsList", ((xxd) n.a()).a());
                        }
                        if (arrayList.isEmpty()) {
                            ArrayList arrayList5 = new ArrayList(endVar.size() - 1);
                            ArrayList arrayList6 = new ArrayList(endVar.size() - 1);
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = new ArrayList();
                            ArrayList arrayList10 = new ArrayList();
                            int i11 = 0;
                            while (i11 < endVar.size()) {
                                ej0 ej0Var5 = (ej0) endVar.get(i11);
                                kr8 kr8Var4 = ej0Var5.a;
                                long j6 = j5;
                                if (!kr8Var4.f.isEmpty()) {
                                    arrayList7.add(kr8Var4.f);
                                }
                                arrayList8.add(ej0Var5.b);
                                String str12 = kr8Var4.g;
                                ArrayList arrayList11 = kr8Var4.i;
                                if (arrayList11 != null && !arrayList11.isEmpty()) {
                                    ArrayList arrayList12 = kr8Var4.i;
                                    int size4 = arrayList12.size();
                                    int i12 = 0;
                                    while (i12 < size4) {
                                        Object obj3 = arrayList12.get(i12);
                                        i12++;
                                        ArrayList arrayList13 = arrayList12;
                                        hr8 hr8Var2 = (hr8) obj3;
                                        String str13 = str12;
                                        if (!TextUtils.isEmpty(hr8Var2.f)) {
                                            str4 = hr8Var2.f;
                                            break;
                                        }
                                        str12 = str13;
                                        arrayList12 = arrayList13;
                                    }
                                }
                                str4 = str12;
                                if (!TextUtils.isEmpty(str4)) {
                                    arrayList9.add(str4);
                                }
                                if (i11 > 0) {
                                    arrayList5.add(((ej0) endVar.get(i11)).a.c);
                                    arrayList6.add(((ej0) endVar.get(i11)).a.d);
                                }
                                i11++;
                                j5 = j6;
                            }
                            j2 = j5;
                            bundle.putStringArrayList("SKU_OFFER_ID_TOKEN_LIST", arrayList8);
                            if (!arrayList10.isEmpty()) {
                                bundle.putIntegerArrayList("autoPayBalanceThresholdList", arrayList10);
                            }
                            if (!arrayList7.isEmpty()) {
                                bundle.putStringArrayList("skuDetailsTokens", arrayList7);
                            }
                            if (!arrayList9.isEmpty()) {
                                bundle.putStringArrayList("SKU_SERIALIZED_DOCID_LIST", arrayList9);
                            }
                            if (!arrayList5.isEmpty()) {
                                bundle.putStringArrayList("additionalSkus", arrayList5);
                                bundle.putStringArrayList("additionalSkuTypes", arrayList6);
                            }
                        } else {
                            ArrayList arrayList14 = new ArrayList();
                            Iterator it3 = arrayList.iterator();
                            if (it3.hasNext()) {
                                throw ow6.l(it3);
                            }
                            if (!arrayList14.isEmpty()) {
                                bundle.putStringArrayList("skuDetailsTokens", arrayList14);
                            }
                            if (arrayList.size() > 1) {
                                ArrayList arrayList15 = new ArrayList(arrayList.size() - 1);
                                ArrayList arrayList16 = new ArrayList(arrayList.size() - 1);
                                if (1 < arrayList.size()) {
                                    arrayList.get(1).getClass();
                                    xjc.d();
                                    return null;
                                }
                                bundle.putStringArrayList("additionalSkus", arrayList15);
                                bundle.putStringArrayList("additionalSkuTypes", arrayList16);
                            }
                            j2 = j5;
                        }
                        if (bundle.containsKey("SKU_OFFER_ID_TOKEN_LIST") && !this.o) {
                            gj0 gj0Var9 = qrd.l;
                            A(21, gj0Var9, j2, false);
                            C(gj0Var9);
                            return gj0Var9;
                        }
                        if (TextUtils.isEmpty(ej0Var.a.b.optString("packageName"))) {
                            z4 = false;
                        } else {
                            bundle.putString("skuPackageName", ej0Var.a.b.optString("packageName"));
                            z4 = true;
                        }
                        Intent intent = activity.getIntent();
                        if (intent == null) {
                            xod.h("BillingClient", "Activity's intent is null.");
                        } else if (!TextUtils.isEmpty(intent.getStringExtra("PROXY_PACKAGE"))) {
                            String stringExtra = intent.getStringExtra("PROXY_PACKAGE");
                            bundle.putString("proxyPackage", stringExtra);
                            try {
                                bundle.putString("proxyPackageVersion", this.g.getPackageManager().getPackageInfo(stringExtra, 0).versionName);
                            } catch (PackageManager.NameNotFoundException unused) {
                                bundle.putString("proxyPackageVersion", "package not found");
                            }
                        }
                        final int i13 = (!this.r || endVar.isEmpty()) ? (this.p && z4) ? 15 : this.n ? 9 : 6 : 17;
                        final String str14 = str;
                        final ?? r4 = str2;
                        f = f(new Callable(i13, str14, r4, fj0Var, bundle) { // from class: apf
                            public final /* synthetic */ byte b;
                            public final /* synthetic */ String c;
                            public final /* synthetic */ String d;
                            public final /* synthetic */ Bundle e;

                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                this.e = bundle;
                            }

                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                Bundle c;
                                ggd ggdVar;
                                vi0 vi0Var = vi0.this;
                                byte b2 = this.b;
                                String str15 = this.c;
                                String str16 = this.d;
                                Bundle bundle2 = this.e;
                                try {
                                    synchronized (vi0Var.a) {
                                        ggdVar = vi0Var.i;
                                    }
                                    if (ggdVar == null) {
                                        return xod.c(op7.r1, qrd.h);
                                    }
                                    return ((vfd) ggdVar).b0(b2, vi0Var.g.getPackageName(), str15, str16, bundle2);
                                } catch (DeadObjectException e2) {
                                    gj0 gj0Var10 = qrd.h;
                                    String a2 = yqd.a(e2);
                                    c = xod.c(5, gj0Var10);
                                    if (a2 != null) {
                                        c.putString("ADDITIONAL_LOG_DETAILS", a2);
                                    }
                                    return c;
                                } catch (Exception e3) {
                                    gj0 gj0Var11 = qrd.f;
                                    String a3 = yqd.a(e3);
                                    c = xod.c(5, gj0Var11);
                                    if (a3 != null) {
                                        c.putString("ADDITIONAL_LOG_DETAILS", a3);
                                    }
                                    return c;
                                }
                            }
                        }, 5000L, null, this.e, e());
                        j3 = r4;
                        z5 = bundle;
                    } else {
                        j2 = j5;
                        z = false;
                        ?? r42 = str2;
                        f = f(new qcd(this, str, r42, (byte) 7), 5000L, null, this.e, e());
                        j3 = r42;
                    }
                    try {
                        if (f == null) {
                            try {
                                gj0 gj0Var10 = qrd.b;
                                A(25, gj0Var10, j2, z);
                                C(gj0Var10);
                                return gj0Var10;
                            } catch (CancellationException e2) {
                                e = e2;
                                z5 = z;
                                j3 = j2;
                                xod.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                                gj0 gj0Var11 = qrd.i;
                                B(4, gj0Var11, yqd.a(e), j3, z5);
                                C(gj0Var11);
                                return gj0Var11;
                            } catch (TimeoutException e3) {
                                e = e3;
                                z5 = z;
                                j3 = j2;
                                xod.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                                gj0 gj0Var112 = qrd.i;
                                B(4, gj0Var112, yqd.a(e), j3, z5);
                                C(gj0Var112);
                                return gj0Var112;
                            } catch (Exception e4) {
                                e = e4;
                                z5 = z;
                                j3 = j2;
                                xod.i("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
                                gj0 gj0Var12 = qrd.h;
                                B(5, gj0Var12, yqd.a(e), j3, z5);
                                C(gj0Var12);
                                return gj0Var12;
                            }
                        }
                        z5 = z;
                        j3 = j2;
                        Bundle bundle2 = (Bundle) f.get(5000L, TimeUnit.MILLISECONDS);
                        int a2 = xod.a("BillingClient", bundle2);
                        String f2 = xod.f("BillingClient", bundle2);
                        if (a2 == 0) {
                            Intent intent2 = new Intent(activity, (Class<?>) ProxyBillingActivity.class);
                            intent2.putExtra("BUY_INTENT", (PendingIntent) bundle2.getParcelable("BUY_INTENT"));
                            intent2.putExtra("billingClientTransactionId", j3);
                            intent2.putExtra("wasServiceAutoReconnected", z5);
                            activity.startActivity(intent2);
                            return qrd.g;
                        }
                        xod.h("BillingClient", "Unable to buy item, Error response code: " + a2);
                        gj0 a3 = qrd.a(a2, f2);
                        try {
                            if (bundle2 != null) {
                                try {
                                    obj = bundle2.get("LOG_REASON");
                                } catch (Throwable th) {
                                    xod.h("BillingClient", "Failed to get log reason from bundle: ".concat(String.valueOf(th.getMessage())));
                                }
                                if (obj != null) {
                                    if (obj instanceof Integer) {
                                        d = yqb.d(((Integer) obj).intValue());
                                        i = 1;
                                        if (d == i) {
                                            d = 23;
                                        }
                                        if (bundle2 != null) {
                                            try {
                                                String string = bundle2.getString("ADDITIONAL_LOG_DETAILS");
                                                z2 = z5 ? 1 : 0;
                                                i2 = d;
                                                j4 = j3;
                                                str3 = string;
                                            } catch (Throwable th2) {
                                                xod.h("BillingClient", "Failed to get additional log details from bundle: ".concat(String.valueOf(th2.getMessage())));
                                            }
                                            B(i2, a3, str3, j4, z2);
                                            C(a3);
                                            return a3;
                                        }
                                        z2 = z5 ? 1 : 0;
                                        i2 = d;
                                        j4 = j3;
                                        str3 = null;
                                        B(i2, a3, str3, j4, z2);
                                        C(a3);
                                        return a3;
                                    }
                                    xod.h("BillingClient", "Unexpected type for bundle log reason: " + obj.getClass().getName());
                                }
                            }
                            B(i2, a3, str3, j4, z2);
                            C(a3);
                            return a3;
                        } catch (CancellationException e5) {
                            e = e5;
                            j3 = j4;
                            z5 = z2;
                            xod.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                            gj0 gj0Var1122 = qrd.i;
                            B(4, gj0Var1122, yqd.a(e), j3, z5);
                            C(gj0Var1122);
                            return gj0Var1122;
                        } catch (TimeoutException e6) {
                            e = e6;
                            j3 = j4;
                            z5 = z2;
                            xod.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                            gj0 gj0Var11222 = qrd.i;
                            B(4, gj0Var11222, yqd.a(e), j3, z5);
                            C(gj0Var11222);
                            return gj0Var11222;
                        } catch (Exception e7) {
                            e = e7;
                            j3 = j4;
                            z5 = z2;
                            xod.i("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
                            gj0 gj0Var122 = qrd.h;
                            B(5, gj0Var122, yqd.a(e), j3, z5);
                            C(gj0Var122);
                            return gj0Var122;
                        }
                        i = 1;
                        d = 1;
                        if (d == i) {
                        }
                        if (bundle2 != null) {
                        }
                        z2 = z5 ? 1 : 0;
                        i2 = d;
                        j4 = j3;
                        str3 = null;
                    } catch (CancellationException e8) {
                        e = e8;
                        xod.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                        gj0 gj0Var112222 = qrd.i;
                        B(4, gj0Var112222, yqd.a(e), j3, z5);
                        C(gj0Var112222);
                        return gj0Var112222;
                    } catch (TimeoutException e9) {
                        e = e9;
                        xod.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                        gj0 gj0Var1122222 = qrd.i;
                        B(4, gj0Var1122222, yqd.a(e), j3, z5);
                        C(gj0Var1122222);
                        return gj0Var1122222;
                    } catch (Exception e10) {
                        e = e10;
                        xod.i("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
                        gj0 gj0Var1222 = qrd.h;
                        B(5, gj0Var1222, yqd.a(e), j3, z5);
                        C(gj0Var1222);
                        return gj0Var1222;
                    }
                } else {
                    a = qrd.g;
                    str = str5;
                }
                j = nextLong;
                gj0Var2 = a;
                str2 = str6;
                if (gj0Var2 != qrd.g) {
                }
            }
        }
        if (!this.m) {
            xod.h("BillingClient", "Current client doesn't support extra params for buy intent.");
            gj0 gj0Var13 = qrd.e;
            A(18, gj0Var13, nextLong, false);
            C(gj0Var13);
            return gj0Var13;
        }
        if (arrayList.size() <= 1) {
        }
        if (endVar.isEmpty()) {
        }
        if (((end) fj0Var.e).isEmpty()) {
        }
        j = nextLong;
        gj0Var2 = a;
        str2 = str6;
        if (gj0Var2 != qrd.g) {
        }
    }

    public void c(e29 e29Var, zg0 zg0Var) {
        if (f(new qcd(this, zg0Var, e29Var, (byte) 2), 30000L, new ttd(this, zg0Var, (byte) 15), r(), e()) == null) {
            gj0 u = u();
            x(25, 7, u);
            smd smdVar = end.b;
            ((cj0) zg0Var.b).b(u, npd.e);
        }
    }

    public void d(dj0 dj0Var) {
        l(dj0Var);
    }

    public final synchronized ExecutorService e() {
        ExecutorService executorService;
        executorService = this.z;
        if (executorService == null) {
            executorService = Executors.newFixedThreadPool(xod.a, new qs7(this));
            this.z = executorService;
        }
        return executorService;
    }

    public final void g(su2 su2Var, String str, gj0 gj0Var, int i, String str2, Exception exc) {
        xod.i("BillingClient", str2, exc);
        z(i, 4, gj0Var, yqd.a(exc));
        su2Var.d(gj0Var);
    }

    public final void h(fpe fpeVar) {
        try {
            nmb nmbVar = this.h;
            int i = this.l;
            nmbVar.getClass();
            try {
                ate ateVar = (ate) ((lte) nmbVar.b).g();
                ateVar.b();
                lte.p((lte) ateVar.b, i);
                nmbVar.b = (lte) ateVar.a();
                nmbVar.r(fpeVar);
            } catch (Throwable th) {
                xod.i("BillingLogger", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            xod.i("BillingClient", "Unable to log.", th2);
        }
    }

    public final void i(fqe fqeVar) {
        try {
            nmb nmbVar = this.h;
            int i = this.l;
            nmbVar.getClass();
            try {
                ate ateVar = (ate) ((lte) nmbVar.b).g();
                ateVar.b();
                lte.p((lte) ateVar.b, i);
                lte lteVar = (lte) ateVar.a();
                nmbVar.b = lteVar;
                try {
                    nmbVar.I(fqeVar, lteVar);
                } catch (Throwable th) {
                    xod.i("BillingLogger", "Unable to log.", th);
                }
            } catch (Throwable th2) {
                xod.i("BillingLogger", "Unable to log.", th2);
            }
        } catch (Throwable th3) {
            xod.i("BillingClient", "Unable to log.", th3);
        }
    }

    public final void j(int i, gj0 gj0Var) {
        try {
            int i2 = yqd.a;
            toe toeVar = (toe) yqd.b(i, 6, gj0Var, null, dse.b).g();
            vye r = dze.r();
            r.c(false);
            r.d();
            toeVar.d(r);
            h((fpe) toeVar.a());
        } catch (Throwable th) {
            xod.i("BillingClient", "Unable to log.", th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k(int i) {
        synchronized (this.a) {
            if (this.b == 3) {
                return;
            }
            byte b = this.b;
            xod.g("BillingClient", "Setting clientState from " + (b != 0 ? b != 1 ? b != 2 ? "CLOSED" : "CONNECTED" : "CONNECTING" : "DISCONNECTED") + " to " + (i != 0 ? i != 1 ? i != 2 ? "CLOSED" : "CONNECTED" : "CONNECTING" : "DISCONNECTED"));
            this.b = i;
        }
    }

    public final void l(wi0 wi0Var) {
        int i;
        gj0 gj0Var;
        gj0 gj0Var2;
        synchronized (this.a) {
            if (o()) {
                gj0Var = t();
            } else {
                if (this.b == 1) {
                    xod.h("BillingClient", "Client is already in the process of connecting to billing service.");
                    gj0Var2 = qrd.c;
                    j(37, gj0Var2);
                } else if (this.b == 3) {
                    xod.h("BillingClient", "Client was already closed and can't be reused. Please create another instance.");
                    gj0Var2 = qrd.h;
                    j(38, gj0Var2);
                } else {
                    k(1);
                    m();
                    xod.g("BillingClient", "Starting in-app billing setup.");
                    this.j = new wkd(this, wi0Var);
                    ild ildVar = this.j.b;
                    ildVar.c = 0L;
                    ildVar.b = false;
                    ildVar.a();
                    Intent intent = new Intent("com.android.vending.billing.InAppBillingService.BIND");
                    intent.setPackage("com.android.vending");
                    List<ResolveInfo> queryIntentServices = this.g.getPackageManager().queryIntentServices(intent, 0);
                    if (queryIntentServices == null || queryIntentServices.isEmpty()) {
                        i = 41;
                    } else {
                        ServiceInfo serviceInfo = queryIntentServices.get(0).serviceInfo;
                        i = 40;
                        if (serviceInfo != null) {
                            String str = serviceInfo.packageName;
                            String str2 = serviceInfo.name;
                            if (!Objects.equals(str, "com.android.vending") || str2 == null) {
                                xod.h("BillingClient", "The device doesn't have valid Play Store.");
                            } else {
                                ComponentName componentName = new ComponentName(str, str2);
                                Intent intent2 = new Intent(intent);
                                intent2.setComponent(componentName);
                                intent2.putExtra("playBillingLibraryVersion", this.c);
                                synchronized (this.a) {
                                    if (this.b == 2) {
                                        gj0Var = t();
                                    } else if (this.b != 1) {
                                        xod.h("BillingClient", "Client state no longer CONNECTING, returning service disconnected.");
                                        gj0Var2 = qrd.h;
                                        j(op7.p1, gj0Var2);
                                    } else {
                                        wkd wkdVar = this.j;
                                        if (this.g.bindService(intent2, wkdVar, 1)) {
                                            xod.g("BillingClient", "Service was bonded successfully.");
                                            gj0Var = null;
                                        } else {
                                            xod.h("BillingClient", "Connection to Billing service is blocked.");
                                            i = 39;
                                        }
                                    }
                                }
                            }
                        } else {
                            xod.h("BillingClient", "The device doesn't have valid Play Store.");
                        }
                    }
                    k(0);
                    xod.g("BillingClient", "Billing service unavailable on device.");
                    gj0 gj0Var3 = qrd.a;
                    j(i, gj0Var3);
                    gj0Var = gj0Var3;
                }
                gj0Var = gj0Var2;
            }
        }
        if (gj0Var != null) {
            wi0Var.a(gj0Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m() {
        synchronized (this.a) {
            if (this.j != null) {
                try {
                    this.g.unbindService(this.j);
                } catch (Throwable th) {
                    try {
                        xod.i("BillingClient", "There was an exception while unbinding service!", th);
                        this.i = null;
                        this.j = null;
                    } finally {
                        this.i = null;
                        this.j = null;
                    }
                }
            }
        }
    }

    public final boolean n() {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        oid oidVar = this.B;
        if (oidVar == null) {
            w3d.j("ticker");
            return false;
        }
        long a = oidVar.a();
        long j = 30000;
        int i = 1;
        long j2 = 30000;
        while (i <= 3) {
            try {
            } catch (Exception e) {
                if (e instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                xod.i("BillingClient", "Error during reconnection attempt: ", e);
            }
            if (Math.max(0L, j2) <= 0) {
                xod.h("BillingClient", "No time remaining for reconnection attempt.");
                return o();
            }
            xod.g("BillingClient", "Already connected or not opted into auto reconnection.");
            gj0 gj0Var = qrd.g;
            timeUnit.getClass();
            int i2 = gj0Var.a;
            if (i2 == 0) {
                xod.g("BillingClient", "Reconnection succeeded with result: " + i2);
                return o();
            }
            xod.h("BillingClient", "Reconnection failed with result: " + i2);
            j2 = j - (((oidVar.a() - a) + 0) / 1000000);
            long j3 = j;
            long pow = ((long) Math.pow(2.0d, i - 1)) * 1000;
            if (j2 < pow) {
                xod.h("BillingClient", "Reconnection failed due to timeout limit reached.");
                return o();
            }
            if (i < 3 && pow > 0) {
                try {
                    Thread.sleep(pow);
                    j2 = j3 - (((oidVar.a() - a) + 0) / 1000000);
                } catch (InterruptedException e2) {
                    Thread.currentThread().interrupt();
                    xod.i("BillingClient", "Error sleeping during reconnection attempt: ", e2);
                }
            }
            i++;
            j = j3;
        }
        xod.h("BillingClient", "Max retries reached.");
        return o();
    }

    public final boolean o() {
        boolean z;
        synchronized (this.a) {
            z = false;
            if (this.b == 2 && this.i != null && this.j != null) {
                z = true;
            }
        }
        return z;
    }

    public final Handler r() {
        return Looper.myLooper() == null ? this.e : new Handler(Looper.myLooper());
    }

    public final kq s(gj0 gj0Var, int i, String str, Exception exc) {
        xod.i("BillingClient", str, exc);
        z(i, 7, gj0Var, yqd.a(exc));
        return new kq(gj0Var.a, gj0Var.c, new ArrayList(), new ArrayList());
    }

    public final gj0 t() {
        xod.g("BillingClient", "Service connection is valid. No need to re-initialize.");
        npe s = fqe.s();
        s.b();
        fqe.r((fqe) s.b, 6);
        vye r = dze.r();
        r.b();
        dze.q((dze) r.b);
        r.c(false);
        r.d();
        s.b();
        fqe.q((fqe) s.b, (dze) r.a());
        i((fqe) s.a());
        return qrd.g;
    }

    public final gj0 u() {
        int[] iArr = {0, 3};
        synchronized (this.a) {
            for (int i = 0; i < 2; i++) {
                if (this.b == iArr[i]) {
                    return qrd.h;
                }
            }
            return qrd.f;
        }
    }

    public final nmb w(gj0 gj0Var, int i, String str, Exception exc) {
        z(i, 9, gj0Var, yqd.a(exc));
        xod.i("BillingClient", str, exc);
        return new nmb(gj0Var, null, (byte) 16);
    }

    public final void x(int i, int i2, gj0 gj0Var) {
        try {
            int i3 = yqd.a;
            h(yqd.b(i, i2, gj0Var, null, dse.b));
        } catch (Throwable th) {
            xod.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void y(int i, gj0 gj0Var, long j) {
        try {
            int i2 = yqd.a;
            try {
                this.h.s(yqd.b(i, 2, gj0Var, null, dse.b), this.l, j);
            } catch (Throwable th) {
                xod.i("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            xod.i("BillingClient", "Unable to log.", th2);
        }
    }

    public final void z(int i, int i2, gj0 gj0Var, String str) {
        try {
            int i3 = yqd.a;
            h(yqd.b(i, i2, gj0Var, str, dse.b));
        } catch (Throwable th) {
            xod.i("BillingClient", "Unable to log.", th);
        }
    }

    public vi0(dee deeVar, Context context, tk tkVar) {
        long nextLong = new Random().nextLong();
        this.A = Long.valueOf(nextLong);
        this.B = cjd.a;
        this.c = "8.0.0";
        String v = v();
        this.d = v;
        this.g = context.getApplicationContext();
        ate x = lte.x();
        x.b();
        lte.v((lte) x.b);
        if (v != null) {
            x.b();
            lte.w((lte) x.b, v);
        }
        String packageName = this.g.getPackageName();
        x.b();
        lte.t((lte) x.b, packageName);
        x.b();
        lte.q((lte) x.b, nextLong);
        x.b();
        lte.u((lte) x.b);
        int i = Build.VERSION.SDK_INT;
        x.b();
        lte.n((lte) x.b, i);
        x.c();
        try {
            int i2 = this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode;
            x.b();
            lte.o((lte) x.b, i2);
        } catch (Throwable th) {
            xod.i("BillingClient", "Error getting app version code.", th);
        }
        this.h = new nmb(this.g, (lte) x.a());
        xod.h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        this.f = new fj0(this.g, null, this.h);
        this.x = deeVar;
        this.g.getPackageName();
    }
}
