// default package

import android.webkit.GeolocationPermissions;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zw0 implements lx2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fx0 b;
    public final /* synthetic */ GeolocationPermissions.Callback c;
    public final /* synthetic */ String d;

    public /* synthetic */ zw0(fx0 fx0Var, GeolocationPermissions.Callback callback, String str, byte b) {
        this.a = b;
        this.b = fx0Var;
        this.c = callback;
        this.d = str;
    }

    @Override // lx2
    public final void accept(Object obj) {
        byte b = this.a;
        byte b2 = 1;
        String str = this.d;
        GeolocationPermissions.Callback callback = this.c;
        fx0 fx0Var = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                if (fx0Var.a != null) {
                    fx0Var.a = null;
                    if (!bool.booleanValue()) {
                        callback.invoke(str, false, false);
                        break;
                    } else {
                        zw0 zw0Var = new zw0(fx0Var, callback, str, b2);
                        boolean z = nx0.U0;
                        fx0Var.e.U.R(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, zw0Var);
                        break;
                    }
                }
                break;
            default:
                callback.invoke(str, bool.booleanValue(), false);
                if (bool.booleanValue()) {
                    fx0Var.e.U.a0 = true;
                    break;
                }
                break;
        }
    }
}
