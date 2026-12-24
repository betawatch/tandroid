// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ys extends cc6 {
    public final /* synthetic */ byte I;

    public ys(fh1 fh1Var) {
        this.I = (byte) 2;
    }

    @Override // cc6
    public final int V0(zi9 zi9Var) {
        switch (this.I) {
            case 4:
                return 5000;
            case 12:
                return bm.M(4000.0f);
            default:
                return super.V0(zi9Var);
        }
    }

    @Override // cc6, ni9
    public final boolean e() {
        switch (this.I) {
            case 7:
                return false;
            default:
                return super.e();
        }
    }

    @Override // ni9
    public final void u0(RecyclerView recyclerView, zi9 zi9Var, int i) {
        switch (this.I) {
            case 2:
                ec6 ec6Var = new ec6(recyclerView.getContext(), 0);
                ec6Var.a = i;
                v0(ec6Var);
                break;
            case 11:
                bm8 bm8Var = new bm8(recyclerView.getContext());
                bm8Var.a = i;
                v0(bm8Var);
                break;
            default:
                super.u0(recyclerView, zi9Var, i);
                break;
        }
    }

    @Override // cc6, ni9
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
