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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public class vh0 {
    public final Long A;
    public final ujd B;
    public final String c;
    public final String d;
    public volatile fi0 f;
    public final Context g;
    public final ylc h;
    public volatile mhd i;
    public volatile cmd j;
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
    public final jfe x;
    public final boolean y;
    public ExecutorService z;
    public final Object a = new Object();
    public volatile byte b = 0;
    public final Handler e = new Handler(Looper.getMainLooper());
    public int l = 0;

    public vh0(jfe jfeVar, Context context, di0 di0Var, tj tjVar) {
        long nextLong = new Random().nextLong();
        this.A = Long.valueOf(nextLong);
        this.B = ikd.a;
        this.c = "8.0.0";
        String v = v();
        this.d = v;
        this.g = context.getApplicationContext();
        hue x = sue.x();
        x.b();
        sue.v((sue) x.b);
        if (v != null) {
            x.b();
            sue.w((sue) x.b, v);
        }
        String packageName = this.g.getPackageName();
        x.b();
        sue.t((sue) x.b, packageName);
        x.b();
        sue.q((sue) x.b, nextLong);
        x.b();
        sue.u((sue) x.b);
        int i = Build.VERSION.SDK_INT;
        x.b();
        sue.n((sue) x.b, i);
        x.c();
        try {
            int i2 = this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode;
            x.b();
            sue.o((sue) x.b, i2);
        } catch (Throwable th) {
            dqd.i("BillingClient", "Error getting app version code.", th);
        }
        this.h = new ylc(this.g, (sue) x.a());
        if (di0Var == null) {
            dqd.h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        }
        this.f = new fi0(this.g, di0Var, this.h);
        this.x = jfeVar;
        this.y = false;
        this.g.getPackageName();
    }

    public static Future f(Callable callable, long j, Runnable runnable, Handler handler, ExecutorService executorService) {
        try {
            Future submit = executorService.submit(callable);
            handler.postDelayed(new avd(submit, runnable, (byte) 14), (long) (j * 0.95d));
            return submit;
        } catch (Exception e) {
            dqd.i("BillingClient", "Async task throws exception!", e);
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
                mkf mkfVar = (mkf) fi0Var.f;
                Context context = (Context) fi0Var.a;
                mkfVar.a(context, intentFilter2);
                boolean z2 = fi0Var.b;
                mkf mkfVar2 = (mkf) fi0Var.e;
                if (z2) {
                    mkfVar2.b(context, intentFilter);
                } else {
                    mkfVar2.a(context, intentFilter);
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
            int i2 = esd.a;
            try {
                this.h.m(esd.b(i, 2, gi0Var, null, kte.b), this.l, j, z);
            } catch (Throwable th) {
                dqd.i("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            dqd.i("BillingClient", "Unable to log.", th2);
        }
    }

    public final void B(int i, gi0 gi0Var, String str, long j, boolean z) {
        try {
            int i2 = esd.a;
            try {
                this.h.m(esd.b(i, 2, gi0Var, str, kte.b), this.l, j, z);
            } catch (Throwable th) {
                dqd.i("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            dqd.i("BillingClient", "Unable to log.", th2);
        }
    }

    public final void C(gi0 gi0Var) {
        if (Thread.interrupted()) {
            return;
        }
        this.e.post(new zt4((Object) this, (Object) gi0Var, (byte) 16));
    }

    public void a(vt2 vt2Var, wt2 wt2Var) {
        if (f(new wdd(this, wt2Var, vt2Var, (byte) 1), 30000L, new zt4(this, wt2Var, vt2Var), r(), e()) == null) {
            gi0 u = u();
            x(25, 4, u);
            wt2Var.d(u);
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
        is8 is8Var;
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
            gi0 gi0Var3 = wsd.o;
            y(12, gi0Var3, nextLong);
            return gi0Var3;
        }
        try {
            dqd.g("BillingClient", "Already connected or not opted into auto reconnection.");
            gi0 gi0Var4 = wsd.g;
            TimeUnit.MILLISECONDS.getClass();
            int i3 = gi0Var4.a;
            if (i3 == 0) {
                dqd.g("BillingClient", "Reconnection succeeded with result: " + i3);
            } else {
                dqd.h("BillingClient", "Reconnection failed with result: " + i3);
            }
        } catch (Exception e) {
            if (e instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            dqd.i("BillingClient", "Error during reconnection attempt: ", e);
        }
        if (!o()) {
            gi0 gi0Var5 = wsd.h;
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
        kod kodVar = (kod) fi0Var.e;
        Iterator it = arrayList.iterator();
        if ((it.hasNext() ? it.next() : null) != null) {
            fhc.d();
            return null;
        }
        ynd yndVar = (ynd) kodVar.iterator();
        ei0 ei0Var = (ei0) (yndVar.hasNext() ? yndVar.next() : null);
        ls8 ls8Var = ei0Var.a;
        String str5 = ls8Var.c;
        String str6 = ls8Var.d;
        if (str6.equals("subs") && !this.k) {
            dqd.h("BillingClient", "Current client doesn't support subscriptions.");
            gi0 gi0Var6 = wsd.j;
            A(9, gi0Var6, nextLong, false);
            C(gi0Var6);
            return gi0Var6;
        }
        if (((String) fi0Var.a) == null && ((String) fi0Var.c) == null) {
            tod todVar = (tod) fi0Var.d;
            todVar.getClass();
            if (todVar.a == 0 && !fi0Var.b) {
                kod kodVar2 = (kod) fi0Var.e;
                if (kodVar2 != null) {
                    int size = kodVar2.size();
                    for (int i4 = 0; i4 < size; i4++) {
                    }
                }
                if (arrayList.size() <= 1 && !this.q) {
                    dqd.h("BillingClient", "Current client doesn't support multi-item purchases.");
                    gi0 gi0Var7 = wsd.k;
                    A(19, gi0Var7, nextLong, false);
                    C(gi0Var7);
                    return gi0Var7;
                }
                if (kodVar.isEmpty() && !this.r) {
                    dqd.h("BillingClient", "Current client doesn't support purchases with ProductDetails.");
                    gi0 gi0Var8 = wsd.m;
                    A(20, gi0Var8, nextLong, false);
                    C(gi0Var8);
                    return gi0Var8;
                }
                if (((kod) fi0Var.e).isEmpty()) {
                    ei0 ei0Var2 = (ei0) ((kod) fi0Var.e).get(0);
                    int i5 = 1;
                    while (i5 < ((kod) fi0Var.e).size()) {
                        ei0 ei0Var3 = (ei0) ((kod) fi0Var.e).get(i5);
                        str = str5;
                        if (ei0Var3.a.d.equals(ei0Var2.a.d) || ei0Var3.a.d.equals("play_pass_subs")) {
                            i5++;
                            str5 = str;
                        } else {
                            a = wsd.a(5, "All products should have same ProductType.");
                        }
                    }
                    str = str5;
                    ls8 ls8Var2 = ei0Var2.a;
                    String optString = ls8Var2.b.optString("packageName");
                    HashMap hashMap = new HashMap();
                    HashSet hashSet2 = new HashSet();
                    j = nextLong;
                    kod kodVar3 = (kod) fi0Var.e;
                    int size2 = kodVar3.size();
                    str2 = str6;
                    int i6 = 0;
                    while (true) {
                        if (i6 < size2) {
                            kod kodVar4 = kodVar3;
                            ei0 ei0Var4 = (ei0) kodVar3.get(i6);
                            int i7 = size2;
                            ls8 ls8Var3 = ei0Var4.a;
                            int i8 = i6;
                            ArrayList arrayList2 = ls8Var3.h;
                            String str7 = ls8Var3.c;
                            if (arrayList2 != null) {
                                hashSet = hashSet2;
                                if (ei0Var4.b == null) {
                                    gi0Var = wsd.a(5, "offerToken is required for constructing ProductDetailsParams for subscriptions. Missing value for product id: " + str7);
                                    break;
                                }
                            } else {
                                hashSet = hashSet2;
                            }
                            if (hashMap.containsKey(str7)) {
                                gi0Var = wsd.a(5, "ProductId can not be duplicated. Invalid product id: " + ls8Var3.c + ".");
                                break;
                            }
                            hashMap.put(ls8Var3.c, ei0Var4);
                            if (!ls8Var2.d.equals("play_pass_subs") && !ls8Var3.d.equals("play_pass_subs") && !optString.equals(ls8Var3.b.optString("packageName"))) {
                                gi0Var = wsd.a(5, "All products must have the same package name.");
                                break;
                            }
                            i6 = i8 + 1;
                            size2 = i7;
                            kodVar3 = kodVar4;
                            hashSet2 = hashSet;
                        } else {
                            Iterator it2 = hashSet2.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    String str8 = (String) it2.next();
                                    if (hashMap.containsKey(str8)) {
                                        gi0Var = wsd.a(5, "OldProductId must not be one of the products to be purchased. Invalid old product id: " + str8 + ".");
                                        break;
                                    }
                                } else {
                                    ArrayList arrayList3 = ls8Var2.i;
                                    String str9 = ei0Var2.b;
                                    if (str9 != null && arrayList3 != null) {
                                        int size3 = arrayList3.size();
                                        int i9 = 0;
                                        while (true) {
                                            if (i9 >= size3) {
                                                is8Var = null;
                                                break;
                                            }
                                            Object obj2 = arrayList3.get(i9);
                                            i9++;
                                            is8Var = (is8) obj2;
                                            if (str9.equals(is8Var.d)) {
                                                break;
                                            }
                                        }
                                        if (is8Var != null && is8Var.g != null) {
                                            gi0Var = wsd.a(5, "Both autoPayDetails and autoPayBalanceThreshold is required for constructing ProductDetailsParams for autopay.");
                                        }
                                    }
                                    gi0Var = wsd.g;
                                }
                            }
                        }
                    }
                    gi0Var2 = gi0Var;
                    if (gi0Var2 != wsd.g) {
                        A(lq7.s1, gi0Var2, j, false);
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
                        int i10 = dqd.a;
                        z = false;
                        final ?? bundle = new Bundle();
                        dqd.b(bundle, str10, str11, longValue);
                        bundle.putLong("billingClientTransactionId", j5);
                        byte b = ((tod) fi0Var.d).a;
                        if (b != 0) {
                            bundle.putInt("prorationMode", b);
                        }
                        if (!TextUtils.isEmpty((String) fi0Var.a)) {
                            bundle.putString("accountId", (String) fi0Var.a);
                        }
                        if (!TextUtils.isEmpty((String) fi0Var.c)) {
                            bundle.putString("obfuscatedProfileId", (String) fi0Var.c);
                        }
                        if (!TextUtils.isEmpty((String) ((tod) fi0Var.d).b)) {
                            bundle.putString("oldSkuPurchaseToken", (String) ((tod) fi0Var.d).b);
                        }
                        ((tod) fi0Var.d).getClass();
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
                        ynd listIterator = ((kod) fi0Var.e).listIterator(0);
                        while (listIterator.hasNext()) {
                        }
                        if (!arrayList4.isEmpty()) {
                            wyd n = dzd.n();
                            n.b();
                            dzd.o((dzd) n.b, arrayList4);
                            bundle.putByteArray("subscriptionProductReplacementParamsList", ((dzd) n.a()).a());
                        }
                        if (arrayList.isEmpty()) {
                            ArrayList arrayList5 = new ArrayList(kodVar.size() - 1);
                            ArrayList arrayList6 = new ArrayList(kodVar.size() - 1);
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = new ArrayList();
                            ArrayList arrayList10 = new ArrayList();
                            int i11 = 0;
                            while (i11 < kodVar.size()) {
                                ei0 ei0Var5 = (ei0) kodVar.get(i11);
                                ls8 ls8Var4 = ei0Var5.a;
                                long j6 = j5;
                                if (!ls8Var4.f.isEmpty()) {
                                    arrayList7.add(ls8Var4.f);
                                }
                                arrayList8.add(ei0Var5.b);
                                String str12 = ls8Var4.g;
                                ArrayList arrayList11 = ls8Var4.i;
                                if (arrayList11 != null && !arrayList11.isEmpty()) {
                                    ArrayList arrayList12 = ls8Var4.i;
                                    int size4 = arrayList12.size();
                                    int i12 = 0;
                                    while (i12 < size4) {
                                        Object obj3 = arrayList12.get(i12);
                                        i12++;
                                        ArrayList arrayList13 = arrayList12;
                                        is8 is8Var2 = (is8) obj3;
                                        String str13 = str12;
                                        if (!TextUtils.isEmpty(is8Var2.f)) {
                                            str4 = is8Var2.f;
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
                                    arrayList5.add(((ei0) kodVar.get(i11)).a.c);
                                    arrayList6.add(((ei0) kodVar.get(i11)).a.d);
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
                                    fhc.d();
                                    return null;
                                }
                                bundle.putStringArrayList("additionalSkus", arrayList15);
                                bundle.putStringArrayList("additionalSkuTypes", arrayList16);
                            }
                            j2 = j5;
                        }
                        if (bundle.containsKey("SKU_OFFER_ID_TOKEN_LIST") && !this.o) {
                            gi0 gi0Var9 = wsd.l;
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
                            dqd.h("BillingClient", "Activity's intent is null.");
                        } else if (!TextUtils.isEmpty(intent.getStringExtra("PROXY_PACKAGE"))) {
                            String stringExtra = intent.getStringExtra("PROXY_PACKAGE");
                            bundle.putString("proxyPackage", stringExtra);
                            try {
                                bundle.putString("proxyPackageVersion", this.g.getPackageManager().getPackageInfo(stringExtra, 0).versionName);
                            } catch (PackageManager.NameNotFoundException unused) {
                                bundle.putString("proxyPackageVersion", "package not found");
                            }
                        }
                        final int i13 = (!this.r || kodVar.isEmpty()) ? (this.p && z4) ? 15 : this.n ? 9 : 6 : 17;
                        final String str14 = str;
                        final ?? r4 = str2;
                        f = f(new Callable(i13, str14, r4, fi0Var, bundle) { // from class: gqf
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
                                mhd mhdVar;
                                vh0 vh0Var = vh0.this;
                                byte b2 = this.b;
                                String str15 = this.c;
                                String str16 = this.d;
                                Bundle bundle2 = this.e;
                                try {
                                    synchronized (vh0Var.a) {
                                        mhdVar = vh0Var.i;
                                    }
                                    if (mhdVar == null) {
                                        return dqd.c(lq7.r1, wsd.h);
                                    }
                                    return ((bhd) mhdVar).b0(b2, vh0Var.g.getPackageName(), str15, str16, bundle2);
                                } catch (DeadObjectException e2) {
                                    gi0 gi0Var10 = wsd.h;
                                    String a2 = esd.a(e2);
                                    c = dqd.c(5, gi0Var10);
                                    if (a2 != null) {
                                        c.putString("ADDITIONAL_LOG_DETAILS", a2);
                                    }
                                    return c;
                                } catch (Exception e3) {
                                    gi0 gi0Var11 = wsd.f;
                                    String a3 = esd.a(e3);
                                    c = dqd.c(5, gi0Var11);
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
                        f = f(new wdd(this, str, r42, (byte) 7), 5000L, null, this.e, e());
                        j3 = r42;
                    }
                    try {
                        if (f == null) {
                            try {
                                gi0 gi0Var10 = wsd.b;
                                A(25, gi0Var10, j2, z);
                                C(gi0Var10);
                                return gi0Var10;
                            } catch (CancellationException e2) {
                                e = e2;
                                z5 = z;
                                j3 = j2;
                                dqd.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                                gi0 gi0Var11 = wsd.i;
                                B(4, gi0Var11, esd.a(e), j3, z5);
                                C(gi0Var11);
                                return gi0Var11;
                            } catch (TimeoutException e3) {
                                e = e3;
                                z5 = z;
                                j3 = j2;
                                dqd.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                                gi0 gi0Var112 = wsd.i;
                                B(4, gi0Var112, esd.a(e), j3, z5);
                                C(gi0Var112);
                                return gi0Var112;
                            } catch (Exception e4) {
                                e = e4;
                                z5 = z;
                                j3 = j2;
                                dqd.i("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
                                gi0 gi0Var12 = wsd.h;
                                B(5, gi0Var12, esd.a(e), j3, z5);
                                C(gi0Var12);
                                return gi0Var12;
                            }
                        }
                        z5 = z;
                        j3 = j2;
                        Bundle bundle2 = (Bundle) f.get(5000L, TimeUnit.MILLISECONDS);
                        int a2 = dqd.a("BillingClient", bundle2);
                        String f2 = dqd.f("BillingClient", bundle2);
                        if (a2 == 0) {
                            Intent intent2 = new Intent(activity, (Class<?>) ProxyBillingActivity.class);
                            intent2.putExtra("BUY_INTENT", (PendingIntent) bundle2.getParcelable("BUY_INTENT"));
                            intent2.putExtra("billingClientTransactionId", j3);
                            intent2.putExtra("wasServiceAutoReconnected", z5);
                            activity.startActivity(intent2);
                            return wsd.g;
                        }
                        dqd.h("BillingClient", "Unable to buy item, Error response code: " + a2);
                        gi0 a3 = wsd.a(a2, f2);
                        try {
                            if (bundle2 != null) {
                                try {
                                    obj = bundle2.get("LOG_REASON");
                                } catch (Throwable th) {
                                    dqd.h("BillingClient", "Failed to get log reason from bundle: ".concat(String.valueOf(th.getMessage())));
                                }
                                if (obj != null) {
                                    if (obj instanceof Integer) {
                                        d = irb.d(((Integer) obj).intValue());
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
                                                dqd.h("BillingClient", "Failed to get additional log details from bundle: ".concat(String.valueOf(th2.getMessage())));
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
                                    dqd.h("BillingClient", "Unexpected type for bundle log reason: " + obj.getClass().getName());
                                }
                            }
                            B(i2, a3, str3, j4, z2);
                            C(a3);
                            return a3;
                        } catch (CancellationException e5) {
                            e = e5;
                            j3 = j4;
                            z5 = z2;
                            dqd.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                            gi0 gi0Var1122 = wsd.i;
                            B(4, gi0Var1122, esd.a(e), j3, z5);
                            C(gi0Var1122);
                            return gi0Var1122;
                        } catch (TimeoutException e6) {
                            e = e6;
                            j3 = j4;
                            z5 = z2;
                            dqd.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                            gi0 gi0Var11222 = wsd.i;
                            B(4, gi0Var11222, esd.a(e), j3, z5);
                            C(gi0Var11222);
                            return gi0Var11222;
                        } catch (Exception e7) {
                            e = e7;
                            j3 = j4;
                            z5 = z2;
                            dqd.i("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
                            gi0 gi0Var122 = wsd.h;
                            B(5, gi0Var122, esd.a(e), j3, z5);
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
                        dqd.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                        gi0 gi0Var112222 = wsd.i;
                        B(4, gi0Var112222, esd.a(e), j3, z5);
                        C(gi0Var112222);
                        return gi0Var112222;
                    } catch (TimeoutException e9) {
                        e = e9;
                        dqd.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                        gi0 gi0Var1122222 = wsd.i;
                        B(4, gi0Var1122222, esd.a(e), j3, z5);
                        C(gi0Var1122222);
                        return gi0Var1122222;
                    } catch (Exception e10) {
                        e = e10;
                        dqd.i("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
                        gi0 gi0Var1222 = wsd.h;
                        B(5, gi0Var1222, esd.a(e), j3, z5);
                        C(gi0Var1222);
                        return gi0Var1222;
                    }
                } else {
                    a = wsd.g;
                    str = str5;
                }
                j = nextLong;
                gi0Var2 = a;
                str2 = str6;
                if (gi0Var2 != wsd.g) {
                }
            }
        }
        if (!this.m) {
            dqd.h("BillingClient", "Current client doesn't support extra params for buy intent.");
            gi0 gi0Var13 = wsd.e;
            A(18, gi0Var13, nextLong, false);
            C(gi0Var13);
            return gi0Var13;
        }
        if (arrayList.size() <= 1) {
        }
        if (kodVar.isEmpty()) {
        }
        if (((kod) fi0Var.e).isEmpty()) {
        }
        j = nextLong;
        gi0Var2 = a;
        str2 = str6;
        if (gi0Var2 != wsd.g) {
        }
    }

    public void c(d39 d39Var, tg0 tg0Var) {
        if (f(new wdd(this, tg0Var, d39Var, (byte) 2), 30000L, new avd(this, tg0Var, (byte) 15), r(), e()) == null) {
            gi0 u = u();
            x(25, 7, u);
            ynd yndVar = kod.b;
            ((ci0) tg0Var.b).c(u, tqd.e);
        }
    }

    public void d(di0 di0Var) {
        l(di0Var);
    }

    public final synchronized ExecutorService e() {
        ExecutorService executorService;
        executorService = this.z;
        if (executorService == null) {
            executorService = Executors.newFixedThreadPool(dqd.a, new nt7(this));
            this.z = executorService;
        }
        return executorService;
    }

    public final void g(wt2 wt2Var, String str, gi0 gi0Var, int i, String str2, Exception exc) {
        dqd.i("BillingClient", str2, exc);
        z(i, 4, gi0Var, esd.a(exc));
        wt2Var.d(gi0Var);
    }

    public final void h(lqe lqeVar) {
        try {
            ylc ylcVar = this.h;
            int i = this.l;
            ylcVar.getClass();
            try {
                hue hueVar = (hue) ((sue) ylcVar.b).g();
                hueVar.b();
                sue.p((sue) hueVar.b, i);
                ylcVar.b = (sue) hueVar.a();
                ylcVar.i(lqeVar);
            } catch (Throwable th) {
                dqd.i("BillingLogger", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            dqd.i("BillingClient", "Unable to log.", th2);
        }
    }

    public final void i(lre lreVar) {
        try {
            ylc ylcVar = this.h;
            int i = this.l;
            ylcVar.getClass();
            try {
                hue hueVar = (hue) ((sue) ylcVar.b).g();
                hueVar.b();
                sue.p((sue) hueVar.b, i);
                sue sueVar = (sue) hueVar.a();
                ylcVar.b = sueVar;
                try {
                    ylcVar.s(lreVar, sueVar);
                } catch (Throwable th) {
                    dqd.i("BillingLogger", "Unable to log.", th);
                }
            } catch (Throwable th2) {
                dqd.i("BillingLogger", "Unable to log.", th2);
            }
        } catch (Throwable th3) {
            dqd.i("BillingClient", "Unable to log.", th3);
        }
    }

    public final void j(int i, gi0 gi0Var) {
        try {
            int i2 = esd.a;
            zpe zpeVar = (zpe) esd.b(i, 6, gi0Var, null, kte.b).g();
            c0f r = k0f.r();
            r.c(false);
            r.d();
            zpeVar.d(r);
            h((lqe) zpeVar.a());
        } catch (Throwable th) {
            dqd.i("BillingClient", "Unable to log.", th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k(int i) {
        synchronized (this.a) {
            if (this.b == 3) {
                return;
            }
            byte b = this.b;
            dqd.g("BillingClient", "Setting clientState from " + (b != 0 ? b != 1 ? b != 2 ? "CLOSED" : "CONNECTED" : "CONNECTING" : "DISCONNECTED") + " to " + (i != 0 ? i != 1 ? i != 2 ? "CLOSED" : "CONNECTED" : "CONNECTING" : "DISCONNECTED"));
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
                    dqd.h("BillingClient", "Client is already in the process of connecting to billing service.");
                    gi0Var2 = wsd.c;
                    j(37, gi0Var2);
                } else if (this.b == 3) {
                    dqd.h("BillingClient", "Client was already closed and can't be reused. Please create another instance.");
                    gi0Var2 = wsd.h;
                    j(38, gi0Var2);
                } else {
                    k(1);
                    m();
                    dqd.g("BillingClient", "Starting in-app billing setup.");
                    this.j = new cmd(this, wh0Var);
                    omd omdVar = this.j.b;
                    omdVar.c = 0L;
                    omdVar.b = false;
                    omdVar.a();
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
                                dqd.h("BillingClient", "The device doesn't have valid Play Store.");
                            } else {
                                ComponentName componentName = new ComponentName(str, str2);
                                Intent intent2 = new Intent(intent);
                                intent2.setComponent(componentName);
                                intent2.putExtra("playBillingLibraryVersion", this.c);
                                synchronized (this.a) {
                                    if (this.b == 2) {
                                        gi0Var = t();
                                    } else if (this.b != 1) {
                                        dqd.h("BillingClient", "Client state no longer CONNECTING, returning service disconnected.");
                                        gi0Var2 = wsd.h;
                                        j(lq7.p1, gi0Var2);
                                    } else {
                                        cmd cmdVar = this.j;
                                        if (this.g.bindService(intent2, cmdVar, 1)) {
                                            dqd.g("BillingClient", "Service was bonded successfully.");
                                            gi0Var = null;
                                        } else {
                                            dqd.h("BillingClient", "Connection to Billing service is blocked.");
                                            i = 39;
                                        }
                                    }
                                }
                            }
                        } else {
                            dqd.h("BillingClient", "The device doesn't have valid Play Store.");
                        }
                    }
                    k(0);
                    dqd.g("BillingClient", "Billing service unavailable on device.");
                    gi0 gi0Var3 = wsd.a;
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
                        dqd.i("BillingClient", "There was an exception while unbinding service!", th);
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
        ujd ujdVar = this.B;
        if (ujdVar == null) {
            p4d.j("ticker");
            return false;
        }
        long a = ujdVar.a();
        long j = 30000;
        int i = 1;
        long j2 = 30000;
        while (i <= 3) {
            try {
            } catch (Exception e) {
                if (e instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                dqd.i("BillingClient", "Error during reconnection attempt: ", e);
            }
            if (Math.max(0L, j2) <= 0) {
                dqd.h("BillingClient", "No time remaining for reconnection attempt.");
                return o();
            }
            dqd.g("BillingClient", "Already connected or not opted into auto reconnection.");
            gi0 gi0Var = wsd.g;
            timeUnit.getClass();
            int i2 = gi0Var.a;
            if (i2 == 0) {
                dqd.g("BillingClient", "Reconnection succeeded with result: " + i2);
                return o();
            }
            dqd.h("BillingClient", "Reconnection failed with result: " + i2);
            j2 = j - (((ujdVar.a() - a) + 0) / 1000000);
            long j3 = j;
            long pow = ((long) Math.pow(2.0d, i - 1)) * 1000;
            if (j2 < pow) {
                dqd.h("BillingClient", "Reconnection failed due to timeout limit reached.");
                return o();
            }
            if (i < 3 && pow > 0) {
                try {
                    Thread.sleep(pow);
                    j2 = j3 - (((ujdVar.a() - a) + 0) / 1000000);
                } catch (InterruptedException e2) {
                    Thread.currentThread().interrupt();
                    dqd.i("BillingClient", "Error sleeping during reconnection attempt: ", e2);
                }
            }
            i++;
            j = j3;
        }
        dqd.h("BillingClient", "Max retries reached.");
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
        dqd.i("BillingClient", str, exc);
        z(i, 7, gi0Var, esd.a(exc));
        return new kp(gi0Var.a, gi0Var.c, new ArrayList(), new ArrayList());
    }

    public final gi0 t() {
        dqd.g("BillingClient", "Service connection is valid. No need to re-initialize.");
        tqe s = lre.s();
        s.b();
        lre.r((lre) s.b, 6);
        c0f r = k0f.r();
        r.b();
        k0f.q((k0f) r.b);
        r.c(false);
        r.d();
        s.b();
        lre.q((lre) s.b, (k0f) r.a());
        i((lre) s.a());
        return wsd.g;
    }

    public final gi0 u() {
        int[] iArr = {0, 3};
        synchronized (this.a) {
            for (int i = 0; i < 2; i++) {
                if (this.b == iArr[i]) {
                    return wsd.h;
                }
            }
            return wsd.f;
        }
    }

    public final ylc w(gi0 gi0Var, int i, String str, Exception exc) {
        z(i, 9, gi0Var, esd.a(exc));
        dqd.i("BillingClient", str, exc);
        return new ylc(gi0Var, null, (byte) 14);
    }

    public final void x(int i, int i2, gi0 gi0Var) {
        try {
            int i3 = esd.a;
            h(esd.b(i, i2, gi0Var, null, kte.b));
        } catch (Throwable th) {
            dqd.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void y(int i, gi0 gi0Var, long j) {
        try {
            int i2 = esd.a;
            try {
                this.h.j(esd.b(i, 2, gi0Var, null, kte.b), this.l, j);
            } catch (Throwable th) {
                dqd.i("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            dqd.i("BillingClient", "Unable to log.", th2);
        }
    }

    public final void z(int i, int i2, gi0 gi0Var, String str) {
        try {
            int i3 = esd.a;
            h(esd.b(i, i2, gi0Var, str, kte.b));
        } catch (Throwable th) {
            dqd.i("BillingClient", "Unable to log.", th);
        }
    }

    public vh0(jfe jfeVar, Context context, tj tjVar) {
        long nextLong = new Random().nextLong();
        this.A = Long.valueOf(nextLong);
        this.B = ikd.a;
        this.c = "8.0.0";
        String v = v();
        this.d = v;
        this.g = context.getApplicationContext();
        hue x = sue.x();
        x.b();
        sue.v((sue) x.b);
        if (v != null) {
            x.b();
            sue.w((sue) x.b, v);
        }
        String packageName = this.g.getPackageName();
        x.b();
        sue.t((sue) x.b, packageName);
        x.b();
        sue.q((sue) x.b, nextLong);
        x.b();
        sue.u((sue) x.b);
        int i = Build.VERSION.SDK_INT;
        x.b();
        sue.n((sue) x.b, i);
        x.c();
        try {
            int i2 = this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode;
            x.b();
            sue.o((sue) x.b, i2);
        } catch (Throwable th) {
            dqd.i("BillingClient", "Error getting app version code.", th);
        }
        this.h = new ylc(this.g, (sue) x.a());
        dqd.h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        this.f = new fi0(this.g, null, this.h);
        this.x = jfeVar;
        this.g.getPackageName();
    }
}
