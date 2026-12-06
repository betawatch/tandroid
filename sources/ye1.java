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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ye1 implements wcc {
    public final kt4 a;
    public final ConnectivityManager b;
    public final Context c;
    public final URL d;
    public final jl2 e;
    public final jl2 f;

    public ye1(Context context, jl2 jl2Var, jl2 jl2Var2) {
        g16 g16Var = new g16();
        k60 k60Var = k60.a;
        g16Var.a(ei0.class, k60Var);
        g16Var.a(b90.class, k60Var);
        r60 r60Var = r60.a;
        g16Var.a(vi6.class, r60Var);
        g16Var.a(gb0.class, r60Var);
        l60 l60Var = l60.a;
        g16Var.a(bl2.class, l60Var);
        g16Var.a(c90.class, l60Var);
        j60 j60Var = j60.a;
        g16Var.a(qk.class, j60Var);
        g16Var.a(z80.class, j60Var);
        q60 q60Var = q60.a;
        g16Var.a(si6.class, q60Var);
        g16Var.a(fb0.class, q60Var);
        m60 m60Var = m60.a;
        g16Var.a(wr2.class, m60Var);
        g16Var.a(d90.class, m60Var);
        p60 p60Var = p60.a;
        g16Var.a(ha4.class, p60Var);
        g16Var.a(ya0.class, p60Var);
        o60 o60Var = o60.a;
        g16Var.a(ga4.class, o60Var);
        g16Var.a(xa0.class, o60Var);
        s60 s60Var = s60.a;
        g16Var.a(aq7.class, s60Var);
        g16Var.a(ib0.class, s60Var);
        n60 n60Var = n60.a;
        g16Var.a(k94.class, n60Var);
        g16Var.a(wa0.class, n60Var);
        g16Var.d = true;
        this.a = new kt4((Object) g16Var, (byte) 8);
        this.c = context;
        this.b = (ConnectivityManager) context.getSystemService("connectivity");
        this.d = b(u61.c);
        this.e = jl2Var2;
        this.f = jl2Var;
    }

    public static URL b(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException(f10.i("Invalid url: ", str), e);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a8, code lost:
    
        if (((yp7) yp7.a.get(r0)) != null) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x010f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ua0 a(ua0 ua0Var) {
        int type;
        int subtype;
        HashMap hashMap;
        NetworkInfo activeNetworkInfo = this.b.getActiveNetworkInfo();
        ta0 c = ua0Var.c();
        int i = Build.VERSION.SDK_INT;
        HashMap hashMap2 = (HashMap) c.h;
        if (hashMap2 == null) {
            fpb.c("Property \"autoMetadata\" has not been set");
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
            fpb.c("Property \"autoMetadata\" has not been set");
            return null;
        }
        hashMap3.put("tz-offset", String.valueOf(offset));
        int i2 = -1;
        if (activeNetworkInfo == null) {
            SparseArray sparseArray = zp7.a;
            type = -1;
        } else {
            type = activeNetworkInfo.getType();
        }
        HashMap hashMap4 = (HashMap) c.h;
        if (hashMap4 == null) {
            fpb.c("Property \"autoMetadata\" has not been set");
            return null;
        }
        hashMap4.put("net-type", String.valueOf(type));
        if (activeNetworkInfo != null) {
            subtype = activeNetworkInfo.getSubtype();
            if (subtype == -1) {
                SparseArray sparseArray2 = yp7.a;
                subtype = 100;
            }
            hashMap = (HashMap) c.h;
            if (hashMap != null) {
                fpb.c("Property \"autoMetadata\" has not been set");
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
                f1f.b("CctTransportBackend", "Unable to find version code for package", e);
            }
            c.a("application_build", Integer.toString(i2));
            return c.b();
        }
        SparseArray sparseArray3 = yp7.a;
        subtype = 0;
        hashMap = (HashMap) c.h;
        if (hashMap != null) {
        }
    }
}
