// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ys extends nb6 {
    public final /* synthetic */ byte I;

    public ys(ih1 ih1Var) {
        this.I = (byte) 2;
    }

    @Override // nb6
    public final int V0(bh9 bh9Var) {
        switch (this.I) {
            case 4:
                return 5000;
            case 12:
                return bm.M(4000.0f);
            default:
                return super.V0(bh9Var);
        }
    }

    @Override // nb6, pg9
    public final boolean e() {
        switch (this.I) {
            case 7:
                return false;
            default:
                return super.e();
        }
    }

    @Override // pg9
    public final void u0(RecyclerView recyclerView, bh9 bh9Var, int i) {
        switch (this.I) {
            case 2:
                pb6 pb6Var = new pb6(recyclerView.getContext(), 0);
                pb6Var.a = i;
                v0(pb6Var);
                break;
            case 11:
                ik8 ik8Var = new ik8(recyclerView.getContext());
                ik8Var.a = i;
                v0(ik8Var);
                break;
            default:
                super.u0(recyclerView, bh9Var, i);
                break;
        }
    }

    @Override // nb6, pg9
    public final boolean x0() {
        switch (this.I) {
            case 0:
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 13:
            case 14:
            case 17:
            case 18:
            case 19:
            case 20:
                return false;
            case 1:
            case 4:
            case 7:
            case 11:
            case 12:
            default:
                return super.x0();
            case 2:
            case 15:
            case 16:
                return true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ys(byte b, int i, boolean z) {
        super(i, z);
        this.I = b;
    }

    public /* synthetic */ ys(byte b) {
        this.I = b;
    }
}
