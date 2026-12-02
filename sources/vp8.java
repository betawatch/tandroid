// default package

import android.text.style.ClickableSpan;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vp8 implements s96 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zy0 b;

    public /* synthetic */ vp8(zy0 zy0Var, byte b) {
        this.a = b;
        this.b = zy0Var;
    }

    @Override // s96
    public final void a(ClickableSpan clickableSpan) {
        byte b = this.a;
        zy0 zy0Var = this.b;
        switch (b) {
            case 0:
                bq8 bq8Var = (bq8) zy0Var;
                ArrayList arrayList = new ArrayList();
                arrayList.add(bq8Var.t2);
                cv0 cv0Var = new cv0(bq8Var, (byte) 10);
                e eVar = bq8Var.k2;
                if (eVar != null) {
                    cv0Var.setParentFragment(eVar);
                }
                new yp8(bq8Var, cv0Var, bq8Var.getContext(), bq8Var.H0, arrayList).show();
                break;
            default:
                g9c g9cVar = (g9c) zy0Var;
                if (clickableSpan != null) {
                    clickableSpan.onClick(g9cVar.b);
                    break;
                }
                break;
        }
    }
}
