// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class v92 extends pgb {
    public final /* synthetic */ byte S = 2;
    public final /* synthetic */ View T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v92(clc clcVar) {
        super(null, false);
        this.T = clcVar;
    }

    @Override // pgb
    public final void f(long j) {
        byte b = this.S;
        View view = this.T;
        switch (b) {
            case 0:
                w92 w92Var = (w92) view;
                w92Var.I.getOrCreateStoryViewer().H(w92Var.getContext(), j, new ff1(this, (byte) 20));
                break;
            case 1:
                ((gc9) view).b(j);
                break;
            default:
                clc clcVar = (clc) view;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Q.getOrCreateStoryViewer().getClass();
                    Q.getOrCreateStoryViewer().H(clcVar.getContext(), j, kgb.a((eg9) clcVar.getParent()));
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v92(gc9 gc9Var, ayb aybVar) {
        super(aybVar, false);
        this.T = gc9Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v92(w92 w92Var) {
        super(null, true);
        this.T = w92Var;
    }
}
