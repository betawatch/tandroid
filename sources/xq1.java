// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class xq1 extends xk8 {
    public final /* synthetic */ kw1 a;

    public xq1(kw1 kw1Var) {
        this.a = kw1Var;
    }

    @Override // xk8, dl8
    public final void L(int i, gnc gncVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            kw1 kw1Var = this.a;
            if (i < kw1Var.hb.size()) {
                kw1Var.zb((TLRPC.BotInlineResult) kw1Var.hb.get(i), z, i2, 0L);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0075 A[LOOP:0: B:10:0x0029->B:17:0x0075, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004a A[SYNTHETIC] */
    @Override // xk8, dl8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final el8 M(pa7 pa7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        qs1 qs1Var;
        ImageReceiver imageReceiver;
        if (i >= 0) {
            kw1 kw1Var = this.a;
            if (i < kw1Var.hb.size() && (qs1Var = kw1Var.X1) != null && qs1Var.getListView() != null) {
                int childCount = kw1Var.X1.getListView().getChildCount();
                Object obj = kw1Var.hb.get(i);
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = kw1Var.X1.getListView().getChildAt(i2);
                    if (childAt instanceof cz2) {
                        cz2 cz2Var = (cz2) childAt;
                        if (cz2Var.getResult() == obj) {
                            imageReceiver = cz2Var.getPhotoImage();
                            if (imageReceiver == null) {
                                int[] iArr = new int[2];
                                childAt.getLocationInWindow(iArr);
                                el8 el8Var = new el8();
                                el8Var.b = iArr[0];
                                el8Var.c = iArr[1];
                                el8Var.d = kw1Var.X1.getListView();
                                el8Var.a = imageReceiver;
                                el8Var.e = imageReceiver.p();
                                el8Var.h = imageReceiver.z();
                                return el8Var;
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
