// default package

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.provider.Settings;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class xwa {
    public static void a(TL_account.inputSimStatus inputsimstatus, ArrayList arrayList, boolean z, int i) {
        int size = arrayList.size();
        TL_account.inputSimSlot inputsimslot = null;
        TL_account.inputSimSlot inputsimslot2 = null;
        TL_account.inputSimSlot inputsimslot3 = null;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            TL_account.inputSimSlot inputsimslot4 = (TL_account.inputSimSlot) obj;
            if ((inputsimslot4.flags & 1) != 0) {
                i2++;
                if (inputsimslot4.subscription_id == i) {
                    inputsimslot3 = inputsimslot4;
                }
            }
            if (inputsimslot4.number_readable) {
                i3++;
            }
            if (inputsimslot4.number_matches && (inputsimslot2 == null || inputsimslot4 == inputsimslot3)) {
                inputsimslot2 = inputsimslot4;
            }
        }
        if (!z) {
            inputsimstatus.status = new TL_account.simMatchStatusNoPermission();
            boolean z2 = i > 0;
            if (inputsimslot3 != null) {
                inputsimstatus.matched_subscription_id = inputsimslot3.subscription_id;
                inputsimstatus.flags |= 2;
                return;
            } else {
                if (z2) {
                    return;
                }
                if (arrayList.size() == 1 && i2 == 1) {
                    inputsimstatus.matched_subscription_id = ((TL_account.inputSimSlot) arrayList.get(0)).subscription_id;
                    inputsimstatus.flags |= 2;
                    return;
                } else {
                    if (arrayList.size() > 1) {
                        inputsimstatus.ambiguous = true;
                        return;
                    }
                    return;
                }
            }
        }
        if (inputsimslot2 != null) {
            inputsimstatus.status = new TL_account.simMatchStatusMatched();
            inputsimstatus.matched_subscription_id = inputsimslot2.subscription_id;
            inputsimstatus.flags |= 2;
            return;
        }
        if (i3 == arrayList.size()) {
            inputsimstatus.status = new TL_account.simMatchStatusNumberMismatch();
            if (inputsimslot3 != null) {
                inputsimstatus.matched_subscription_id = inputsimslot3.subscription_id;
                inputsimstatus.flags |= 2;
                return;
            }
            return;
        }
        inputsimstatus.status = new TL_account.simMatchStatusNoNumberOnSim();
        if (inputsimslot3 != null && !inputsimslot3.number_readable) {
            inputsimstatus.matched_subscription_id = inputsimslot3.subscription_id;
            inputsimstatus.flags |= 2;
            return;
        }
        if (i <= 0) {
            int size2 = arrayList.size();
            int i5 = 0;
            int i6 = 0;
            while (i6 < size2) {
                Object obj2 = arrayList.get(i6);
                i6++;
                TL_account.inputSimSlot inputsimslot5 = (TL_account.inputSimSlot) obj2;
                if (!inputsimslot5.number_readable) {
                    i5++;
                    inputsimslot = inputsimslot5;
                }
            }
            if (i5 != 1 || (inputsimslot.flags & 1) == 0) {
                inputsimstatus.ambiguous = i5 > 1;
            } else {
                inputsimstatus.matched_subscription_id = inputsimslot.subscription_id;
                inputsimstatus.flags |= 2;
            }
        }
    }

    public static boolean b(Context context) {
        return context.checkSelfPermission(c()) == 0;
    }

    public static String c() {
        return Build.VERSION.SDK_INT >= 29 ? "android.permission.READ_PHONE_NUMBERS" : "android.permission.READ_PHONE_STATE";
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:(3:116|117|118)|(3:120|121|(8:123|124|125|126|127|(1:129)(3:132|(2:133|(2:135|(1:137)(1:138))(2:141|142))|139)|130|131))(1:146)|145|124|125|126|127|(0)(0)|130|131) */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x01e9, code lost:
    
        if (android.text.TextUtils.isEmpty(f(r4)) != false) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x01b0, code lost:
    
        if (r2.isEmpty() == false) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x0177, code lost:
    
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01d9, code lost:
    
        if (android.text.TextUtils.isEmpty(f(r4)) != false) goto L145;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0235, code lost:
    
        if (r2.endsWith(r4) != false) goto L169;
     */
    /* JADX WARN: Removed duplicated region for block: B:129:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0182 A[Catch: all -> 0x028c, TryCatch #4 {all -> 0x028c, blocks: (B:8:0x002b, B:13:0x003b, B:17:0x004a, B:23:0x0075, B:27:0x0081, B:29:0x008f, B:35:0x00d4, B:38:0x023f, B:40:0x00d9, B:41:0x00dc, B:45:0x00f1, B:46:0x00f5, B:48:0x00fb, B:121:0x0164, B:124:0x0170, B:127:0x0178, B:131:0x01b2, B:86:0x0203, B:88:0x0214, B:90:0x021a, B:92:0x0220, B:94:0x022a, B:97:0x0231, B:100:0x023a, B:114:0x023c, B:132:0x0182, B:133:0x0186, B:135:0x018c, B:137:0x0199, B:139:0x01ac, B:162:0x00e7, B:166:0x00aa, B:167:0x00ae, B:169:0x00b4, B:177:0x00cc, B:183:0x0246, B:188:0x0252, B:190:0x0268, B:192:0x0270, B:202:0x0046), top: B:7:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:185:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0270 A[Catch: all -> 0x028c, TRY_LEAVE, TryCatch #4 {all -> 0x028c, blocks: (B:8:0x002b, B:13:0x003b, B:17:0x004a, B:23:0x0075, B:27:0x0081, B:29:0x008f, B:35:0x00d4, B:38:0x023f, B:40:0x00d9, B:41:0x00dc, B:45:0x00f1, B:46:0x00f5, B:48:0x00fb, B:121:0x0164, B:124:0x0170, B:127:0x0178, B:131:0x01b2, B:86:0x0203, B:88:0x0214, B:90:0x021a, B:92:0x0220, B:94:0x022a, B:97:0x0231, B:100:0x023a, B:114:0x023c, B:132:0x0182, B:133:0x0186, B:135:0x018c, B:137:0x0199, B:139:0x01ac, B:162:0x00e7, B:166:0x00aa, B:167:0x00ae, B:169:0x00b4, B:177:0x00cc, B:183:0x0246, B:188:0x0252, B:190:0x0268, B:192:0x0270, B:202:0x0046), top: B:7:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007b A[Catch: all -> 0x00a4, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x00a4, blocks: (B:11:0x0035, B:16:0x0041, B:26:0x007b, B:32:0x0096, B:164:0x009d), top: B:9:0x0033 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008f A[Catch: all -> 0x028c, TRY_LEAVE, TryCatch #4 {all -> 0x028c, blocks: (B:8:0x002b, B:13:0x003b, B:17:0x004a, B:23:0x0075, B:27:0x0081, B:29:0x008f, B:35:0x00d4, B:38:0x023f, B:40:0x00d9, B:41:0x00dc, B:45:0x00f1, B:46:0x00f5, B:48:0x00fb, B:121:0x0164, B:124:0x0170, B:127:0x0178, B:131:0x01b2, B:86:0x0203, B:88:0x0214, B:90:0x021a, B:92:0x0220, B:94:0x022a, B:97:0x0231, B:100:0x023a, B:114:0x023c, B:132:0x0182, B:133:0x0186, B:135:0x018c, B:137:0x0199, B:139:0x01ac, B:162:0x00e7, B:166:0x00aa, B:167:0x00ae, B:169:0x00b4, B:177:0x00cc, B:183:0x0246, B:188:0x0252, B:190:0x0268, B:192:0x0270, B:202:0x0046), top: B:7:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0202  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static wwa d(int i, Context context, String str) {
        boolean z;
        SubscriptionManager subscriptionManager;
        List<SubscriptionInfo> activeSubscriptionInfoList;
        ArrayList<TL_account.inputSimSlot> arrayList;
        int i2;
        SubscriptionInfo subscriptionInfo;
        int i3;
        int simState;
        TelephonyManager telephonyManager;
        boolean z2;
        SubscriptionInfo subscriptionInfo2;
        int g;
        String str2;
        TelephonyManager telephonyManager2;
        String str3;
        String trim;
        String str4;
        boolean z3;
        int i4;
        TL_account.inputSimStatus inputsimstatus = new TL_account.inputSimStatus();
        inputsimstatus.env = e(context);
        if (!vwa.d(context)) {
            inputsimstatus.status = new TL_account.simMatchStatusUnsupported();
            inputsimstatus.active_subscription_count = 0;
            inputsimstatus.flags |= 16;
            return new wwa(inputsimstatus, false);
        }
        boolean z4 = true;
        try {
            TelephonyManager telephonyManager3 = (TelephonyManager) context.getSystemService("phone");
            try {
                if (telephonyManager3 == null) {
                    return new wwa(null, true);
                }
                int min = Math.min(8, Math.max(1, Build.VERSION.SDK_INT >= 30 ? telephonyManager3.getActiveModemCount() : telephonyManager3.getPhoneCount()));
                boolean b = b(context);
                boolean z5 = context.checkSelfPermission("android.permission.READ_PHONE_STATE") == 0;
                if (z5) {
                    try {
                        subscriptionManager = (SubscriptionManager) context.getSystemService("telephony_subscription_service");
                    } catch (Throwable unused) {
                    }
                    if (subscriptionManager != null) {
                        activeSubscriptionInfoList = subscriptionManager.getActiveSubscriptionInfoList();
                        int defaultDataSubscriptionId = Build.VERSION.SDK_INT < 24 ? SubscriptionManager.getDefaultDataSubscriptionId() : -1;
                        arrayList = new ArrayList<>();
                        i2 = 0;
                        int i5 = 0;
                        int i6 = 0;
                        int i7 = 0;
                        while (i2 < min) {
                            int i8 = Build.VERSION.SDK_INT;
                            if (i8 >= 26) {
                                simState = telephonyManager3.getSimState(i2);
                            } else if (i2 == 0) {
                                simState = telephonyManager3.getSimState();
                            } else {
                                if (activeSubscriptionInfoList != null) {
                                    Iterator<SubscriptionInfo> it = activeSubscriptionInfoList.iterator();
                                    while (it.hasNext()) {
                                        subscriptionInfo = it.next();
                                        if (subscriptionInfo.getSimSlotIndex() == i2) {
                                            break;
                                        }
                                    }
                                }
                                subscriptionInfo = null;
                                i3 = subscriptionInfo != null ? 5 : 0;
                                if (i3 == 0) {
                                    if (!z5) {
                                        i6++;
                                        telephonyManager = telephonyManager3;
                                        i2++;
                                        telephonyManager3 = telephonyManager;
                                        z4 = true;
                                    }
                                    i7++;
                                    telephonyManager = telephonyManager3;
                                    i2++;
                                    telephonyManager3 = telephonyManager;
                                    z4 = true;
                                }
                                if (i3 != z4) {
                                    if (i3 != 5) {
                                        i5++;
                                        telephonyManager = telephonyManager3;
                                        i2++;
                                        telephonyManager3 = telephonyManager;
                                        z4 = true;
                                    } else {
                                        TL_account.inputSimSlot inputsimslot = new TL_account.inputSimSlot();
                                        inputsimslot.slot_index = i2;
                                        if (i8 >= 26 || i2 == 0) {
                                            inputsimslot.sim_state = i3;
                                            inputsimslot.flags |= 128;
                                        }
                                        if (activeSubscriptionInfoList != null) {
                                            Iterator<SubscriptionInfo> it2 = activeSubscriptionInfoList.iterator();
                                            while (it2.hasNext()) {
                                                subscriptionInfo2 = it2.next();
                                                z2 = z4;
                                                if (subscriptionInfo2.getSimSlotIndex() == i2) {
                                                    break;
                                                }
                                                z4 = z2;
                                            }
                                        }
                                        z2 = z4;
                                        subscriptionInfo2 = null;
                                        if (i8 >= 29) {
                                            try {
                                                g = vwa.g(context, i2);
                                            } catch (Throwable th) {
                                                th = th;
                                                z = z2;
                                                zf4.g(th, z);
                                                return new wwa(null, z);
                                            }
                                        } else {
                                            g = -1;
                                        }
                                        if (g <= 0 && subscriptionInfo2 != null) {
                                            g = subscriptionInfo2.getSubscriptionId();
                                        }
                                        if (g > 0) {
                                            inputsimslot.subscription_id = g;
                                            inputsimslot.flags |= 1;
                                            inputsimslot.data_default = g == defaultDataSubscriptionId ? z2 : false;
                                        }
                                        if (subscriptionInfo2 != null && i8 >= 28) {
                                            inputsimslot.embedded = subscriptionInfo2.isEmbedded();
                                        }
                                        TelephonyManager createForSubscriptionId = (g <= 0 || i8 < 24) ? min == z2 ? telephonyManager3 : null : telephonyManager3.createForSubscriptionId(g);
                                        if (createForSubscriptionId != null) {
                                            try {
                                                str2 = createForSubscriptionId.getSimOperator();
                                            } catch (Throwable unused2) {
                                                str2 = null;
                                            }
                                            if (str2 != null) {
                                                telephonyManager2 = createForSubscriptionId;
                                                if (str2.matches("[0-9]{5,6}")) {
                                                    inputsimslot.home_mcc_mnc = str2;
                                                    str3 = telephonyManager2.getSimOperatorName();
                                                    if (TextUtils.isEmpty(str3)) {
                                                        trim = str3.trim();
                                                        while (true) {
                                                            if (!trim.isEmpty()) {
                                                                telephonyManager = telephonyManager3;
                                                                if (trim.getBytes(StandardCharsets.UTF_8).length <= 32) {
                                                                    break;
                                                                }
                                                                trim = trim.substring(0, trim.offsetByCodePoints(trim.length(), -1));
                                                                telephonyManager3 = telephonyManager;
                                                            } else {
                                                                telephonyManager = telephonyManager3;
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        telephonyManager = telephonyManager3;
                                                    }
                                                    trim = null;
                                                    inputsimslot.carrier = trim;
                                                }
                                            } else {
                                                telephonyManager2 = createForSubscriptionId;
                                            }
                                            str2 = null;
                                            inputsimslot.home_mcc_mnc = str2;
                                            str3 = telephonyManager2.getSimOperatorName();
                                            if (TextUtils.isEmpty(str3)) {
                                            }
                                            trim = null;
                                            inputsimslot.carrier = trim;
                                        } else {
                                            telephonyManager2 = createForSubscriptionId;
                                            telephonyManager = telephonyManager3;
                                        }
                                        if (b && g > 0) {
                                            try {
                                                i4 = Build.VERSION.SDK_INT;
                                                if (i4 >= 33) {
                                                    SubscriptionManager subscriptionManager2 = (SubscriptionManager) context.getSystemService("telephony_subscription_service");
                                                    str4 = subscriptionManager2 != null ? subscriptionManager2.getPhoneNumber(g) : null;
                                                }
                                                if (telephonyManager2 != null) {
                                                    str4 = telephonyManager2.getLine1Number();
                                                }
                                            } catch (Throwable unused3) {
                                            }
                                            if (subscriptionInfo2 != null && i4 < 33) {
                                                String number = subscriptionInfo2.getNumber();
                                                if (!TextUtils.isEmpty(f(number))) {
                                                    str4 = number;
                                                    if (str4 != null) {
                                                        inputsimslot.number_readable = true;
                                                        String f = f(str4);
                                                        String f2 = f(str);
                                                        if (f.length() >= 7 && f2.length() >= 7) {
                                                            if (!f.equals(f2)) {
                                                                if (f.length() < f2.length()) {
                                                                    if (f2.endsWith(f)) {
                                                                    }
                                                                }
                                                                inputsimslot.number_matches = z3;
                                                            }
                                                            z3 = true;
                                                            inputsimslot.number_matches = z3;
                                                        }
                                                        z3 = false;
                                                        inputsimslot.number_matches = z3;
                                                    }
                                                }
                                            }
                                            str4 = null;
                                            if (str4 != null) {
                                            }
                                        }
                                        arrayList.add(inputsimslot);
                                        i2++;
                                        telephonyManager3 = telephonyManager;
                                        z4 = true;
                                    }
                                }
                                i7++;
                                telephonyManager = telephonyManager3;
                                i2++;
                                telephonyManager3 = telephonyManager;
                                z4 = true;
                            }
                            i3 = simState;
                            if (i3 != z4) {
                            }
                            i7++;
                            telephonyManager = telephonyManager3;
                            i2++;
                            telephonyManager3 = telephonyManager;
                            z4 = true;
                        }
                        if (arrayList.isEmpty()) {
                            inputsimstatus.slots = arrayList;
                            inputsimstatus.active_subscription_count = arrayList.size();
                            inputsimstatus.flags |= 16;
                            a(inputsimstatus, arrayList, b, i);
                            return new wwa(inputsimstatus, false);
                        }
                        if (i5 > 0 || i6 > 0 || i7 == 0) {
                            return new wwa(null, true);
                        }
                        inputsimstatus.status = new TL_account.simMatchStatusSimMissing();
                        inputsimstatus.active_subscription_count = 0;
                        inputsimstatus.flags |= 16;
                        return new wwa(inputsimstatus, false);
                    }
                }
                activeSubscriptionInfoList = null;
                if (Build.VERSION.SDK_INT < 24) {
                }
                arrayList = new ArrayList<>();
                i2 = 0;
                int i52 = 0;
                int i62 = 0;
                int i72 = 0;
                while (i2 < min) {
                }
                if (arrayList.isEmpty()) {
                }
            } catch (Throwable th2) {
                th = th2;
                z = true;
            }
        } catch (Throwable th3) {
            th = th3;
            z = true;
        }
    }

    public static TL_account.inputSimEnvironment e(Context context) {
        TL_account.inputSimEnvironment inputsimenvironment = new TL_account.inputSimEnvironment();
        String str = null;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            Network activeNetwork = connectivityManager != null ? connectivityManager.getActiveNetwork() : null;
            NetworkCapabilities networkCapabilities = activeNetwork != null ? connectivityManager.getNetworkCapabilities(activeNetwork) : null;
            if (networkCapabilities != null) {
                inputsimenvironment.wifi = networkCapabilities.hasTransport(1) || networkCapabilities.hasTransport(3);
                inputsimenvironment.cellular = networkCapabilities.hasTransport(0);
                inputsimenvironment.vpn = networkCapabilities.hasTransport(4);
            }
        } catch (Throwable unused) {
        }
        try {
            inputsimenvironment.airplane = Settings.Global.getInt(context.getContentResolver(), "airplane_mode_on", 0) != 0;
        } catch (Throwable unused2) {
        }
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager != null && !inputsimenvironment.airplane) {
                inputsimenvironment.roaming = telephonyManager.isNetworkRoaming();
                String networkOperator = telephonyManager.getNetworkOperator();
                if (networkOperator != null && networkOperator.matches("[0-9]{5,6}")) {
                    str = networkOperator;
                }
                inputsimenvironment.network_mcc_mnc = str;
            }
        } catch (Throwable unused3) {
        }
        return inputsimenvironment;
    }

    public static String f(String str) {
        if (str == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        for (int i2 = 0; i2 < str.length(); i2++) {
            char charAt = str.charAt(i2);
            if (charAt >= '0' && charAt <= '9') {
                sb.append(charAt);
            }
        }
        while (i < sb.length() && sb.charAt(i) == '0') {
            i++;
        }
        return sb.substring(i);
    }
}
