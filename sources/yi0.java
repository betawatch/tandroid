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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class yi0 extends j1e {
    public final Long A;
    public final snd B;
    public final String c;
    public final String d;
    public volatile jj0 f;
    public final Context g;
    public final bec h;
    public volatile jld i;
    public volatile aqd j;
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
    public final fje x;
    public final boolean y;
    public ExecutorService z;
    public final Object a = new Object();
    public volatile byte b = 0;
    public final Handler e = new Handler(Looper.getMainLooper());
    public int l = 0;

    public yi0(fje fjeVar, Context context, gj0 gj0Var, hk hkVar) {
        long nextLong = new Random().nextLong();
        this.A = Long.valueOf(nextLong);
        this.B = god.a;
        this.c = "8.0.0";
        String w = w();
        this.d = w;
        this.g = context.getApplicationContext();
        cye x = nye.x();
        x.b();
        nye.v((nye) x.b);
        if (w != null) {
            x.b();
            nye.w((nye) x.b, w);
        }
        String packageName = this.g.getPackageName();
        x.b();
        nye.t((nye) x.b, packageName);
        x.b();
        nye.q((nye) x.b, nextLong);
        x.b();
        nye.u((nye) x.b);
        int i = Build.VERSION.SDK_INT;
        x.b();
        nye.n((nye) x.b, i);
        x.c();
        try {
            int i2 = this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode;
            x.b();
            nye.o((nye) x.b, i2);
        } catch (Throwable th) {
            bud.i("BillingClient", "Error getting app version code.", th);
        }
        this.h = new bec(this.g, (nye) x.a());
        if (gj0Var == null) {
            bud.h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        }
        this.f = new jj0(this.g, gj0Var, this.h);
        this.x = fjeVar;
        this.y = false;
        this.g.getPackageName();
    }

    public static Future f(Callable callable, long j, Runnable runnable, Handler handler, ExecutorService executorService) {
        try {
            Future submit = executorService.submit(callable);
            handler.postDelayed(new xyd(submit, runnable, (byte) 14), (long) (j * 0.95d));
            return submit;
        } catch (Exception e) {
            bud.i("BillingClient", "Async task throws exception!", e);
            return null;
        }
    }

    public static void p(yi0 yi0Var, int i) {
        if (i != 0) {
            yi0Var.k(0);
            return;
        }
        synchronized (yi0Var.a) {
            if (yi0Var.b == 3) {
                return;
            }
            yi0Var.k(2);
            jj0 jj0Var = yi0Var.f != null ? yi0Var.f : null;
            if (jj0Var != null) {
                boolean z = yi0Var.u;
                IntentFilter intentFilter = new IntentFilter("com.android.vending.billing.PURCHASES_UPDATED");
                IntentFilter intentFilter2 = new IntentFilter("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
                intentFilter2.addAction("com.android.vending.billing.ALTERNATIVE_BILLING");
                jj0Var.b = z;
                jof jofVar = (jof) jj0Var.f;
                Context context = (Context) jj0Var.a;
                jofVar.a(context, intentFilter2);
                boolean z2 = jj0Var.b;
                jof jofVar2 = (jof) jj0Var.e;
                if (z2) {
                    jofVar2.b(context, intentFilter);
                } else {
                    jofVar2.a(context, intentFilter);
                }
            }
        }
    }

    public static /* bridge */ /* synthetic */ boolean q(yi0 yi0Var) {
        boolean z;
        synchronized (yi0Var.a) {
            z = yi0Var.b == 1;
        }
        return z;
    }

    public static String w() {
        try {
            return (String) Class.forName("com.android.billingclient.ktx.BuildConfig").getField("VERSION_NAME").get(null);
        } catch (Exception unused) {
            return null;
        }
    }

    public final void A(int i, int i2, kj0 kj0Var, String str) {
        try {
            int i3 = cwd.a;
            h(cwd.b(i, i2, kj0Var, str, fxe.b));
        } catch (Throwable th) {
            bud.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void B(int i, kj0 kj0Var, long j, boolean z) {
        try {
            int i2 = cwd.a;
            try {
                this.h.C(cwd.b(i, 2, kj0Var, null, fxe.b), this.l, j, z);
            } catch (Throwable th) {
                bud.i("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            bud.i("BillingClient", "Unable to log.", th2);
        }
    }

    public final void C(int i, kj0 kj0Var, String str, long j, boolean z) {
        try {
            int i2 = cwd.a;
            try {
                this.h.C(cwd.b(i, 2, kj0Var, str, fxe.b), this.l, j, z);
            } catch (Throwable th) {
                bud.i("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            bud.i("BillingClient", "Unable to log.", th2);
        }
    }

    public final void D(kj0 kj0Var) {
        if (Thread.interrupted()) {
            return;
        }
        this.e.post(new dw4((Object) this, (Object) kj0Var, (byte) 16));
    }

    public void a(mv2 mv2Var, nv2 nv2Var) {
        if (f(new thd(this, nv2Var, mv2Var, (byte) 1), 30000L, new dw4(this, nv2Var, mv2Var), r(), e()) == null) {
            kj0 u = u();
            y(25, 4, u);
            nv2Var.e(u);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0693  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0699 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x02ef  */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2, types: [kj0] */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r4v24, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v55, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v26, types: [android.os.BaseBundle, android.os.Bundle] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public kj0 b(Activity activity, final jj0 jj0Var) {
        boolean z;
        int i;
        ?? r16;
        String str;
        long j;
        boolean z2;
        String str2;
        kj0 kj0Var;
        pv8 pv8Var;
        kj0 kj0Var2;
        kj0 a;
        long j2;
        boolean z3;
        Future f;
        boolean z4;
        long j3;
        Object obj;
        int d;
        int i2;
        boolean z5;
        int i3;
        long j4;
        String str3;
        boolean z6;
        String str4;
        boolean z7;
        long nextLong = new Random().nextLong();
        if (this.f == null || ((gj0) this.f.c) == null) {
            kj0 kj0Var3 = uwd.o;
            z(12, kj0Var3, nextLong);
            return kj0Var3;
        }
        try {
            b0e v = v(1);
            TimeUnit.MILLISECONDS.getClass();
            int i4 = ((kj0) ((qzd) v).a).a;
            if (i4 == 0) {
                bud.g("BillingClient", "Reconnection succeeded with result: " + i4);
            } else {
                bud.h("BillingClient", "Reconnection failed with result: " + i4);
            }
        } catch (Exception e) {
            if (e instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            bud.i("BillingClient", "Error during reconnection attempt: ", e);
        }
        if (!o()) {
            kj0 kj0Var4 = uwd.h;
            z(2, kj0Var4, nextLong);
            D(kj0Var4);
            return kj0Var4;
        }
        synchronized (this.a) {
            z = false;
            if (this.j != null) {
                z = this.j.d > 0;
                i = 0;
            } else {
                i = 0;
            }
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll((ArrayList) jj0Var.f);
        jsd jsdVar = (jsd) jj0Var.e;
        Iterator it = arrayList.iterator();
        if ((it.hasNext() ? it.next() : null) != null) {
            lec.d();
            return null;
        }
        xrd xrdVar = (xrd) jsdVar.iterator();
        hj0 hj0Var = (hj0) (xrdVar.hasNext() ? xrdVar.next() : null);
        sv8 sv8Var = hj0Var.a;
        String str5 = sv8Var.c;
        String str6 = sv8Var.d;
        if (str6.equals("subs") && !this.k) {
            bud.h("BillingClient", "Current client doesn't support subscriptions.");
            kj0 kj0Var5 = uwd.j;
            B(9, kj0Var5, nextLong, z);
            D(kj0Var5);
            return kj0Var5;
        }
        if (((String) jj0Var.a) == null && ((String) jj0Var.c) == null) {
            ij0 ij0Var = (ij0) jj0Var.d;
            ij0Var.getClass();
            if (ij0Var.a == 0 && !jj0Var.b) {
                jsd jsdVar2 = (jsd) jj0Var.e;
                if (jsdVar2 != null) {
                    int size = jsdVar2.size();
                    r16 = 0;
                    for (int i5 = i; i5 < size; i5++) {
                    }
                } else {
                    r16 = 0;
                }
                if (arrayList.size() <= 1 && !this.q) {
                    bud.h("BillingClient", "Current client doesn't support multi-item purchases.");
                    kj0 kj0Var6 = uwd.k;
                    B(19, kj0Var6, nextLong, z);
                    D(kj0Var6);
                    return kj0Var6;
                }
                if (jsdVar.isEmpty() && !this.r) {
                    bud.h("BillingClient", "Current client doesn't support purchases with ProductDetails.");
                    kj0 kj0Var7 = uwd.m;
                    B(20, kj0Var7, nextLong, z);
                    D(kj0Var7);
                    return kj0Var7;
                }
                if (((jsd) jj0Var.e).isEmpty()) {
                    hj0 hj0Var2 = (hj0) ((jsd) jj0Var.e).get(i);
                    int i6 = 1;
                    while (true) {
                        str = str5;
                        if (i6 < ((jsd) jj0Var.e).size()) {
                            hj0 hj0Var3 = (hj0) ((jsd) jj0Var.e).get(i6);
                            int i7 = i6;
                            if (!hj0Var3.a.d.equals(hj0Var2.a.d) && !hj0Var3.a.d.equals("play_pass_subs")) {
                                a = uwd.a(5, "All products should have same ProductType.");
                                break;
                            }
                            i6 = i7 + 1;
                            str5 = str;
                        } else {
                            sv8 sv8Var2 = hj0Var2.a;
                            String optString = sv8Var2.b.optString("packageName");
                            HashMap hashMap = new HashMap();
                            HashSet hashSet = new HashSet();
                            j = nextLong;
                            jsd jsdVar3 = (jsd) jj0Var.e;
                            int size2 = jsdVar3.size();
                            z2 = z;
                            int i8 = 0;
                            while (true) {
                                if (i8 < size2) {
                                    jsd jsdVar4 = jsdVar3;
                                    hj0 hj0Var4 = (hj0) jsdVar3.get(i8);
                                    int i9 = size2;
                                    sv8 sv8Var3 = hj0Var4.a;
                                    int i10 = i8;
                                    ArrayList arrayList2 = sv8Var3.h;
                                    String str7 = sv8Var3.c;
                                    if (arrayList2 != null) {
                                        str2 = str6;
                                        if (hj0Var4.b == null) {
                                            kj0Var = uwd.a(5, "offerToken is required for constructing ProductDetailsParams for subscriptions. Missing value for product id: " + str7);
                                            break;
                                        }
                                    } else {
                                        str2 = str6;
                                    }
                                    if (hashMap.containsKey(str7)) {
                                        kj0Var = uwd.a(5, "ProductId can not be duplicated. Invalid product id: " + sv8Var3.c + ".");
                                        break;
                                    }
                                    hashMap.put(sv8Var3.c, hj0Var4);
                                    if (!sv8Var2.d.equals("play_pass_subs") && !sv8Var3.d.equals("play_pass_subs") && !optString.equals(sv8Var3.b.optString("packageName"))) {
                                        kj0Var = uwd.a(5, "All products must have the same package name.");
                                        break;
                                    }
                                    i8 = i10 + 1;
                                    size2 = i9;
                                    jsdVar3 = jsdVar4;
                                    str6 = str2;
                                } else {
                                    str2 = str6;
                                    Iterator it2 = hashSet.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            String str8 = (String) it2.next();
                                            if (hashMap.containsKey(str8)) {
                                                kj0Var = uwd.a(5, "OldProductId must not be one of the products to be purchased. Invalid old product id: " + str8 + ".");
                                                break;
                                            }
                                        } else {
                                            ArrayList arrayList3 = sv8Var2.i;
                                            String str9 = hj0Var2.b;
                                            if (str9 != null && arrayList3 != null) {
                                                int size3 = arrayList3.size();
                                                int i11 = 0;
                                                while (true) {
                                                    if (i11 >= size3) {
                                                        pv8Var = r16;
                                                        break;
                                                    }
                                                    Object obj2 = arrayList3.get(i11);
                                                    i11++;
                                                    pv8Var = (pv8) obj2;
                                                    if (str9.equals(pv8Var.d)) {
                                                        break;
                                                    }
                                                }
                                                if (pv8Var != null && pv8Var.g != null) {
                                                    kj0Var = uwd.a(5, "Both autoPayDetails and autoPayBalanceThreshold is required for constructing ProductDetailsParams for autopay.");
                                                }
                                            }
                                            kj0Var = uwd.g;
                                        }
                                    }
                                }
                            }
                            kj0Var2 = kj0Var;
                        }
                    }
                } else {
                    a = uwd.g;
                    str = str5;
                }
                j = nextLong;
                z2 = z;
                kj0Var2 = a;
                str2 = str6;
                if (kj0Var2 == uwd.g) {
                    B(yt7.s1, kj0Var2, j, z2);
                    D(kj0Var2);
                    return kj0Var2;
                }
                long j5 = j;
                boolean z8 = z2;
                if (this.m) {
                    boolean z9 = this.n;
                    this.x.getClass();
                    this.x.getClass();
                    boolean z10 = this.y;
                    String str10 = this.c;
                    String str11 = this.d;
                    long longValue = this.A.longValue();
                    this.g.getPackageName();
                    int i12 = bud.a;
                    z3 = z8;
                    final ?? bundle = new Bundle();
                    bud.b(bundle, str10, str11, longValue);
                    bundle.putLong("billingClientTransactionId", j5);
                    byte b = ((ij0) jj0Var.d).a;
                    if (b != 0) {
                        bundle.putInt("prorationMode", b);
                    }
                    if (!TextUtils.isEmpty((String) jj0Var.a)) {
                        bundle.putString("accountId", (String) jj0Var.a);
                    }
                    if (!TextUtils.isEmpty((String) jj0Var.c)) {
                        bundle.putString("obfuscatedProfileId", (String) jj0Var.c);
                    }
                    if (!TextUtils.isEmpty((String) ((ij0) jj0Var.d).b)) {
                        bundle.putString("oldSkuPurchaseToken", (String) ((ij0) jj0Var.d).b);
                    }
                    ((ij0) jj0Var.d).getClass();
                    if (z9) {
                        z6 = true;
                        bundle.putBoolean("enablePendingPurchases", true);
                    } else {
                        z6 = true;
                    }
                    if (z10) {
                        bundle.putBoolean("enableAlternativeBilling", z6);
                    }
                    ArrayList arrayList4 = new ArrayList();
                    xrd listIterator = ((jsd) jj0Var.e).listIterator(0);
                    while (listIterator.hasNext()) {
                    }
                    if (!arrayList4.isEmpty()) {
                        t2e n = a3e.n();
                        n.b();
                        a3e.o((a3e) n.b, arrayList4);
                        bundle.putByteArray("subscriptionProductReplacementParamsList", ((a3e) n.a()).a());
                    }
                    if (arrayList.isEmpty()) {
                        ArrayList arrayList5 = new ArrayList(jsdVar.size() - 1);
                        ArrayList arrayList6 = new ArrayList(jsdVar.size() - 1);
                        ArrayList arrayList7 = new ArrayList();
                        ArrayList arrayList8 = new ArrayList();
                        ArrayList arrayList9 = new ArrayList();
                        ArrayList arrayList10 = new ArrayList();
                        int i13 = 0;
                        while (i13 < jsdVar.size()) {
                            hj0 hj0Var5 = (hj0) jsdVar.get(i13);
                            sv8 sv8Var4 = hj0Var5.a;
                            long j6 = j5;
                            if (!sv8Var4.f.isEmpty()) {
                                arrayList7.add(sv8Var4.f);
                            }
                            arrayList8.add(hj0Var5.b);
                            String str12 = sv8Var4.g;
                            ArrayList arrayList11 = sv8Var4.i;
                            if (arrayList11 != null && !arrayList11.isEmpty()) {
                                ArrayList arrayList12 = sv8Var4.i;
                                int size4 = arrayList12.size();
                                int i14 = 0;
                                while (i14 < size4) {
                                    Object obj3 = arrayList12.get(i14);
                                    i14++;
                                    ArrayList arrayList13 = arrayList12;
                                    pv8 pv8Var2 = (pv8) obj3;
                                    String str13 = str12;
                                    if (!TextUtils.isEmpty(pv8Var2.f)) {
                                        str4 = pv8Var2.f;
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
                            if (i13 > 0) {
                                arrayList5.add(((hj0) jsdVar.get(i13)).a.c);
                                arrayList6.add(((hj0) jsdVar.get(i13)).a.d);
                            }
                            i13++;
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
                            throw ez6.l(it3);
                        }
                        if (!arrayList14.isEmpty()) {
                            bundle.putStringArrayList("skuDetailsTokens", arrayList14);
                        }
                        if (arrayList.size() > 1) {
                            ArrayList arrayList15 = new ArrayList(arrayList.size() - 1);
                            ArrayList arrayList16 = new ArrayList(arrayList.size() - 1);
                            if (1 < arrayList.size()) {
                                arrayList.get(1).getClass();
                                lec.d();
                                return r16;
                            }
                            bundle.putStringArrayList("additionalSkus", arrayList15);
                            bundle.putStringArrayList("additionalSkuTypes", arrayList16);
                        }
                        j2 = j5;
                    }
                    if (bundle.containsKey("SKU_OFFER_ID_TOKEN_LIST") && !this.o) {
                        kj0 kj0Var8 = uwd.l;
                        B(21, kj0Var8, j2, z3);
                        D(kj0Var8);
                        return kj0Var8;
                    }
                    if (TextUtils.isEmpty(hj0Var.a.b.optString("packageName"))) {
                        z7 = false;
                    } else {
                        bundle.putString("skuPackageName", hj0Var.a.b.optString("packageName"));
                        z7 = true;
                    }
                    Intent intent = activity.getIntent();
                    if (intent == null) {
                        bud.h("BillingClient", "Activity's intent is null.");
                    } else if (!TextUtils.isEmpty(intent.getStringExtra("PROXY_PACKAGE"))) {
                        String stringExtra = intent.getStringExtra("PROXY_PACKAGE");
                        bundle.putString("proxyPackage", stringExtra);
                        try {
                            bundle.putString("proxyPackageVersion", this.g.getPackageManager().getPackageInfo(stringExtra, 0).versionName);
                        } catch (PackageManager.NameNotFoundException unused) {
                            bundle.putString("proxyPackageVersion", "package not found");
                        }
                    }
                    final int i15 = (!this.r || jsdVar.isEmpty()) ? (this.p && z7) ? 15 : this.n ? 9 : 6 : 17;
                    final String str14 = str;
                    final ?? r4 = str2;
                    f = f(new Callable(i15, str14, r4, jj0Var, bundle) { // from class: duf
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
                            jld jldVar;
                            yi0 yi0Var = yi0.this;
                            byte b2 = this.b;
                            String str15 = this.c;
                            String str16 = this.d;
                            Bundle bundle2 = this.e;
                            try {
                                synchronized (yi0Var.a) {
                                    jldVar = yi0Var.i;
                                }
                                if (jldVar == null) {
                                    return bud.c(uwd.h, yt7.r1);
                                }
                                return ((ykd) jldVar).b0(b2, yi0Var.g.getPackageName(), str15, str16, bundle2);
                            } catch (DeadObjectException e2) {
                                kj0 kj0Var9 = uwd.h;
                                String a2 = cwd.a(e2);
                                c = bud.c(kj0Var9, 5);
                                if (a2 != null) {
                                    c.putString("ADDITIONAL_LOG_DETAILS", a2);
                                }
                                return c;
                            } catch (Exception e3) {
                                kj0 kj0Var10 = uwd.f;
                                String a3 = cwd.a(e3);
                                c = bud.c(kj0Var10, 5);
                                if (a3 != null) {
                                    c.putString("ADDITIONAL_LOG_DETAILS", a3);
                                }
                                return c;
                            }
                        }
                    }, 5000L, null, this.e, e());
                    j3 = r4;
                    z4 = bundle;
                } else {
                    j2 = j5;
                    z3 = z8;
                    ?? r42 = str2;
                    f = f(new thd(this, str, r42, (byte) 7), 5000L, null, this.e, e());
                    j3 = r42;
                    z4 = z8;
                }
                try {
                    if (f == null) {
                        try {
                            kj0 kj0Var9 = uwd.b;
                            B(25, kj0Var9, j2, z3);
                            D(kj0Var9);
                            return kj0Var9;
                        } catch (CancellationException e2) {
                            e = e2;
                            j3 = j2;
                            z4 = z3;
                            bud.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                            kj0 kj0Var10 = uwd.i;
                            C(4, kj0Var10, cwd.a(e), j3, z4);
                            D(kj0Var10);
                            return kj0Var10;
                        } catch (TimeoutException e3) {
                            e = e3;
                            j3 = j2;
                            z4 = z3;
                            bud.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                            kj0 kj0Var102 = uwd.i;
                            C(4, kj0Var102, cwd.a(e), j3, z4);
                            D(kj0Var102);
                            return kj0Var102;
                        } catch (Exception e4) {
                            e = e4;
                            j3 = j2;
                            z4 = z3;
                            bud.i("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
                            kj0 kj0Var11 = uwd.h;
                            C(5, kj0Var11, cwd.a(e), j3, z4);
                            D(kj0Var11);
                            return kj0Var11;
                        }
                    }
                    long j7 = j2;
                    boolean z11 = z3;
                    Bundle bundle2 = (Bundle) f.get(5000L, TimeUnit.MILLISECONDS);
                    int a2 = bud.a("BillingClient", bundle2);
                    String f2 = bud.f("BillingClient", bundle2);
                    if (a2 == 0) {
                        Intent intent2 = new Intent(activity, (Class<?>) ProxyBillingActivity.class);
                        intent2.putExtra("BUY_INTENT", (PendingIntent) bundle2.getParcelable("BUY_INTENT"));
                        intent2.putExtra("billingClientTransactionId", j7);
                        intent2.putExtra("wasServiceAutoReconnected", z11);
                        activity.startActivity(intent2);
                        return uwd.g;
                    }
                    bud.h("BillingClient", "Unable to buy item, Error response code: " + a2);
                    kj0 a3 = uwd.a(a2, f2);
                    try {
                        if (bundle2 != null) {
                            try {
                                obj = bundle2.get("LOG_REASON");
                            } catch (Throwable th) {
                                bud.h("BillingClient", "Failed to get log reason from bundle: ".concat(String.valueOf(th.getMessage())));
                            }
                            if (obj != null) {
                                if (obj instanceof Integer) {
                                    d = pvb.d(((Integer) obj).intValue());
                                    i2 = 1;
                                    if (d == i2) {
                                        d = 23;
                                    }
                                    if (bundle2 != null) {
                                        try {
                                            String string = bundle2.getString("ADDITIONAL_LOG_DETAILS");
                                            z5 = z11;
                                            i3 = d;
                                            j4 = j7;
                                            str3 = string;
                                        } catch (Throwable th2) {
                                            bud.h("BillingClient", "Failed to get additional log details from bundle: ".concat(String.valueOf(th2.getMessage())));
                                        }
                                        C(i3, a3, str3, j4, z5);
                                        D(a3);
                                        return a3;
                                    }
                                    z5 = z11;
                                    i3 = d;
                                    j4 = j7;
                                    str3 = r16;
                                    C(i3, a3, str3, j4, z5);
                                    D(a3);
                                    return a3;
                                }
                                bud.h("BillingClient", "Unexpected type for bundle log reason: " + obj.getClass().getName());
                            }
                        }
                        C(i3, a3, str3, j4, z5);
                        D(a3);
                        return a3;
                    } catch (CancellationException e5) {
                        e = e5;
                        j3 = j4;
                        z4 = z5;
                        bud.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                        kj0 kj0Var1022 = uwd.i;
                        C(4, kj0Var1022, cwd.a(e), j3, z4);
                        D(kj0Var1022);
                        return kj0Var1022;
                    } catch (TimeoutException e6) {
                        e = e6;
                        j3 = j4;
                        z4 = z5;
                        bud.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                        kj0 kj0Var10222 = uwd.i;
                        C(4, kj0Var10222, cwd.a(e), j3, z4);
                        D(kj0Var10222);
                        return kj0Var10222;
                    } catch (Exception e7) {
                        e = e7;
                        j3 = j4;
                        z4 = z5;
                        bud.i("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
                        kj0 kj0Var112 = uwd.h;
                        C(5, kj0Var112, cwd.a(e), j3, z4);
                        D(kj0Var112);
                        return kj0Var112;
                    }
                    i2 = 1;
                    d = 1;
                    if (d == i2) {
                    }
                    if (bundle2 != null) {
                    }
                    z5 = z11;
                    i3 = d;
                    j4 = j7;
                    str3 = r16;
                } catch (CancellationException e8) {
                    e = e8;
                } catch (TimeoutException e9) {
                    e = e9;
                } catch (Exception e10) {
                    e = e10;
                }
            }
        }
        r16 = 0;
        if (!this.m) {
            bud.h("BillingClient", "Current client doesn't support extra params for buy intent.");
            kj0 kj0Var12 = uwd.e;
            B(18, kj0Var12, nextLong, z);
            D(kj0Var12);
            return kj0Var12;
        }
        if (arrayList.size() <= 1) {
        }
        if (jsdVar.isEmpty()) {
        }
        if (((jsd) jj0Var.e).isEmpty()) {
        }
        j = nextLong;
        z2 = z;
        kj0Var2 = a;
        str2 = str6;
        if (kj0Var2 == uwd.g) {
        }
    }

    public void c(xu4 xu4Var, wh0 wh0Var) {
        if (f(new thd(this, wh0Var, xu4Var, (byte) 2), 30000L, new xyd(this, wh0Var, (byte) 15), r(), e()) == null) {
            kj0 u = u();
            y(25, 7, u);
            xrd xrdVar = jsd.b;
            ((fj0) wh0Var.b).g(u, rud.e);
        }
    }

    public void d(gj0 gj0Var) {
        l(gj0Var, 0);
    }

    public final synchronized ExecutorService e() {
        ExecutorService executorService;
        executorService = this.z;
        if (executorService == null) {
            executorService = Executors.newFixedThreadPool(bud.a, new zw7(this));
            this.z = executorService;
        }
        return executorService;
    }

    public final void g(nv2 nv2Var, String str, kj0 kj0Var, int i, String str2, Exception exc) {
        bud.i("BillingClient", str2, exc);
        A(i, 4, kj0Var, cwd.a(exc));
        nv2Var.e(kj0Var);
    }

    public final void h(hue hueVar) {
        try {
            bec becVar = this.h;
            int i = this.l;
            becVar.getClass();
            try {
                cye cyeVar = (cye) ((nye) becVar.b).g();
                cyeVar.b();
                nye.p((nye) cyeVar.b, i);
                becVar.b = (nye) cyeVar.a();
                becVar.z(hueVar);
            } catch (Throwable th) {
                bud.i("BillingLogger", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            bud.i("BillingClient", "Unable to log.", th2);
        }
    }

    public final void i(hve hveVar) {
        try {
            bec becVar = this.h;
            int i = this.l;
            becVar.getClass();
            try {
                cye cyeVar = (cye) ((nye) becVar.b).g();
                cyeVar.b();
                nye.p((nye) cyeVar.b, i);
                nye nyeVar = (nye) cyeVar.a();
                becVar.b = nyeVar;
                try {
                    becVar.H(hveVar, nyeVar);
                } catch (Throwable th) {
                    bud.i("BillingLogger", "Unable to log.", th);
                }
            } catch (Throwable th2) {
                bud.i("BillingLogger", "Unable to log.", th2);
            }
        } catch (Throwable th3) {
            bud.i("BillingClient", "Unable to log.", th3);
        }
    }

    public final void j(int i, int i2, kj0 kj0Var) {
        try {
            int i3 = cwd.a;
            vte vteVar = (vte) cwd.b(i, 6, kj0Var, null, fxe.b).g();
            x3f r = f4f.r();
            r.c(i2 > 0);
            r.d(i2);
            vteVar.d(r);
            h((hue) vteVar.a());
        } catch (Throwable th) {
            bud.i("BillingClient", "Unable to log.", th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k(int i) {
        synchronized (this.a) {
            if (this.b == 3) {
                return;
            }
            byte b = this.b;
            bud.g("BillingClient", "Setting clientState from " + (b != 0 ? b != 1 ? b != 2 ? "CLOSED" : "CONNECTED" : "CONNECTING" : "DISCONNECTED") + " to " + (i != 0 ? i != 1 ? i != 2 ? "CLOSED" : "CONNECTED" : "CONNECTING" : "DISCONNECTED"));
            this.b = i;
        }
    }

    public final void l(zi0 zi0Var, int i) {
        int i2;
        kj0 kj0Var;
        kj0 kj0Var2;
        synchronized (this.a) {
            if (o()) {
                kj0Var = t(i);
            } else {
                if (this.b == 1) {
                    bud.h("BillingClient", "Client is already in the process of connecting to billing service.");
                    kj0Var2 = uwd.c;
                    j(37, i, kj0Var2);
                } else if (this.b == 3) {
                    bud.h("BillingClient", "Client was already closed and can't be reused. Please create another instance.");
                    kj0Var2 = uwd.h;
                    j(38, i, kj0Var2);
                } else {
                    k(1);
                    if (i == 0) {
                        i = 0;
                    }
                    m();
                    bud.g("BillingClient", "Starting in-app billing setup.");
                    this.j = new aqd(this, zi0Var, i);
                    mqd mqdVar = this.j.b;
                    mqdVar.c = 0L;
                    mqdVar.b = false;
                    mqdVar.a();
                    Intent intent = new Intent("com.android.vending.billing.InAppBillingService.BIND");
                    intent.setPackage("com.android.vending");
                    List<ResolveInfo> queryIntentServices = this.g.getPackageManager().queryIntentServices(intent, 0);
                    if (queryIntentServices == null || queryIntentServices.isEmpty()) {
                        i2 = 41;
                    } else {
                        ServiceInfo serviceInfo = queryIntentServices.get(0).serviceInfo;
                        i2 = 40;
                        if (serviceInfo != null) {
                            String str = serviceInfo.packageName;
                            String str2 = serviceInfo.name;
                            if (!Objects.equals(str, "com.android.vending") || str2 == null) {
                                bud.h("BillingClient", "The device doesn't have valid Play Store.");
                            } else {
                                ComponentName componentName = new ComponentName(str, str2);
                                Intent intent2 = new Intent(intent);
                                intent2.setComponent(componentName);
                                intent2.putExtra("playBillingLibraryVersion", this.c);
                                synchronized (this.a) {
                                    if (this.b == 2) {
                                        kj0Var = t(i);
                                    } else if (this.b != 1) {
                                        bud.h("BillingClient", "Client state no longer CONNECTING, returning service disconnected.");
                                        kj0Var2 = uwd.h;
                                        j(yt7.p1, i, kj0Var2);
                                    } else {
                                        aqd aqdVar = this.j;
                                        if ((i <= 0 || Build.VERSION.SDK_INT < 29) ? this.g.bindService(intent2, aqdVar, 1) : this.g.bindService(intent2, 1, e(), aqdVar)) {
                                            bud.g("BillingClient", "Service was bonded successfully.");
                                            kj0Var = null;
                                        } else {
                                            bud.h("BillingClient", "Connection to Billing service is blocked.");
                                            i2 = 39;
                                        }
                                    }
                                }
                            }
                        } else {
                            bud.h("BillingClient", "The device doesn't have valid Play Store.");
                        }
                    }
                    k(0);
                    bud.g("BillingClient", "Billing service unavailable on device.");
                    kj0 kj0Var3 = uwd.a;
                    j(i2, i, kj0Var3);
                    kj0Var = kj0Var3;
                }
                kj0Var = kj0Var2;
            }
        }
        if (kj0Var != null) {
            zi0Var.a(kj0Var);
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
                        bud.i("BillingClient", "There was an exception while unbinding service!", th);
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
        snd sndVar = this.B;
        if (sndVar == null) {
            i8d.i("ticker");
            return false;
        }
        long a = sndVar.a();
        long j = 30000;
        int i = 1;
        long j2 = 30000;
        while (i <= 3) {
            try {
            } catch (Exception e) {
                if (e instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                bud.i("BillingClient", "Error during reconnection attempt: ", e);
            }
            if (Math.max(0L, j2) <= 0) {
                bud.h("BillingClient", "No time remaining for reconnection attempt.");
                return o();
            }
            qzd qzdVar = (qzd) v(i);
            timeUnit.getClass();
            int i2 = ((kj0) qzdVar.a).a;
            if (i2 == 0) {
                bud.g("BillingClient", "Reconnection succeeded with result: " + i2);
                return o();
            }
            bud.h("BillingClient", "Reconnection failed with result: " + i2);
            j2 = j - (((sndVar.a() - a) + 0) / 1000000);
            long j3 = j;
            long pow = ((long) Math.pow(2.0d, i - 1)) * 1000;
            if (j2 < pow) {
                bud.h("BillingClient", "Reconnection failed due to timeout limit reached.");
                return o();
            }
            if (i < 3 && pow > 0) {
                try {
                    Thread.sleep(pow);
                    j2 = j3 - (((sndVar.a() - a) + 0) / 1000000);
                } catch (InterruptedException e2) {
                    Thread.currentThread().interrupt();
                    bud.i("BillingClient", "Error sleeping during reconnection attempt: ", e2);
                }
            }
            i++;
            j = j3;
        }
        bud.h("BillingClient", "Max retries reached.");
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

    public final cq s(kj0 kj0Var, int i, String str, Exception exc) {
        bud.i("BillingClient", str, exc);
        A(i, 7, kj0Var, cwd.a(exc));
        return new cq(kj0Var.a, kj0Var.c, new ArrayList(), new ArrayList());
    }

    public final kj0 t(int i) {
        bud.g("BillingClient", "Service connection is valid. No need to re-initialize.");
        pue s = hve.s();
        s.b();
        hve.r((hve) s.b, 6);
        x3f r = f4f.r();
        r.b();
        f4f.q((f4f) r.b);
        r.c(i > 0);
        r.d(i);
        s.b();
        hve.q((hve) s.b, (f4f) r.a());
        i((hve) s.a());
        return uwd.g;
    }

    public final kj0 u() {
        int[] iArr = {0, 3};
        synchronized (this.a) {
            for (int i = 0; i < 2; i++) {
                if (this.b == iArr[i]) {
                    return uwd.h;
                }
            }
            return uwd.f;
        }
    }

    public final b0e v(int i) {
        bud.g("BillingClient", "Already connected or not opted into auto reconnection.");
        return new qzd(uwd.g);
    }

    public final bec x(kj0 kj0Var, int i, String str, Exception exc) {
        A(i, 9, kj0Var, cwd.a(exc));
        bud.i("BillingClient", str, exc);
        return new bec(kj0Var, null, (byte) 16);
    }

    public final void y(int i, int i2, kj0 kj0Var) {
        try {
            int i3 = cwd.a;
            h(cwd.b(i, i2, kj0Var, null, fxe.b));
        } catch (Throwable th) {
            bud.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void z(int i, kj0 kj0Var, long j) {
        try {
            int i2 = cwd.a;
            try {
                this.h.A(cwd.b(i, 2, kj0Var, null, fxe.b), this.l, j);
            } catch (Throwable th) {
                bud.i("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            bud.i("BillingClient", "Unable to log.", th2);
        }
    }

    public yi0(fje fjeVar, Context context, hk hkVar) {
        long nextLong = new Random().nextLong();
        this.A = Long.valueOf(nextLong);
        this.B = god.a;
        this.c = "8.0.0";
        String w = w();
        this.d = w;
        this.g = context.getApplicationContext();
        cye x = nye.x();
        x.b();
        nye.v((nye) x.b);
        if (w != null) {
            x.b();
            nye.w((nye) x.b, w);
        }
        String packageName = this.g.getPackageName();
        x.b();
        nye.t((nye) x.b, packageName);
        x.b();
        nye.q((nye) x.b, nextLong);
        x.b();
        nye.u((nye) x.b);
        int i = Build.VERSION.SDK_INT;
        x.b();
        nye.n((nye) x.b, i);
        x.c();
        try {
            int i2 = this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode;
            x.b();
            nye.o((nye) x.b, i2);
        } catch (Throwable th) {
            bud.i("BillingClient", "Error getting app version code.", th);
        }
        this.h = new bec(this.g, (nye) x.a());
        bud.h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        this.f = new jj0(this.g, null, this.h);
        this.x = fjeVar;
        this.g.getPackageName();
    }
}
