// default package

import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class z67 extends k77 {
    public final /* synthetic */ byte E = 0;
    public final /* synthetic */ Object F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z67(hw0 hw0Var, hw0 hw0Var2, FrameLayout frameLayout, long j) {
        super(hw0Var2, frameLayout, j, true);
        this.F = hw0Var;
    }

    @Override // k77
    public final void f(String str, boolean z, boolean z2) {
        a aVar;
        byte b = this.E;
        Object obj = this.F;
        switch (b) {
            case 0:
                if (!z2) {
                    super.f(str, z, z2);
                    break;
                } else {
                    aVar = ((e) ((hw0) obj)).actionBar;
                    aVar.setSearchFieldText("");
                    break;
                }
            default:
                r02 r02Var = (r02) obj;
                zab zabVar = r02Var.P1;
                if (!this.e.isEmpty()) {
                    if (!z2) {
                        super.f(str, z, z2);
                        break;
                    } else {
                        r02Var.u1.O.setText("");
                        break;
                    }
                } else if (zabVar.getVisibility() != 4) {
                    zabVar.setVisibility(4);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z67(r02 r02Var, e eVar, uy0 uy0Var, long j) {
        super(eVar, uy0Var, j, false);
        this.F = r02Var;
    }
}
