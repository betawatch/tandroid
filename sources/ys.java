// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ys extends lb6 {
    public final /* synthetic */ byte I;

    public ys(ih1 ih1Var) {
        this.I = (byte) 2;
    }

    @Override // lb6
    public final int V0(yg9 yg9Var) {
        switch (this.I) {
            case 4:
                return 5000;
            case 12:
                return bm.M(4000.0f);
            default:
                return super.V0(yg9Var);
        }
    }

    @Override // lb6, mg9
    public final boolean e() {
        switch (this.I) {
            case 7:
                return false;
            default:
                return super.e();
        }
    }

    @Override // mg9
    public final void u0(RecyclerView recyclerView, yg9 yg9Var, int i) {
        switch (this.I) {
            case 2:
                nb6 nb6Var = new nb6(recyclerView.getContext(), 0);
                nb6Var.a = i;
                v0(nb6Var);
                break;
            case 11:
                fk8 fk8Var = new fk8(recyclerView.getContext());
                fk8Var.a = i;
                v0(fk8Var);
                break;
            default:
                super.u0(recyclerView, yg9Var, i);
                break;
        }
    }

    @Override // lb6, mg9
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
