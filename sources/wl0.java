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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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

    public static c73 a(wl0 wl0Var, Object obj) {
        if (obj.equals("androidx.credentials.TYPE_CLEAR_RESTORE_CREDENTIAL")) {
            return wl0Var.c();
        }
        if (obj instanceof s45) {
            Iterator it = ((s45) obj).a.iterator();
            while (it.hasNext()) {
                if (((b73) it.next()) instanceof u45) {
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
            q73 q73Var = new q73(context);
            q73 q73Var2 = q73Var.isAvailableOnDevice() ? q73Var : null;
            return q73Var2 == null ? wl0Var.c() : q73Var2;
        }
        if (i <= 33) {
            return wl0Var.c();
        }
        return null;
    }

    public final PackageInfo b(int i, String str) {
        return this.a.getPackageManager().getPackageInfo(str, i);
    }

    public final c73 c() {
        String string;
        Context context = this.a;
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), q28.P1);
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
        List l = aq2.l(arrayList);
        if (l.isEmpty()) {
            return null;
        }
        Iterator it = l.iterator();
        c73 c73Var = null;
        while (it.hasNext()) {
            try {
                Object newInstance = Class.forName((String) it.next()).getConstructor(Context.class).newInstance(context);
                newInstance.getClass();
                c73 c73Var2 = (c73) newInstance;
                if (!c73Var2.isAvailableOnDevice()) {
                    continue;
                } else {
                    if (c73Var != null) {
                        Log.i("CredProviderFactory", "Only one active OEM CredentialProvider allowed");
                        return null;
                    }
                    c73Var = c73Var2;
                }
            } catch (Throwable unused) {
            }
        }
        return c73Var;
    }
}
