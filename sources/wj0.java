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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class wj0 implements pj0 {
    public static final l59 k;
    public static zt8 l;
    public static wj0 m;
    public static boolean n;
    public static NumberFormat o;
    public final oj0 d;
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
        k5 k5Var = new k5();
        k5Var.b = "subs";
        k5Var.a = "telegram_premium";
        k = k5Var.a();
    }

    public wj0(Context context) {
        oj0 awgVar;
        bl blVar = new bl(context);
        blVar.a = new wii((byte) 24);
        blVar.c = this;
        if (context == null) {
            qf6.j("Please provide a valid Context.");
            throw null;
        }
        if (((wj0) blVar.c) == null) {
            qf6.j("Please provide a valid listener for purchases updates.");
            throw null;
        }
        if (((wii) blVar.a) == null) {
            qf6.j("Pending purchases for one-time products must be supported.");
            throw null;
        }
        ((wii) blVar.a).getClass();
        wj0 wj0Var = (wj0) blVar.c;
        wii wiiVar = (wii) blVar.a;
        if (wj0Var != null) {
            wj0 wj0Var2 = (wj0) blVar.c;
            awgVar = blVar.a() ? new awg(wiiVar, context, wj0Var2, blVar) : new oj0(wiiVar, context, wj0Var2, blVar);
        } else {
            awgVar = blVar.a() ? new awg(wiiVar, context, blVar) : new oj0(wiiVar, context, blVar);
        }
        this.d = awgVar;
    }

    public static String f(String str, int i, long j, boolean z) {
        if (str == null || str.isEmpty()) {
            return String.valueOf(j);
        }
        if ("TON".equalsIgnoreCase(str)) {
            return "TON " + (j / 1.0E9d);
        }
        if ("XTR".equalsIgnoreCase(str)) {
            return "XTR ".concat(rf6.E(j, ','));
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

    public static wj0 h() {
        wj0 wj0Var = m;
        if (wj0Var != null) {
            return wj0Var;
        }
        wj0 wj0Var2 = new wj0(a.b);
        m = wj0Var2;
        return wj0Var2;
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
        ws7.e().m(ws7.s5, new Object[0]);
    }

    @Override // pj0
    public final void a(zj0 zj0Var) {
        qe4.b("Billing: Setup finished with result " + zj0Var);
        if (zj0Var.a != 0) {
            if (this.g) {
                return;
            }
            r();
            return;
        }
        this.g = false;
        this.j = 3;
        try {
            o(Collections.singletonList(k), new sj0(this, (byte) 1));
        } catch (Exception e) {
            qe4.g(e, true);
        }
        byte b = 2;
        p("inapp", new sj0(this, b));
        p("subs", new sj0(this, b));
        ArrayList arrayList = this.i;
        if (arrayList.isEmpty()) {
            return;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            pm.h3((Runnable) arrayList.get(i));
        }
        arrayList.clear();
    }

    @Override // pj0
    public final void b() {
        qe4.b("Billing: Service disconnected");
        int i = this.g ? 15000 : 5000;
        this.g = true;
        pm.i3(new rj0(this, (byte) 1), i);
    }

    public final void c(String str, au2 au2Var) {
        this.a.put(str, au2Var);
    }

    public final void d(Purchase purchase, h7c h7cVar, Runnable runnable) {
        if ((h7cVar instanceof j7c) || (h7cVar instanceof k7c) || (h7cVar instanceof p7c) || (h7cVar instanceof n7c) || (h7cVar instanceof l7c) || (h7cVar instanceof o7c) || (h7cVar instanceof i7c)) {
            qe4.b("BillingController consumeGiftPurchase " + h7cVar + " " + purchase.a() + " " + purchase.b());
            String b = purchase.b();
            if (b == null) {
                qf6.j("Purchase token must be set");
                return;
            }
            xt2 xt2Var = new xt2();
            xt2Var.b = b;
            this.d.a(xt2Var, new cg((Object) h7cVar, (Object) purchase, (Object) runnable, (byte) 4));
        }
    }

    public final String e(long j, String str) {
        return f(str, g(str), j, false);
    }

    public final int g(String str) {
        HashMap hashMap = this.c;
        h3h.a(hashMap);
        return ((Integer) Map.-EL.getOrDefault(hashMap, str, 0)).intValue();
    }

    public final boolean j() {
        oj0 oj0Var = this.d;
        oj0Var.getClass();
        return oj0Var.o();
    }

    public final void k(Activity activity, l5 l5Var, h7c h7cVar, List list) {
        l(activity, l5Var, h7cVar, list, null, false);
    }

    public final void l(Activity activity, l5 l5Var, h7c h7cVar, List list, ctg ctgVar, boolean z) {
        if (!j() || activity == null) {
            return;
        }
        if (((h7cVar instanceof j7c) || (h7cVar instanceof p7c) || (h7cVar instanceof n7c)) && !z) {
            qe4.b("BillingController.launchBillingFlow, checking consumables");
            p("inapp", new wi(this, activity, l5Var, h7cVar, list, ctgVar));
            return;
        }
        if (z) {
            qe4.b("BillingController.launchBillingFlow, consumables checked, launching flow...");
        }
        boolean o2 = zhf.h(l5Var.a).o();
        int i = l5Var.a;
        boolean z2 = false;
        String encodeToString = o2 ? Base64.encodeToString(String.valueOf(zhf.h(i).e()).getBytes(il1.a), 0) : Base64.encodeToString(loa.k(i, "account-").getBytes(il1.a), 0);
        long nextLong = Utilities.b.nextLong();
        qe4.b("BillingUtilities.savePurpose id=" + nextLong + " paymentPurpose=" + h7cVar);
        SerializedData serializedData = new SerializedData(8);
        serializedData.writeInt64(nextLong);
        String f = Utilities.f(serializedData.toByteArray());
        serializedData.cleanup();
        qe4.b("BillingUtilities.savePurpose id_hex=" + f + " paymentPurpose=" + h7cVar);
        ak0 ak0Var = new ak0();
        ak0Var.b = nextLong;
        ak0Var.a = 1;
        ak0Var.c = h7cVar;
        SerializedData serializedData2 = new SerializedData(ak0Var.getObjectSize());
        ak0Var.serializeToStream(serializedData2);
        String f2 = Utilities.f(serializedData2.toByteArray());
        serializedData2.cleanup();
        ctg ctgVar2 = null;
        if (ak0Var.getObjectSize() > 28) {
            qe4.b("BillingUtilities.savePurpose: sending short version, original size is " + ak0Var.getObjectSize() + " bytes");
            ak0Var.a = 0;
            ak0Var.c = null;
        }
        SerializedData serializedData3 = new SerializedData(ak0Var.getObjectSize());
        ak0Var.serializeToStream(serializedData3);
        String f3 = Utilities.f(serializedData3.toByteArray());
        serializedData3.cleanup();
        a.b.getSharedPreferences("purchases", 0).edit().putString(f, f2).apply();
        qe4.b("BillingUtilities.savePurpose: saved {" + f2 + "} under " + f);
        StringBuilder sb = new StringBuilder("BillingUtilities.savePurpose: but sending {");
        sb.append(f3);
        sb.append("}");
        qe4.b(sb.toString());
        kc3 kc3Var = new kc3();
        kc3Var.b = (byte) 0;
        kc3Var.a = true;
        ArrayList arrayList = new ArrayList(list);
        if (ctgVar != null) {
            kc3Var = new kc3();
            kc3Var.c = (String) ctgVar.b;
            kc3Var.b = ctgVar.a;
        }
        oj0 oj0Var = this.d;
        boolean isEmpty = arrayList.isEmpty();
        if (isEmpty) {
            qf6.j("Details of the products must be provided.");
            return;
        }
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (((xj0) obj) == null) {
                qf6.j("ProductDetailsParams cannot be null.");
                return;
            }
        }
        yj0 yj0Var = new yj0();
        if (!isEmpty && !((xj0) arrayList.get(0)).a.b.optString("packageName").isEmpty()) {
            z2 = true;
        }
        yj0Var.b = z2;
        yj0Var.a = encodeToString;
        yj0Var.c = f3;
        boolean isEmpty2 = TextUtils.isEmpty((String) kc3Var.c);
        if (kc3Var.a || !isEmpty2) {
            ctgVar2 = new ctg();
            ctgVar2.b = (String) kc3Var.c;
            ctgVar2.a = kc3Var.b;
        } else {
            qf6.j("Old SKU purchase information(token/id) or original external transaction id must be provided.");
        }
        yj0Var.d = ctgVar2;
        yj0Var.f = new ArrayList();
        yj0Var.e = tsg.p(arrayList);
        int i3 = oj0Var.b(activity, yj0Var).a;
        if (i3 != 0) {
            StringBuilder sb2 = new StringBuilder("Billing: Launch Error: ");
            sb2.append(i3);
            sb2.append(", ");
            sb2.append(encodeToString);
            sb2.append(", ");
            dd8.q(f3, sb2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0180  */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v11 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(zj0 zj0Var, List list, final ft6 ft6Var) {
        int i;
        byte b;
        wj0 wj0Var;
        byte b2;
        h7c h7cVar;
        l5 a;
        v38 v38Var;
        l5 l5Var;
        wj0 wj0Var2 = this;
        final zj0 zj0Var2 = zj0Var;
        qe4.b("Billing: Purchases updated: " + zj0Var2 + ", " + list);
        int i2 = zj0Var2.a;
        byte b3 = 2;
        int i3 = 1;
        if (i2 != 0) {
            if (i2 == 1) {
                b7e b7eVar = new b7e();
                qzb qzbVar = new qzb();
                qzbVar.time = ConnectionsManager.getInstance(zhf.w0).getCurrentTime();
                qzbVar.type = "premium.promo_screen_fail";
                qzbVar.data = new x8c();
                b7eVar.events.add(qzbVar);
                ConnectionsManager.getInstance(zhf.w0).sendRequest(b7eVar, new mf1(b3));
            }
            Runnable runnable = wj0Var2.h;
            if (runnable != null) {
                runnable.run();
                wj0Var2.h = null;
            }
            if (ft6Var != null) {
                ft6Var.run();
                return;
            }
            return;
        }
        if (list == null || list.isEmpty()) {
            if (ft6Var != null) {
                ft6Var.run();
                return;
            }
            return;
        }
        ?? r13 = 0;
        final AtomicInteger atomicInteger = new AtomicInteger(0);
        final AtomicInteger atomicInteger2 = new AtomicInteger(0);
        wj0Var2.e = null;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            final Purchase purchase = (Purchase) it.next();
            ArrayList c = purchase.c();
            JSONObject jSONObject = purchase.c;
            if (c.contains("telegram_premium")) {
                wj0Var2.e = purchase.a();
                wj0Var2.f = purchase.b();
            }
            String b4 = purchase.b();
            Set set = wj0Var2.b;
            if (set.contains(b4)) {
                i = i3;
                b = r13;
                wj0Var = wj0Var2;
                qe4.b("BillingController.onPurchasesUpdatedInternal: " + purchase.a() + " purchase is already requesting...");
            } else if (jSONObject.optInt("purchaseState", i3) != 4) {
                String optString = jSONObject.optString("obfuscatedAccountId");
                String optString2 = jSONObject.optString("obfuscatedProfileId");
                k5 k5Var = (optString == null && optString2 == null) ? null : new k5(optString, optString2, r13);
                if (k5Var == null) {
                    qe4.b("Billing: Extract payload. No AccountIdentifiers");
                } else {
                    String str = k5Var.a;
                    String str2 = k5Var.b;
                    if (str == null || str.isEmpty() || str2 == null || str2.isEmpty()) {
                        qe4.b("Billing: Extract payload. Empty AccountIdentifiers");
                    } else {
                        try {
                            h7cVar = h3h.b(str2);
                        } catch (Exception e) {
                            qe4.e("Billing: Extract payload, failed to get purpose", e);
                            h7cVar = null;
                        }
                        String str3 = new String(Base64.decode(str, (int) r13), il1.a);
                        qe4.b("Billing: Extract payload. obfuscatedAccountIdString=".concat(str3));
                        if (str3.startsWith("account-")) {
                            try {
                                a = l5.a(Integer.parseInt(str3.substring(8)));
                            } catch (Exception e2) {
                                qe4.e("Billing: Extract Payload", e2);
                            }
                        } else {
                            long parseLong = Long.parseLong(str3);
                            int i4 = 0;
                            while (true) {
                                if (i4 >= 4) {
                                    l5Var = null;
                                    break;
                                }
                                l5Var = l5.a(i4);
                                if (zhf.h(l5Var.a).e() == parseLong) {
                                    break;
                                } else {
                                    i4++;
                                }
                            }
                            if (l5Var == null) {
                                qe4.b("Billing: Extract payload. AccountInstance not found, accountId=" + parseLong);
                            } else {
                                a = l5Var;
                            }
                        }
                        v38Var = new v38(a, h7cVar);
                        if (v38Var != null) {
                            Object obj = v38Var.a;
                            Object obj2 = v38Var.b;
                            if (obj != null && obj2 != null) {
                                if (jSONObject.optBoolean("acknowledged", true)) {
                                    wj0Var = this;
                                    qe4.b("BillingController.onPurchasesUpdatedInternal: " + purchase.a() + " purchase is purchased and acknowledged: consuming");
                                    atomicInteger.incrementAndGet();
                                    b = 0;
                                    wj0Var.d(purchase, (h7c) obj2, new uj0(atomicInteger2, atomicInteger, ft6Var, b));
                                } else {
                                    StringBuilder sb = new StringBuilder("BillingController.onPurchasesUpdatedInternal: ");
                                    sb.append(purchase.a());
                                    sb.append(" purchase is purchased and not acknowledged: assigning (accountId=");
                                    final l5 l5Var2 = (l5) obj;
                                    int i5 = l5Var2.a;
                                    sb.append(i5);
                                    sb.append(") (purpose=");
                                    sb.append(obj2);
                                    sb.append(")");
                                    qe4.b(sb.toString());
                                    set.add(purchase.b());
                                    final nge ngeVar = new nge();
                                    nub nubVar = new nub();
                                    ngeVar.receipt = nubVar;
                                    nubVar.data = purchase.a;
                                    ngeVar.purpose = (h7c) obj2;
                                    final bf[] bfVarArr = new bf[1];
                                    pm.h3(new qj0(bfVarArr, (byte) 0));
                                    atomicInteger.incrementAndGet();
                                    int i6 = ngeVar.purpose instanceof i7c ? 65608 : 65600;
                                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i5);
                                    RequestDelegate requestDelegate = new RequestDelegate() { // from class: tj0
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, jxb jxbVar) {
                                            wj0 wj0Var3 = wj0.this;
                                            bf[] bfVarArr2 = bfVarArr;
                                            Purchase purchase2 = purchase;
                                            nge ngeVar2 = ngeVar;
                                            l5 l5Var3 = l5Var2;
                                            zj0 zj0Var3 = zj0Var2;
                                            AtomicInteger atomicInteger3 = atomicInteger2;
                                            AtomicInteger atomicInteger4 = atomicInteger;
                                            ft6 ft6Var2 = ft6Var;
                                            pm.h3(new qj0(bfVarArr2, (byte) 1));
                                            wj0Var3.b.remove(purchase2.b());
                                            if (!(tLObject instanceof g8d)) {
                                                StringBuilder sb2 = new StringBuilder("BillingController.onPurchasesUpdatedInternal: ");
                                                sb2.append(purchase2.a());
                                                sb2.append(" purchase is purchased and failed to assign: ");
                                                dd8.q(jxbVar == null ? null : jxbVar.text, sb2);
                                                Runnable runnable2 = wj0Var3.h;
                                                if (runnable2 != null) {
                                                    runnable2.run();
                                                    wj0Var3.h = null;
                                                }
                                                byte b5 = 2;
                                                if (jxbVar != null) {
                                                    ws7.e().m(ws7.t5, ngeVar2, jxbVar);
                                                }
                                                pm.h3(new uj0(atomicInteger3, atomicInteger4, ft6Var2, b5));
                                                return;
                                            }
                                            qe4.b("BillingController.onPurchasesUpdatedInternal: " + purchase2.a() + " purchase is purchased and now assigned");
                                            if (ngeVar2.purpose instanceof i7c) {
                                                ArrayList A0 = gg7.A0((g8d) tLObject, z6d.class);
                                                int size = A0.size();
                                                int i7 = 0;
                                                while (i7 < size) {
                                                    Object obj3 = A0.get(i7);
                                                    i7++;
                                                    pm.h3(new ft6((Object) l5Var3, (Object) ngeVar2, obj3, (byte) 18));
                                                }
                                            }
                                            gg7.w1(l5Var3.a).d4((g8d) tLObject, false);
                                            ArrayList c2 = purchase2.c();
                                            int size2 = c2.size();
                                            int i8 = 0;
                                            while (i8 < size2) {
                                                Object obj4 = c2.get(i8);
                                                i8++;
                                                au2 au2Var = (au2) wj0Var3.a.remove((String) obj4);
                                                if (au2Var != null) {
                                                    au2Var.accept(zj0Var3);
                                                }
                                            }
                                            wj0Var3.d(purchase2, ngeVar2.purpose, new uj0(atomicInteger3, atomicInteger4, ft6Var2, (byte) 1));
                                            JSONObject jSONObject2 = purchase2.c;
                                            String optString3 = jSONObject2.optString("obfuscatedAccountId");
                                            String optString4 = jSONObject2.optString("obfuscatedProfileId");
                                            String str4 = ((optString3 == null && optString4 == null) ? null : new k5(optString3, optString4, false)).b;
                                            try {
                                                qe4.b("BillingUtilities.clearPurpose: got {" + str4 + "}");
                                                SerializedData serializedData = new SerializedData(Utilities.w(str4));
                                                ak0 a2 = ak0.a(serializedData.readInt32(true), serializedData);
                                                SerializedData serializedData2 = new SerializedData(8);
                                                serializedData2.writeInt64(a2.b);
                                                String f = Utilities.f(serializedData2.toByteArray());
                                                serializedData2.cleanup();
                                                qe4.b("BillingUtilities.clearPurpose: id_hex = ".concat(f));
                                                a.b.getSharedPreferences("purchases", 0).edit().remove(f).apply();
                                            } catch (Exception e3) {
                                                qe4.g(e3, true);
                                            }
                                        }
                                    };
                                    wj0Var = this;
                                    connectionsManager.sendRequest(ngeVar, requestDelegate, i6);
                                    b = 0;
                                }
                                i = 1;
                            }
                        }
                        qe4.b("BillingController.onPurchasesUpdatedInternal: " + purchase.a() + " purchase is purchased, but failed to extract saved payload");
                        wj0Var2 = this;
                        b2 = (byte) 0;
                        i3 = 1;
                        zj0Var2 = zj0Var;
                        r13 = b2;
                    }
                }
                v38Var = null;
                if (v38Var != null) {
                }
                qe4.b("BillingController.onPurchasesUpdatedInternal: " + purchase.a() + " purchase is purchased, but failed to extract saved payload");
                wj0Var2 = this;
                b2 = (byte) 0;
                i3 = 1;
                zj0Var2 = zj0Var;
                r13 = b2;
            } else {
                b = r13;
                wj0Var = wj0Var2;
                StringBuilder sb2 = new StringBuilder("BillingController.onPurchasesUpdatedInternal: ");
                sb2.append(purchase.a());
                sb2.append(" purchase is (state=");
                i = 1;
                sb2.append(jSONObject.optInt("purchaseState", 1) != 4 ? 1 : 2);
                sb2.append("), (isAcknowledged=");
                sb2.append(jSONObject.optBoolean("acknowledged", true));
                dd8.q(")", sb2);
            }
            wj0Var2 = wj0Var;
            b2 = b;
            i3 = i;
            zj0Var2 = zj0Var;
            r13 = b2;
        }
        if (atomicInteger.get() != 0 || ft6Var == null) {
            return;
        }
        ft6Var.run();
    }

    public final void n(zj0 zj0Var, List list) {
        qe4.b("Billing: Query product details finished " + zj0Var + ", " + list);
        byte b = 0;
        if (zj0Var.a != 0) {
            r();
            int i = this.j - 1;
            this.j = i;
            if (i > 0) {
                pm.i3(new rj0(this, b), i == 2 ? 1000L : 10000L);
                return;
            }
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zt8 zt8Var = (zt8) it.next();
            if (zt8Var.c.equals("telegram_premium")) {
                l = zt8Var;
            }
        }
        if (l == null) {
            r();
            return;
        }
        boolean z = n;
        int i2 = ws7.s5;
        if (z) {
            n = false;
            ws7.e().m(i2, new Object[0]);
        }
        ws7.e().m(i2, new Object[0]);
    }

    public final void o(List list, vj0 vj0Var) {
        if (!j()) {
            une.b("Billing: Controller should be ready for this call!");
            return;
        }
        fx6 fx6Var = new fx6((byte) 16, false);
        if (list == null || list.isEmpty()) {
            qf6.j("Product list cannot be empty.");
            return;
        }
        HashSet hashSet = new HashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            l59 l59Var = (l59) it.next();
            if (!"play_pass_subs".equals(l59Var.b)) {
                hashSet.add(l59Var.b);
            }
        }
        if (hashSet.size() > 1) {
            qf6.j("All products should be of the same product type.");
            return;
        }
        tsg p = tsg.p(list);
        fx6Var.b = p;
        if (p == null) {
            qf6.j("Product list must be set to a non empty list.");
            return;
        }
        this.d.c(new m59(fx6Var), new uf0(vj0Var, (byte) 4));
    }

    public final void p(String str, f39 f39Var) {
        oj0 oj0Var = this.d;
        oj0Var.getClass();
        if (oj0.f(new lig(oj0Var, f39Var, str), 30000L, new hzg((Object) oj0Var, (Object) f39Var, (byte) 16), oj0Var.r(), oj0Var.e()) == null) {
            zj0 u = oj0Var.u();
            oj0Var.x(25, 9, u);
            hsg hsgVar = tsg.b;
            f39Var.a(u, cvg.e);
        }
    }

    public final void q() {
        if (j()) {
            return;
        }
        try {
            h3h.a(this.c);
            if (n21.b()) {
                return;
            }
            this.d.d(this);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }
}
