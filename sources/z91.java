// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class z91 extends FragmentContextView {
    public final /* synthetic */ byte X0 = 0;
    public final /* synthetic */ e Y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z91(r5c r5cVar, Context context, r5c r5cVar2) {
        super(context, r5cVar2, null, false, null);
        this.Y0 = r5cVar;
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        byte b = this.X0;
        e eVar = this.Y0;
        switch (b) {
            case 0:
                ja1 ja1Var = (ja1) eVar;
                ja1Var.I.j(ja1Var.J, i == 0, true);
                break;
            default:
                r5c r5cVar = (r5c) eVar;
                r5cVar.V0.j(r5cVar.G0, i == 0, true);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z91(ja1 ja1Var, Context context, ja1 ja1Var2, x91 x91Var, stb stbVar) {
        super(context, ja1Var2, x91Var, false, stbVar);
        this.Y0 = ja1Var;
    }
}
