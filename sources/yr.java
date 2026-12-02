// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class yr extends a86 {
    public final /* synthetic */ byte I;

    public yr(kg1 kg1Var) {
        this.I = (byte) 2;
    }

    @Override // a86
    public final int V0(wc9 wc9Var) {
        switch (this.I) {
            case 4:
                return 5000;
            case 12:
                return gl.M(4000.0f);
            default:
                return super.V0(wc9Var);
        }
    }

    @Override // a86, kc9
    public final boolean e() {
        switch (this.I) {
            case 7:
                return false;
            default:
                return super.e();
        }
    }

    @Override // kc9
    public final void u0(RecyclerView recyclerView, wc9 wc9Var, int i) {
        switch (this.I) {
            case 2:
                c86 c86Var = new c86(recyclerView.getContext(), 0);
                c86Var.a = i;
                v0(c86Var);
                break;
            case 11:
                eg8 eg8Var = new eg8(recyclerView.getContext());
                eg8Var.a = i;
                v0(eg8Var);
                break;
            default:
                super.u0(recyclerView, wc9Var, i);
                break;
        }
    }

    @Override // a86, kc9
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
