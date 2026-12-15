// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class v92 extends lgb {
    public final /* synthetic */ byte S = 1;
    public final /* synthetic */ View T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v92(tkc tkcVar) {
        super(null, false);
        this.T = tkcVar;
    }

    @Override // lgb
    public final void f(long j) {
        byte b = this.S;
        View view = this.T;
        switch (b) {
            case 0:
                w92 w92Var = (w92) view;
                w92Var.I.getOrCreateStoryViewer().H(w92Var.getContext(), j, new ff1(this, (byte) 20));
                break;
            case 1:
                ((cc9) view).b(j);
                break;
            default:
                tkc tkcVar = (tkc) view;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Q.getOrCreateStoryViewer().getClass();
                    Q.getOrCreateStoryViewer().H(tkcVar.getContext(), j, ggb.a((ag9) tkcVar.getParent()));
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v92(cc9 cc9Var, rxb rxbVar) {
        super(rxbVar, false);
        this.T = cc9Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v92(w92 w92Var) {
        super(null, true);
        this.T = w92Var;
    }
}
