// default package

import android.webkit.PermissionRequest;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xw0 implements lx2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fx0 b;
    public final /* synthetic */ PermissionRequest c;
    public final /* synthetic */ String d;

    public /* synthetic */ xw0(fx0 fx0Var, PermissionRequest permissionRequest, String str, byte b) {
        this.a = b;
        this.b = fx0Var;
        this.c = permissionRequest;
        this.d = str;
    }

    @Override // lx2
    public final void accept(Object obj) {
        byte b = this.a;
        String str = this.d;
        PermissionRequest permissionRequest = this.c;
        fx0 fx0Var = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                if (fx0Var.a != null) {
                    fx0Var.a = null;
                    if (!bool.booleanValue()) {
                        permissionRequest.deny();
                        break;
                    } else {
                        xw0 xw0Var = new xw0(fx0Var, permissionRequest, str, (byte) 2);
                        boolean z = nx0.U0;
                        fx0Var.e.U.R(new String[]{"android.permission.RECORD_AUDIO"}, xw0Var);
                        break;
                    }
                }
                break;
            case 1:
                if (fx0Var.a != null) {
                    fx0Var.a = null;
                    if (!bool.booleanValue()) {
                        permissionRequest.deny();
                        break;
                    } else {
                        xw0 xw0Var2 = new xw0(fx0Var, permissionRequest, str, (byte) 3);
                        boolean z2 = nx0.U0;
                        fx0Var.e.U.R(new String[]{"android.permission.CAMERA"}, xw0Var2);
                        break;
                    }
                }
                break;
            case 2:
                if (!bool.booleanValue()) {
                    permissionRequest.deny();
                    break;
                } else {
                    permissionRequest.grant(new String[]{str});
                    fx0Var.e.U.a0 = true;
                    break;
                }
            default:
                if (!bool.booleanValue()) {
                    permissionRequest.deny();
                    break;
                } else {
                    permissionRequest.grant(new String[]{str});
                    fx0Var.e.U.a0 = true;
                    break;
                }
        }
    }
}
