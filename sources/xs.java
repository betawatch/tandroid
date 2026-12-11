// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class xs extends pa6 {
    public final /* synthetic */ byte I;

    public xs(fh1 fh1Var) {
        this.I = (byte) 2;
    }

    @Override // pa6
    public final int V0(wf9 wf9Var) {
        switch (this.I) {
            case 4:
                return 5000;
            case 12:
                return am.M(4000.0f);
            default:
                return super.V0(wf9Var);
        }
    }

    @Override // pa6, kf9
    public final boolean e() {
        switch (this.I) {
            case 7:
                return false;
            default:
                return super.e();
        }
    }

    @Override // kf9
    public final void u0(RecyclerView recyclerView, wf9 wf9Var, int i) {
        switch (this.I) {
            case 2:
                ra6 ra6Var = new ra6(recyclerView.getContext(), 0);
                ra6Var.a = i;
                v0(ra6Var);
                break;
            case 11:
                ej8 ej8Var = new ej8(recyclerView.getContext());
                ej8Var.a = i;
                v0(ej8Var);
                break;
            default:
                super.u0(recyclerView, wf9Var, i);
                break;
        }
    }

    @Override // pa6, kf9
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
    public /* synthetic */ xs(byte b, int i, boolean z) {
        super(i, z);
        this.I = b;
    }

    public /* synthetic */ xs(byte b) {
        this.I = b;
    }
}
