// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
    public final ii8 M(u87 u87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        md2 md2Var;
        u87 messageObject;
        coa coaVar = this.a.c;
        zla zlaVar = coaVar.r;
        if (zlaVar != null) {
            int childCount = zlaVar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = coaVar.r.getChildAt(i2);
                if (!(childAt instanceof md2) || u87Var == null || (messageObject = (md2Var = (md2) childAt).getMessageObject()) == null || messageObject.f1() != u87Var.f1()) {
                    imageReceiver = null;
                } else {
                    ArrayList arrayList = messageObject.s0;
                    imageReceiver = (arrayList == null || i < 0 || i >= arrayList.size()) ? md2Var.V1(i) : md2Var.V1(((Integer) messageObject.s0.get(i)).intValue());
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
