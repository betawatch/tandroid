// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class y0b extends st8 {
    public final /* synthetic */ z0b a;

    public y0b(z0b z0bVar) {
        this.a = z0bVar;
    }

    @Override // st8, yt8
    public final boolean K() {
        return true;
    }

    @Override // st8, yt8
    public final zt8 M(vh7 vh7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        wf2 wf2Var;
        vh7 messageObject;
        b1b b1bVar = this.a.c;
        bza bzaVar = b1bVar.r;
        if (bzaVar != null) {
            int childCount = bzaVar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = b1bVar.r.getChildAt(i2);
                if (!(childAt instanceof wf2) || vh7Var == null || (messageObject = (wf2Var = (wf2) childAt).getMessageObject()) == null || messageObject.i1() != vh7Var.i1()) {
                    imageReceiver = null;
                } else {
                    ArrayList arrayList = messageObject.s0;
                    imageReceiver = (arrayList == null || i < 0 || i >= arrayList.size()) ? wf2Var.Z1(i) : wf2Var.Z1(((Integer) messageObject.s0.get(i)).intValue());
                }
                if (imageReceiver != null) {
                    int[] iArr = new int[2];
                    childAt.getLocationInWindow(iArr);
                    zt8 zt8Var = new zt8();
                    zt8Var.b = iArr[0];
                    zt8Var.c = childAt.getPaddingTop() + iArr[1];
                    zt8Var.d = b1bVar.r;
                    zt8Var.m = null;
                    zt8Var.a = imageReceiver;
                    if (z) {
                        zt8Var.e = imageReceiver.o();
                    }
                    zt8Var.h = imageReceiver.y();
                    zt8Var.j = 0;
                    zt8Var.i = 0;
                    return zt8Var;
                }
            }
        }
        return null;
    }
}
