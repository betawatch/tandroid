// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class y91 extends FragmentContextView {
    public final /* synthetic */ byte X0 = 0;
    public final /* synthetic */ e Y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y91(r5c r5cVar, Context context, r5c r5cVar2) {
        super(context, r5cVar2, null, false, null);
        this.Y0 = r5cVar;
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        byte b = this.X0;
        e eVar = this.Y0;
        switch (b) {
            case 0:
                ia1 ia1Var = (ia1) eVar;
                ia1Var.I.j(ia1Var.J, i == 0, true);
                break;
            default:
                r5c r5cVar = (r5c) eVar;
                r5cVar.V0.j(r5cVar.G0, i == 0, true);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y91(ia1 ia1Var, Context context, ia1 ia1Var2, w91 w91Var, stb stbVar) {
        super(context, ia1Var2, w91Var, false, stbVar);
        this.Y0 = ia1Var;
    }
}
