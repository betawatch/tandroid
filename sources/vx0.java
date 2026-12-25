// default package

import android.webkit.PermissionRequest;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class vx0 implements my2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dy0 b;
    public final /* synthetic */ PermissionRequest c;
    public final /* synthetic */ String d;

    public /* synthetic */ vx0(dy0 dy0Var, PermissionRequest permissionRequest, String str, byte b) {
        this.a = b;
        this.b = dy0Var;
        this.c = permissionRequest;
        this.d = str;
    }

    @Override // my2
    public final void accept(Object obj) {
        byte b = this.a;
        String str = this.d;
        PermissionRequest permissionRequest = this.c;
        dy0 dy0Var = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                if (dy0Var.a != null) {
                    dy0Var.a = null;
                    if (!bool.booleanValue()) {
                        permissionRequest.deny();
                        break;
                    } else {
                        vx0 vx0Var = new vx0(dy0Var, permissionRequest, str, (byte) 2);
                        boolean z = ly0.U0;
                        dy0Var.e.U.R(new String[]{"android.permission.RECORD_AUDIO"}, vx0Var);
                        break;
                    }
                }
                break;
            case 1:
                if (dy0Var.a != null) {
                    dy0Var.a = null;
                    if (!bool.booleanValue()) {
                        permissionRequest.deny();
                        break;
                    } else {
                        vx0 vx0Var2 = new vx0(dy0Var, permissionRequest, str, (byte) 3);
                        boolean z2 = ly0.U0;
                        dy0Var.e.U.R(new String[]{"android.permission.CAMERA"}, vx0Var2);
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
                    dy0Var.e.U.a0 = true;
                    break;
                }
            default:
                if (!bool.booleanValue()) {
                    permissionRequest.deny();
                    break;
                } else {
                    permissionRequest.grant(new String[]{str});
                    dy0Var.e.U.a0 = true;
                    break;
                }
        }
    }
}
