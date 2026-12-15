// default package

import android.os.Bundle;
import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class zpa extends gw1 {
    public boolean Yd;
    public final /* synthetic */ int Zd;
    public final /* synthetic */ qsa ae;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zpa(qsa qsaVar, Bundle bundle, int i) {
        super(bundle);
        this.ae = qsaVar;
        this.Zd = i;
        this.Yd = true;
    }

    @Override // gw1, org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        qsa qsaVar = this.ae;
        csa csaVar = qsaVar.V;
        if (this.Yd) {
            if (this.k0 != null) {
                ya("");
                this.k0.P(csaVar.x, false);
            }
            ht1 ht1Var = this.D1;
            if (ht1Var != null) {
                ht1Var.e(csaVar.y, false);
            }
            py6 mediaDataController = qsaVar.y1.getMediaDataController();
            int classGuid = getClassGuid();
            xd9 xd9Var = csaVar.y;
            String str = csaVar.x;
            ArrayList arrayList = csaVar.n;
            ArrayList arrayList2 = csaVar.h;
            int i = csaVar.w;
            boolean z3 = csaVar.s;
            mediaDataController.R0 = xd9Var;
            mediaDataController.e1 = str;
            boolean[] zArr = mediaDataController.Y0;
            zArr[0] = z3;
            zArr[1] = true;
            ArrayList arrayList3 = mediaDataController.a1;
            arrayList3.clear();
            arrayList3.addAll(arrayList2);
            mediaDataController.b1.clear();
            mediaDataController.b1.addAll(arrayList);
            mediaDataController.n2();
            int[] iArr = mediaDataController.X0;
            iArr[0] = i;
            iArr[1] = 0;
            mediaDataController.f1 = this.Zd;
            mediaDataController.getNotificationCenter().k(rv7.J0, Integer.valueOf(classGuid), 0, Integer.valueOf(mediaDataController.e0()), Long.valueOf(mediaDataController.getUserConfig().e()), Integer.valueOf(mediaDataController.f1), Integer.valueOf(mediaDataController.k0()), Boolean.TRUE);
            this.Yd = false;
        }
        super.onTransitionAnimationStart(z, z2);
    }
}
