// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class v92 extends zeb {
    public final /* synthetic */ byte S = 2;
    public final /* synthetic */ View T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v92(ajc ajcVar) {
        super(null, false);
        this.T = ajcVar;
    }

    @Override // zeb
    public final void f(long j) {
        byte b = this.S;
        View view = this.T;
        switch (b) {
            case 0:
                w92 w92Var = (w92) view;
                w92Var.I.getOrCreateStoryViewer().H(w92Var.getContext(), j, new bf1(this, (byte) 21));
                break;
            case 1:
                ((bb9) view).b(j);
                break;
            default:
                ajc ajcVar = (ajc) view;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Q.getOrCreateStoryViewer().getClass();
                    Q.getOrCreateStoryViewer().H(ajcVar.getContext(), j, ueb.a((ye9) ajcVar.getParent()));
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v92(bb9 bb9Var, ewb ewbVar) {
        super(ewbVar, false);
        this.T = bb9Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v92(w92 w92Var) {
        super(null, true);
        this.T = w92Var;
    }
}
