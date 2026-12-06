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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class y43 implements ucd {
    public final Context a;

    public y43(Context context, byte b) {
        switch (b) {
            case 1:
                this.a = context;
                break;
            default:
                context.getClass();
                this.a = context;
                break;
        }
    }

    public static m43 b(y43 y43Var, Object obj) {
        if (obj.equals("androidx.credentials.TYPE_CLEAR_RESTORE_CREDENTIAL")) {
            return y43Var.c();
        }
        if (obj instanceof yy4) {
            Iterator it = ((yy4) obj).a.iterator();
            while (it.hasNext()) {
                if (((l43) it.next()) instanceof az4) {
                    return y43Var.c();
                }
            }
        }
        Context context = y43Var.a;
        context.getClass();
        if (context.getPackageManager().hasSystemFeature("android.software.leanback") || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
            return y43Var.c();
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            b53 b53Var = new b53(context);
            b53 b53Var2 = b53Var.isAvailableOnDevice() ? b53Var : null;
            return b53Var2 == null ? y43Var.c() : b53Var2;
        }
        if (i <= 33) {
            return y43Var.c();
        }
        return null;
    }

    @Override // ycd
    public final Object a() {
        return this.a;
    }

    public final m43 c() {
        String string;
        Context context = this.a;
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), yt7.P1);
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
        List k = nn2.k(arrayList);
        if (k.isEmpty()) {
            return null;
        }
        Iterator it = k.iterator();
        m43 m43Var = null;
        while (it.hasNext()) {
            try {
                Object newInstance = Class.forName((String) it.next()).getConstructor(Context.class).newInstance(context);
                newInstance.getClass();
                m43 m43Var2 = (m43) newInstance;
                if (!m43Var2.isAvailableOnDevice()) {
                    continue;
                } else {
                    if (m43Var != null) {
                        Log.i("CredProviderFactory", "Only one active OEM CredentialProvider allowed");
                        return null;
                    }
                    m43Var = m43Var2;
                }
            } catch (Throwable unused) {
            }
        }
        return m43Var;
    }
}
