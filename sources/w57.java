// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class w57 extends bi8 {
    public final /* synthetic */ a67 a;

    public w57(a67 a67Var) {
        this.a = a67Var;
    }

    @Override // bi8, hi8
    public final void L(int i, pkc pkcVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            a67 a67Var = this.a;
            if (i < a67Var.R.size()) {
                a67Var.y.y((TLRPC.BotInlineResult) a67Var.R.get(i), z, i2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0065 A[LOOP:0: B:6:0x001d->B:13:0x0065, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003c A[SYNTHETIC] */
    @Override // bi8, hi8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ii8 M(u87 u87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        if (i >= 0) {
            a67 a67Var = this.a;
            if (i < a67Var.R.size()) {
                int childCount = a67Var.getListView().getChildCount();
                Object obj = a67Var.R.get(i);
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = a67Var.getListView().getChildAt(i2);
                    if (childAt instanceof ty2) {
                        ty2 ty2Var = (ty2) childAt;
                        if (ty2Var.getResult() == obj) {
                            imageReceiver = ty2Var.getPhotoImage();
                            if (imageReceiver == null) {
                                int[] iArr = new int[2];
                                childAt.getLocationInWindow(iArr);
                                ii8 ii8Var = new ii8();
                                ii8Var.b = iArr[0];
                                ii8Var.c = iArr[1];
                                ii8Var.d = a67Var.getListView();
                                ii8Var.a = imageReceiver;
                                ii8Var.e = imageReceiver.p();
                                ii8Var.h = imageReceiver.z();
                                return ii8Var;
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
