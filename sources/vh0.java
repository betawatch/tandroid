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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class vh0 {
    public final Long A;
    public final cid B;
    public final String c;
    public final String d;
    public volatile fi0 f;
    public final Context g;
    public final qkc h;
    public volatile ufd i;
    public volatile kkd j;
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
    public final pde x;
    public final boolean y;
    public ExecutorService z;
    public final Object a = new Object();
    public volatile byte b = 0;
    public final Handler e = new Handler(Looper.getMainLooper());
    public int l = 0;

    public vh0(pde pdeVar, Context context, di0 di0Var, sj sjVar) {
        long nextLong = new Random().nextLong();
        this.A = Long.valueOf(nextLong);
        this.B = qid.a;
        this.c = "8.0.0";
        String v = v();
        this.d = v;
        this.g = context.getApplicationContext();
        ose x = zse.x();
        x.b();
        zse.v((zse) x.b);
        if (v != null) {
            x.b();
            zse.w((zse) x.b, v);
        }
        String packageName = this.g.getPackageName();
        x.b();
        zse.t((zse) x.b, packageName);
        x.b();
        zse.q((zse) x.b, nextLong);
        x.b();
        zse.u((zse) x.b);
        int i = Build.VERSION.SDK_INT;
        x.b();
        zse.n((zse) x.b, i);
        x.c();
        try {
            int i2 = this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode;
            x.b();
            zse.o((zse) x.b, i2);
        } catch (Throwable th) {
            lod.i("BillingClient", "Error getting app version code.", th);
        }
        this.h = new qkc(this.g, (zse) x.a());
        if (di0Var == null) {
            lod.h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        }
        this.f = new fi0(this.g, di0Var, this.h);
        this.x = pdeVar;
        this.y = false;
        this.g.getPackageName();
    }

    public static Future f(Callable callable, long j, Runnable runnable, Handler handler, ExecutorService executorService) {
        try {
            Future submit = executorService.submit(callable);
            handler.postDelayed(new ftd(submit, runnable, (byte) 14), (long) (j * 0.95d));
            return submit;
        } catch (Exception e) {
            lod.i("BillingClient", "Async task throws exception!", e);
            return null;
        }
    }

    public static void p(vh0 vh0Var, int i) {
        if (i != 0) {
            vh0Var.k(0);
            return;
        }
        synchronized (vh0Var.a) {
            if (vh0Var.b == 3) {
                return;
            }
            vh0Var.k(2);
            fi0 fi0Var = vh0Var.f != null ? vh0Var.f : null;
            if (fi0Var != null) {
                boolean z = vh0Var.u;
                IntentFilter intentFilter = new IntentFilter("com.android.vending.billing.PURCHASES_UPDATED");
                IntentFilter intentFilter2 = new IntentFilter("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
                intentFilter2.addAction("com.android.vending.billing.ALTERNATIVE_BILLING");
                fi0Var.b = z;
                uif uifVar = (uif) fi0Var.f;
                Context context = (Context) fi0Var.a;
                uifVar.a(context, intentFilter2);
                boolean z2 = fi0Var.b;
                uif uifVar2 = (uif) fi0Var.e;
                if (z2) {
                    uifVar2.b(context, intentFilter);
                } else {
                    uifVar2.a(context, intentFilter);
                }
            }
        }
    }

    public static /* bridge */ /* synthetic */ boolean q(vh0 vh0Var) {
        boolean z;
        synchronized (vh0Var.a) {
            z = vh0Var.b == 1;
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

    public final void A(int i, gi0 gi0Var, long j, boolean z) {
        try {
            int i2 = mqd.a;
            try {
                this.h.m(mqd.b(i, 2, gi0Var, null, rre.b), this.l, j, z);
            } catch (Throwable th) {
                lod.i("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            lod.i("BillingClient", "Unable to log.", th2);
        }
    }

    public final void B(int i, gi0 gi0Var, String str, long j, boolean z) {
        try {
            int i2 = mqd.a;
            try {
                this.h.m(mqd.b(i, 2, gi0Var, str, rre.b), this.l, j, z);
            } catch (Throwable th) {
                lod.i("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            lod.i("BillingClient", "Unable to log.", th2);
        }
    }

    public final void C(gi0 gi0Var) {
        if (Thread.interrupted()) {
            return;
        }
        this.e.post(new ut4((Object) this, (Object) gi0Var, (byte) 16));
    }

    public void a(vt2 vt2Var, wt2 wt2Var) {
        if (f(new ecd(this, wt2Var, vt2Var, (byte) 1), 30000L, new ut4(this, wt2Var, vt2Var), r(), e()) == null) {
            gi0 u = u();
            x(25, 4, u);
            wt2Var.e(u);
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
    public gi0 b(Activity activity, final fi0 fi0Var) {
        String str;
        long j;
        String str2;
        gi0 gi0Var;
        zq8 zq8Var;
        gi0 gi0Var2;
        HashSet hashSet;
        gi0 a;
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
        if (this.f == null || ((di0) this.f.c) == null) {
            gi0 gi0Var3 = erd.o;
            y(12, gi0Var3, nextLong);
            return gi0Var3;
        }
        try {
            lod.g("BillingClient", "Already connected or not opted into auto reconnection.");
            gi0 gi0Var4 = erd.g;
            TimeUnit.MILLISECONDS.getClass();
            int i3 = gi0Var4.a;
            if (i3 == 0) {
                lod.g("BillingClient", "Reconnection succeeded with result: " + i3);
            } else {
                lod.h("BillingClient", "Reconnection failed with result: " + i3);
            }
        } catch (Exception e) {
            if (e instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            lod.i("BillingClient", "Error during reconnection attempt: ", e);
        }
        if (!o()) {
            gi0 gi0Var5 = erd.h;
            y(2, gi0Var5, nextLong);
            C(gi0Var5);
            return gi0Var5;
        }
        synchronized (this.a) {
            if (this.j != null) {
                this.j.getClass();
            }
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll((ArrayList) fi0Var.f);
        smd smdVar = (smd) fi0Var.e;
        Iterator it = arrayList.iterator();
        if ((it.hasNext() ? it.next() : null) != null) {
            wtb.o();
            return null;
        }
        gmd gmdVar = (gmd) smdVar.iterator();
        ei0 ei0Var = (ei0) (gmdVar.hasNext() ? gmdVar.next() : null);
        cr8 cr8Var = ei0Var.a;
        String str5 = cr8Var.c;
        String str6 = cr8Var.d;
        if (str6.equals("subs") && !this.k) {
            lod.h("BillingClient", "Current client doesn't support subscriptions.");
            gi0 gi0Var6 = erd.j;
            A(9, gi0Var6, nextLong, false);
            C(gi0Var6);
            return gi0Var6;
        }
        if (((String) fi0Var.a) == null && ((String) fi0Var.c) == null) {
            bnd bndVar = (bnd) fi0Var.d;
            bndVar.getClass();
            if (bndVar.a == 0 && !fi0Var.b) {
                smd smdVar2 = (smd) fi0Var.e;
                if (smdVar2 != null) {
                    int size = smdVar2.size();
                    for (int i4 = 0; i4 < size; i4++) {
                    }
                }
                if (arrayList.size() <= 1 && !this.q) {
                    lod.h("BillingClient", "Current client doesn't support multi-item purchases.");
                    gi0 gi0Var7 = erd.k;
                    A(19, gi0Var7, nextLong, false);
                    C(gi0Var7);
                    return gi0Var7;
                }
                if (smdVar.isEmpty() && !this.r) {
                    lod.h("BillingClient", "Current client doesn't support purchases with ProductDetails.");
                    gi0 gi0Var8 = erd.m;
                    A(20, gi0Var8, nextLong, false);
                    C(gi0Var8);
                    return gi0Var8;
                }
                if (((smd) fi0Var.e).isEmpty()) {
                    ei0 ei0Var2 = (ei0) ((smd) fi0Var.e).get(0);
                    int i5 = 1;
                    while (i5 < ((smd) fi0Var.e).size()) {
                        ei0 ei0Var3 = (ei0) ((smd) fi0Var.e).get(i5);
                        str = str5;
                        if (ei0Var3.a.d.equals(ei0Var2.a.d) || ei0Var3.a.d.equals("play_pass_subs")) {
                            i5++;
                            str5 = str;
                        } else {
                            a = erd.a(5, "All products should have same ProductType.");
                        }
                    }
                    str = str5;
                    cr8 cr8Var2 = ei0Var2.a;
                    String optString = cr8Var2.b.optString("packageName");
                    HashMap hashMap = new HashMap();
                    HashSet hashSet2 = new HashSet();
                    j = nextLong;
                    smd smdVar3 = (smd) fi0Var.e;
                    int size2 = smdVar3.size();
                    str2 = str6;
                    int i6 = 0;
                    while (true) {
                        if (i6 < size2) {
                            smd smdVar4 = smdVar3;
                            ei0 ei0Var4 = (ei0) smdVar3.get(i6);
                            int i7 = size2;
                            cr8 cr8Var3 = ei0Var4.a;
                            int i8 = i6;
                            ArrayList arrayList2 = cr8Var3.h;
                            String str7 = cr8Var3.c;
                            if (arrayList2 != null) {
                                hashSet = hashSet2;
                                if (ei0Var4.b == null) {
                                    gi0Var = erd.a(5, "offerToken is required for constructing ProductDetailsParams for subscriptions. Missing value for product id: " + str7);
                                    break;
                                }
                            } else {
                                hashSet = hashSet2;
                            }
                            if (hashMap.containsKey(str7)) {
                                gi0Var = erd.a(5, "ProductId can not be duplicated. Invalid product id: " + cr8Var3.c + ".");
                                break;
                            }
                            hashMap.put(cr8Var3.c, ei0Var4);
                            if (!cr8Var2.d.equals("play_pass_subs") && !cr8Var3.d.equals("play_pass_subs") && !optString.equals(cr8Var3.b.optString("packageName"))) {
                                gi0Var = erd.a(5, "All products must have the same package name.");
                                break;
                            }
                            i6 = i8 + 1;
                            size2 = i7;
                            smdVar3 = smdVar4;
                            hashSet2 = hashSet;
                        } else {
                            Iterator it2 = hashSet2.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    String str8 = (String) it2.next();
                                    if (hashMap.containsKey(str8)) {
                                        gi0Var = erd.a(5, "OldProductId must not be one of the products to be purchased. Invalid old product id: " + str8 + ".");
                                        break;
                                    }
                                } else {
                                    ArrayList arrayList3 = cr8Var2.i;
                                    String str9 = ei0Var2.b;
                                    if (str9 != null && arrayList3 != null) {
                                        int size3 = arrayList3.size();
                                        int i9 = 0;
                                        while (true) {
                                            if (i9 >= size3) {
                                                zq8Var = null;
                                                break;
                                            }
                                            Object obj2 = arrayList3.get(i9);
                                            i9++;
                                            zq8Var = (zq8) obj2;
                                            if (str9.equals(zq8Var.d)) {
                                                break;
                                            }
                                        }
                                        if (zq8Var != null && zq8Var.g != null) {
                                            gi0Var = erd.a(5, "Both autoPayDetails and autoPayBalanceThreshold is required for constructing ProductDetailsParams for autopay.");
                                        }
                                    }
                                    gi0Var = erd.g;
                                }
                            }
                        }
                    }
                    gi0Var2 = gi0Var;
                    if (gi0Var2 != erd.g) {
                        A(ep7.s1, gi0Var2, j, false);
                        C(gi0Var2);
                        return gi0Var2;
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
                        int i10 = lod.a;
                        z = false;
                        final ?? bundle = new Bundle();
                        lod.b(bundle, str10, str11, longValue);
                        bundle.putLong("billingClientTransactionId", j5);
                        byte b = ((bnd) fi0Var.d).a;
                        if (b != 0) {
                            bundle.putInt("prorationMode", b);
                        }
                        if (!TextUtils.isEmpty((String) fi0Var.a)) {
                            bundle.putString("accountId", (String) fi0Var.a);
                        }
                        if (!TextUtils.isEmpty((String) fi0Var.c)) {
                            bundle.putString("obfuscatedProfileId", (String) fi0Var.c);
                        }
                        if (!TextUtils.isEmpty((String) ((bnd) fi0Var.d).b)) {
                            bundle.putString("oldSkuPurchaseToken", (String) ((bnd) fi0Var.d).b);
                        }
                        ((bnd) fi0Var.d).getClass();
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
                        gmd listIterator = ((smd) fi0Var.e).listIterator(0);
                        while (listIterator.hasNext()) {
                        }
                        if (!arrayList4.isEmpty()) {
                            dxd n = kxd.n();
                            n.b();
                            kxd.o((kxd) n.b, arrayList4);
                            bundle.putByteArray("subscriptionProductReplacementParamsList", ((kxd) n.a()).a());
                        }
                        if (arrayList.isEmpty()) {
                            ArrayList arrayList5 = new ArrayList(smdVar.size() - 1);
                            ArrayList arrayList6 = new ArrayList(smdVar.size() - 1);
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = new ArrayList();
                            ArrayList arrayList10 = new ArrayList();
                            int i11 = 0;
                            while (i11 < smdVar.size()) {
                                ei0 ei0Var5 = (ei0) smdVar.get(i11);
                                cr8 cr8Var4 = ei0Var5.a;
                                long j6 = j5;
                                if (!cr8Var4.f.isEmpty()) {
                                    arrayList7.add(cr8Var4.f);
                                }
                                arrayList8.add(ei0Var5.b);
                                String str12 = cr8Var4.g;
                                ArrayList arrayList11 = cr8Var4.i;
                                if (arrayList11 != null && !arrayList11.isEmpty()) {
                                    ArrayList arrayList12 = cr8Var4.i;
                                    int size4 = arrayList12.size();
                                    int i12 = 0;
                                    while (i12 < size4) {
                                        Object obj3 = arrayList12.get(i12);
                                        i12++;
                                        ArrayList arrayList13 = arrayList12;
                                        zq8 zq8Var2 = (zq8) obj3;
                                        String str13 = str12;
                                        if (!TextUtils.isEmpty(zq8Var2.f)) {
                                            str4 = zq8Var2.f;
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
                                    arrayList5.add(((ei0) smdVar.get(i11)).a.c);
                                    arrayList6.add(((ei0) smdVar.get(i11)).a.d);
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
                                throw uv6.l(it3);
                            }
                            if (!arrayList14.isEmpty()) {
                                bundle.putStringArrayList("skuDetailsTokens", arrayList14);
                            }
                            if (arrayList.size() > 1) {
                                ArrayList arrayList15 = new ArrayList(arrayList.size() - 1);
                                ArrayList arrayList16 = new ArrayList(arrayList.size() - 1);
                                if (1 < arrayList.size()) {
                                    arrayList.get(1).getClass();
                                    wtb.o();
                                    return null;
                                }
                                bundle.putStringArrayList("additionalSkus", arrayList15);
                                bundle.putStringArrayList("additionalSkuTypes", arrayList16);
                            }
                            j2 = j5;
                        }
                        if (bundle.containsKey("SKU_OFFER_ID_TOKEN_LIST") && !this.o) {
                            gi0 gi0Var9 = erd.l;
                            A(21, gi0Var9, j2, false);
                            C(gi0Var9);
                            return gi0Var9;
                        }
                        if (TextUtils.isEmpty(ei0Var.a.b.optString("packageName"))) {
                            z4 = false;
                        } else {
                            bundle.putString("skuPackageName", ei0Var.a.b.optString("packageName"));
                            z4 = true;
                        }
                        Intent intent = activity.getIntent();
                        if (intent == null) {
                            lod.h("BillingClient", "Activity's intent is null.");
                        } else if (!TextUtils.isEmpty(intent.getStringExtra("PROXY_PACKAGE"))) {
                            String stringExtra = intent.getStringExtra("PROXY_PACKAGE");
                            bundle.putString("proxyPackage", stringExtra);
                            try {
                                bundle.putString("proxyPackageVersion", this.g.getPackageManager().getPackageInfo(stringExtra, 0).versionName);
                            } catch (PackageManager.NameNotFoundException unused) {
                                bundle.putString("proxyPackageVersion", "package not found");
                            }
                        }
                        final int i13 = (!this.r || smdVar.isEmpty()) ? (this.p && z4) ? 15 : this.n ? 9 : 6 : 17;
                        final String str14 = str;
                        final ?? r4 = str2;
                        f = f(new Callable(i13, str14, r4, fi0Var, bundle) { // from class: oof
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
                                ufd ufdVar;
                                vh0 vh0Var = vh0.this;
                                byte b2 = this.b;
                                String str15 = this.c;
                                String str16 = this.d;
                                Bundle bundle2 = this.e;
                                try {
                                    synchronized (vh0Var.a) {
                                        ufdVar = vh0Var.i;
                                    }
                                    if (ufdVar == null) {
                                        return lod.c(ep7.r1, erd.h);
                                    }
                                    return ((jfd) ufdVar).b0(b2, vh0Var.g.getPackageName(), str15, str16, bundle2);
                                } catch (DeadObjectException e2) {
                                    gi0 gi0Var10 = erd.h;
                                    String a2 = mqd.a(e2);
                                    c = lod.c(5, gi0Var10);
                                    if (a2 != null) {
                                        c.putString("ADDITIONAL_LOG_DETAILS", a2);
                                    }
                                    return c;
                                } catch (Exception e3) {
                                    gi0 gi0Var11 = erd.f;
                                    String a3 = mqd.a(e3);
                                    c = lod.c(5, gi0Var11);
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
                        f = f(new ecd(this, str, r42, (byte) 7), 5000L, null, this.e, e());
                        j3 = r42;
                    }
                    try {
                        if (f == null) {
                            try {
                                gi0 gi0Var10 = erd.b;
                                A(25, gi0Var10, j2, z);
                                C(gi0Var10);
                                return gi0Var10;
                            } catch (CancellationException e2) {
                                e = e2;
                                z5 = z;
                                j3 = j2;
                                lod.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                                gi0 gi0Var11 = erd.i;
                                B(4, gi0Var11, mqd.a(e), j3, z5);
                                C(gi0Var11);
                                return gi0Var11;
                            } catch (TimeoutException e3) {
                                e = e3;
                                z5 = z;
                                j3 = j2;
                                lod.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                                gi0 gi0Var112 = erd.i;
                                B(4, gi0Var112, mqd.a(e), j3, z5);
                                C(gi0Var112);
                                return gi0Var112;
                            } catch (Exception e4) {
                                e = e4;
                                z5 = z;
                                j3 = j2;
                                lod.i("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
                                gi0 gi0Var12 = erd.h;
                                B(5, gi0Var12, mqd.a(e), j3, z5);
                                C(gi0Var12);
                                return gi0Var12;
                            }
                        }
                        z5 = z;
                        j3 = j2;
                        Bundle bundle2 = (Bundle) f.get(5000L, TimeUnit.MILLISECONDS);
                        int a2 = lod.a("BillingClient", bundle2);
                        String f2 = lod.f("BillingClient", bundle2);
                        if (a2 == 0) {
                            Intent intent2 = new Intent(activity, (Class<?>) ProxyBillingActivity.class);
                            intent2.putExtra("BUY_INTENT", (PendingIntent) bundle2.getParcelable("BUY_INTENT"));
                            intent2.putExtra("billingClientTransactionId", j3);
                            intent2.putExtra("wasServiceAutoReconnected", z5);
                            activity.startActivity(intent2);
                            return erd.g;
                        }
                        lod.h("BillingClient", "Unable to buy item, Error response code: " + a2);
                        gi0 a3 = erd.a(a2, f2);
                        try {
                            if (bundle2 != null) {
                                try {
                                    obj = bundle2.get("LOG_REASON");
                                } catch (Throwable th) {
                                    lod.h("BillingClient", "Failed to get log reason from bundle: ".concat(String.valueOf(th.getMessage())));
                                }
                                if (obj != null) {
                                    if (obj instanceof Integer) {
                                        d = mqb.d(((Integer) obj).intValue());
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
                                                lod.h("BillingClient", "Failed to get additional log details from bundle: ".concat(String.valueOf(th2.getMessage())));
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
                                    lod.h("BillingClient", "Unexpected type for bundle log reason: " + obj.getClass().getName());
                                }
                            }
                            B(i2, a3, str3, j4, z2);
                            C(a3);
                            return a3;
                        } catch (CancellationException e5) {
                            e = e5;
                            j3 = j4;
                            z5 = z2;
                            lod.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                            gi0 gi0Var1122 = erd.i;
                            B(4, gi0Var1122, mqd.a(e), j3, z5);
                            C(gi0Var1122);
                            return gi0Var1122;
                        } catch (TimeoutException e6) {
                            e = e6;
                            j3 = j4;
                            z5 = z2;
                            lod.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                            gi0 gi0Var11222 = erd.i;
                            B(4, gi0Var11222, mqd.a(e), j3, z5);
                            C(gi0Var11222);
                            return gi0Var11222;
                        } catch (Exception e7) {
                            e = e7;
                            j3 = j4;
                            z5 = z2;
                            lod.i("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
                            gi0 gi0Var122 = erd.h;
                            B(5, gi0Var122, mqd.a(e), j3, z5);
                            C(gi0Var122);
                            return gi0Var122;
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
                        lod.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                        gi0 gi0Var112222 = erd.i;
                        B(4, gi0Var112222, mqd.a(e), j3, z5);
                        C(gi0Var112222);
                        return gi0Var112222;
                    } catch (TimeoutException e9) {
                        e = e9;
                        lod.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                        gi0 gi0Var1122222 = erd.i;
                        B(4, gi0Var1122222, mqd.a(e), j3, z5);
                        C(gi0Var1122222);
                        return gi0Var1122222;
                    } catch (Exception e10) {
                        e = e10;
                        lod.i("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
                        gi0 gi0Var1222 = erd.h;
                        B(5, gi0Var1222, mqd.a(e), j3, z5);
                        C(gi0Var1222);
                        return gi0Var1222;
                    }
                } else {
                    a = erd.g;
                    str = str5;
                }
                j = nextLong;
                gi0Var2 = a;
                str2 = str6;
                if (gi0Var2 != erd.g) {
                }
            }
        }
        if (!this.m) {
            lod.h("BillingClient", "Current client doesn't support extra params for buy intent.");
            gi0 gi0Var13 = erd.e;
            A(18, gi0Var13, nextLong, false);
            C(gi0Var13);
            return gi0Var13;
        }
        if (arrayList.size() <= 1) {
        }
        if (smdVar.isEmpty()) {
        }
        if (((smd) fi0Var.e).isEmpty()) {
        }
        j = nextLong;
        gi0Var2 = a;
        str2 = str6;
        if (gi0Var2 != erd.g) {
        }
    }

    public void c(t29 t29Var, tg0 tg0Var) {
        if (f(new ecd(this, tg0Var, t29Var, (byte) 2), 30000L, new ftd(this, tg0Var, (byte) 15), r(), e()) == null) {
            gi0 u = u();
            x(25, 7, u);
            gmd gmdVar = smd.b;
            ((ci0) tg0Var.b).b(u, bpd.e);
        }
    }

    public void d(di0 di0Var) {
        l(di0Var);
    }

    public final synchronized ExecutorService e() {
        ExecutorService executorService;
        executorService = this.z;
        if (executorService == null) {
            executorService = Executors.newFixedThreadPool(lod.a, new fs7(this));
            this.z = executorService;
        }
        return executorService;
    }

    public final void g(wt2 wt2Var, String str, gi0 gi0Var, int i, String str2, Exception exc) {
        lod.i("BillingClient", str2, exc);
        z(i, 4, gi0Var, mqd.a(exc));
        wt2Var.e(gi0Var);
    }

    public final void h(toe toeVar) {
        try {
            qkc qkcVar = this.h;
            int i = this.l;
            qkcVar.getClass();
            try {
                ose oseVar = (ose) ((zse) qkcVar.b).g();
                oseVar.b();
                zse.p((zse) oseVar.b, i);
                qkcVar.b = (zse) oseVar.a();
                qkcVar.h(toeVar);
            } catch (Throwable th) {
                lod.i("BillingLogger", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            lod.i("BillingClient", "Unable to log.", th2);
        }
    }

    public final void i(tpe tpeVar) {
        try {
            qkc qkcVar = this.h;
            int i = this.l;
            qkcVar.getClass();
            try {
                ose oseVar = (ose) ((zse) qkcVar.b).g();
                oseVar.b();
                zse.p((zse) oseVar.b, i);
                zse zseVar = (zse) oseVar.a();
                qkcVar.b = zseVar;
                try {
                    qkcVar.r(tpeVar, zseVar);
                } catch (Throwable th) {
                    lod.i("BillingLogger", "Unable to log.", th);
                }
            } catch (Throwable th2) {
                lod.i("BillingLogger", "Unable to log.", th2);
            }
        } catch (Throwable th3) {
            lod.i("BillingClient", "Unable to log.", th3);
        }
    }

    public final void j(int i, gi0 gi0Var) {
        try {
            int i2 = mqd.a;
            hoe hoeVar = (hoe) mqd.b(i, 6, gi0Var, null, rre.b).g();
            jye r = rye.r();
            r.c(false);
            r.d();
            hoeVar.d(r);
            h((toe) hoeVar.a());
        } catch (Throwable th) {
            lod.i("BillingClient", "Unable to log.", th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k(int i) {
        synchronized (this.a) {
            if (this.b == 3) {
                return;
            }
            byte b = this.b;
            lod.g("BillingClient", "Setting clientState from " + (b != 0 ? b != 1 ? b != 2 ? "CLOSED" : "CONNECTED" : "CONNECTING" : "DISCONNECTED") + " to " + (i != 0 ? i != 1 ? i != 2 ? "CLOSED" : "CONNECTED" : "CONNECTING" : "DISCONNECTED"));
            this.b = i;
        }
    }

    public final void l(wh0 wh0Var) {
        int i;
        gi0 gi0Var;
        gi0 gi0Var2;
        synchronized (this.a) {
            if (o()) {
                gi0Var = t();
            } else {
                if (this.b == 1) {
                    lod.h("BillingClient", "Client is already in the process of connecting to billing service.");
                    gi0Var2 = erd.c;
                    j(37, gi0Var2);
                } else if (this.b == 3) {
                    lod.h("BillingClient", "Client was already closed and can't be reused. Please create another instance.");
                    gi0Var2 = erd.h;
                    j(38, gi0Var2);
                } else {
                    k(1);
                    m();
                    lod.g("BillingClient", "Starting in-app billing setup.");
                    this.j = new kkd(this, wh0Var);
                    wkd wkdVar = this.j.b;
                    wkdVar.c = 0L;
                    wkdVar.b = false;
                    wkdVar.a();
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
                                lod.h("BillingClient", "The device doesn't have valid Play Store.");
                            } else {
                                ComponentName componentName = new ComponentName(str, str2);
                                Intent intent2 = new Intent(intent);
                                intent2.setComponent(componentName);
                                intent2.putExtra("playBillingLibraryVersion", this.c);
                                synchronized (this.a) {
                                    if (this.b == 2) {
                                        gi0Var = t();
                                    } else if (this.b != 1) {
                                        lod.h("BillingClient", "Client state no longer CONNECTING, returning service disconnected.");
                                        gi0Var2 = erd.h;
                                        j(ep7.p1, gi0Var2);
                                    } else {
                                        kkd kkdVar = this.j;
                                        if (this.g.bindService(intent2, kkdVar, 1)) {
                                            lod.g("BillingClient", "Service was bonded successfully.");
                                            gi0Var = null;
                                        } else {
                                            lod.h("BillingClient", "Connection to Billing service is blocked.");
                                            i = 39;
                                        }
                                    }
                                }
                            }
                        } else {
                            lod.h("BillingClient", "The device doesn't have valid Play Store.");
                        }
                    }
                    k(0);
                    lod.g("BillingClient", "Billing service unavailable on device.");
                    gi0 gi0Var3 = erd.a;
                    j(i, gi0Var3);
                    gi0Var = gi0Var3;
                }
                gi0Var = gi0Var2;
            }
        }
        if (gi0Var != null) {
            wh0Var.a(gi0Var);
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
                        lod.i("BillingClient", "There was an exception while unbinding service!", th);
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
        cid cidVar = this.B;
        if (cidVar == null) {
            m6d.h("ticker");
            return false;
        }
        long a = cidVar.a();
        long j = 30000;
        int i = 1;
        long j2 = 30000;
        while (i <= 3) {
            try {
            } catch (Exception e) {
                if (e instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                lod.i("BillingClient", "Error during reconnection attempt: ", e);
            }
            if (Math.max(0L, j2) <= 0) {
                lod.h("BillingClient", "No time remaining for reconnection attempt.");
                return o();
            }
            lod.g("BillingClient", "Already connected or not opted into auto reconnection.");
            gi0 gi0Var = erd.g;
            timeUnit.getClass();
            int i2 = gi0Var.a;
            if (i2 == 0) {
                lod.g("BillingClient", "Reconnection succeeded with result: " + i2);
                return o();
            }
            lod.h("BillingClient", "Reconnection failed with result: " + i2);
            j2 = j - (((cidVar.a() - a) + 0) / 1000000);
            long j3 = j;
            long pow = ((long) Math.pow(2.0d, i - 1)) * 1000;
            if (j2 < pow) {
                lod.h("BillingClient", "Reconnection failed due to timeout limit reached.");
                return o();
            }
            if (i < 3 && pow > 0) {
                try {
                    Thread.sleep(pow);
                    j2 = j3 - (((cidVar.a() - a) + 0) / 1000000);
                } catch (InterruptedException e2) {
                    Thread.currentThread().interrupt();
                    lod.i("BillingClient", "Error sleeping during reconnection attempt: ", e2);
                }
            }
            i++;
            j = j3;
        }
        lod.h("BillingClient", "Max retries reached.");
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

    public final kp s(gi0 gi0Var, int i, String str, Exception exc) {
        lod.i("BillingClient", str, exc);
        z(i, 7, gi0Var, mqd.a(exc));
        return new kp(gi0Var.a, gi0Var.c, new ArrayList(), new ArrayList());
    }

    public final gi0 t() {
        lod.g("BillingClient", "Service connection is valid. No need to re-initialize.");
        bpe s = tpe.s();
        s.b();
        tpe.r((tpe) s.b, 6);
        jye r = rye.r();
        r.b();
        rye.q((rye) r.b);
        r.c(false);
        r.d();
        s.b();
        tpe.q((tpe) s.b, (rye) r.a());
        i((tpe) s.a());
        return erd.g;
    }

    public final gi0 u() {
        int[] iArr = {0, 3};
        synchronized (this.a) {
            for (int i = 0; i < 2; i++) {
                if (this.b == iArr[i]) {
                    return erd.h;
                }
            }
            return erd.f;
        }
    }

    public final qkc w(gi0 gi0Var, int i, String str, Exception exc) {
        z(i, 9, gi0Var, mqd.a(exc));
        lod.i("BillingClient", str, exc);
        return new qkc(gi0Var, null, (byte) 14);
    }

    public final void x(int i, int i2, gi0 gi0Var) {
        try {
            int i3 = mqd.a;
            h(mqd.b(i, i2, gi0Var, null, rre.b));
        } catch (Throwable th) {
            lod.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void y(int i, gi0 gi0Var, long j) {
        try {
            int i2 = mqd.a;
            try {
                this.h.i(mqd.b(i, 2, gi0Var, null, rre.b), this.l, j);
            } catch (Throwable th) {
                lod.i("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            lod.i("BillingClient", "Unable to log.", th2);
        }
    }

    public final void z(int i, int i2, gi0 gi0Var, String str) {
        try {
            int i3 = mqd.a;
            h(mqd.b(i, i2, gi0Var, str, rre.b));
        } catch (Throwable th) {
            lod.i("BillingClient", "Unable to log.", th);
        }
    }

    public vh0(pde pdeVar, Context context, sj sjVar) {
        long nextLong = new Random().nextLong();
        this.A = Long.valueOf(nextLong);
        this.B = qid.a;
        this.c = "8.0.0";
        String v = v();
        this.d = v;
        this.g = context.getApplicationContext();
        ose x = zse.x();
        x.b();
        zse.v((zse) x.b);
        if (v != null) {
            x.b();
            zse.w((zse) x.b, v);
        }
        String packageName = this.g.getPackageName();
        x.b();
        zse.t((zse) x.b, packageName);
        x.b();
        zse.q((zse) x.b, nextLong);
        x.b();
        zse.u((zse) x.b);
        int i = Build.VERSION.SDK_INT;
        x.b();
        zse.n((zse) x.b, i);
        x.c();
        try {
            int i2 = this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode;
            x.b();
            zse.o((zse) x.b, i2);
        } catch (Throwable th) {
            lod.i("BillingClient", "Error getting app version code.", th);
        }
        this.h = new qkc(this.g, (zse) x.a());
        lod.h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        this.f = new fi0(this.g, null, this.h);
        this.x = pdeVar;
        this.g.getPackageName();
    }
}
