// default package

import android.webkit.PermissionRequest;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zv0 implements lv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hw0 b;
    public final /* synthetic */ PermissionRequest c;
    public final /* synthetic */ String d;

    public /* synthetic */ zv0(hw0 hw0Var, PermissionRequest permissionRequest, String str, byte b) {
        this.a = b;
        this.b = hw0Var;
        this.c = permissionRequest;
        this.d = str;
    }

    @Override // lv2
    public final void accept(Object obj) {
        byte b = this.a;
        String str = this.d;
        PermissionRequest permissionRequest = this.c;
        hw0 hw0Var = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                if (hw0Var.a != null) {
                    hw0Var.a = null;
                    if (!bool.booleanValue()) {
                        permissionRequest.deny();
                        break;
                    } else {
                        zv0 zv0Var = new zv0(hw0Var, permissionRequest, str, (byte) 2);
                        boolean z = ow0.R0;
                        hw0Var.e.R.R(new String[]{"android.permission.RECORD_AUDIO"}, zv0Var);
                        break;
                    }
                }
                break;
            case 1:
                if (hw0Var.a != null) {
                    hw0Var.a = null;
                    if (!bool.booleanValue()) {
                        permissionRequest.deny();
                        break;
                    } else {
                        zv0 zv0Var2 = new zv0(hw0Var, permissionRequest, str, (byte) 3);
                        boolean z2 = ow0.R0;
                        hw0Var.e.R.R(new String[]{"android.permission.CAMERA"}, zv0Var2);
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
                    hw0Var.e.R.U = true;
                    break;
                }
            default:
                if (!bool.booleanValue()) {
                    permissionRequest.deny();
                    break;
                } else {
                    permissionRequest.grant(new String[]{str});
                    hw0Var.e.R.U = true;
                    break;
                }
        }
    }
}
