// default package

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import java.util.ArrayList;
import org.telegram.messenger.FilesMigrationService;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class yb0 extends ly0 {
    public final /* synthetic */ byte h1 = 1;
    public e i1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yb0(mc0 mc0Var, Activity activity) {
        super(activity, true);
        this.i1 = mc0Var;
    }

    @Override // ly0
    public final boolean B() {
        switch (this.h1) {
            case 1:
                return false;
            default:
                return super.B();
        }
    }

    @Override // ly0
    public final void E() {
        switch (this.h1) {
            case 0:
                super.E();
                mc0 mc0Var = (mc0) this.i1;
                pl.X2(mc0Var.getParentActivity(), mc0Var.getClassGuid());
                mc0Var.T = null;
                break;
            default:
                super.E();
                break;
        }
    }

    @Override // ly0, android.app.Dialog, android.content.DialogInterface, yg0
    public final void dismiss() {
        switch (this.h1) {
            case 0:
                super.dismiss();
                mc0 mc0Var = (mc0) this.i1;
                mc0Var.K.F1(mc0Var.Z);
                mc0Var.f = true;
                mc0Var.fragmentView.invalidate();
                mc0Var.e.animate().setListener(new h0(this, (byte) 17)).alpha(0.0f).setDuration(200L).start();
                break;
            default:
                super.dismiss();
                FilesMigrationService.e = null;
                break;
        }
    }

    public final void y0() {
        Activity parentActivity = ((rl3) this.i1).getParentActivity();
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

    @Override // ly0
    public final boolean z() {
        switch (this.h1) {
            case 1:
                return false;
            default:
                return super.z();
        }
    }

    public /* synthetic */ yb0(Context context, boolean z) {
        super(context, z);
    }
}
