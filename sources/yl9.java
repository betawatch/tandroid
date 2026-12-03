// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class yl9 implements q22 {
    public final /* synthetic */ w22 a;
    public final /* synthetic */ hm9 b;

    public yl9(hm9 hm9Var, w22 w22Var) {
        this.b = hm9Var;
        this.a = w22Var;
    }

    @Override // q22
    public final void n(p1 p1Var) {
        es7.f(this.b.getCurrentAccount()).d(p1Var);
    }

    @Override // q22
    public final void t0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        w22 w22Var = this.a;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = w22Var.p1;
        hm9 hm9Var = this.b;
        if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            yn9 yn9Var = hm9Var.Q;
            jl0 jl0Var = yn9Var.j4;
            yn9Var.j4 = null;
            int i4 = 0;
            while (true) {
                if (i4 >= selectedPhotosOrder.size()) {
                    break;
                }
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
                if (obj instanceof ls6) {
                    yn9 yn9Var2 = hm9Var.Q;
                    if (jl0Var != null) {
                        yn9Var2.W1(jl0Var, (ls6) obj);
                    } else {
                        yn9Var2.h2((ls6) obj);
                    }
                } else {
                    i4++;
                }
            }
        }
        hm9Var.Q.j4 = null;
        w22Var.W(true);
    }

    @Override // q22
    public final boolean x() {
        return false;
    }

    @Override // q22
    public final boolean z0() {
        return false;
    }

    @Override // q22
    public final void R() {
    }

    @Override // q22
    public final void b0() {
    }

    @Override // q22
    public final void e0(Object obj) {
    }

    @Override // q22
    public final void p0(TLRPC.User user) {
    }

    @Override // q22
    public final void f0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
