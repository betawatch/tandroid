// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ya2 extends job {
    public final /* synthetic */ byte S = 1;
    public final /* synthetic */ View T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ya2(wtc wtcVar) {
        super(null, false);
        this.T = wtcVar;
    }

    @Override // job
    public final void f(long j) {
        byte b = this.S;
        View view = this.T;
        switch (b) {
            case 0:
                za2 za2Var = (za2) view;
                za2Var.L.getOrCreateStoryViewer().H(za2Var.getContext(), j, new wf1(this, (byte) 20));
                break;
            case 1:
                ((ej9) view).b(j);
                break;
            default:
                wtc wtcVar = (wtc) view;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Q.getOrCreateStoryViewer().getClass();
                    Q.getOrCreateStoryViewer().H(wtcVar.getContext(), j, dob.a((bn9) wtcVar.getParent()));
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ya2(ej9 ej9Var, f6c f6cVar) {
        super(f6cVar, false);
        this.T = ej9Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ya2(za2 za2Var) {
        super(null, true);
        this.T = za2Var;
    }
}
