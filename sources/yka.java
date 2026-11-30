// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class yka extends ye8 {
    public final /* synthetic */ zka a;

    public yka(zka zkaVar) {
        this.a = zkaVar;
    }

    @Override // ye8, ef8
    public final boolean K() {
        return true;
    }

    @Override // ye8, ef8
    public final ff8 M(y57 y57Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        ec2 ec2Var;
        y57 messageObject;
        bla blaVar = this.a.c;
        xia xiaVar = blaVar.r;
        if (xiaVar != null) {
            int childCount = xiaVar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = blaVar.r.getChildAt(i2);
                if (!(childAt instanceof ec2) || y57Var == null || (messageObject = (ec2Var = (ec2) childAt).getMessageObject()) == null || messageObject.e1() != y57Var.e1()) {
                    imageReceiver = null;
                } else {
                    ArrayList arrayList = messageObject.s0;
                    imageReceiver = (arrayList == null || i < 0 || i >= arrayList.size()) ? ec2Var.V1(i) : ec2Var.V1(((Integer) messageObject.s0.get(i)).intValue());
                }
                if (imageReceiver != null) {
                    int[] iArr = new int[2];
                    childAt.getLocationInWindow(iArr);
                    ff8 ff8Var = new ff8();
                    ff8Var.b = iArr[0];
                    ff8Var.c = childAt.getPaddingTop() + iArr[1];
                    ff8Var.d = blaVar.r;
                    ff8Var.m = null;
                    ff8Var.a = imageReceiver;
                    if (z) {
                        ff8Var.e = imageReceiver.p();
                    }
                    ff8Var.h = imageReceiver.z();
                    ff8Var.j = 0;
                    ff8Var.i = 0;
                    return ff8Var;
                }
            }
        }
        return null;
    }
}
