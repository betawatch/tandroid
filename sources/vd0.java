// default package

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import java.util.ArrayList;
import org.telegram.messenger.FilesMigrationService;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class vd0 extends h01 {
    public final /* synthetic */ byte k1 = 1;
    public e l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vd0(ie0 ie0Var, Activity activity) {
        super(activity, true);
        this.l1 = ie0Var;
    }

    @Override // h01
    public final boolean A() {
        switch (this.k1) {
            case 1:
                return false;
            default:
                return super.A();
        }
    }

    @Override // h01
    public final boolean B() {
        switch (this.k1) {
            case 1:
                return false;
            default:
                return super.B();
        }
    }

    @Override // h01
    public final void D() {
        switch (this.k1) {
            case 0:
                super.D();
                ie0 ie0Var = (ie0) this.l1;
                cn.Z2(ie0Var.getParentActivity(), ie0Var.getClassGuid());
                ie0Var.U = null;
                break;
            default:
                super.D();
                break;
        }
    }

    @Override // h01, android.app.Dialog, android.content.DialogInterface, vi0
    public final void dismiss() {
        switch (this.k1) {
            case 0:
                super.dismiss();
                ie0 ie0Var = (ie0) this.l1;
                ie0Var.M.I1(ie0Var.h0);
                ie0Var.f = true;
                ie0Var.fragmentView.invalidate();
                ie0Var.e.animate().setListener(new g0(this, (byte) 19)).alpha(0.0f).setDuration(200L).start();
                break;
            default:
                super.dismiss();
                FilesMigrationService.e = null;
                break;
        }
    }

    public final void z0() {
        Activity parentActivity = ((eq3) this.l1).getParentActivity();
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

    public /* synthetic */ vd0(Context context, boolean z) {
        super(context, z);
    }
}
