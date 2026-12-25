// default package

import android.webkit.GeolocationPermissions;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class xx0 implements my2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dy0 b;
    public final /* synthetic */ GeolocationPermissions.Callback c;
    public final /* synthetic */ String d;

    public /* synthetic */ xx0(dy0 dy0Var, GeolocationPermissions.Callback callback, String str, byte b) {
        this.a = b;
        this.b = dy0Var;
        this.c = callback;
        this.d = str;
    }

    @Override // my2
    public final void accept(Object obj) {
        byte b = this.a;
        byte b2 = 1;
        String str = this.d;
        GeolocationPermissions.Callback callback = this.c;
        dy0 dy0Var = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                if (dy0Var.a != null) {
                    dy0Var.a = null;
                    if (!bool.booleanValue()) {
                        callback.invoke(str, false, false);
                        break;
                    } else {
                        xx0 xx0Var = new xx0(dy0Var, callback, str, b2);
                        boolean z = ly0.U0;
                        dy0Var.e.U.R(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, xx0Var);
                        break;
                    }
                }
                break;
            default:
                callback.invoke(str, bool.booleanValue(), false);
                if (bool.booleanValue()) {
                    dy0Var.e.U.a0 = true;
                    break;
                }
                break;
        }
    }
}
