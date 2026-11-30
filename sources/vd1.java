// default package

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.util.SparseArray;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.TimeZone;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class vd1 implements u7c {
    public final hk4 a;
    public final ConnectivityManager b;
    public final Context c;
    public final URL d;
    public final xj2 e;
    public final xj2 f;

    public vd1(Context context, xj2 xj2Var, xj2 xj2Var2) {
        wx5 wx5Var = new wx5();
        h50 h50Var = h50.a;
        wx5Var.a(bh0.class, h50Var);
        wx5Var.a(y70.class, h50Var);
        o50 o50Var = o50.a;
        wx5Var.a(if6.class, o50Var);
        wx5Var.a(da0.class, o50Var);
        i50 i50Var = i50.a;
        wx5Var.a(pj2.class, i50Var);
        wx5Var.a(z70.class, i50Var);
        g50 g50Var = g50.a;
        wx5Var.a(bk.class, g50Var);
        wx5Var.a(w70.class, g50Var);
        n50 n50Var = n50.a;
        wx5Var.a(ff6.class, n50Var);
        wx5Var.a(ca0.class, n50Var);
        j50 j50Var = j50.a;
        wx5Var.a(kq2.class, j50Var);
        wx5Var.a(a80.class, j50Var);
        m50 m50Var = m50.a;
        wx5Var.a(m84.class, m50Var);
        wx5Var.a(v90.class, m50Var);
        l50 l50Var = l50.a;
        wx5Var.a(l84.class, l50Var);
        wx5Var.a(u90.class, l50Var);
        p50 p50Var = p50.a;
        wx5Var.a(rm7.class, p50Var);
        wx5Var.a(fa0.class, p50Var);
        k50 k50Var = k50.a;
        wx5Var.a(o74.class, k50Var);
        wx5Var.a(t90.class, k50Var);
        wx5Var.d = true;
        this.a = new hk4((Object) wx5Var, (byte) 10);
        this.c = context;
        this.b = (ConnectivityManager) context.getSystemService("connectivity");
        this.d = b(r51.c);
        this.e = xj2Var2;
        this.f = xj2Var;
    }

    public static URL b(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException(b00.i("Invalid url: ", str), e);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a8, code lost:
    
        if (((pm7) pm7.a.get(r0)) != null) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x010f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final r90 a(r90 r90Var) {
        int type;
        int subtype;
        HashMap hashMap;
        NetworkInfo activeNetworkInfo = this.b.getActiveNetworkInfo();
        q90 c = r90Var.c();
        int i = Build.VERSION.SDK_INT;
        HashMap hashMap2 = (HashMap) c.h;
        if (hashMap2 == null) {
            wtb.i("Property \"autoMetadata\" has not been set");
            return null;
        }
        hashMap2.put("sdk-version", String.valueOf(i));
        c.a("model", Build.MODEL);
        c.a("hardware", Build.HARDWARE);
        c.a("device", Build.DEVICE);
        c.a("product", Build.PRODUCT);
        c.a("os-uild", Build.ID);
        c.a("manufacturer", Build.MANUFACTURER);
        c.a("fingerprint", Build.FINGERPRINT);
        Calendar.getInstance();
        long offset = TimeZone.getDefault().getOffset(Calendar.getInstance().getTimeInMillis()) / 1000;
        HashMap hashMap3 = (HashMap) c.h;
        if (hashMap3 == null) {
            wtb.i("Property \"autoMetadata\" has not been set");
            return null;
        }
        hashMap3.put("tz-offset", String.valueOf(offset));
        int i2 = -1;
        if (activeNetworkInfo == null) {
            SparseArray sparseArray = qm7.a;
            type = -1;
        } else {
            type = activeNetworkInfo.getType();
        }
        HashMap hashMap4 = (HashMap) c.h;
        if (hashMap4 == null) {
            wtb.i("Property \"autoMetadata\" has not been set");
            return null;
        }
        hashMap4.put("net-type", String.valueOf(type));
        if (activeNetworkInfo != null) {
            subtype = activeNetworkInfo.getSubtype();
            if (subtype == -1) {
                SparseArray sparseArray2 = pm7.a;
                subtype = 100;
            }
            hashMap = (HashMap) c.h;
            if (hashMap != null) {
                wtb.i("Property \"autoMetadata\" has not been set");
                return null;
            }
            hashMap.put("mobile-subtype", String.valueOf(subtype));
            c.a("country", Locale.getDefault().getCountry());
            c.a("locale", Locale.getDefault().getLanguage());
            Context context = this.c;
            String simOperator = ((TelephonyManager) context.getSystemService("phone")).getSimOperator();
            if (simOperator == null) {
                simOperator = "";
            }
            c.a("mcc_mnc", simOperator);
            try {
                i2 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
            } catch (PackageManager.NameNotFoundException e) {
                mve.b("CctTransportBackend", "Unable to find version code for package", e);
            }
            c.a("application_build", Integer.toString(i2));
            return c.b();
        }
        SparseArray sparseArray3 = pm7.a;
        subtype = 0;
        hashMap = (HashMap) c.h;
        if (hashMap != null) {
        }
    }
}
