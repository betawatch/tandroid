// default package

import android.os.Bundle;
import android.os.Parcelable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class wug {
    public static final a94 a;
    public static final a94 b;
    public static final a94[] c;

    static {
        a94 a94Var = new a94("GET_CREDENTIAL", 1L);
        a = a94Var;
        a94 a94Var2 = new a94("CREDENTIAL_REGISTRY", 1L);
        a94 a94Var3 = new a94("CLEAR_REGISTRY", 2L);
        a94 a94Var4 = new a94("CLEAR_CREATION_OPTIONS", 1L);
        a94 a94Var5 = new a94("CLEAR_CREDENTIAL_STATE", 1L);
        a94 a94Var6 = new a94("CREATE_CREDENTIAL", 3L);
        b = a94Var6;
        c = new a94[]{a94Var, a94Var2, a94Var3, a94Var4, a94Var5, a94Var6, new a94("REGISTER_CREATION_OPTIONS", 1L), new a94("REGISTER_EXPORT", 1L), new a94("IMPORT_CREDENTIALS", 1L), new a94("SIGNAL_CREDENTIAL_STATE", 1L), new a94("CLEAR_EXPORT", 1L), new a94("IMPORT_CREDENTIALS_FOR_DEVICE_SETUP", 3L), new a94("EXPORT_CREDENTIALS_TO_DEVICE_SETUP", 3L), new a94("GET_CREDENTIAL_TRANSFER_CAPABILITIES", 3L)};
    }

    public static Parcelable a(String str, Bundle bundle) {
        ClassLoader classLoader = wug.class.getClassLoader();
        c7i.h(classLoader);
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
        ClassLoader classLoader = wug.class.getClassLoader();
        c7i.h(classLoader);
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
