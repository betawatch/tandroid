// default package

import android.view.KeyEvent;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class z42 extends tg5 {
    public final /* synthetic */ byte Q;
    public final /* synthetic */ KeyEvent.Callback R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z42(e25 e25Var) {
        super(3);
        this.Q = (byte) 2;
        this.R = e25Var;
    }

    @Override // ug6
    public final boolean X0() {
        switch (this.Q) {
            case 3:
                return ((lmb) this.R).P1 != null && on6.a0;
            default:
                return super.X0();
        }
    }

    @Override // tg5, ug6, nn9
    public final void a0(bl2 bl2Var, zn9 zn9Var) {
        switch (this.Q) {
            case 2:
                super.a0(bl2Var, zn9Var);
                e25 e25Var = (e25) this.R;
                if (e25Var.b0) {
                    e25Var.b0 = false;
                    e25Var.a();
                    break;
                }
                break;
            default:
                super.a0(bl2Var, zn9Var);
                break;
        }
    }

    @Override // ug6, nn9
    public final boolean e() {
        switch (this.Q) {
            case 1:
                return !((ChatAttachAlertPhotoLayout) this.R).k1 && super.e();
            default:
                return super.e();
        }
    }

    @Override // nn9
    public final void u0(RecyclerView recyclerView, zn9 zn9Var, int i) {
        switch (this.Q) {
            case 0:
                y42 y42Var = new y42(this, recyclerView.getContext());
                y42Var.a = i;
                v0(y42Var);
                break;
            case 1:
                i82 i82Var = new i82(this, recyclerView.getContext());
                i82Var.a = i;
                v0(i82Var);
                break;
            default:
                super.u0(recyclerView, zn9Var, i);
                break;
        }
    }

    @Override // tg5, ug6, nn9
    public final boolean x0() {
        switch (this.Q) {
            case 0:
            case 1:
                return false;
            default:
                return super.x0();
        }
    }

    @Override // ug6
    public final void y0(zn9 zn9Var, int[] iArr) {
        switch (this.Q) {
            case 1:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.R;
                boolean z = ChatAttachAlertPhotoLayout.T1;
                if (!chatAttachAlertPhotoLayout.C0()) {
                    super.y0(zn9Var, iArr);
                    break;
                } else {
                    int height = chatAttachAlertPhotoLayout.T.getHeight() / 4;
                    iArr[1] = height;
                    iArr[0] = height;
                    break;
                }
            default:
                super.y0(zn9Var, iArr);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z42(r32 r32Var, int i, byte b) {
        super(i);
        this.Q = b;
        this.R = r32Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z42(lmb lmbVar) {
        super(5);
        this.Q = (byte) 3;
        this.R = lmbVar;
    }
}
