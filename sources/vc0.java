// default package

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import java.util.ArrayList;
import org.telegram.messenger.FilesMigrationService;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class vc0 extends jz0 {
    public final /* synthetic */ byte k1 = 1;
    public e l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vc0(id0 id0Var, Activity activity) {
        super(activity, true);
        this.l1 = id0Var;
    }

    @Override // jz0
    public final boolean A() {
        switch (this.k1) {
            case 1:
                return false;
            default:
                return super.A();
        }
    }

    @Override // jz0
    public final void C() {
        switch (this.k1) {
            case 0:
                super.C();
                id0 id0Var = (id0) this.l1;
                cm.Y2(id0Var.getParentActivity(), id0Var.getClassGuid());
                id0Var.U = null;
                break;
            default:
                super.C();
                break;
        }
    }

    @Override // jz0, android.app.Dialog, android.content.DialogInterface, uh0
    public final void dismiss() {
        switch (this.k1) {
            case 0:
                super.dismiss();
                id0 id0Var = (id0) this.l1;
                id0Var.M.G1(id0Var.h0);
                id0Var.f = true;
                id0Var.fragmentView.invalidate();
                id0Var.e.animate().setListener(new g0(this, (byte) 17)).alpha(0.0f).setDuration(200L).start();
                break;
            default:
                super.dismiss();
                FilesMigrationService.e = null;
                break;
        }
    }

    public final void x0() {
        Activity parentActivity = ((bp3) this.l1).getParentActivity();
        boolean z = false;
        boolean z2 = parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") == 0;
        int i = Build.VERSION.SDK_INT;
        if ((i >= 33 && parentActivity.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0 && parentActivity.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") == 0 && parentActivity.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") == 0) || (i < 33 && parentActivity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") == 0)) {
            z = true;
        }
        if (z && z2) {
            boolean z3 = FilesMigrationService.c;
            a.b.startService(new Intent(a.b, (Class<?>) FilesMigrationService.class));
            dismiss();
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (!z) {
            if (i >= 33) {
                arrayList.add("android.permission.READ_MEDIA_IMAGES");
                arrayList.add("android.permission.READ_MEDIA_VIDEO");
                arrayList.add("android.permission.READ_MEDIA_AUDIO");
            } else {
                arrayList.add("android.permission.READ_EXTERNAL_STORAGE");
            }
        }
        if (!z2) {
            arrayList.add("android.permission.WRITE_EXTERNAL_STORAGE");
        }
        parentActivity.requestPermissions((String[]) arrayList.toArray(new String[arrayList.size()]), 4);
    }

    @Override // jz0
    public final boolean z() {
        switch (this.k1) {
            case 1:
                return false;
            default:
                return super.z();
        }
    }

    public /* synthetic */ vc0(Context context, boolean z) {
        super(context, z);
    }
}
