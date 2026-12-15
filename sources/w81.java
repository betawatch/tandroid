// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class w81 extends sl8 {
    public eg9 a;
    public final /* synthetic */ j91 b;

    public w81(j91 j91Var) {
        this.b = j91Var;
    }

    @Override // sl8, yl8
    public final zl8 M(bb7 bb7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        usa usaVar;
        eg9 listView = this.b.getListView();
        int i2 = 0;
        while (true) {
            if (i2 >= listView.getChildCount()) {
                usaVar = null;
                break;
            }
            View childAt = listView.getChildAt(i2);
            if (RecyclerView.T(childAt) == i && (childAt instanceof usa)) {
                usaVar = (usa) childAt;
                break;
            }
            i2++;
        }
        if (usaVar == null) {
            return null;
        }
        int[] iArr = new int[2];
        usaVar.getLocationInWindow(iArr);
        zl8 zl8Var = new zl8();
        zl8Var.b = iArr[0];
        zl8Var.c = iArr[1];
        zl8Var.d = this.a;
        ImageReceiver imageReceiver = usaVar.c;
        zl8Var.a = imageReceiver;
        zl8Var.e = imageReceiver.p();
        zl8Var.k = usaVar.getScaleX();
        return zl8Var;
    }
}
