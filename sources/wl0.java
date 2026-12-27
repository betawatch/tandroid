// default package

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class wl0 {
    public final Context a;

    public wl0(Context context, byte b) {
        switch (b) {
            case 1:
                context.getClass();
                this.a = context;
                break;
            case 2:
                this.a = context;
                break;
            default:
                this.a = context.getApplicationContext();
                break;
        }
    }

    public static d73 a(wl0 wl0Var, Object obj) {
        if (obj.equals("androidx.credentials.TYPE_CLEAR_RESTORE_CREDENTIAL")) {
            return wl0Var.c();
        }
        if (obj instanceof t45) {
            Iterator it = ((t45) obj).a.iterator();
            while (it.hasNext()) {
                if (((c73) it.next()) instanceof v45) {
                    return wl0Var.c();
                }
            }
        }
        Context context = wl0Var.a;
        context.getClass();
        if (context.getPackageManager().hasSystemFeature("android.software.leanback") || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
            return wl0Var.c();
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            r73 r73Var = new r73(context);
            r73 r73Var2 = r73Var.isAvailableOnDevice() ? r73Var : null;
            return r73Var2 == null ? wl0Var.c() : r73Var2;
        }
        if (i <= 33) {
            return wl0Var.c();
        }
        return null;
    }

    public final PackageInfo b(int i, String str) {
        return this.a.getPackageManager().getPackageInfo(str, i);
    }

    public final d73 c() {
        String string;
        Context context = this.a;
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), e38.P1);
        ArrayList arrayList = new ArrayList();
        ServiceInfo[] serviceInfoArr = packageInfo.services;
        if (serviceInfoArr != null) {
            for (ServiceInfo serviceInfo : serviceInfoArr) {
                Bundle bundle = serviceInfo.metaData;
                if (bundle != null && (string = bundle.getString("androidx.credentials.CREDENTIAL_PROVIDER_KEY")) != null) {
                    arrayList.add(string);
                }
            }
        }
        List k = bq2.k(arrayList);
        if (k.isEmpty()) {
            return null;
        }
        Iterator it = k.iterator();
        d73 d73Var = null;
        while (it.hasNext()) {
            try {
                Object newInstance = Class.forName((String) it.next()).getConstructor(Context.class).newInstance(context);
                newInstance.getClass();
                d73 d73Var2 = (d73) newInstance;
                if (!d73Var2.isAvailableOnDevice()) {
                    continue;
                } else {
                    if (d73Var != null) {
                        Log.i("CredProviderFactory", "Only one active OEM CredentialProvider allowed");
                        return null;
                    }
                    d73Var = d73Var2;
                }
            } catch (Throwable unused) {
            }
        }
        return d73Var;
    }
}
