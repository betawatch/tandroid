// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class y72 implements q12 {
    public final /* synthetic */ s12 a;
    public final /* synthetic */ b82 b;

    public y72(b82 b82Var, s12 s12Var) {
        this.b = b82Var;
        this.a = s12Var;
    }

    @Override // q12
    public final boolean E0() {
        return false;
    }

    @Override // q12
    public final void O0(vq0 vq0Var) {
        ep7.f(this.b.n).d(vq0Var);
    }

    @Override // q12
    public final boolean o() {
        return false;
    }

    @Override // q12
    public final void z0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        xk9 xk9Var = this.b.r;
        s12 s12Var = this.a;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = s12Var.d2;
        if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            mk0 mk0Var = xk9Var.j4;
            xk9Var.j4 = null;
            int i4 = 0;
            while (true) {
                if (i4 >= selectedPhotosOrder.size()) {
                    break;
                }
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
                if (!(obj instanceof rp6)) {
                    i4++;
                } else if (mk0Var != null) {
                    xk9Var.S1(mk0Var, (rp6) obj);
                } else {
                    xk9Var.d2((rp6) obj);
                }
            }
        }
        xk9Var.j4 = null;
        s12Var.a(true);
    }

    @Override // q12
    public final void R() {
    }

    @Override // q12
    public final void V() {
    }

    @Override // q12
    public final void e0(Object obj) {
    }

    @Override // q12
    public final void i0(TLRPC.User user) {
    }

    @Override // q12
    public final void f0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
