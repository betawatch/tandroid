// default package

import android.content.Context;
import android.content.pm.PackageManager;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class ydf {
    public static boolean a(ce6 ce6Var) {
        Context context = a.b;
        int componentEnabledSetting = context.getPackageManager().getComponentEnabledSetting(ce6Var.a(context));
        return componentEnabledSetting == 1 || (componentEnabledSetting == 0 && ce6Var == ce6.h);
    }

    public static void b(ce6 ce6Var) {
        Context context = a.b;
        PackageManager packageManager = context.getPackageManager();
        ce6[] values = ce6.values();
        int length = values.length;
        for (int i = 0; i < length; i++) {
            ce6 ce6Var2 = values[i];
            packageManager.setComponentEnabledSetting(ce6Var2.a(context), ce6Var2 == ce6Var ? 1 : 2, 1);
        }
    }
}
