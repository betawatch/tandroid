// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class yr extends b86 {
    public final /* synthetic */ byte I;

    public yr(kg1 kg1Var) {
        this.I = (byte) 2;
    }

    @Override // b86
    public final int V0(vc9 vc9Var) {
        switch (this.I) {
            case 4:
                return 5000;
            case 12:
                return gl.M(4000.0f);
            default:
                return super.V0(vc9Var);
        }
    }

    @Override // b86, jc9
    public final boolean e() {
        switch (this.I) {
            case 7:
                return false;
            default:
                return super.e();
        }
    }

    @Override // jc9
    public final void u0(RecyclerView recyclerView, vc9 vc9Var, int i) {
        switch (this.I) {
            case 2:
                d86 d86Var = new d86(recyclerView.getContext(), 0);
                d86Var.a = i;
                v0(d86Var);
                break;
            case 11:
                dg8 dg8Var = new dg8(recyclerView.getContext());
                dg8Var.a = i;
                v0(dg8Var);
                break;
            default:
                super.u0(recyclerView, vc9Var, i);
                break;
        }
    }

    @Override // b86, jc9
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
    public /* synthetic */ yr(byte b, int i, boolean z) {
        super(i, z);
        this.I = b;
    }

    public /* synthetic */ yr(byte b) {
        this.I = b;
    }
}
