// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class yt extends vh6 {
    public final /* synthetic */ byte I;

    public yt(ti1 ti1Var) {
        this.I = (byte) 2;
    }

    @Override // vh6
    public final int V0(no9 no9Var) {
        switch (this.I) {
            case 4:
                return 5000;
            case 12:
                return an.M(4000.0f);
            default:
                return super.V0(no9Var);
        }
    }

    @Override // vh6, bo9
    public final boolean e() {
        switch (this.I) {
            case 7:
                return false;
            default:
                return super.e();
        }
    }

    @Override // bo9
    public final void u0(RecyclerView recyclerView, no9 no9Var, int i) {
        switch (this.I) {
            case 2:
                xh6 xh6Var = new xh6(recyclerView.getContext(), 0);
                xh6Var.a = i;
                v0(xh6Var);
                break;
            case 11:
                kr8 kr8Var = new kr8(recyclerView.getContext());
                kr8Var.a = i;
                v0(kr8Var);
                break;
            default:
                super.u0(recyclerView, no9Var, i);
                break;
        }
    }

    @Override // vh6, bo9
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
    public /* synthetic */ yt(byte b, int i, boolean z) {
        super(i, z);
        this.I = b;
    }

    public /* synthetic */ yt(byte b) {
        this.I = b;
    }
}
