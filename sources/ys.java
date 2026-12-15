// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ys extends ob6 {
    public final /* synthetic */ byte I;

    public ys(ih1 ih1Var) {
        this.I = (byte) 2;
    }

    @Override // ob6
    public final int V0(ch9 ch9Var) {
        switch (this.I) {
            case 4:
                return 5000;
            case 12:
                return bm.M(4000.0f);
            default:
                return super.V0(ch9Var);
        }
    }

    @Override // ob6, qg9
    public final boolean e() {
        switch (this.I) {
            case 7:
                return false;
            default:
                return super.e();
        }
    }

    @Override // qg9
    public final void u0(RecyclerView recyclerView, ch9 ch9Var, int i) {
        switch (this.I) {
            case 2:
                qb6 qb6Var = new qb6(recyclerView.getContext(), 0);
                qb6Var.a = i;
                v0(qb6Var);
                break;
            case 11:
                jk8 jk8Var = new jk8(recyclerView.getContext());
                jk8Var.a = i;
                v0(jk8Var);
                break;
            default:
                super.u0(recyclerView, ch9Var, i);
                break;
        }
    }

    @Override // ob6, qg9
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
