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
import org.telegram.tlgen.TLMethod_help_saveAppLog;
import org.telegram.tlgen.TLMethod_payments_assignPlayMarketTransaction;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class yk0 implements rk0 {
    public static final fi9 k;
    public static b69 l;
    public static yk0 m;
    public static boolean n;
    public static NumberFormat o;
    public final qk0 d;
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
        z53 z53Var = new z53();
        z53Var.c = "subs";
        z53Var.b = "telegram_premium";
        k = z53Var.a();
    }

    public yk0(Context context) {
        qk0 cbeVar;
        ol olVar = new ol(context);
        olVar.a = new nu7();
        olVar.c = this;
        if (context == null) {
            wo6.j("Please provide a valid Context.");
            throw null;
        }
        if (((yk0) olVar.c) == null) {
            wo6.j("Please provide a valid listener for purchases updates.");
            throw null;
        }
        if (((nu7) olVar.a) == null) {
            wo6.j("Pending purchases for one-time products must be supported.");
            throw null;
        }
        ((nu7) olVar.a).getClass();
        yk0 yk0Var = (yk0) olVar.c;
        nu7 nu7Var = (nu7) olVar.a;
        if (yk0Var != null) {
            yk0 yk0Var2 = (yk0) olVar.c;
            cbeVar = olVar.a() ? new cbe(nu7Var, context, yk0Var2, olVar) : new qk0(nu7Var, context, yk0Var2, olVar);
        } else {
            cbeVar = olVar.a() ? new cbe(nu7Var, context, olVar) : new qk0(nu7Var, context, olVar);
        }
        this.d = cbeVar;
    }

    public static String f(String str, int i, long j, boolean z) {
        if (str == null || str.isEmpty()) {
            return String.valueOf(j);
        }
        if ("TON".equalsIgnoreCase(str)) {
            return "TON " + (j / 1.0E9d);
        }
        if ("XTR".equalsIgnoreCase(str)) {
            return "XTR ".concat(xo6.E(j, ','));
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

    public static yk0 h() {
        yk0 yk0Var = m;
        if (yk0Var != null) {
            return yk0Var;
        }
        yk0 yk0Var2 = new yk0(a.b);
        m = yk0Var2;
        return yk0Var2;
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
        j38.e().m(j38.s5, new Object[0]);
    }

    @Override // rk0
    public final void a(bl0 bl0Var) {
        tk4.b("Billing: Setup finished with result " + bl0Var);
        if (bl0Var.a != 0) {
            if (this.g) {
                return;
            }
            r();
            return;
        }
        this.g = false;
        this.j = 3;
        try {
            o(Collections.singletonList(k), new uk0(this, (byte) 1));
        } catch (Exception e) {
            tk4.g(e, true);
        }
        byte b = 2;
        p("inapp", new uk0(this, b));
        p("subs", new uk0(this, b));
        ArrayList arrayList = this.i;
        if (arrayList.isEmpty()) {
            return;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            cn.g3((Runnable) arrayList.get(i));
        }
        arrayList.clear();
    }

    @Override // rk0
    public final void b() {
        tk4.b("Billing: Service disconnected");
        int i = this.g ? 15000 : 5000;
        this.g = true;
        cn.h3(new tk0(this, (byte) 1), i);
    }

    public final void c(String str, oy2 oy2Var) {
        this.a.put(str, oy2Var);
    }

    public final void d(Purchase purchase, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, Runnable runnable) {
        if ((inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentGiftPremium) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentPremiumGiftCode) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsTopup) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsGift) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentPremiumGiveaway) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsGiveaway) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentAuthCode)) {
            tk4.b("BillingController consumeGiftPurchase " + inputStorePaymentPurpose + " " + purchase.a() + " " + purchase.b());
            String b = purchase.b();
            if (b == null) {
                wo6.j("Purchase token must be set");
                return;
            }
            ly2 ly2Var = new ly2();
            ly2Var.a = b;
            this.d.a(ly2Var, new eg((Object) inputStorePaymentPurpose, (Object) purchase, (Object) runnable, (byte) 4));
        }
    }

    public final String e(long j, String str) {
        return f(str, g(str), j, false);
    }

    public final int g(String str) {
        HashMap hashMap = this.c;
        dl0.a(hashMap);
        return ((Integer) Map.-EL.getOrDefault(hashMap, str, 0)).intValue();
    }

    public final boolean j() {
        qk0 qk0Var = this.d;
        qk0Var.getClass();
        return qk0Var.o();
    }

    public final void k(Activity activity, k5 k5Var, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list) {
        l(activity, k5Var, inputStorePaymentPurpose, list, null, false);
    }

    public final void l(Activity activity, k5 k5Var, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, e8e e8eVar, boolean z) {
        if (!j() || activity == null) {
            return;
        }
        if (((inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentGiftPremium) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsTopup) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsGift)) && !z) {
            tk4.b("BillingController.launchBillingFlow, checking consumables");
            p("inapp", new fj(this, activity, k5Var, inputStorePaymentPurpose, list, e8eVar));
            return;
        }
        if (z) {
            tk4.b("BillingController.launchBillingFlow, consumables checked, launching flow...");
        }
        boolean o2 = hwc.h(k5Var.a).o();
        int i = k5Var.a;
        boolean z2 = false;
        String encodeToString = o2 ? Base64.encodeToString(String.valueOf(hwc.h(i).e()).getBytes(rn1.a), 0) : Base64.encodeToString(dg9.m(i, "account-").getBytes(rn1.a), 0);
        long nextLong = Utilities.b.nextLong();
        tk4.b("BillingUtilities.savePurpose id=" + nextLong + " paymentPurpose=" + inputStorePaymentPurpose);
        SerializedData serializedData = new SerializedData(8);
        serializedData.writeInt64(nextLong);
        String f = Utilities.f(serializedData.toByteArray());
        serializedData.cleanup();
        tk4.b("BillingUtilities.savePurpose id_hex=" + f + " paymentPurpose=" + inputStorePaymentPurpose);
        cl0 cl0Var = new cl0();
        cl0Var.b = nextLong;
        cl0Var.a = 1;
        cl0Var.c = inputStorePaymentPurpose;
        SerializedData serializedData2 = new SerializedData(cl0Var.getObjectSize());
        cl0Var.serializeToStream(serializedData2);
        String f2 = Utilities.f(serializedData2.toByteArray());
        serializedData2.cleanup();
        e8e e8eVar2 = null;
        if (cl0Var.getObjectSize() > 28) {
            tk4.b("BillingUtilities.savePurpose: sending short version, original size is " + cl0Var.getObjectSize() + " bytes");
            cl0Var.a = 0;
            cl0Var.c = null;
        }
        SerializedData serializedData3 = new SerializedData(cl0Var.getObjectSize());
        cl0Var.serializeToStream(serializedData3);
        String f3 = Utilities.f(serializedData3.toByteArray());
        serializedData3.cleanup();
        a.b.getSharedPreferences("purchases", 0).edit().putString(f, f2).apply();
        tk4.b("BillingUtilities.savePurpose: saved {" + f2 + "} under " + f);
        StringBuilder sb = new StringBuilder("BillingUtilities.savePurpose: but sending {");
        sb.append(f3);
        sb.append("}");
        tk4.b(sb.toString());
        dh3 dh3Var = new dh3();
        dh3Var.b = (byte) 0;
        dh3Var.a = true;
        ArrayList arrayList = new ArrayList(list);
        if (e8eVar != null) {
            dh3Var = new dh3();
            dh3Var.c = (String) e8eVar.b;
            dh3Var.b = e8eVar.a;
        }
        qk0 qk0Var = this.d;
        boolean isEmpty = arrayList.isEmpty();
        if (isEmpty) {
            wo6.j("Details of the products must be provided.");
            return;
        }
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (((zk0) obj) == null) {
                wo6.j("ProductDetailsParams cannot be null.");
                return;
            }
        }
        al0 al0Var = new al0();
        if (!isEmpty && !((zk0) arrayList.get(0)).a.b.optString("packageName").isEmpty()) {
            z2 = true;
        }
        al0Var.b = z2;
        al0Var.a = encodeToString;
        al0Var.c = f3;
        boolean isEmpty2 = TextUtils.isEmpty((String) dh3Var.c);
        if (dh3Var.a || !isEmpty2) {
            e8eVar2 = new e8e();
            e8eVar2.b = (String) dh3Var.c;
            e8eVar2.a = dh3Var.b;
        } else {
            wo6.j("Old SKU purchase information(token/id) or original external transaction id must be provided.");
        }
        al0Var.d = e8eVar2;
        al0Var.f = new ArrayList();
        al0Var.e = v7e.p(arrayList);
        int i3 = qk0Var.b(activity, al0Var).a;
        if (i3 != 0) {
            StringBuilder sb2 = new StringBuilder("Billing: Launch Error: ");
            sb2.append(i3);
            sb2.append(", ");
            sb2.append(encodeToString);
            sb2.append(", ");
            dg9.s(f3, sb2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x017f  */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v13 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(bl0 bl0Var, List list, final o57 o57Var) {
        byte b;
        int i;
        yk0 yk0Var;
        byte b2;
        TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose;
        k5 a;
        me8 me8Var;
        k5 k5Var;
        yk0 yk0Var2 = this;
        final bl0 bl0Var2 = bl0Var;
        tk4.b("Billing: Purchases updated: " + bl0Var2 + ", " + list);
        int i2 = bl0Var2.a;
        ?? r10 = 0;
        boolean z = false;
        int i3 = 1;
        if (i2 != 0) {
            if (i2 == 1) {
                TLMethod_help_saveAppLog tLMethod_help_saveAppLog = new TLMethod_help_saveAppLog();
                TLRPC.TL_inputAppEvent tL_inputAppEvent = new TLRPC.TL_inputAppEvent();
                tL_inputAppEvent.time = ConnectionsManager.getInstance(hwc.w0).getCurrentTime();
                tL_inputAppEvent.type = "premium.promo_screen_fail";
                tL_inputAppEvent.data = new TLRPC.TL_jsonNull();
                tLMethod_help_saveAppLog.events.add(tL_inputAppEvent);
                ConnectionsManager.getInstance(hwc.w0).sendRequest(tLMethod_help_saveAppLog, new lj2(z ? 1 : 0));
            }
            Runnable runnable = yk0Var2.h;
            if (runnable != null) {
                runnable.run();
                yk0Var2.h = null;
            }
            if (o57Var != null) {
                o57Var.run();
                return;
            }
            return;
        }
        if (list == null || list.isEmpty()) {
            if (o57Var != null) {
                o57Var.run();
                return;
            }
            return;
        }
        final AtomicInteger atomicInteger = new AtomicInteger(0);
        final AtomicInteger atomicInteger2 = new AtomicInteger(0);
        yk0Var2.e = null;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            final Purchase purchase = (Purchase) it.next();
            ArrayList c = purchase.c();
            JSONObject jSONObject = purchase.c;
            if (c.contains("telegram_premium")) {
                yk0Var2.e = purchase.a();
                yk0Var2.f = purchase.b();
            }
            String b3 = purchase.b();
            Set set = yk0Var2.b;
            if (set.contains(b3)) {
                b = r10;
                i = i3;
                yk0Var = yk0Var2;
                tk4.b("BillingController.onPurchasesUpdatedInternal: " + purchase.a() + " purchase is already requesting...");
            } else if (jSONObject.optInt("purchaseState", i3) != 4) {
                String optString = jSONObject.optString("obfuscatedAccountId");
                String optString2 = jSONObject.optString("obfuscatedProfileId");
                j5 j5Var = (optString == null && optString2 == null) ? null : new j5(optString, optString2, r10);
                if (j5Var == null) {
                    tk4.b("Billing: Extract payload. No AccountIdentifiers");
                } else {
                    String str = j5Var.a;
                    String str2 = j5Var.b;
                    if (str == null || str.isEmpty() || str2 == null || str2.isEmpty()) {
                        tk4.b("Billing: Extract payload. Empty AccountIdentifiers");
                    } else {
                        try {
                            inputStorePaymentPurpose = dl0.b(str2);
                        } catch (Exception e) {
                            tk4.e("Billing: Extract payload, failed to get purpose", e);
                            inputStorePaymentPurpose = null;
                        }
                        String str3 = new String(Base64.decode(str, (int) r10), rn1.a);
                        tk4.b("Billing: Extract payload. obfuscatedAccountIdString=".concat(str3));
                        if (str3.startsWith("account-")) {
                            try {
                                a = k5.a(Integer.parseInt(str3.substring(8)));
                            } catch (Exception e2) {
                                tk4.e("Billing: Extract Payload", e2);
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
                                if (hwc.h(k5Var.a).e() == parseLong) {
                                    break;
                                } else {
                                    i4++;
                                }
                            }
                            if (k5Var == null) {
                                tk4.b("Billing: Extract payload. AccountInstance not found, accountId=" + parseLong);
                            } else {
                                a = k5Var;
                            }
                        }
                        me8Var = new me8(a, inputStorePaymentPurpose);
                        if (me8Var != null) {
                            Object obj = me8Var.a;
                            Object obj2 = me8Var.b;
                            if (obj != null && obj2 != null) {
                                if (jSONObject.optBoolean("acknowledged", true)) {
                                    yk0Var = this;
                                    tk4.b("BillingController.onPurchasesUpdatedInternal: " + purchase.a() + " purchase is purchased and acknowledged: consuming");
                                    atomicInteger.incrementAndGet();
                                    b = 0;
                                    yk0Var.d(purchase, (TLRPC.InputStorePaymentPurpose) obj2, new wk0(atomicInteger2, atomicInteger, o57Var, b));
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
                                    tk4.b(sb.toString());
                                    set.add(purchase.b());
                                    final TLMethod_payments_assignPlayMarketTransaction tLMethod_payments_assignPlayMarketTransaction = new TLMethod_payments_assignPlayMarketTransaction();
                                    TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                                    tLMethod_payments_assignPlayMarketTransaction.receipt = tL_dataJSON;
                                    tL_dataJSON.data = purchase.a;
                                    tLMethod_payments_assignPlayMarketTransaction.purpose = (TLRPC.InputStorePaymentPurpose) obj2;
                                    final ef[] efVarArr = new ef[1];
                                    cn.g3(new sk0(efVarArr, (byte) 0));
                                    atomicInteger.incrementAndGet();
                                    int i6 = tLMethod_payments_assignPlayMarketTransaction.purpose instanceof TLRPC.TL_inputStorePaymentAuthCode ? 65608 : 65600;
                                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i5);
                                    RequestDelegate requestDelegate = new RequestDelegate() { // from class: vk0
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            yk0 yk0Var3 = yk0.this;
                                            ef[] efVarArr2 = efVarArr;
                                            Purchase purchase2 = purchase;
                                            TLMethod_payments_assignPlayMarketTransaction tLMethod_payments_assignPlayMarketTransaction2 = tLMethod_payments_assignPlayMarketTransaction;
                                            k5 k5Var3 = k5Var2;
                                            bl0 bl0Var3 = bl0Var2;
                                            AtomicInteger atomicInteger3 = atomicInteger2;
                                            AtomicInteger atomicInteger4 = atomicInteger;
                                            o57 o57Var2 = o57Var;
                                            cn.g3(new sk0(efVarArr2, (byte) 1));
                                            yk0Var3.b.remove(purchase2.b());
                                            if (!(tLObject instanceof TLRPC.Updates)) {
                                                StringBuilder sb2 = new StringBuilder("BillingController.onPurchasesUpdatedInternal: ");
                                                sb2.append(purchase2.a());
                                                sb2.append(" purchase is purchased and failed to assign: ");
                                                dg9.s(tL_error == null ? null : tL_error.text, sb2);
                                                Runnable runnable2 = yk0Var3.h;
                                                if (runnable2 != null) {
                                                    runnable2.run();
                                                    yk0Var3.h = null;
                                                }
                                                if (tL_error != null) {
                                                    j38.e().m(j38.t5, tLMethod_payments_assignPlayMarketTransaction2, tL_error);
                                                }
                                                cn.g3(new wk0(atomicInteger3, atomicInteger4, o57Var2, (byte) 2));
                                                return;
                                            }
                                            tk4.b("BillingController.onPurchasesUpdatedInternal: " + purchase2.a() + " purchase is purchased and now assigned");
                                            if (tLMethod_payments_assignPlayMarketTransaction2.purpose instanceof TLRPC.TL_inputStorePaymentAuthCode) {
                                                ArrayList z0 = pq7.z0((TLRPC.Updates) tLObject, TL_update.TL_updateSentPhoneCode.class);
                                                int size = z0.size();
                                                int i7 = 0;
                                                while (i7 < size) {
                                                    Object obj3 = z0.get(i7);
                                                    i7++;
                                                    cn.g3(new o57(k5Var3, tLMethod_payments_assignPlayMarketTransaction2, (TL_update.TL_updateSentPhoneCode) obj3, (byte) 17));
                                                }
                                            }
                                            pq7.v1(k5Var3.a).d4((TLRPC.Updates) tLObject, false);
                                            ArrayList c2 = purchase2.c();
                                            int size2 = c2.size();
                                            int i8 = 0;
                                            while (i8 < size2) {
                                                Object obj4 = c2.get(i8);
                                                i8++;
                                                oy2 oy2Var = (oy2) yk0Var3.a.remove((String) obj4);
                                                if (oy2Var != null) {
                                                    oy2Var.accept(bl0Var3);
                                                }
                                            }
                                            yk0Var3.d(purchase2, tLMethod_payments_assignPlayMarketTransaction2.purpose, new wk0(atomicInteger3, atomicInteger4, o57Var2, (byte) 1));
                                            JSONObject jSONObject2 = purchase2.c;
                                            String optString3 = jSONObject2.optString("obfuscatedAccountId");
                                            String optString4 = jSONObject2.optString("obfuscatedProfileId");
                                            String str4 = ((optString3 == null && optString4 == null) ? null : new j5(optString3, optString4, false)).b;
                                            try {
                                                tk4.b("BillingUtilities.clearPurpose: got {" + str4 + "}");
                                                SerializedData serializedData = new SerializedData(Utilities.v(str4));
                                                cl0 a2 = cl0.a(serializedData.readInt32(true), serializedData);
                                                SerializedData serializedData2 = new SerializedData(8);
                                                serializedData2.writeInt64(a2.b);
                                                String f = Utilities.f(serializedData2.toByteArray());
                                                serializedData2.cleanup();
                                                tk4.b("BillingUtilities.clearPurpose: id_hex = ".concat(f));
                                                a.b.getSharedPreferences("purchases", 0).edit().remove(f).apply();
                                            } catch (Exception e3) {
                                                tk4.g(e3, true);
                                            }
                                        }
                                    };
                                    yk0Var = this;
                                    connectionsManager.sendRequest(tLMethod_payments_assignPlayMarketTransaction, requestDelegate, i6);
                                    b = 0;
                                }
                                i = 1;
                            }
                        }
                        tk4.b("BillingController.onPurchasesUpdatedInternal: " + purchase.a() + " purchase is purchased, but failed to extract saved payload");
                        yk0Var2 = this;
                        b2 = (byte) 0;
                        i3 = 1;
                        bl0Var2 = bl0Var;
                        r10 = b2;
                    }
                }
                me8Var = null;
                if (me8Var != null) {
                }
                tk4.b("BillingController.onPurchasesUpdatedInternal: " + purchase.a() + " purchase is purchased, but failed to extract saved payload");
                yk0Var2 = this;
                b2 = (byte) 0;
                i3 = 1;
                bl0Var2 = bl0Var;
                r10 = b2;
            } else {
                b = r10;
                yk0Var = yk0Var2;
                StringBuilder sb2 = new StringBuilder("BillingController.onPurchasesUpdatedInternal: ");
                sb2.append(purchase.a());
                sb2.append(" purchase is (state=");
                i = 1;
                sb2.append(jSONObject.optInt("purchaseState", 1) != 4 ? 1 : 2);
                sb2.append("), (isAcknowledged=");
                sb2.append(jSONObject.optBoolean("acknowledged", true));
                dg9.s(")", sb2);
            }
            yk0Var2 = yk0Var;
            i3 = i;
            b2 = b;
            bl0Var2 = bl0Var;
            r10 = b2;
        }
        if (atomicInteger.get() != 0 || o57Var == null) {
            return;
        }
        o57Var.run();
    }

    public final void n(bl0 bl0Var, List list) {
        tk4.b("Billing: Query product details finished " + bl0Var + ", " + list);
        byte b = 0;
        if (bl0Var.a != 0) {
            r();
            int i = this.j - 1;
            this.j = i;
            if (i > 0) {
                cn.h3(new tk0(this, b), i == 2 ? 1000L : 10000L);
                return;
            }
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            b69 b69Var = (b69) it.next();
            if (b69Var.c.equals("telegram_premium")) {
                l = b69Var;
            }
        }
        if (l == null) {
            r();
            return;
        }
        boolean z = n;
        int i2 = j38.s5;
        if (z) {
            n = false;
            j38.e().m(i2, new Object[0]);
        }
        j38.e().m(i2, new Object[0]);
    }

    public final void o(List list, xk0 xk0Var) {
        if (!j()) {
            w5c.h("Billing: Controller should be ready for this call!");
            return;
        }
        eg9 eg9Var = new eg9((byte) 1);
        if (list == null || list.isEmpty()) {
            wo6.j("Product list cannot be empty.");
            return;
        }
        HashSet hashSet = new HashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            fi9 fi9Var = (fi9) it.next();
            if (!"play_pass_subs".equals(fi9Var.b)) {
                hashSet.add(fi9Var.b);
            }
        }
        if (hashSet.size() > 1) {
            wo6.j("All products should be of the same product type.");
            return;
        }
        v7e p = v7e.p(list);
        eg9Var.b = p;
        if (p == null) {
            wo6.j("Product list must be set to a non empty list.");
            return;
        }
        this.d.c(new r39(eg9Var), new wg0(xk0Var, (byte) 4));
    }

    public final void p(String str, yf9 yf9Var) {
        qk0 qk0Var = this.d;
        qk0Var.getClass();
        if (qk0.f(new nxd(qk0Var, yf9Var, str), 30000L, new mee((Object) qk0Var, (Object) yf9Var, (byte) 16), qk0Var.r(), qk0Var.e()) == null) {
            bl0 u = qk0Var.u();
            qk0Var.x(25, 9, u);
            j7e j7eVar = v7e.b;
            yf9Var.a(u, eae.e);
        }
    }

    public final void q() {
        if (j()) {
            return;
        }
        try {
            dl0.a(this.c);
            if (g41.b()) {
                return;
            }
            this.d.d(this);
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }
}
