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
import org.telegram.tgnet.tl.TL_update;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class yj0 implements rj0 {
    public static final lg9 k;
    public static n49 l;
    public static yj0 m;
    public static boolean n;
    public static NumberFormat o;
    public final qj0 d;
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
        pa5 pa5Var = new pa5();
        pa5Var.c = "subs";
        pa5Var.b = "telegram_premium";
        k = pa5Var.a();
    }

    public yj0(Context context) {
        qj0 n8eVar;
        ok okVar = new ok(context);
        okVar.a = new bt7();
        okVar.c = this;
        if (context == null) {
            nn6.k("Please provide a valid Context.");
            throw null;
        }
        if (((yj0) okVar.c) == null) {
            nn6.k("Please provide a valid listener for purchases updates.");
            throw null;
        }
        if (((bt7) okVar.a) == null) {
            nn6.k("Pending purchases for one-time products must be supported.");
            throw null;
        }
        ((bt7) okVar.a).getClass();
        yj0 yj0Var = (yj0) okVar.c;
        bt7 bt7Var = (bt7) okVar.a;
        if (yj0Var != null) {
            yj0 yj0Var2 = (yj0) okVar.c;
            n8eVar = okVar.a() ? new n8e(bt7Var, context, yj0Var2, okVar) : new qj0(bt7Var, context, yj0Var2, okVar);
        } else {
            n8eVar = okVar.a() ? new n8e(bt7Var, context, okVar) : new qj0(bt7Var, context, okVar);
        }
        this.d = n8eVar;
    }

    public static String f(String str, int i, long j, boolean z) {
        if (str == null || str.isEmpty()) {
            return String.valueOf(j);
        }
        if ("TON".equalsIgnoreCase(str)) {
            return "TON " + (j / 1.0E9d);
        }
        if ("XTR".equalsIgnoreCase(str)) {
            return "XTR ".concat(on6.E(j, ','));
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

    public static yj0 h() {
        yj0 yj0Var = m;
        if (yj0Var != null) {
            return yj0Var;
        }
        yj0 yj0Var2 = new yj0(a.b);
        m = yj0Var2;
        return yj0Var2;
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
        v18.e().m(v18.o5, new Object[0]);
    }

    @Override // rj0
    public final void a(bk0 bk0Var) {
        pj4.b("Billing: Setup finished with result " + bk0Var);
        if (bk0Var.a != 0) {
            if (this.g) {
                return;
            }
            r();
            return;
        }
        this.g = false;
        this.j = 3;
        try {
            o(Collections.singletonList(k), new uj0(this, (byte) 1));
        } catch (Exception e) {
            pj4.g(e, true);
        }
        byte b = 2;
        p("inapp", new uj0(this, b));
        p("subs", new uj0(this, b));
        ArrayList arrayList = this.i;
        if (arrayList.isEmpty()) {
            return;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            cm.f3((Runnable) arrayList.get(i));
        }
        arrayList.clear();
    }

    @Override // rj0
    public final void b() {
        pj4.b("Billing: Service disconnected");
        int i = this.g ? 15000 : 5000;
        this.g = true;
        cm.g3(new tj0(this, (byte) 1), i);
    }

    public final void c(String str, lx2 lx2Var) {
        this.a.put(str, lx2Var);
    }

    public final void d(Purchase purchase, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, Runnable runnable) {
        if ((inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentGiftPremium) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentPremiumGiftCode) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsTopup) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsGift) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentPremiumGiveaway) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsGiveaway) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentAuthCode)) {
            pj4.b("BillingController consumeGiftPurchase " + inputStorePaymentPurpose + " " + purchase.a() + " " + purchase.b());
            String b = purchase.b();
            if (b == null) {
                nn6.k("Purchase token must be set");
                return;
            }
            ix2 ix2Var = new ix2();
            ix2Var.a = b;
            this.d.a(ix2Var, new df((Object) inputStorePaymentPurpose, (Object) purchase, (Object) runnable, (byte) 4));
        }
    }

    public final String e(long j, String str) {
        return f(str, g(str), j, false);
    }

    public final int g(String str) {
        HashMap hashMap = this.c;
        dk0.a(hashMap);
        return ((Integer) Map.-EL.getOrDefault(hashMap, str, 0)).intValue();
    }

    public final boolean j() {
        qj0 qj0Var = this.d;
        qj0Var.getClass();
        return qj0Var.o();
    }

    public final void k(Activity activity, k5 k5Var, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list) {
        l(activity, k5Var, inputStorePaymentPurpose, list, null, false);
    }

    public final void l(Activity activity, k5 k5Var, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, p5e p5eVar, boolean z) {
        if (!j() || activity == null) {
            return;
        }
        if (((inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentGiftPremium) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsTopup) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsGift)) && !z) {
            pj4.b("BillingController.launchBillingFlow, checking consumables");
            p("inapp", new fi(this, activity, k5Var, inputStorePaymentPurpose, list, p5eVar));
            return;
        }
        if (z) {
            pj4.b("BillingController.launchBillingFlow, consumables checked, launching flow...");
        }
        boolean o2 = ztc.h(k5Var.a).o();
        int i = k5Var.a;
        boolean z2 = false;
        String encodeToString = o2 ? Base64.encodeToString(String.valueOf(ztc.h(i).e()).getBytes(tm1.a), 0) : Base64.encodeToString(le9.l(i, "account-").getBytes(tm1.a), 0);
        long nextLong = Utilities.b.nextLong();
        pj4.b("BillingUtilities.savePurpose id=" + nextLong + " paymentPurpose=" + inputStorePaymentPurpose);
        SerializedData serializedData = new SerializedData(8);
        serializedData.writeInt64(nextLong);
        String f = Utilities.f(serializedData.toByteArray());
        serializedData.cleanup();
        pj4.b("BillingUtilities.savePurpose id_hex=" + f + " paymentPurpose=" + inputStorePaymentPurpose);
        ck0 ck0Var = new ck0();
        ck0Var.b = nextLong;
        ck0Var.a = 1;
        ck0Var.c = inputStorePaymentPurpose;
        SerializedData serializedData2 = new SerializedData(ck0Var.getObjectSize());
        ck0Var.serializeToStream(serializedData2);
        String f2 = Utilities.f(serializedData2.toByteArray());
        serializedData2.cleanup();
        p5e p5eVar2 = null;
        if (ck0Var.getObjectSize() > 28) {
            pj4.b("BillingUtilities.savePurpose: sending short version, original size is " + ck0Var.getObjectSize() + " bytes");
            ck0Var.a = 0;
            ck0Var.c = null;
        }
        SerializedData serializedData3 = new SerializedData(ck0Var.getObjectSize());
        ck0Var.serializeToStream(serializedData3);
        String f3 = Utilities.f(serializedData3.toByteArray());
        serializedData3.cleanup();
        a.b.getSharedPreferences("purchases", 0).edit().putString(f, f2).apply();
        pj4.b("BillingUtilities.savePurpose: saved {" + f2 + "} under " + f);
        StringBuilder sb = new StringBuilder("BillingUtilities.savePurpose: but sending {");
        sb.append(f3);
        sb.append("}");
        pj4.b(sb.toString());
        zf3 zf3Var = new zf3();
        zf3Var.b = (byte) 0;
        zf3Var.a = true;
        ArrayList arrayList = new ArrayList(list);
        if (p5eVar != null) {
            zf3Var = new zf3();
            zf3Var.c = (String) p5eVar.b;
            zf3Var.b = p5eVar.a;
        }
        qj0 qj0Var = this.d;
        boolean isEmpty = arrayList.isEmpty();
        if (isEmpty) {
            nn6.k("Details of the products must be provided.");
            return;
        }
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (((zj0) obj) == null) {
                nn6.k("ProductDetailsParams cannot be null.");
                return;
            }
        }
        ak0 ak0Var = new ak0();
        if (!isEmpty && !((zj0) arrayList.get(0)).a.b.optString("packageName").isEmpty()) {
            z2 = true;
        }
        ak0Var.b = z2;
        ak0Var.a = encodeToString;
        ak0Var.c = f3;
        boolean isEmpty2 = TextUtils.isEmpty((String) zf3Var.c);
        if (zf3Var.a || !isEmpty2) {
            p5eVar2 = new p5e();
            p5eVar2.b = (String) zf3Var.c;
            p5eVar2.a = zf3Var.b;
        } else {
            nn6.k("Old SKU purchase information(token/id) or original external transaction id must be provided.");
        }
        ak0Var.d = p5eVar2;
        ak0Var.f = new ArrayList();
        ak0Var.e = g5e.p(arrayList);
        int i3 = qj0Var.b(activity, ak0Var).a;
        if (i3 != 0) {
            StringBuilder sb2 = new StringBuilder("Billing: Launch Error: ");
            sb2.append(i3);
            sb2.append(", ");
            sb2.append(encodeToString);
            sb2.append(", ");
            le9.s(f3, sb2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x017f  */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v13 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(bk0 bk0Var, List list, final e47 e47Var) {
        byte b;
        int i;
        yj0 yj0Var;
        byte b2;
        TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose;
        k5 a;
        xc8 xc8Var;
        k5 k5Var;
        yj0 yj0Var2 = this;
        final bk0 bk0Var2 = bk0Var;
        pj4.b("Billing: Purchases updated: " + bk0Var2 + ", " + list);
        int i2 = bk0Var2.a;
        ?? r10 = 0;
        boolean z = false;
        int i3 = 1;
        if (i2 != 0) {
            if (i2 == 1) {
                TLRPC.TL_help_saveAppLog tL_help_saveAppLog = new TLRPC.TL_help_saveAppLog();
                TLRPC.TL_inputAppEvent tL_inputAppEvent = new TLRPC.TL_inputAppEvent();
                tL_inputAppEvent.time = ConnectionsManager.getInstance(ztc.w0).getCurrentTime();
                tL_inputAppEvent.type = "premium.promo_screen_fail";
                tL_inputAppEvent.data = new TLRPC.TL_jsonNull();
                tL_help_saveAppLog.events.add(tL_inputAppEvent);
                ConnectionsManager.getInstance(ztc.w0).sendRequest(tL_help_saveAppLog, new hi2(z ? 1 : 0));
            }
            Runnable runnable = yj0Var2.h;
            if (runnable != null) {
                runnable.run();
                yj0Var2.h = null;
            }
            if (e47Var != null) {
                e47Var.run();
                return;
            }
            return;
        }
        if (list == null || list.isEmpty()) {
            if (e47Var != null) {
                e47Var.run();
                return;
            }
            return;
        }
        final AtomicInteger atomicInteger = new AtomicInteger(0);
        final AtomicInteger atomicInteger2 = new AtomicInteger(0);
        yj0Var2.e = null;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            final Purchase purchase = (Purchase) it.next();
            ArrayList c = purchase.c();
            JSONObject jSONObject = purchase.c;
            if (c.contains("telegram_premium")) {
                yj0Var2.e = purchase.a();
                yj0Var2.f = purchase.b();
            }
            String b3 = purchase.b();
            Set set = yj0Var2.b;
            if (set.contains(b3)) {
                b = r10;
                i = i3;
                yj0Var = yj0Var2;
                pj4.b("BillingController.onPurchasesUpdatedInternal: " + purchase.a() + " purchase is already requesting...");
            } else if (jSONObject.optInt("purchaseState", i3) != 4) {
                String optString = jSONObject.optString("obfuscatedAccountId");
                String optString2 = jSONObject.optString("obfuscatedProfileId");
                j5 j5Var = (optString == null && optString2 == null) ? null : new j5(optString, optString2, r10);
                if (j5Var == null) {
                    pj4.b("Billing: Extract payload. No AccountIdentifiers");
                } else {
                    String str = j5Var.a;
                    String str2 = j5Var.b;
                    if (str == null || str.isEmpty() || str2 == null || str2.isEmpty()) {
                        pj4.b("Billing: Extract payload. Empty AccountIdentifiers");
                    } else {
                        try {
                            inputStorePaymentPurpose = dk0.b(str2);
                        } catch (Exception e) {
                            pj4.e("Billing: Extract payload, failed to get purpose", e);
                            inputStorePaymentPurpose = null;
                        }
                        String str3 = new String(Base64.decode(str, (int) r10), tm1.a);
                        pj4.b("Billing: Extract payload. obfuscatedAccountIdString=".concat(str3));
                        if (str3.startsWith("account-")) {
                            try {
                                a = k5.a(Integer.parseInt(str3.substring(8)));
                            } catch (Exception e2) {
                                pj4.e("Billing: Extract Payload", e2);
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
                                if (ztc.h(k5Var.a).e() == parseLong) {
                                    break;
                                } else {
                                    i4++;
                                }
                            }
                            if (k5Var == null) {
                                pj4.b("Billing: Extract payload. AccountInstance not found, accountId=" + parseLong);
                            } else {
                                a = k5Var;
                            }
                        }
                        xc8Var = new xc8(a, inputStorePaymentPurpose);
                        if (xc8Var != null) {
                            Object obj = xc8Var.a;
                            Object obj2 = xc8Var.b;
                            if (obj != null && obj2 != null) {
                                if (jSONObject.optBoolean("acknowledged", true)) {
                                    yj0Var = this;
                                    pj4.b("BillingController.onPurchasesUpdatedInternal: " + purchase.a() + " purchase is purchased and acknowledged: consuming");
                                    atomicInteger.incrementAndGet();
                                    b = 0;
                                    yj0Var.d(purchase, (TLRPC.InputStorePaymentPurpose) obj2, new wj0(atomicInteger2, atomicInteger, e47Var, b));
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
                                    pj4.b(sb.toString());
                                    set.add(purchase.b());
                                    final TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction = new TLRPC.TL_payments_assignPlayMarketTransaction();
                                    TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                                    tL_payments_assignPlayMarketTransaction.receipt = tL_dataJSON;
                                    tL_dataJSON.data = purchase.a;
                                    tL_payments_assignPlayMarketTransaction.purpose = (TLRPC.InputStorePaymentPurpose) obj2;
                                    final ee[] eeVarArr = new ee[1];
                                    cm.f3(new sj0(eeVarArr, (byte) 0));
                                    atomicInteger.incrementAndGet();
                                    int i6 = tL_payments_assignPlayMarketTransaction.purpose instanceof TLRPC.TL_inputStorePaymentAuthCode ? 65608 : 65600;
                                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i5);
                                    RequestDelegate requestDelegate = new RequestDelegate() { // from class: vj0
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            yj0 yj0Var3 = yj0.this;
                                            ee[] eeVarArr2 = eeVarArr;
                                            Purchase purchase2 = purchase;
                                            TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction2 = tL_payments_assignPlayMarketTransaction;
                                            k5 k5Var3 = k5Var2;
                                            bk0 bk0Var3 = bk0Var2;
                                            AtomicInteger atomicInteger3 = atomicInteger2;
                                            AtomicInteger atomicInteger4 = atomicInteger;
                                            e47 e47Var2 = e47Var;
                                            cm.f3(new sj0(eeVarArr2, (byte) 1));
                                            yj0Var3.b.remove(purchase2.b());
                                            if (!(tLObject instanceof TLRPC.Updates)) {
                                                StringBuilder sb2 = new StringBuilder("BillingController.onPurchasesUpdatedInternal: ");
                                                sb2.append(purchase2.a());
                                                sb2.append(" purchase is purchased and failed to assign: ");
                                                le9.s(tL_error == null ? null : tL_error.text, sb2);
                                                Runnable runnable2 = yj0Var3.h;
                                                if (runnable2 != null) {
                                                    runnable2.run();
                                                    yj0Var3.h = null;
                                                }
                                                if (tL_error != null) {
                                                    v18.e().m(v18.p5, tL_payments_assignPlayMarketTransaction2, tL_error);
                                                }
                                                cm.f3(new wj0(atomicInteger3, atomicInteger4, e47Var2, (byte) 2));
                                                return;
                                            }
                                            pj4.b("BillingController.onPurchasesUpdatedInternal: " + purchase2.a() + " purchase is purchased and now assigned");
                                            if (tL_payments_assignPlayMarketTransaction2.purpose instanceof TLRPC.TL_inputStorePaymentAuthCode) {
                                                ArrayList z0 = ep7.z0((TLRPC.Updates) tLObject, TL_update.TL_updateSentPhoneCode.class);
                                                int size = z0.size();
                                                int i7 = 0;
                                                while (i7 < size) {
                                                    Object obj3 = z0.get(i7);
                                                    i7++;
                                                    cm.f3(new e47((Object) k5Var3, (Object) tL_payments_assignPlayMarketTransaction2, obj3, (byte) 17));
                                                }
                                            }
                                            ep7.s1(k5Var3.a).Z3((TLRPC.Updates) tLObject, false);
                                            ArrayList c2 = purchase2.c();
                                            int size2 = c2.size();
                                            int i8 = 0;
                                            while (i8 < size2) {
                                                Object obj4 = c2.get(i8);
                                                i8++;
                                                lx2 lx2Var = (lx2) yj0Var3.a.remove((String) obj4);
                                                if (lx2Var != null) {
                                                    lx2Var.accept(bk0Var3);
                                                }
                                            }
                                            yj0Var3.d(purchase2, tL_payments_assignPlayMarketTransaction2.purpose, new wj0(atomicInteger3, atomicInteger4, e47Var2, (byte) 1));
                                            JSONObject jSONObject2 = purchase2.c;
                                            String optString3 = jSONObject2.optString("obfuscatedAccountId");
                                            String optString4 = jSONObject2.optString("obfuscatedProfileId");
                                            String str4 = ((optString3 == null && optString4 == null) ? null : new j5(optString3, optString4, false)).b;
                                            try {
                                                pj4.b("BillingUtilities.clearPurpose: got {" + str4 + "}");
                                                SerializedData serializedData = new SerializedData(Utilities.v(str4));
                                                ck0 a2 = ck0.a(serializedData.readInt32(true), serializedData);
                                                SerializedData serializedData2 = new SerializedData(8);
                                                serializedData2.writeInt64(a2.b);
                                                String f = Utilities.f(serializedData2.toByteArray());
                                                serializedData2.cleanup();
                                                pj4.b("BillingUtilities.clearPurpose: id_hex = ".concat(f));
                                                a.b.getSharedPreferences("purchases", 0).edit().remove(f).apply();
                                            } catch (Exception e3) {
                                                pj4.g(e3, true);
                                            }
                                        }
                                    };
                                    yj0Var = this;
                                    connectionsManager.sendRequest(tL_payments_assignPlayMarketTransaction, requestDelegate, i6);
                                    b = 0;
                                }
                                i = 1;
                            }
                        }
                        pj4.b("BillingController.onPurchasesUpdatedInternal: " + purchase.a() + " purchase is purchased, but failed to extract saved payload");
                        yj0Var2 = this;
                        b2 = (byte) 0;
                        i3 = 1;
                        bk0Var2 = bk0Var;
                        r10 = b2;
                    }
                }
                xc8Var = null;
                if (xc8Var != null) {
                }
                pj4.b("BillingController.onPurchasesUpdatedInternal: " + purchase.a() + " purchase is purchased, but failed to extract saved payload");
                yj0Var2 = this;
                b2 = (byte) 0;
                i3 = 1;
                bk0Var2 = bk0Var;
                r10 = b2;
            } else {
                b = r10;
                yj0Var = yj0Var2;
                StringBuilder sb2 = new StringBuilder("BillingController.onPurchasesUpdatedInternal: ");
                sb2.append(purchase.a());
                sb2.append(" purchase is (state=");
                i = 1;
                sb2.append(jSONObject.optInt("purchaseState", 1) != 4 ? 1 : 2);
                sb2.append("), (isAcknowledged=");
                sb2.append(jSONObject.optBoolean("acknowledged", true));
                le9.s(")", sb2);
            }
            yj0Var2 = yj0Var;
            i3 = i;
            b2 = b;
            bk0Var2 = bk0Var;
            r10 = b2;
        }
        if (atomicInteger.get() != 0 || e47Var == null) {
            return;
        }
        e47Var.run();
    }

    public final void n(bk0 bk0Var, List list) {
        pj4.b("Billing: Query product details finished " + bk0Var + ", " + list);
        byte b = 0;
        if (bk0Var.a != 0) {
            r();
            int i = this.j - 1;
            this.j = i;
            if (i > 0) {
                cm.g3(new tj0(this, b), i == 2 ? 1000L : 10000L);
                return;
            }
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            n49 n49Var = (n49) it.next();
            if (n49Var.c.equals("telegram_premium")) {
                l = n49Var;
            }
        }
        if (l == null) {
            r();
            return;
        }
        boolean z = n;
        int i2 = v18.o5;
        if (z) {
            n = false;
            v18.e().m(i2, new Object[0]);
        }
        v18.e().m(i2, new Object[0]);
    }

    public final void o(List list, xj0 xj0Var) {
        if (!j()) {
            wzb.b("Billing: Controller should be ready for this call!");
            return;
        }
        kf8 kf8Var = new kf8((byte) 11);
        if (list == null || list.isEmpty()) {
            nn6.k("Product list cannot be empty.");
            return;
        }
        HashSet hashSet = new HashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            lg9 lg9Var = (lg9) it.next();
            if (!"play_pass_subs".equals(lg9Var.b)) {
                hashSet.add(lg9Var.b);
            }
        }
        if (hashSet.size() > 1) {
            nn6.k("All products should be of the same product type.");
            return;
        }
        g5e p = g5e.p(list);
        kf8Var.b = p;
        if (p == null) {
            nn6.k("Product list must be set to a non empty list.");
            return;
        }
        this.d.c(new d99(kf8Var), new xh0(xj0Var, (byte) 2));
    }

    public final void p(String str, ge9 ge9Var) {
        qj0 qj0Var = this.d;
        qj0Var.getClass();
        if (qj0.f(new zud(qj0Var, ge9Var, str), 30000L, new vbe((Object) qj0Var, (Object) ge9Var, (byte) 16), qj0Var.r(), qj0Var.e()) == null) {
            bk0 u = qj0Var.u();
            qj0Var.x(25, 9, u);
            u4e u4eVar = g5e.b;
            ge9Var.a(u, p7e.e);
        }
    }

    public final void q() {
        if (j()) {
            return;
        }
        try {
            dk0.a(this.c);
            if (g31.b()) {
                return;
            }
            this.d.d(this);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }
}
