// default package

import android.content.Context;
import android.content.pm.PackageManager;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public abstract class y0f {
    public static boolean a(x76 x76Var) {
        Context context = a.b;
        int componentEnabledSetting = context.getPackageManager().getComponentEnabledSetting(x76Var.a(context));
        return componentEnabledSetting == 1 || (componentEnabledSetting == 0 && x76Var == x76.h);
    }

    public static void b(x76 x76Var) {
        Context context = a.b;
        PackageManager packageManager = context.getPackageManager();
        x76[] values = x76.values();
        int length = values.length;
        for (int i = 0; i < length; i++) {
            x76 x76Var2 = values[i];
            packageManager.setComponentEnabledSetting(x76Var2.a(context), x76Var2 == x76Var ? 1 : 2, 1);
        }
    }
}
