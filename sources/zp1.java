// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class zp1 extends kh8 {
    public final /* synthetic */ ov1 a;

    public zp1(ov1 ov1Var) {
        this.a = ov1Var;
    }

    @Override // kh8, qh8
    public final void L(int i, sjc sjcVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            ov1 ov1Var = this.a;
            if (i < ov1Var.hb.size()) {
                ov1Var.yb((TLRPC.BotInlineResult) ov1Var.hb.get(i), z, i2, 0L);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0075 A[LOOP:0: B:10:0x0029->B:17:0x0075, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004a A[SYNTHETIC] */
    @Override // kh8, qh8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final rh8 M(a87 a87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        sr1 sr1Var;
        ImageReceiver imageReceiver;
        if (i >= 0) {
            ov1 ov1Var = this.a;
            if (i < ov1Var.hb.size() && (sr1Var = ov1Var.X1) != null && sr1Var.getListView() != null) {
                int childCount = ov1Var.X1.getListView().getChildCount();
                Object obj = ov1Var.hb.get(i);
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = ov1Var.X1.getListView().getChildAt(i2);
                    if (childAt instanceof zx2) {
                        zx2 zx2Var = (zx2) childAt;
                        if (zx2Var.getResult() == obj) {
                            imageReceiver = zx2Var.getPhotoImage();
                            if (imageReceiver == null) {
                                int[] iArr = new int[2];
                                childAt.getLocationInWindow(iArr);
                                rh8 rh8Var = new rh8();
                                rh8Var.b = iArr[0];
                                rh8Var.c = iArr[1];
                                rh8Var.d = ov1Var.X1.getListView();
                                rh8Var.a = imageReceiver;
                                rh8Var.e = imageReceiver.p();
                                rh8Var.h = imageReceiver.z();
                                return rh8Var;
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
