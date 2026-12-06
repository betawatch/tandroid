// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class zk3 extends UndoView {
    public final /* synthetic */ xl3 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zk3(xl3 xl3Var, Activity activity) {
        super(activity);
        this.k0 = xl3Var;
    }

    @Override // org.telegram.ui.Components.UndoView
    public final boolean a() {
        int i = 0;
        while (true) {
            wl3[] wl3VarArr = this.k0.f0;
            if (i >= wl3VarArr.length) {
                return true;
            }
            if (wl3VarArr[i].y.k()) {
                return false;
            }
            i++;
        }
    }

    @Override // org.telegram.ui.Components.UndoView
    public final void g(int i, long j) {
        if (i == 1 || i == 27) {
            xl3 xl3Var = this.k0;
            xl3Var.U4(true, true);
            if (xl3Var.T1 != null) {
                int i2 = 0;
                while (true) {
                    if (i2 >= xl3Var.T1.size()) {
                        i2 = -1;
                        break;
                    } else if (((TLRPC.Dialog) xl3Var.T1.get(i2)).id == j) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i2 >= 0) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) xl3Var.T1.remove(i2);
                    xl3Var.f0[0].d.f();
                    ul.e3(new wj7(this, i2, dialog, (byte) 18));
                } else {
                    xl3Var.U4(false, true);
                }
            }
            xl3Var.H2();
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        xl3 xl3Var = this.k0;
        UndoView[] undoViewArr = xl3Var.z0;
        if (this == undoViewArr[0]) {
            UndoView undoView = undoViewArr[1];
            if (undoView == null || undoView.getVisibility() != 0) {
                xl3Var.w1 = Math.max(0.0f, (ul.M(8.0f) + getMeasuredHeight()) - f);
                xl3Var.u5();
            }
        }
    }
}
