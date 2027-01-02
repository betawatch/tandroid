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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class vj0 implements oj0 {
    public static final z19 k;
    public static wq8 l;
    public static vj0 m;
    public static boolean n;
    public static NumberFormat o;
    public final nj0 d;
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

    public vj0(Context context) {
        nj0 tvgVar;
        bl blVar = new bl(context);
        blVar.a = new qii((byte) 24);
        blVar.c = this;
        if (context == null) {
            ld6.l("Please provide a valid Context.");
            throw null;
        }
        if (((vj0) blVar.c) == null) {
            ld6.l("Please provide a valid listener for purchases updates.");
            throw null;
        }
        if (((qii) blVar.a) == null) {
            ld6.l("Pending purchases for one-time products must be supported.");
            throw null;
        }
        ((qii) blVar.a).getClass();
        vj0 vj0Var = (vj0) blVar.c;
        qii qiiVar = (qii) blVar.a;
        if (vj0Var != null) {
            vj0 vj0Var2 = (vj0) blVar.c;
            tvgVar = blVar.a() ? new tvg(qiiVar, context, vj0Var2, blVar) : new nj0(qiiVar, context, vj0Var2, blVar);
        } else {
            tvgVar = blVar.a() ? new tvg(qiiVar, context, blVar) : new nj0(qiiVar, context, blVar);
        }
        this.d = tvgVar;
    }

    public static String f(long j, String str, int i, boolean z) {
        if (str == null || str.isEmpty()) {
            return String.valueOf(j);
        }
        if ("TON".equalsIgnoreCase(str)) {
            return "TON " + (j / 1.0E9d);
        }
        if ("XTR".equalsIgnoreCase(str)) {
            return "XTR ".concat(md6.E(j, ','));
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

    public static vj0 h() {
        vj0 vj0Var = m;
        if (vj0Var != null) {
            return vj0Var;
        }
        vj0 vj0Var2 = new vj0(a.b);
        m = vj0Var2;
        return vj0Var2;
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
        jq7.e().m(jq7.s5, new Object[0]);
    }

    @Override // oj0
    public final void a(yj0 yj0Var) {
        xc4.b("Billing: Setup finished with result " + yj0Var);
        if (yj0Var.a != 0) {
            if (this.g) {
                return;
            }
            r();
            return;
        }
        this.g = false;
        this.j = 3;
        try {
            o(Collections.singletonList(k), new rj0(this, (byte) 1));
        } catch (Exception e) {
            xc4.g(e, true);
        }
        byte b = 2;
        p("inapp", new rj0(this, b));
        p("subs", new rj0(this, b));
        ArrayList arrayList = this.i;
        if (arrayList.isEmpty()) {
            return;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            pm.h3((Runnable) arrayList.get(i));
        }
        arrayList.clear();
    }

    @Override // oj0
    public final void b() {
        xc4.b("Billing: Service disconnected");
        int i = this.g ? 15000 : 5000;
        this.g = true;
        pm.i3(new qj0(this, (byte) 1), i);
    }

    public final void c(String str, dt2 dt2Var) {
        this.a.put(str, dt2Var);
    }

    public final void d(Purchase purchase, r5c r5cVar, Runnable runnable) {
        if ((r5cVar instanceof t5c) || (r5cVar instanceof u5c) || (r5cVar instanceof z5c) || (r5cVar instanceof x5c) || (r5cVar instanceof v5c) || (r5cVar instanceof y5c) || (r5cVar instanceof s5c)) {
            xc4.b("BillingController consumeGiftPurchase " + r5cVar + " " + purchase.a() + " " + purchase.b());
            String b = purchase.b();
            if (b == null) {
                ld6.l("Purchase token must be set");
                return;
            }
            at2 at2Var = new at2();
            at2Var.a = b;
            this.d.a(at2Var, new eg((Object) r5cVar, (Object) purchase, (Object) runnable, (byte) 4));
        }
    }

    public final String e(long j, String str) {
        return f(j, str, g(str), false);
    }

    public final int g(String str) {
        HashMap hashMap = this.c;
        a3h.a(hashMap);
        return ((Integer) Map.-EL.getOrDefault(hashMap, str, 0)).intValue();
    }

    public final boolean j() {
        nj0 nj0Var = this.d;
        nj0Var.getClass();
        return nj0Var.o();
    }

    public final void k(Activity activity, l5 l5Var, r5c r5cVar, List list) {
        l(activity, l5Var, r5cVar, list, null, false);
    }

    public final void l(Activity activity, l5 l5Var, r5c r5cVar, List list, vsg vsgVar, boolean z) {
        if (!j() || activity == null) {
            return;
        }
        if (((r5cVar instanceof t5c) || (r5cVar instanceof z5c) || (r5cVar instanceof x5c)) && !z) {
            xc4.b("BillingController.launchBillingFlow, checking consumables");
            p("inapp", new vi(this, activity, l5Var, r5cVar, list, vsgVar));
            return;
        }
        if (z) {
            xc4.b("BillingController.launchBillingFlow, consumables checked, launching flow...");
        }
        boolean o2 = yhf.h(l5Var.a).o();
        int i = l5Var.a;
        boolean z2 = false;
        String encodeToString = o2 ? Base64.encodeToString(String.valueOf(yhf.h(i).e()).getBytes(bl1.a), 0) : Base64.encodeToString(dja.j(i, "account-").getBytes(bl1.a), 0);
        long nextLong = Utilities.b.nextLong();
        xc4.b("BillingUtilities.savePurpose id=" + nextLong + " paymentPurpose=" + r5cVar);
        SerializedData serializedData = new SerializedData(8);
        serializedData.writeInt64(nextLong);
        String f = Utilities.f(serializedData.toByteArray());
        serializedData.cleanup();
        xc4.b("BillingUtilities.savePurpose id_hex=" + f + " paymentPurpose=" + r5cVar);
        zj0 zj0Var = new zj0();
        zj0Var.b = nextLong;
        zj0Var.a = 1;
        zj0Var.c = r5cVar;
        SerializedData serializedData2 = new SerializedData(zj0Var.getObjectSize());
        zj0Var.serializeToStream(serializedData2);
        String f2 = Utilities.f(serializedData2.toByteArray());
        serializedData2.cleanup();
        vsg vsgVar2 = null;
        if (zj0Var.getObjectSize() > 28) {
            xc4.b("BillingUtilities.savePurpose: sending short version, original size is " + zj0Var.getObjectSize() + " bytes");
            zj0Var.a = 0;
            zj0Var.c = null;
        }
        SerializedData serializedData3 = new SerializedData(zj0Var.getObjectSize());
        zj0Var.serializeToStream(serializedData3);
        String f3 = Utilities.f(serializedData3.toByteArray());
        serializedData3.cleanup();
        a.b.getSharedPreferences("purchases", 0).edit().putString(f, f2).apply();
        xc4.b("BillingUtilities.savePurpose: saved {" + f2 + "} under " + f);
        StringBuilder sb = new StringBuilder("BillingUtilities.savePurpose: but sending {");
        sb.append(f3);
        sb.append("}");
        xc4.b(sb.toString());
        gb3 gb3Var = new gb3();
        gb3Var.b = (byte) 0;
        gb3Var.a = true;
        ArrayList arrayList = new ArrayList(list);
        if (vsgVar != null) {
            gb3Var = new gb3();
            gb3Var.c = (String) vsgVar.b;
            gb3Var.b = vsgVar.a;
        }
        nj0 nj0Var = this.d;
        boolean isEmpty = arrayList.isEmpty();
        if (isEmpty) {
            ld6.l("Details of the products must be provided.");
            return;
        }
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (((wj0) obj) == null) {
                ld6.l("ProductDetailsParams cannot be null.");
                return;
            }
        }
        xj0 xj0Var = new xj0();
        if (!isEmpty && !((wj0) arrayList.get(0)).a.b.optString("packageName").isEmpty()) {
            z2 = true;
        }
        xj0Var.b = z2;
        xj0Var.a = encodeToString;
        xj0Var.c = f3;
        boolean isEmpty2 = TextUtils.isEmpty((String) gb3Var.c);
        if (gb3Var.a || !isEmpty2) {
            vsgVar2 = new vsg();
            vsgVar2.b = (String) gb3Var.c;
            vsgVar2.a = gb3Var.b;
        } else {
            ld6.l("Old SKU purchase information(token/id) or original external transaction id must be provided.");
        }
        xj0Var.d = vsgVar2;
        xj0Var.f = new ArrayList();
        xj0Var.e = msg.p(arrayList);
        int i3 = nj0Var.b(activity, xj0Var).a;
        if (i3 != 0) {
            StringBuilder sb2 = new StringBuilder("Billing: Launch Error: ");
            sb2.append(i3);
            sb2.append(", ");
            sb2.append(encodeToString);
            sb2.append(", ");
            s98.q(f3, sb2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0180  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(yj0 yj0Var, List list, final ar6 ar6Var) {
        int i;
        char c;
        vj0 vj0Var;
        r5c r5cVar;
        l5 a;
        f18 f18Var;
        l5 l5Var;
        vj0 vj0Var2 = this;
        final yj0 yj0Var2 = yj0Var;
        xc4.b("Billing: Purchases updated: " + yj0Var2 + ", " + list);
        int i2 = yj0Var2.a;
        byte b = 2;
        int i3 = 1;
        if (i2 != 0) {
            if (i2 == 1) {
                g7e g7eVar = new g7e();
                vxb vxbVar = new vxb();
                vxbVar.time = ConnectionsManager.getInstance(yhf.w0).getCurrentTime();
                vxbVar.type = "premium.promo_screen_fail";
                vxbVar.data = new h7c();
                g7eVar.events.add(vxbVar);
                ConnectionsManager.getInstance(yhf.w0).sendRequest(g7eVar, new gf1(b));
            }
            Runnable runnable = vj0Var2.h;
            if (runnable != null) {
                runnable.run();
                vj0Var2.h = null;
            }
            if (ar6Var != null) {
                ar6Var.run();
                return;
            }
            return;
        }
        if (list == null || list.isEmpty()) {
            if (ar6Var != null) {
                ar6Var.run();
                return;
            }
            return;
        }
        char c2 = 0;
        final AtomicInteger atomicInteger = new AtomicInteger(0);
        final AtomicInteger atomicInteger2 = new AtomicInteger(0);
        vj0Var2.e = null;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            final Purchase purchase = (Purchase) it.next();
            ArrayList c3 = purchase.c();
            JSONObject jSONObject = purchase.c;
            if (c3.contains("telegram_premium")) {
                vj0Var2.e = purchase.a();
                vj0Var2.f = purchase.b();
            }
            String b2 = purchase.b();
            Set set = vj0Var2.b;
            if (set.contains(b2)) {
                i = i3;
                c = c2;
                vj0Var = vj0Var2;
                xc4.b("BillingController.onPurchasesUpdatedInternal: " + purchase.a() + " purchase is already requesting...");
            } else if (jSONObject.optInt("purchaseState", i3) != 4) {
                String optString = jSONObject.optString("obfuscatedAccountId");
                String optString2 = jSONObject.optString("obfuscatedProfileId");
                k5 k5Var = (optString == null && optString2 == null) ? null : new k5(optString, optString2, c2);
                if (k5Var == null) {
                    xc4.b("Billing: Extract payload. No AccountIdentifiers");
                } else {
                    String str = k5Var.a;
                    String str2 = k5Var.b;
                    if (str == null || str.isEmpty() || str2 == null || str2.isEmpty()) {
                        xc4.b("Billing: Extract payload. Empty AccountIdentifiers");
                    } else {
                        try {
                            r5cVar = a3h.b(str2);
                        } catch (Exception e) {
                            xc4.e("Billing: Extract payload, failed to get purpose", e);
                            r5cVar = null;
                        }
                        String str3 = new String(Base64.decode(str, c2), bl1.a);
                        xc4.b("Billing: Extract payload. obfuscatedAccountIdString=".concat(str3));
                        if (str3.startsWith("account-")) {
                            try {
                                a = l5.a(Integer.parseInt(str3.substring(8)));
                            } catch (Exception e2) {
                                xc4.e("Billing: Extract Payload", e2);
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
                                if (yhf.h(l5Var.a).e() == parseLong) {
                                    break;
                                } else {
                                    i4++;
                                }
                            }
                            if (l5Var == null) {
                                xc4.b("Billing: Extract payload. AccountInstance not found, accountId=" + parseLong);
                            } else {
                                a = l5Var;
                            }
                        }
                        f18Var = new f18(a, r5cVar);
                        if (f18Var != null) {
                            Object obj = f18Var.a;
                            Object obj2 = f18Var.b;
                            if (obj != null && obj2 != null) {
                                if (jSONObject.optBoolean("acknowledged", true)) {
                                    vj0Var = this;
                                    xc4.b("BillingController.onPurchasesUpdatedInternal: " + purchase.a() + " purchase is purchased and acknowledged: consuming");
                                    atomicInteger.incrementAndGet();
                                    c = 0;
                                    vj0Var.d(purchase, (r5c) obj2, new tj0(atomicInteger2, atomicInteger, ar6Var, 0 == true ? 1 : 0));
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
                                    xc4.b(sb.toString());
                                    set.add(purchase.b());
                                    final vge vgeVar = new vge();
                                    vpb vpbVar = new vpb();
                                    vgeVar.receipt = vpbVar;
                                    vpbVar.data = purchase.a;
                                    vgeVar.purpose = (r5c) obj2;
                                    final bf[] bfVarArr = new bf[1];
                                    pm.h3(new pj0(bfVarArr, (byte) 0));
                                    atomicInteger.incrementAndGet();
                                    int i6 = vgeVar.purpose instanceof s5c ? 65608 : 65600;
                                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i5);
                                    RequestDelegate requestDelegate = new RequestDelegate() { // from class: sj0
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, bvb bvbVar) {
                                            vj0 vj0Var3 = vj0.this;
                                            bf[] bfVarArr2 = bfVarArr;
                                            Purchase purchase2 = purchase;
                                            vge vgeVar2 = vgeVar;
                                            l5 l5Var3 = l5Var2;
                                            yj0 yj0Var3 = yj0Var2;
                                            AtomicInteger atomicInteger3 = atomicInteger2;
                                            AtomicInteger atomicInteger4 = atomicInteger;
                                            ar6 ar6Var2 = ar6Var;
                                            pm.h3(new pj0(bfVarArr2, (byte) 1));
                                            vj0Var3.b.remove(purchase2.b());
                                            if (!(tLObject instanceof k8d)) {
                                                StringBuilder sb2 = new StringBuilder("BillingController.onPurchasesUpdatedInternal: ");
                                                sb2.append(purchase2.a());
                                                sb2.append(" purchase is purchased and failed to assign: ");
                                                s98.q(bvbVar == null ? null : bvbVar.text, sb2);
                                                Runnable runnable2 = vj0Var3.h;
                                                if (runnable2 != null) {
                                                    runnable2.run();
                                                    vj0Var3.h = null;
                                                }
                                                byte b3 = 2;
                                                if (bvbVar != null) {
                                                    jq7.e().m(jq7.t5, vgeVar2, bvbVar);
                                                }
                                                pm.h3(new tj0(atomicInteger3, atomicInteger4, ar6Var2, b3));
                                                return;
                                            }
                                            xc4.b("BillingController.onPurchasesUpdatedInternal: " + purchase2.a() + " purchase is purchased and now assigned");
                                            if (vgeVar2.purpose instanceof s5c) {
                                                ArrayList A0 = rd7.A0((k8d) tLObject, d7d.class);
                                                int size = A0.size();
                                                int i7 = 0;
                                                while (i7 < size) {
                                                    Object obj3 = A0.get(i7);
                                                    i7++;
                                                    pm.h3(new ar6((Object) l5Var3, (Object) vgeVar2, obj3, (byte) 18));
                                                }
                                            }
                                            rd7.w1(l5Var3.a).d4((k8d) tLObject, false);
                                            ArrayList c4 = purchase2.c();
                                            int size2 = c4.size();
                                            int i8 = 0;
                                            while (i8 < size2) {
                                                Object obj4 = c4.get(i8);
                                                i8++;
                                                dt2 dt2Var = (dt2) vj0Var3.a.remove((String) obj4);
                                                if (dt2Var != null) {
                                                    dt2Var.accept(yj0Var3);
                                                }
                                            }
                                            vj0Var3.d(purchase2, vgeVar2.purpose, new tj0(atomicInteger3, atomicInteger4, ar6Var2, (byte) 1));
                                            JSONObject jSONObject2 = purchase2.c;
                                            String optString3 = jSONObject2.optString("obfuscatedAccountId");
                                            String optString4 = jSONObject2.optString("obfuscatedProfileId");
                                            String str4 = ((optString3 == null && optString4 == null) ? null : new k5(optString3, optString4, (char) 0)).b;
                                            try {
                                                xc4.b("BillingUtilities.clearPurpose: got {" + str4 + "}");
                                                SerializedData serializedData = new SerializedData(Utilities.w(str4));
                                                zj0 a2 = zj0.a(serializedData.readInt32(true), serializedData);
                                                SerializedData serializedData2 = new SerializedData(8);
                                                serializedData2.writeInt64(a2.b);
                                                String f = Utilities.f(serializedData2.toByteArray());
                                                serializedData2.cleanup();
                                                xc4.b("BillingUtilities.clearPurpose: id_hex = ".concat(f));
                                                a.b.getSharedPreferences("purchases", 0).edit().remove(f).apply();
                                            } catch (Exception e3) {
                                                xc4.g(e3, true);
                                            }
                                        }
                                    };
                                    vj0Var = this;
                                    connectionsManager.sendRequest(vgeVar, requestDelegate, i6);
                                    c = 0;
                                }
                                i = 1;
                            }
                        }
                        xc4.b("BillingController.onPurchasesUpdatedInternal: " + purchase.a() + " purchase is purchased, but failed to extract saved payload");
                        vj0Var2 = this;
                        c2 = (char) 0;
                        i3 = 1;
                        yj0Var2 = yj0Var;
                    }
                }
                f18Var = null;
                if (f18Var != null) {
                }
                xc4.b("BillingController.onPurchasesUpdatedInternal: " + purchase.a() + " purchase is purchased, but failed to extract saved payload");
                vj0Var2 = this;
                c2 = (char) 0;
                i3 = 1;
                yj0Var2 = yj0Var;
            } else {
                c = c2;
                vj0Var = vj0Var2;
                StringBuilder sb2 = new StringBuilder("BillingController.onPurchasesUpdatedInternal: ");
                sb2.append(purchase.a());
                sb2.append(" purchase is (state=");
                i = 1;
                sb2.append(jSONObject.optInt("purchaseState", 1) != 4 ? 1 : 2);
                sb2.append("), (isAcknowledged=");
                sb2.append(jSONObject.optBoolean("acknowledged", true));
                s98.q(")", sb2);
            }
            vj0Var2 = vj0Var;
            c2 = c;
            i3 = i;
            yj0Var2 = yj0Var;
        }
        if (atomicInteger.get() != 0 || ar6Var == null) {
            return;
        }
        ar6Var.run();
    }

    public final void n(yj0 yj0Var, List list) {
        xc4.b("Billing: Query product details finished " + yj0Var + ", " + list);
        byte b = 0;
        if (yj0Var.a != 0) {
            r();
            int i = this.j - 1;
            this.j = i;
            if (i > 0) {
                pm.i3(new qj0(this, b), i == 2 ? 1000L : 10000L);
                return;
            }
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            wq8 wq8Var = (wq8) it.next();
            if (wq8Var.c.equals("telegram_premium")) {
                l = wq8Var;
            }
        }
        if (l == null) {
            r();
            return;
        }
        boolean z = n;
        int i2 = jq7.s5;
        if (z) {
            n = false;
            jq7.e().m(i2, new Object[0]);
        }
        jq7.e().m(i2, new Object[0]);
    }

    public final void o(List list, uj0 uj0Var) {
        if (!j()) {
            fce.b("Billing: Controller should be ready for this call!");
            return;
        }
        dk8 dk8Var = new dk8();
        if (list == null || list.isEmpty()) {
            ld6.l("Product list cannot be empty.");
            return;
        }
        HashSet hashSet = new HashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            z19 z19Var = (z19) it.next();
            if (!"play_pass_subs".equals(z19Var.b)) {
                hashSet.add(z19Var.b);
            }
        }
        if (hashSet.size() > 1) {
            ld6.l("All products should be of the same product type.");
            return;
        }
        msg p = msg.p(list);
        dk8Var.b = p;
        if (p == null) {
            ld6.l("Product list must be set to a non empty list.");
            return;
        }
        this.d.c(new vm7(dk8Var), new tf0(uj0Var, (byte) 4));
    }

    public final void p(String str, wz8 wz8Var) {
        nj0 nj0Var = this.d;
        nj0Var.getClass();
        if (nj0.f(new fig(nj0Var, wz8Var, str), 30000L, new azg((Object) nj0Var, (Object) wz8Var, (byte) 16), nj0Var.r(), nj0Var.e()) == null) {
            yj0 u = nj0Var.u();
            nj0Var.x(25, 9, u);
            asg asgVar = msg.b;
            wz8Var.a(u, vug.e);
        }
    }

    public final void q() {
        if (j()) {
            return;
        }
        try {
            a3h.a(this.c);
            if (i21.b()) {
                return;
            }
            this.d.d(this);
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }
}
