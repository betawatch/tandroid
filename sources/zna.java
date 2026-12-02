// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class zna extends bi8 {
    public final /* synthetic */ aoa a;

    public zna(aoa aoaVar) {
        this.a = aoaVar;
    }

    @Override // bi8, hi8
    public final boolean K() {
        return true;
    }

    @Override // bi8, hi8
    public final ii8 M(t87 t87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        ld2 ld2Var;
        t87 messageObject;
        coa coaVar = this.a.c;
        yla ylaVar = coaVar.r;
        if (ylaVar != null) {
            int childCount = ylaVar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = coaVar.r.getChildAt(i2);
                if (!(childAt instanceof ld2) || t87Var == null || (messageObject = (ld2Var = (ld2) childAt).getMessageObject()) == null || messageObject.e1() != t87Var.e1()) {
                    imageReceiver = null;
                } else {
                    ArrayList arrayList = messageObject.s0;
                    imageReceiver = (arrayList == null || i < 0 || i >= arrayList.size()) ? ld2Var.V1(i) : ld2Var.V1(((Integer) messageObject.s0.get(i)).intValue());
                }
                if (imageReceiver != null) {
                    int[] iArr = new int[2];
                    childAt.getLocationInWindow(iArr);
                    ii8 ii8Var = new ii8();
                    ii8Var.b = iArr[0];
                    ii8Var.c = childAt.getPaddingTop() + iArr[1];
                    ii8Var.d = coaVar.r;
                    ii8Var.m = null;
                    ii8Var.a = imageReceiver;
                    if (z) {
                        ii8Var.e = imageReceiver.p();
                    }
                    ii8Var.h = imageReceiver.z();
                    ii8Var.j = 0;
                    ii8Var.i = 0;
                    return ii8Var;
                }
            }
        }
        return null;
    }
}
