// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class v57 extends bi8 {
    public final /* synthetic */ z57 a;

    public v57(z57 z57Var) {
        this.a = z57Var;
    }

    @Override // bi8, hi8
    public final void L(int i, pkc pkcVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            z57 z57Var = this.a;
            if (i < z57Var.R.size()) {
                z57Var.y.y((TLRPC.BotInlineResult) z57Var.R.get(i), z, i2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0065 A[LOOP:0: B:6:0x001d->B:13:0x0065, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003c A[SYNTHETIC] */
    @Override // bi8, hi8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ii8 M(t87 t87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        if (i >= 0) {
            z57 z57Var = this.a;
            if (i < z57Var.R.size()) {
                int childCount = z57Var.getListView().getChildCount();
                Object obj = z57Var.R.get(i);
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = z57Var.getListView().getChildAt(i2);
                    if (childAt instanceof sy2) {
                        sy2 sy2Var = (sy2) childAt;
                        if (sy2Var.getResult() == obj) {
                            imageReceiver = sy2Var.getPhotoImage();
                            if (imageReceiver == null) {
                                int[] iArr = new int[2];
                                childAt.getLocationInWindow(iArr);
                                ii8 ii8Var = new ii8();
                                ii8Var.b = iArr[0];
                                ii8Var.c = iArr[1];
                                ii8Var.d = z57Var.getListView();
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
