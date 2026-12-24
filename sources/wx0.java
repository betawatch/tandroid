// default package

import android.webkit.PermissionRequest;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wx0 implements oy2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ey0 b;
    public final /* synthetic */ PermissionRequest c;
    public final /* synthetic */ String d;

    public /* synthetic */ wx0(ey0 ey0Var, PermissionRequest permissionRequest, String str, byte b) {
        this.a = b;
        this.b = ey0Var;
        this.c = permissionRequest;
        this.d = str;
    }

    @Override // oy2
    public final void accept(Object obj) {
        byte b = this.a;
        String str = this.d;
        PermissionRequest permissionRequest = this.c;
        ey0 ey0Var = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                if (ey0Var.a != null) {
                    ey0Var.a = null;
                    if (!bool.booleanValue()) {
                        permissionRequest.deny();
                        break;
                    } else {
                        wx0 wx0Var = new wx0(ey0Var, permissionRequest, str, (byte) 2);
                        boolean z = my0.U0;
                        ey0Var.e.U.R(new String[]{"android.permission.RECORD_AUDIO"}, wx0Var);
                        break;
                    }
                }
                break;
            case 1:
                if (ey0Var.a != null) {
                    ey0Var.a = null;
                    if (!bool.booleanValue()) {
                        permissionRequest.deny();
                        break;
                    } else {
                        wx0 wx0Var2 = new wx0(ey0Var, permissionRequest, str, (byte) 3);
                        boolean z2 = my0.U0;
                        ey0Var.e.U.R(new String[]{"android.permission.CAMERA"}, wx0Var2);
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
                    ey0Var.e.U.a0 = true;
                    break;
                }
            default:
                if (!bool.booleanValue()) {
                    permissionRequest.deny();
                    break;
                } else {
                    permissionRequest.grant(new String[]{str});
                    ey0Var.e.U.a0 = true;
                    break;
                }
        }
    }
}
