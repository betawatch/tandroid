// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class yl9 implements r22 {
    public final /* synthetic */ x22 a;
    public final /* synthetic */ hm9 b;

    public yl9(hm9 hm9Var, x22 x22Var) {
        this.b = hm9Var;
        this.a = x22Var;
    }

    @Override // r22
    public final void n(p1 p1Var) {
        es7.f(this.b.getCurrentAccount()).d(p1Var);
    }

    @Override // r22
    public final void t0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        x22 x22Var = this.a;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = x22Var.p1;
        hm9 hm9Var = this.b;
        if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            xn9 xn9Var = hm9Var.Q;
            kl0 kl0Var = xn9Var.j4;
            xn9Var.j4 = null;
            int i4 = 0;
            while (true) {
                if (i4 >= selectedPhotosOrder.size()) {
                    break;
                }
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
                if (obj instanceof ms6) {
                    xn9 xn9Var2 = hm9Var.Q;
                    if (kl0Var != null) {
                        xn9Var2.W1(kl0Var, (ms6) obj);
                    } else {
                        xn9Var2.h2((ms6) obj);
                    }
                } else {
                    i4++;
                }
            }
        }
        hm9Var.Q.j4 = null;
        x22Var.W(true);
    }

    @Override // r22
    public final boolean x() {
        return false;
    }

    @Override // r22
    public final boolean z0() {
        return false;
    }

    @Override // r22
    public final void R() {
    }

    @Override // r22
    public final void b0() {
    }

    @Override // r22
    public final void e0(Object obj) {
    }

    @Override // r22
    public final void p0(TLRPC.User user) {
    }

    @Override // r22
    public final void f0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
