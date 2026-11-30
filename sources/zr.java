// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class zr extends e76 {
    public final /* synthetic */ byte I;

    public zr(yf1 yf1Var) {
        this.I = (byte) 2;
    }

    @Override // e76
    public final int V0(rb9 rb9Var) {
        switch (this.I) {
            case 4:
                return 5000;
            case 12:
                return hl.M(4000.0f);
            default:
                return super.V0(rb9Var);
        }
    }

    @Override // e76, fb9
    public final boolean e() {
        switch (this.I) {
            case 7:
                return false;
            default:
                return super.e();
        }
    }

    @Override // fb9
    public final void u0(RecyclerView recyclerView, rb9 rb9Var, int i) {
        switch (this.I) {
            case 2:
                g76 g76Var = new g76(recyclerView.getContext(), 0);
                g76Var.a = i;
                v0(g76Var);
                break;
            case 11:
                ze8 ze8Var = new ze8(recyclerView.getContext());
                ze8Var.a = i;
                v0(ze8Var);
                break;
            default:
                super.u0(recyclerView, rb9Var, i);
                break;
        }
    }

    @Override // e76, fb9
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
    public /* synthetic */ zr(byte b, int i, boolean z) {
        super(i, z);
        this.I = b;
    }

    public /* synthetic */ zr(byte b) {
        this.I = b;
    }
}
