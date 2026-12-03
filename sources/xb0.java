// default package

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import java.util.ArrayList;
import org.telegram.messenger.FilesMigrationService;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class xb0 extends ky0 {
    public final /* synthetic */ byte h1 = 1;
    public e i1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xb0(lc0 lc0Var, Activity activity) {
        super(activity, true);
        this.i1 = lc0Var;
    }

    @Override // ky0
    public final boolean A() {
        switch (this.h1) {
            case 1:
                return false;
            default:
                return super.A();
        }
    }

    @Override // ky0
    public final void E() {
        switch (this.h1) {
            case 0:
                super.E();
                lc0 lc0Var = (lc0) this.i1;
                ol.W2(lc0Var.getParentActivity(), lc0Var.getClassGuid());
                lc0Var.T = null;
                break;
            default:
                super.E();
                break;
        }
    }

    @Override // ky0, android.app.Dialog, android.content.DialogInterface, xg0
    public final void dismiss() {
        switch (this.h1) {
            case 0:
                super.dismiss();
                lc0 lc0Var = (lc0) this.i1;
                lc0Var.K.G1(lc0Var.Z);
                lc0Var.f = true;
                lc0Var.fragmentView.invalidate();
                lc0Var.e.animate().setListener(new h0(this, (byte) 17)).alpha(0.0f).setDuration(200L).start();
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

    @Override // ky0
    public final boolean z() {
        switch (this.h1) {
            case 1:
                return false;
            default:
                return super.z();
        }
    }

    public /* synthetic */ xb0(Context context, boolean z) {
        super(context, z);
    }
}
