// default package

import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class y37 extends j47 {
    public final /* synthetic */ byte E = 1;
    public final /* synthetic */ Object F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y37(cv0 cv0Var, cv0 cv0Var2, FrameLayout frameLayout, long j) {
        super(cv0Var2, frameLayout, j, true);
        this.F = cv0Var;
    }

    @Override // j47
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
                    aVar = ((e) ((cv0) obj)).actionBar;
                    aVar.setSearchFieldText("");
                    break;
                }
            default:
                b02 b02Var = (b02) obj;
                z7b z7bVar = b02Var.M1;
                if (!this.e.isEmpty()) {
                    if (!z2) {
                        super.f(str, z, z2);
                        break;
                    } else {
                        b02Var.r1.L.setText("");
                        break;
                    }
                } else if (z7bVar.getVisibility() != 4) {
                    z7bVar.setVisibility(4);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y37(b02 b02Var, e eVar, px0 px0Var, long j) {
        super(eVar, px0Var, j, false);
        this.F = b02Var;
    }
}
