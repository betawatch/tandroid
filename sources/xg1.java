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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class xg1 implements kqc {
    public final ei3 a;
    public final ConnectivityManager b;
    public final Context c;
    public final URL d;
    public final fo2 e;
    public final fo2 f;

    public xg1(Context context, fo2 fo2Var, fo2 fo2Var2) {
        w96 w96Var = new w96();
        b80 b80Var = b80.a;
        w96Var.c(wj0.class, b80Var);
        w96Var.c(sa0.class, b80Var);
        i80 i80Var = i80.a;
        w96Var.c(or6.class, i80Var);
        w96Var.c(xc0.class, i80Var);
        c80 c80Var = c80.a;
        w96Var.c(xn2.class, c80Var);
        w96Var.c(ta0.class, c80Var);
        a80 a80Var = a80.a;
        w96Var.c(xl.class, a80Var);
        w96Var.c(qa0.class, a80Var);
        h80 h80Var = h80.a;
        w96Var.c(lr6.class, h80Var);
        w96Var.c(wc0.class, h80Var);
        d80 d80Var = d80.a;
        w96Var.c(uu2.class, d80Var);
        w96Var.c(ua0.class, d80Var);
        g80 g80Var = g80.a;
        w96Var.c(pf4.class, g80Var);
        w96Var.c(pc0.class, g80Var);
        f80 f80Var = f80.a;
        w96Var.c(of4.class, f80Var);
        w96Var.c(oc0.class, f80Var);
        j80 j80Var = j80.a;
        w96Var.c(lz7.class, j80Var);
        w96Var.c(zc0.class, j80Var);
        e80 e80Var = e80.a;
        w96Var.c(oe4.class, e80Var);
        w96Var.c(nc0.class, e80Var);
        w96Var.d = true;
        this.a = new ei3(w96Var);
        this.c = context;
        this.b = (ConnectivityManager) context.getSystemService("connectivity");
        this.d = b(t81.c);
        this.e = fo2Var2;
        this.f = fo2Var;
    }

    public static URL b(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException(y50.i("Invalid url: ", str), e);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a8, code lost:
    
        if (((jz7) jz7.a.get(r0)) != null) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x010f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final lc0 a(lc0 lc0Var) {
        int type;
        int subtype;
        HashMap hashMap;
        NetworkInfo activeNetworkInfo = this.b.getActiveNetworkInfo();
        kc0 c = lc0Var.c();
        int i = Build.VERSION.SDK_INT;
        HashMap hashMap2 = (HashMap) c.h;
        if (hashMap2 == null) {
            w5c.h("Property \"autoMetadata\" has not been set");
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
            w5c.h("Property \"autoMetadata\" has not been set");
            return null;
        }
        hashMap3.put("tz-offset", String.valueOf(offset));
        int i2 = -1;
        if (activeNetworkInfo == null) {
            SparseArray sparseArray = kz7.a;
            type = -1;
        } else {
            type = activeNetworkInfo.getType();
        }
        HashMap hashMap4 = (HashMap) c.h;
        if (hashMap4 == null) {
            w5c.h("Property \"autoMetadata\" has not been set");
            return null;
        }
        hashMap4.put("net-type", String.valueOf(type));
        if (activeNetworkInfo != null) {
            subtype = activeNetworkInfo.getSubtype();
            if (subtype == -1) {
                SparseArray sparseArray2 = jz7.a;
                subtype = 100;
            }
            hashMap = (HashMap) c.h;
            if (hashMap != null) {
                w5c.h("Property \"autoMetadata\" has not been set");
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
                dhf.b("CctTransportBackend", "Unable to find version code for package", e);
            }
            c.a("application_build", Integer.toString(i2));
            return c.b();
        }
        SparseArray sparseArray3 = jz7.a;
        subtype = 0;
        hashMap = (HashMap) c.h;
        if (hashMap != null) {
        }
    }
}
