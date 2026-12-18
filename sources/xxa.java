// default package

import android.os.Bundle;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class xxa extends zw1 {
    public boolean ce;
    public final /* synthetic */ int de;
    public final /* synthetic */ m0b ee;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xxa(m0b m0bVar, Bundle bundle, int i) {
        super(bundle);
        this.ee = m0bVar;
        this.de = i;
        this.ce = true;
    }

    @Override // zw1, org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        m0b m0bVar = this.ee;
        yza yzaVar = m0bVar.L;
        if (this.ce) {
            if (this.n0 != null) {
                Fa("");
                this.n0.P(yzaVar.x, false);
            }
            zt1 zt1Var = this.G1;
            if (zt1Var != null) {
                zt1Var.e(yzaVar.y, false);
            }
            l47 mediaDataController = m0bVar.i1.getMediaDataController();
            int classGuid = getClassGuid();
            vk9 vk9Var = yzaVar.y;
            String str = yzaVar.x;
            ArrayList arrayList = yzaVar.n;
            ArrayList arrayList2 = yzaVar.h;
            int i = yzaVar.w;
            boolean z3 = yzaVar.s;
            mediaDataController.U0 = vk9Var;
            mediaDataController.h1 = str;
            boolean[] zArr = mediaDataController.b1;
            zArr[0] = z3;
            zArr[1] = true;
            ArrayList arrayList3 = mediaDataController.d1;
            arrayList3.clear();
            arrayList3.addAll(arrayList2);
            mediaDataController.e1.clear();
            mediaDataController.e1.addAll(arrayList);
            mediaDataController.n2();
            int[] iArr = mediaDataController.a1;
            iArr[0] = i;
            iArr[1] = 0;
            mediaDataController.i1 = this.de;
            mediaDataController.getNotificationCenter().k(v18.J0, Integer.valueOf(classGuid), 0, Integer.valueOf(mediaDataController.e0()), Long.valueOf(mediaDataController.getUserConfig().e()), Integer.valueOf(mediaDataController.i1), Integer.valueOf(mediaDataController.k0()), Boolean.TRUE);
            this.ce = false;
        }
        super.onTransitionAnimationStart(z, z2);
    }
}
