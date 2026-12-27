// default package

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.android.billingclient.api.Purchase;
import j$.util.Map;
import j$.util.concurrent.ConcurrentHashMap;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Currency;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class vk0 implements ok0 {
    public static final ah9 k;
    public static x49 l;
    public static vk0 m;
    public static boolean n;
    public static NumberFormat o;
    public final nk0 d;
    public String e;
    public String f;
    public boolean g;
    public Runnable h;
    public final HashMap a = new HashMap();
    public final Set b = Collections.newSetFromMap(new ConcurrentHashMap());
    public final HashMap c = new HashMap();
    public final ArrayList i = new ArrayList();
    public int j = 0;

    static {
        q53 q53Var = new q53();
        q53Var.c = "subs";
        q53Var.b = "telegram_premium";
        k = q53Var.a();
    }

    public vk0(Context context) {
        nk0 usfVar;
        ml mlVar = new ml(context);
        mlVar.a = new vt7();
        mlVar.c = this;
        if (context == null) {
            no6.j("Please provide a valid Context.");
            throw null;
        }
        if (((vk0) mlVar.c) == null) {
            no6.j("Please provide a valid listener for purchases updates.");
            throw null;
        }
        if (((vt7) mlVar.a) == null) {
            no6.j("Pending purchases for one-time products must be supported.");
            throw null;
        }
        ((vt7) mlVar.a).getClass();
        vk0 vk0Var = (vk0) mlVar.c;
        vt7 vt7Var = (vt7) mlVar.a;
        if (vk0Var != null) {
            vk0 vk0Var2 = (vk0) mlVar.c;
            usfVar = mlVar.a() ? new usf(vt7Var, context, vk0Var2, mlVar) : new nk0(vt7Var, context, vk0Var2, mlVar);
        } else {
            usfVar = mlVar.a() ? new usf(vt7Var, context, mlVar) : new nk0(vt7Var, context, mlVar);
        }
        this.d = usfVar;
    }

    public static String f(String str, int i, long j, boolean z) {
        if (str == null || str.isEmpty()) {
            return String.valueOf(j);
        }
        if ("TON".equalsIgnoreCase(str)) {
            return "TON " + (j / 1.0E9d);
        }
        if ("XTR".equalsIgnoreCase(str)) {
            return "XTR ".concat(oo6.E(j, ','));
        }
        Currency currency = Currency.getInstance(str);
        if (currency == null) {
            return j + " " + str;
        }
        NumberFormat numberFormat = o;
        if (numberFormat == null) {
            numberFormat = NumberFormat.getCurrencyInstance();
            o = numberFormat;
        }
        numberFormat.setCurrency(currency);
        if (z) {
            o.setMaximumFractionDigits(0);
            o.setMinimumFractionDigits(0);
            return o.format(Math.round(j / Math.pow(10.0d, i)));
        }
        int defaultFractionDigits = currency.getDefaultFractionDigits();
        o.setMinimumFractionDigits(defaultFractionDigits);
        o.setMaximumFractionDigits(defaultFractionDigits);
        return o.format(j / Math.pow(10.0d, i));
    }

    public static vk0 h() {
        vk0 vk0Var = m;
        if (vk0Var != null) {
            return vk0Var;
        }
        vk0 vk0Var2 = new vk0(a.b);
        m = vk0Var2;
        return vk0Var2;
    }

    public static String i(int i) {
        if (i == 12) {
            return "NETWORK_ERROR";
        }
        switch (i) {
            case -3:
                return "SERVICE_TIMEOUT";
            case -2:
                return "FEATURE_NOT_SUPPORTED";
            case -1:
                return "SERVICE_DISCONNECTED";
            case 0:
                return "OK";
            case 1:
                return "USER_CANCELED";
            case 2:
                return "SERVICE_UNAVAILABLE";
            case 3:
                return "BILLING_UNAVAILABLE";
            case 4:
                return "ITEM_UNAVAILABLE";
            case 5:
                return "DEVELOPER_ERROR";
            case 6:
                return "ERROR";
            case 7:
                return "ITEM_ALREADY_OWNED";
            case 8:
                return "ITEM_NOT_OWNED";
            default:
                return "BILLING_UNKNOWN_ERROR";
        }
    }

    public static void r() {
        if (n) {
            return;
        }
        n = true;
        q28.e().m(q28.s5, new Object[0]);
    }

    @Override // ok0
    public final void a(yk0 yk0Var) {
        lk4.b("Billing: Setup finished with result " + yk0Var);
        if (yk0Var.a != 0) {
            if (this.g) {
                return;
            }
            r();
            return;
        }
        this.g = false;
        this.j = 3;
        try {
            o(Collections.singletonList(k), new rk0(this, (byte) 1));
        } catch (Exception e) {
            lk4.g(e, true);
        }
        byte b = 2;
        p("inapp", new rk0(this, b));
        p("subs", new rk0(this, b));
        ArrayList arrayList = this.i;
        if (arrayList.isEmpty()) {
            return;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            an.h3((Runnable) arrayList.get(i));
        }
        arrayList.clear();
    }

    @Override // ok0
    public final void b() {
        lk4.b("Billing: Service disconnected");
        int i = this.g ? 15000 : 5000;
        this.g = true;
        an.i3(new qk0(this, (byte) 1), i);
    }

    public final void c(String str, fy2 fy2Var) {
        this.a.put(str, fy2Var);
    }

    public final void d(Purchase purchase, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, Runnable runnable) {
        if ((inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentGiftPremium) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentPremiumGiftCode) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsTopup) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsGift) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentPremiumGiveaway) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsGiveaway) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentAuthCode)) {
            lk4.b("BillingController consumeGiftPurchase " + inputStorePaymentPurpose + " " + purchase.a() + " " + purchase.b());
            String b = purchase.b();
            if (b == null) {
                no6.j("Purchase token must be set");
                return;
            }
            cy2 cy2Var = new cy2((byte) 0);
            cy2Var.b = b;
            this.d.a(cy2Var, new dg((Object) inputStorePaymentPurpose, (Object) purchase, (Object) runnable, (byte) 4));
        }
    }

    public final String e(long j, String str) {
        return f(str, g(str), j, false);
    }

    public final int g(String str) {
        HashMap hashMap = this.c;
        al0.a(hashMap);
        return ((Integer) Map.-EL.getOrDefault(hashMap, str, 0)).intValue();
    }

    public final boolean j() {
        nk0 nk0Var = this.d;
        nk0Var.getClass();
        return nk0Var.o();
    }

    public final void k(Activity activity, k5 k5Var, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list) {
        l(activity, k5Var, inputStorePaymentPurpose, list, null, false);
    }

    public final void l(Activity activity, k5 k5Var, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, wpf wpfVar, boolean z) {
        if (!j() || activity == null) {
            return;
        }
        if (((inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentGiftPremium) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsTopup) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsGift)) && !z) {
            lk4.b("BillingController.launchBillingFlow, checking consumables");
            p("inapp", new ej(this, activity, k5Var, inputStorePaymentPurpose, list, wpfVar));
            return;
        }
        if (z) {
            lk4.b("BillingController.launchBillingFlow, consumables checked, launching flow...");
        }
        boolean o2 = aee.h(k5Var.a).o();
        int i = k5Var.a;
        boolean z2 = false;
        String encodeToString = o2 ? Base64.encodeToString(String.valueOf(aee.h(i).e()).getBytes(kn1.a), 0) : Base64.encodeToString(uwb.i(i, "account-").getBytes(kn1.a), 0);
        long nextLong = Utilities.b.nextLong();
        lk4.b("BillingUtilities.savePurpose id=" + nextLong + " paymentPurpose=" + inputStorePaymentPurpose);
        SerializedData serializedData = new SerializedData(8);
        serializedData.writeInt64(nextLong);
        String f = Utilities.f(serializedData.toByteArray());
        serializedData.cleanup();
        lk4.b("BillingUtilities.savePurpose id_hex=" + f + " paymentPurpose=" + inputStorePaymentPurpose);
        zk0 zk0Var = new zk0();
        zk0Var.b = nextLong;
        zk0Var.a = 1;
        zk0Var.c = inputStorePaymentPurpose;
        SerializedData serializedData2 = new SerializedData(zk0Var.getObjectSize());
        zk0Var.serializeToStream(serializedData2);
        String f2 = Utilities.f(serializedData2.toByteArray());
        serializedData2.cleanup();
        wpf wpfVar2 = null;
        if (zk0Var.getObjectSize() > 28) {
            lk4.b("BillingUtilities.savePurpose: sending short version, original size is " + zk0Var.getObjectSize() + " bytes");
            zk0Var.a = 0;
            zk0Var.c = null;
        }
        SerializedData serializedData3 = new SerializedData(zk0Var.getObjectSize());
        zk0Var.serializeToStream(serializedData3);
        String f3 = Utilities.f(serializedData3.toByteArray());
        serializedData3.cleanup();
        a.b.getSharedPreferences("purchases", 0).edit().putString(f, f2).apply();
        lk4.b("BillingUtilities.savePurpose: saved {" + f2 + "} under " + f);
        StringBuilder sb = new StringBuilder("BillingUtilities.savePurpose: but sending {");
        sb.append(f3);
        sb.append("}");
        lk4.b(sb.toString());
        ug3 ug3Var = new ug3();
        ug3Var.b = (byte) 0;
        ug3Var.a = true;
        ArrayList arrayList = new ArrayList(list);
        if (wpfVar != null) {
            ug3Var = new ug3();
            ug3Var.c = (String) wpfVar.b;
            ug3Var.b = wpfVar.a;
        }
        nk0 nk0Var = this.d;
        boolean isEmpty = arrayList.isEmpty();
        if (isEmpty) {
            no6.j("Details of the products must be provided.");
            return;
        }
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (((wk0) obj) == null) {
                no6.j("ProductDetailsParams cannot be null.");
                return;
            }
        }
        xk0 xk0Var = new xk0();
        if (!isEmpty && !((wk0) arrayList.get(0)).a.b.optString("packageName").isEmpty()) {
            z2 = true;
        }
        xk0Var.b = z2;
        xk0Var.a = encodeToString;
        xk0Var.c = f3;
        boolean isEmpty2 = TextUtils.isEmpty((String) ug3Var.c);
        if (ug3Var.a || !isEmpty2) {
            wpfVar2 = new wpf();
            wpfVar2.b = (String) ug3Var.c;
            wpfVar2.a = ug3Var.b;
        } else {
            no6.j("Old SKU purchase information(token/id) or original external transaction id must be provided.");
        }
        xk0Var.d = wpfVar2;
        xk0Var.f = new ArrayList();
        xk0Var.e = npf.p(arrayList);
        int i3 = nk0Var.b(activity, xk0Var).a;
        if (i3 != 0) {
            StringBuilder sb2 = new StringBuilder("Billing: Launch Error: ");
            sb2.append(i3);
            sb2.append(", ");
            sb2.append(encodeToString);
            sb2.append(", ");
            dd9.r(f3, sb2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x017f  */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v13 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(yk0 yk0Var, List list, final t47 t47Var) {
        byte b;
        int i;
        vk0 vk0Var;
        byte b2;
        TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose;
        k5 a;
        hd8 hd8Var;
        k5 k5Var;
        vk0 vk0Var2 = this;
        final yk0 yk0Var2 = yk0Var;
        lk4.b("Billing: Purchases updated: " + yk0Var2 + ", " + list);
        int i2 = yk0Var2.a;
        ?? r10 = 0;
        boolean z = false;
        int i3 = 1;
        if (i2 != 0) {
            if (i2 == 1) {
                v1d v1dVar = new v1d();
                k2c k2cVar = new k2c();
                k2cVar.time = ConnectionsManager.getInstance(aee.w0).getCurrentTime();
                k2cVar.type = "premium.promo_screen_fail";
                k2cVar.data = new TLRPC.TL_jsonNull();
                v1dVar.events.add(k2cVar);
                ConnectionsManager.getInstance(aee.w0).sendRequest(v1dVar, new bj2(z ? 1 : 0));
            }
            Runnable runnable = vk0Var2.h;
            if (runnable != null) {
                runnable.run();
                vk0Var2.h = null;
            }
            if (t47Var != null) {
                t47Var.run();
                return;
            }
            return;
        }
        if (list == null || list.isEmpty()) {
            if (t47Var != null) {
                t47Var.run();
                return;
            }
            return;
        }
        final AtomicInteger atomicInteger = new AtomicInteger(0);
        final AtomicInteger atomicInteger2 = new AtomicInteger(0);
        vk0Var2.e = null;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            final Purchase purchase = (Purchase) it.next();
            ArrayList c = purchase.c();
            JSONObject jSONObject = purchase.c;
            if (c.contains("telegram_premium")) {
                vk0Var2.e = purchase.a();
                vk0Var2.f = purchase.b();
            }
            String b3 = purchase.b();
            Set set = vk0Var2.b;
            if (set.contains(b3)) {
                b = r10;
                i = i3;
                vk0Var = vk0Var2;
                lk4.b("BillingController.onPurchasesUpdatedInternal: " + purchase.a() + " purchase is already requesting...");
            } else if (jSONObject.optInt("purchaseState", i3) != 4) {
                String optString = jSONObject.optString("obfuscatedAccountId");
                String optString2 = jSONObject.optString("obfuscatedProfileId");
                j5 j5Var = (optString == null && optString2 == null) ? null : new j5(optString, optString2, r10);
                if (j5Var == null) {
                    lk4.b("Billing: Extract payload. No AccountIdentifiers");
                } else {
                    String str = j5Var.a;
                    String str2 = j5Var.b;
                    if (str == null || str.isEmpty() || str2 == null || str2.isEmpty()) {
                        lk4.b("Billing: Extract payload. Empty AccountIdentifiers");
                    } else {
                        try {
                            inputStorePaymentPurpose = al0.b(str2);
                        } catch (Exception e) {
                            lk4.e("Billing: Extract payload, failed to get purpose", e);
                            inputStorePaymentPurpose = null;
                        }
                        String str3 = new String(Base64.decode(str, (int) r10), kn1.a);
                        lk4.b("Billing: Extract payload. obfuscatedAccountIdString=".concat(str3));
                        if (str3.startsWith("account-")) {
                            try {
                                a = k5.a(Integer.parseInt(str3.substring(8)));
                            } catch (Exception e2) {
                                lk4.e("Billing: Extract Payload", e2);
                            }
                        } else {
                            long parseLong = Long.parseLong(str3);
                            int i4 = 0;
                            while (true) {
                                if (i4 >= 4) {
                                    k5Var = null;
                                    break;
                                }
                                k5Var = k5.a(i4);
                                if (aee.h(k5Var.a).e() == parseLong) {
                                    break;
                                } else {
                                    i4++;
                                }
                            }
                            if (k5Var == null) {
                                lk4.b("Billing: Extract payload. AccountInstance not found, accountId=" + parseLong);
                            } else {
                                a = k5Var;
                            }
                        }
                        hd8Var = new hd8(a, inputStorePaymentPurpose);
                        if (hd8Var != null) {
                            Object obj = hd8Var.a;
                            Object obj2 = hd8Var.b;
                            if (obj != null && obj2 != null) {
                                if (jSONObject.optBoolean("acknowledged", true)) {
                                    vk0Var = this;
                                    lk4.b("BillingController.onPurchasesUpdatedInternal: " + purchase.a() + " purchase is purchased and acknowledged: consuming");
                                    atomicInteger.incrementAndGet();
                                    b = 0;
                                    vk0Var.d(purchase, (TLRPC.InputStorePaymentPurpose) obj2, new tk0(atomicInteger2, atomicInteger, t47Var, b));
                                } else {
                                    StringBuilder sb = new StringBuilder("BillingController.onPurchasesUpdatedInternal: ");
                                    sb.append(purchase.a());
                                    sb.append(" purchase is purchased and not acknowledged: assigning (accountId=");
                                    final k5 k5Var2 = (k5) obj;
                                    int i5 = k5Var2.a;
                                    sb.append(i5);
                                    sb.append(") (purpose=");
                                    sb.append(obj2);
                                    sb.append(")");
                                    lk4.b(sb.toString());
                                    set.add(purchase.b());
                                    final hbd hbdVar = new hbd();
                                    e1c e1cVar = new e1c();
                                    hbdVar.receipt = e1cVar;
                                    e1cVar.data = purchase.a;
                                    hbdVar.purpose = (TLRPC.InputStorePaymentPurpose) obj2;
                                    final df[] dfVarArr = new df[1];
                                    an.h3(new pk0(dfVarArr, (byte) 0));
                                    atomicInteger.incrementAndGet();
                                    int i6 = hbdVar.purpose instanceof TLRPC.TL_inputStorePaymentAuthCode ? 65608 : 65600;
                                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i5);
                                    RequestDelegate requestDelegate = new RequestDelegate() { // from class: sk0
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            vk0 vk0Var3 = vk0.this;
                                            df[] dfVarArr2 = dfVarArr;
                                            Purchase purchase2 = purchase;
                                            hbd hbdVar2 = hbdVar;
                                            k5 k5Var3 = k5Var2;
                                            yk0 yk0Var3 = yk0Var2;
                                            AtomicInteger atomicInteger3 = atomicInteger2;
                                            AtomicInteger atomicInteger4 = atomicInteger;
                                            t47 t47Var2 = t47Var;
                                            an.h3(new pk0(dfVarArr2, (byte) 1));
                                            vk0Var3.b.remove(purchase2.b());
                                            if (!(tLObject instanceof TLRPC.Updates)) {
                                                StringBuilder sb2 = new StringBuilder("BillingController.onPurchasesUpdatedInternal: ");
                                                sb2.append(purchase2.a());
                                                sb2.append(" purchase is purchased and failed to assign: ");
                                                dd9.r(tL_error == null ? null : tL_error.text, sb2);
                                                Runnable runnable2 = vk0Var3.h;
                                                if (runnable2 != null) {
                                                    runnable2.run();
                                                    vk0Var3.h = null;
                                                }
                                                if (tL_error != null) {
                                                    q28.e().m(q28.t5, hbdVar2, tL_error);
                                                }
                                                an.h3(new tk0(atomicInteger3, atomicInteger4, t47Var2, (byte) 2));
                                                return;
                                            }
                                            lk4.b("BillingController.onPurchasesUpdatedInternal: " + purchase2.a() + " purchase is purchased and now assigned");
                                            if (hbdVar2.purpose instanceof TLRPC.TL_inputStorePaymentAuthCode) {
                                                ArrayList A0 = wp7.A0((TLRPC.Updates) tLObject, odc.class);
                                                int size = A0.size();
                                                int i7 = 0;
                                                while (i7 < size) {
                                                    Object obj3 = A0.get(i7);
                                                    i7++;
                                                    an.h3(new t47((Object) k5Var3, (Object) hbdVar2, obj3, (byte) 17));
                                                }
                                            }
                                            wp7.w1(k5Var3.a).f4((TLRPC.Updates) tLObject, false);
                                            ArrayList c2 = purchase2.c();
                                            int size2 = c2.size();
                                            int i8 = 0;
                                            while (i8 < size2) {
                                                Object obj4 = c2.get(i8);
                                                i8++;
                                                fy2 fy2Var = (fy2) vk0Var3.a.remove((String) obj4);
                                                if (fy2Var != null) {
                                                    fy2Var.accept(yk0Var3);
                                                }
                                            }
                                            vk0Var3.d(purchase2, hbdVar2.purpose, new tk0(atomicInteger3, atomicInteger4, t47Var2, (byte) 1));
                                            JSONObject jSONObject2 = purchase2.c;
                                            String optString3 = jSONObject2.optString("obfuscatedAccountId");
                                            String optString4 = jSONObject2.optString("obfuscatedProfileId");
                                            String str4 = ((optString3 == null && optString4 == null) ? null : new j5(optString3, optString4, false)).b;
                                            try {
                                                lk4.b("BillingUtilities.clearPurpose: got {" + str4 + "}");
                                                SerializedData serializedData = new SerializedData(Utilities.v(str4));
                                                zk0 a2 = zk0.a(serializedData.readInt32(true), serializedData);
                                                SerializedData serializedData2 = new SerializedData(8);
                                                serializedData2.writeInt64(a2.b);
                                                String f = Utilities.f(serializedData2.toByteArray());
                                                serializedData2.cleanup();
                                                lk4.b("BillingUtilities.clearPurpose: id_hex = ".concat(f));
                                                a.b.getSharedPreferences("purchases", 0).edit().remove(f).apply();
                                            } catch (Exception e3) {
                                                lk4.g(e3, true);
                                            }
                                        }
                                    };
                                    vk0Var = this;
                                    connectionsManager.sendRequest(hbdVar, requestDelegate, i6);
                                    b = 0;
                                }
                                i = 1;
                            }
                        }
                        lk4.b("BillingController.onPurchasesUpdatedInternal: " + purchase.a() + " purchase is purchased, but failed to extract saved payload");
                        vk0Var2 = this;
                        b2 = (byte) 0;
                        i3 = 1;
                        yk0Var2 = yk0Var;
                        r10 = b2;
                    }
                }
                hd8Var = null;
                if (hd8Var != null) {
                }
                lk4.b("BillingController.onPurchasesUpdatedInternal: " + purchase.a() + " purchase is purchased, but failed to extract saved payload");
                vk0Var2 = this;
                b2 = (byte) 0;
                i3 = 1;
                yk0Var2 = yk0Var;
                r10 = b2;
            } else {
                b = r10;
                vk0Var = vk0Var2;
                StringBuilder sb2 = new StringBuilder("BillingController.onPurchasesUpdatedInternal: ");
                sb2.append(purchase.a());
                sb2.append(" purchase is (state=");
                i = 1;
                sb2.append(jSONObject.optInt("purchaseState", 1) != 4 ? 1 : 2);
                sb2.append("), (isAcknowledged=");
                sb2.append(jSONObject.optBoolean("acknowledged", true));
                dd9.r(")", sb2);
            }
            vk0Var2 = vk0Var;
            i3 = i;
            b2 = b;
            yk0Var2 = yk0Var;
            r10 = b2;
        }
        if (atomicInteger.get() != 0 || t47Var == null) {
            return;
        }
        t47Var.run();
    }

    public final void n(yk0 yk0Var, List list) {
        lk4.b("Billing: Query product details finished " + yk0Var + ", " + list);
        byte b = 0;
        if (yk0Var.a != 0) {
            r();
            int i = this.j - 1;
            this.j = i;
            if (i > 0) {
                an.i3(new qk0(this, b), i == 2 ? 1000L : 10000L);
                return;
            }
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            x49 x49Var = (x49) it.next();
            if (x49Var.c.equals("telegram_premium")) {
                l = x49Var;
            }
        }
        if (l == null) {
            r();
            return;
        }
        boolean z = n;
        int i2 = q28.s5;
        if (z) {
            n = false;
            q28.e().m(i2, new Object[0]);
        }
        q28.e().m(i2, new Object[0]);
    }

    public final void o(List list, uk0 uk0Var) {
        if (!j()) {
            ujd.b("Billing: Controller should be ready for this call!");
            return;
        }
        jc5 jc5Var = new jc5((byte) 22);
        if (list == null || list.isEmpty()) {
            no6.j("Product list cannot be empty.");
            return;
        }
        HashSet hashSet = new HashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ah9 ah9Var = (ah9) it.next();
            if (!"play_pass_subs".equals(ah9Var.b)) {
                hashSet.add(ah9Var.b);
            }
        }
        if (hashSet.size() > 1) {
            no6.j("All products should be of the same product type.");
            return;
        }
        npf p = npf.p(list);
        jc5Var.b = p;
        if (p == null) {
            no6.j("Product list must be set to a non empty list.");
            return;
        }
        this.d.c(new zk8(jc5Var), new tg0(uk0Var, (byte) 4));
    }

    public final void p(String str, ve9 ve9Var) {
        nk0 nk0Var = this.d;
        nk0Var.getClass();
        if (nk0.f(new fff(nk0Var, ve9Var, str), 30000L, new dwf((Object) nk0Var, (Object) ve9Var, (byte) 16), nk0Var.r(), nk0Var.e()) == null) {
            yk0 u = nk0Var.u();
            nk0Var.x(25, 9, u);
            bpf bpfVar = npf.b;
            ve9Var.a(u, wrf.e);
        }
    }

    public final void q() {
        if (j()) {
            return;
        }
        try {
            al0.a(this.c);
            if (z31.b()) {
                return;
            }
            this.d.d(this);
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }
}
