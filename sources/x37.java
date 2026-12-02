// default package

import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class x37 extends i47 {
    public final /* synthetic */ byte E = 1;
    public final /* synthetic */ Object F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x37(cv0 cv0Var, cv0 cv0Var2, FrameLayout frameLayout, long j) {
        super(cv0Var2, frameLayout, j, true);
        this.F = cv0Var;
    }

    @Override // i47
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
                a8b a8bVar = b02Var.M1;
                if (!this.e.isEmpty()) {
                    if (!z2) {
                        super.f(str, z, z2);
                        break;
                    } else {
                        b02Var.r1.L.setText("");
                        break;
                    }
                } else if (a8bVar.getVisibility() != 4) {
                    a8bVar.setVisibility(4);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x37(b02 b02Var, e eVar, px0 px0Var, long j) {
        super(eVar, px0Var, j, false);
        this.F = b02Var;
    }
}
