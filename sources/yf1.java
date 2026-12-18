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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class yf1 implements eoc {
    public final ah3 a;
    public final ConnectivityManager b;
    public final Context c;
    public final URL d;
    public final cn2 e;
    public final cn2 f;

    public yf1(Context context, cn2 cn2Var, cn2 cn2Var2) {
        o86 o86Var = new o86();
        b70 b70Var = b70.a;
        o86Var.a(wi0.class, b70Var);
        o86Var.a(s90.class, b70Var);
        i70 i70Var = i70.a;
        o86Var.a(fq6.class, i70Var);
        o86Var.a(xb0.class, i70Var);
        c70 c70Var = c70.a;
        o86Var.a(um2.class, c70Var);
        o86Var.a(t90.class, c70Var);
        a70 a70Var = a70.a;
        o86Var.a(xk.class, a70Var);
        o86Var.a(q90.class, a70Var);
        h70 h70Var = h70.a;
        o86Var.a(cq6.class, h70Var);
        o86Var.a(wb0.class, h70Var);
        d70 d70Var = d70.a;
        o86Var.a(rt2.class, d70Var);
        o86Var.a(u90.class, d70Var);
        g70 g70Var = g70.a;
        o86Var.a(le4.class, g70Var);
        o86Var.a(pb0.class, g70Var);
        f70 f70Var = f70.a;
        o86Var.a(ke4.class, f70Var);
        o86Var.a(ob0.class, f70Var);
        j70 j70Var = j70.a;
        o86Var.a(ay7.class, j70Var);
        o86Var.a(zb0.class, j70Var);
        e70 e70Var = e70.a;
        o86Var.a(jd4.class, e70Var);
        o86Var.a(nb0.class, e70Var);
        o86Var.d = true;
        this.a = new ah3(o86Var);
        this.c = context;
        this.b = (ConnectivityManager) context.getSystemService("connectivity");
        this.d = b(t71.c);
        this.e = cn2Var2;
        this.f = cn2Var;
    }

    public static URL b(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException(y40.i("Invalid url: ", str), e);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a8, code lost:
    
        if (((yx7) yx7.a.get(r0)) != null) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x010f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final lb0 a(lb0 lb0Var) {
        int type;
        int subtype;
        HashMap hashMap;
        NetworkInfo activeNetworkInfo = this.b.getActiveNetworkInfo();
        kb0 c = lb0Var.c();
        int i = Build.VERSION.SDK_INT;
        HashMap hashMap2 = (HashMap) c.h;
        if (hashMap2 == null) {
            wzb.b("Property \"autoMetadata\" has not been set");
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
            wzb.b("Property \"autoMetadata\" has not been set");
            return null;
        }
        hashMap3.put("tz-offset", String.valueOf(offset));
        int i2 = -1;
        if (activeNetworkInfo == null) {
            SparseArray sparseArray = zx7.a;
            type = -1;
        } else {
            type = activeNetworkInfo.getType();
        }
        HashMap hashMap4 = (HashMap) c.h;
        if (hashMap4 == null) {
            wzb.b("Property \"autoMetadata\" has not been set");
            return null;
        }
        hashMap4.put("net-type", String.valueOf(type));
        if (activeNetworkInfo != null) {
            subtype = activeNetworkInfo.getSubtype();
            if (subtype == -1) {
                SparseArray sparseArray2 = yx7.a;
                subtype = 100;
            }
            hashMap = (HashMap) c.h;
            if (hashMap != null) {
                wzb.b("Property \"autoMetadata\" has not been set");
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
                qef.b("CctTransportBackend", "Unable to find version code for package", e);
            }
            c.a("application_build", Integer.toString(i2));
            return c.b();
        }
        SparseArray sparseArray3 = yx7.a;
        subtype = 0;
        hashMap = (HashMap) c.h;
        if (hashMap != null) {
        }
    }
}
