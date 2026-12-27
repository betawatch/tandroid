// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class zza extends ss8 {
    public final /* synthetic */ a0b a;

    public zza(a0b a0bVar) {
        this.a = a0bVar;
    }

    @Override // ss8, ys8
    public final boolean K() {
        return true;
    }

    @Override // ss8, ys8
    public final zs8 M(hh7 hh7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        vf2 vf2Var;
        hh7 messageObject;
        c0b c0bVar = this.a.c;
        cya cyaVar = c0bVar.r;
        if (cyaVar != null) {
            int childCount = cyaVar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = c0bVar.r.getChildAt(i2);
                if (!(childAt instanceof vf2) || hh7Var == null || (messageObject = (vf2Var = (vf2) childAt).getMessageObject()) == null || messageObject.i1() != hh7Var.i1()) {
                    imageReceiver = null;
                } else {
                    ArrayList arrayList = messageObject.s0;
                    imageReceiver = (arrayList == null || i < 0 || i >= arrayList.size()) ? vf2Var.Z1(i) : vf2Var.Z1(((Integer) messageObject.s0.get(i)).intValue());
                }
                if (imageReceiver != null) {
                    int[] iArr = new int[2];
                    childAt.getLocationInWindow(iArr);
                    zs8 zs8Var = new zs8();
                    zs8Var.b = iArr[0];
                    zs8Var.c = childAt.getPaddingTop() + iArr[1];
                    zs8Var.d = c0bVar.r;
                    zs8Var.m = null;
                    zs8Var.a = imageReceiver;
                    if (z) {
                        zs8Var.e = imageReceiver.o();
                    }
                    zs8Var.h = imageReceiver.y();
                    zs8Var.j = 0;
                    zs8Var.i = 0;
                    return zs8Var;
                }
            }
        }
        return null;
    }
}
