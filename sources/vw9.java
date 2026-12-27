// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class vw9 implements m42 {
    public final /* synthetic */ s42 a;
    public final /* synthetic */ fx9 b;

    public vw9(fx9 fx9Var, s42 s42Var) {
        this.b = fx9Var;
        this.a = s42Var;
    }

    @Override // m42
    public final boolean I() {
        return false;
    }

    @Override // m42
    public final void I0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        s42 s42Var = this.a;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = s42Var.s1;
        fx9 fx9Var = this.b;
        if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            uy9 uy9Var = fx9Var.T;
            jn0 jn0Var = uy9Var.m4;
            uy9Var.m4 = null;
            int i4 = 0;
            while (true) {
                if (i4 >= selectedPhotosOrder.size()) {
                    break;
                }
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
                if (obj instanceof f17) {
                    uy9 uy9Var2 = fx9Var.T;
                    if (jn0Var != null) {
                        uy9Var2.Y1(jn0Var, (f17) obj);
                    } else {
                        uy9Var2.j2((f17) obj);
                    }
                } else {
                    i4++;
                }
            }
        }
        fx9Var.T.m4 = null;
        s42Var.V(true);
    }

    @Override // m42
    public final boolean J0() {
        return false;
    }

    @Override // m42
    public final void s(o1 o1Var) {
        q28.f(this.b.getCurrentAccount()).d(o1Var);
    }

    @Override // m42
    public final void N() {
    }

    @Override // m42
    public final void l0() {
    }

    @Override // m42
    public final void D0(TLRPC.User user) {
    }

    @Override // m42
    public final void y0(Object obj) {
    }

    @Override // m42
    public final void z0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
