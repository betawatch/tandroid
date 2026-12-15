// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class z77 extends ol8 {
    public final /* synthetic */ d87 a;

    public z77(d87 d87Var) {
        this.a = d87Var;
    }

    @Override // ol8, ul8
    public final void L(int i, qoc qocVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            d87 d87Var = this.a;
            if (i < d87Var.R.size()) {
                d87Var.y.f((TLRPC.BotInlineResult) d87Var.R.get(i), z, i2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0065 A[LOOP:0: B:6:0x001d->B:13:0x0065, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003c A[SYNTHETIC] */
    @Override // ol8, ul8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final vl8 M(xa7 xa7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        if (i >= 0) {
            d87 d87Var = this.a;
            if (i < d87Var.R.size()) {
                int childCount = d87Var.getListView().getChildCount();
                Object obj = d87Var.R.get(i);
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = d87Var.getListView().getChildAt(i2);
                    if (childAt instanceof mz2) {
                        mz2 mz2Var = (mz2) childAt;
                        if (mz2Var.getResult() == obj) {
                            imageReceiver = mz2Var.getPhotoImage();
                            if (imageReceiver == null) {
                                int[] iArr = new int[2];
                                childAt.getLocationInWindow(iArr);
                                vl8 vl8Var = new vl8();
                                vl8Var.b = iArr[0];
                                vl8Var.c = iArr[1];
                                vl8Var.d = d87Var.getListView();
                                vl8Var.a = imageReceiver;
                                vl8Var.e = imageReceiver.p();
                                vl8Var.h = imageReceiver.z();
                                return vl8Var;
                            }
                        }
                    }
                    imageReceiver = null;
                    if (imageReceiver == null) {
                    }
                }
            }
        }
        return null;
    }
}
