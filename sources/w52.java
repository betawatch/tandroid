// default package

import android.view.KeyEvent;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class w52 extends ai5 {
    public final /* synthetic */ byte Q;
    public final /* synthetic */ KeyEvent.Callback R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w52(i35 i35Var) {
        super(3);
        this.Q = (byte) 2;
        this.R = i35Var;
    }

    @Override // di6
    public final boolean X0() {
        switch (this.Q) {
            case 3:
                return ((iob) this.R).P1 != null && xo6.a0;
            default:
                return super.X0();
        }
    }

    @Override // ai5, di6, gp9
    public final void a0(em2 em2Var, sp9 sp9Var) {
        switch (this.Q) {
            case 2:
                super.a0(em2Var, sp9Var);
                i35 i35Var = (i35) this.R;
                if (i35Var.b0) {
                    i35Var.b0 = false;
                    i35Var.a();
                    break;
                }
                break;
            default:
                super.a0(em2Var, sp9Var);
                break;
        }
    }

    @Override // di6, gp9
    public final boolean e() {
        switch (this.Q) {
            case 1:
                return !((ChatAttachAlertPhotoLayout) this.R).k1 && super.e();
            default:
                return super.e();
        }
    }

    @Override // gp9
    public final void u0(RecyclerView recyclerView, sp9 sp9Var, int i) {
        switch (this.Q) {
            case 0:
                v52 v52Var = new v52(this, recyclerView.getContext());
                v52Var.a = i;
                v0(v52Var);
                break;
            case 1:
                f92 f92Var = new f92(this, recyclerView.getContext());
                f92Var.a = i;
                v0(f92Var);
                break;
            default:
                super.u0(recyclerView, sp9Var, i);
                break;
        }
    }

    @Override // ai5, di6, gp9
    public final boolean x0() {
        switch (this.Q) {
            case 0:
            case 1:
                return false;
            default:
                return super.x0();
        }
    }

    @Override // di6
    public final void y0(sp9 sp9Var, int[] iArr) {
        switch (this.Q) {
            case 1:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.R;
                boolean z = ChatAttachAlertPhotoLayout.T1;
                if (!chatAttachAlertPhotoLayout.C0()) {
                    super.y0(sp9Var, iArr);
                    break;
                } else {
                    int height = chatAttachAlertPhotoLayout.T.getHeight() / 4;
                    iArr[1] = height;
                    iArr[0] = height;
                    break;
                }
            default:
                super.y0(sp9Var, iArr);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w52(o42 o42Var, int i, byte b) {
        super(i);
        this.Q = b;
        this.R = o42Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w52(iob iobVar) {
        super(5);
        this.Q = (byte) 3;
        this.R = iobVar;
    }
}
