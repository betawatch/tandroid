// default package

import android.os.Bundle;
import java.util.ArrayList;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class xra extends zv1 {
    public boolean be;
    public final /* synthetic */ int ce;
    public final /* synthetic */ kua de;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xra(kua kuaVar, Bundle bundle, int i) {
        super(bundle);
        this.de = kuaVar;
        this.ce = i;
        this.be = true;
    }

    @Override // zv1, org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        kua kuaVar = this.de;
        wta wtaVar = kuaVar.I;
        if (this.be) {
            if (this.l0 != null) {
                Aa("");
                this.l0.P(wtaVar.x, false);
            }
            at1 at1Var = this.E1;
            if (at1Var != null) {
                at1Var.e(wtaVar.y, false);
            }
            uz6 mediaDataController = kuaVar.h1.getMediaDataController();
            int classGuid = getClassGuid();
            vf9 vf9Var = wtaVar.y;
            String str = wtaVar.x;
            ArrayList arrayList = wtaVar.n;
            ArrayList arrayList2 = wtaVar.h;
            int i = wtaVar.w;
            boolean z3 = wtaVar.s;
            mediaDataController.R0 = vf9Var;
            mediaDataController.e1 = str;
            boolean[] zArr = mediaDataController.Y0;
            zArr[0] = z3;
            zArr[1] = true;
            ArrayList arrayList3 = mediaDataController.a1;
            arrayList3.clear();
            arrayList3.addAll(arrayList2);
            mediaDataController.b1.clear();
            mediaDataController.b1.addAll(arrayList);
            mediaDataController.o2();
            int[] iArr = mediaDataController.X0;
            iArr[0] = i;
            iArr[1] = 0;
            mediaDataController.f1 = this.ce;
            mediaDataController.getNotificationCenter().k(xw7.J0, Integer.valueOf(classGuid), 0, Integer.valueOf(mediaDataController.f0()), Long.valueOf(mediaDataController.getUserConfig().e()), Integer.valueOf(mediaDataController.f1), Integer.valueOf(mediaDataController.l0()), Boolean.TRUE);
            this.be = false;
        }
        super.onTransitionAnimationStart(z, z2);
    }
}
