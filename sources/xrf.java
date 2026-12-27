// default package

import android.os.Bundle;
import android.os.Parcelable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class xrf {
    public static final hg4 a;
    public static final hg4 b;
    public static final hg4[] c;

    static {
        hg4 hg4Var = new hg4("GET_CREDENTIAL", 1L);
        a = hg4Var;
        hg4 hg4Var2 = new hg4("CREDENTIAL_REGISTRY", 1L);
        hg4 hg4Var3 = new hg4("CLEAR_REGISTRY", 2L);
        hg4 hg4Var4 = new hg4("CLEAR_CREATION_OPTIONS", 1L);
        hg4 hg4Var5 = new hg4("CLEAR_CREDENTIAL_STATE", 1L);
        hg4 hg4Var6 = new hg4("CREATE_CREDENTIAL", 3L);
        b = hg4Var6;
        c = new hg4[]{hg4Var, hg4Var2, hg4Var3, hg4Var4, hg4Var5, hg4Var6, new hg4("REGISTER_CREATION_OPTIONS", 1L), new hg4("REGISTER_EXPORT", 1L), new hg4("IMPORT_CREDENTIALS", 1L), new hg4("SIGNAL_CREDENTIAL_STATE", 1L), new hg4("CLEAR_EXPORT", 1L), new hg4("IMPORT_CREDENTIALS_FOR_DEVICE_SETUP", 3L), new hg4("EXPORT_CREDENTIALS_TO_DEVICE_SETUP", 3L), new hg4("GET_CREDENTIAL_TRANSFER_CAPABILITIES", 3L)};
    }

    public static Parcelable a(String str, Bundle bundle) {
        ClassLoader classLoader = xrf.class.getClassLoader();
        t2h.h(classLoader);
        bundle.setClassLoader(classLoader);
        Bundle bundle2 = bundle.getBundle("map_state");
        if (bundle2 == null) {
            return null;
        }
        bundle2.setClassLoader(classLoader);
        return bundle2.getParcelable(str);
    }

    public static void b(Bundle bundle, Bundle bundle2) {
        if (bundle == null || bundle2 == null) {
            return;
        }
        Parcelable a2 = a("MapOptions", bundle);
        if (a2 != null) {
            c(bundle2, "MapOptions", a2);
        }
        Parcelable a3 = a("StreetViewPanoramaOptions", bundle);
        if (a3 != null) {
            c(bundle2, "StreetViewPanoramaOptions", a3);
        }
        Parcelable a4 = a("camera", bundle);
        if (a4 != null) {
            c(bundle2, "camera", a4);
        }
        if (bundle.containsKey("position")) {
            bundle2.putString("position", bundle.getString("position"));
        }
        if (bundle.containsKey("com.google.android.wearable.compat.extra.LOWBIT_AMBIENT")) {
            bundle2.putBoolean("com.google.android.wearable.compat.extra.LOWBIT_AMBIENT", bundle.getBoolean("com.google.android.wearable.compat.extra.LOWBIT_AMBIENT", false));
        }
    }

    public static void c(Bundle bundle, String str, Parcelable parcelable) {
        ClassLoader classLoader = xrf.class.getClassLoader();
        t2h.h(classLoader);
        bundle.setClassLoader(classLoader);
        Bundle bundle2 = bundle.getBundle("map_state");
        if (bundle2 == null) {
            bundle2 = new Bundle();
        }
        bundle2.setClassLoader(classLoader);
        bundle2.putParcelable(str, parcelable);
        bundle.putBundle("map_state", bundle2);
    }
}
