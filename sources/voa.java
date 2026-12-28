// default package

import android.os.Bundle;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class voa extends yv1 {
    public boolean je;
    public final /* synthetic */ int ke;
    public final /* synthetic */ uqa le;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public voa(uqa uqaVar, Bundle bundle, int i) {
        super(bundle);
        this.le = uqaVar;
        this.ke = i;
        this.je = true;
    }

    @Override // yv1, org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        uqa uqaVar = this.le;
        hqa hqaVar = uqaVar.L;
        if (this.je) {
            if (this.o0 != null) {
                Ma("");
                this.o0.P(hqaVar.x, false);
            }
            bt1 bt1Var = this.H1;
            if (bt1Var != null) {
                bt1Var.e(hqaVar.y, false);
            }
            sy6 mediaDataController = uqaVar.k1.getMediaDataController();
            int classGuid = getClassGuid();
            id9 id9Var = hqaVar.y;
            String str = hqaVar.x;
            ArrayList arrayList = hqaVar.n;
            ArrayList arrayList2 = hqaVar.h;
            int i = hqaVar.w;
            boolean z3 = hqaVar.s;
            mediaDataController.U0 = id9Var;
            mediaDataController.h1 = str;
            boolean[] zArr = mediaDataController.b1;
            zArr[0] = z3;
            zArr[1] = true;
            ArrayList arrayList3 = mediaDataController.d1;
            arrayList3.clear();
            arrayList3.addAll(arrayList2);
            mediaDataController.e1.clear();
            mediaDataController.e1.addAll(arrayList);
            mediaDataController.o2();
            int[] iArr = mediaDataController.a1;
            iArr[0] = i;
            iArr[1] = 0;
            mediaDataController.i1 = this.ke;
            mediaDataController.getNotificationCenter().k(yv7.J0, Integer.valueOf(classGuid), 0, Integer.valueOf(mediaDataController.f0()), Long.valueOf(mediaDataController.getUserConfig().e()), Integer.valueOf(mediaDataController.i1), Integer.valueOf(mediaDataController.l0()), Boolean.TRUE);
            this.je = false;
        }
        super.onTransitionAnimationStart(z, z2);
    }
}
