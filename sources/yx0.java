// default package

import android.webkit.GeolocationPermissions;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yx0 implements oy2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ey0 b;
    public final /* synthetic */ GeolocationPermissions.Callback c;
    public final /* synthetic */ String d;

    public /* synthetic */ yx0(ey0 ey0Var, GeolocationPermissions.Callback callback, String str, byte b) {
        this.a = b;
        this.b = ey0Var;
        this.c = callback;
        this.d = str;
    }

    @Override // oy2
    public final void accept(Object obj) {
        byte b = this.a;
        byte b2 = 1;
        String str = this.d;
        GeolocationPermissions.Callback callback = this.c;
        ey0 ey0Var = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                if (ey0Var.a != null) {
                    ey0Var.a = null;
                    if (!bool.booleanValue()) {
                        callback.invoke(str, false, false);
                        break;
                    } else {
                        yx0 yx0Var = new yx0(ey0Var, callback, str, b2);
                        boolean z = my0.U0;
                        ey0Var.e.U.R(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, yx0Var);
                        break;
                    }
                }
                break;
            default:
                callback.invoke(str, bool.booleanValue(), false);
                if (bool.booleanValue()) {
                    ey0Var.e.U.a0 = true;
                    break;
                }
                break;
        }
    }
}
