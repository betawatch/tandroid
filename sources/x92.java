// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class x92 extends efb {
    public final /* synthetic */ byte S = 1;
    public final /* synthetic */ View T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x92(kjc kjcVar) {
        super(null, false);
        this.T = kjcVar;
    }

    @Override // efb
    public final void f(long j) {
        byte b = this.S;
        View view = this.T;
        switch (b) {
            case 0:
                y92 y92Var = (y92) view;
                y92Var.I.getOrCreateStoryViewer().H(y92Var.getContext(), j, new cf1(this, (byte) 21));
                break;
            case 1:
                ((kb9) view).b(j);
                break;
            default:
                kjc kjcVar = (kjc) view;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Q.getOrCreateStoryViewer().getClass();
                    Q.getOrCreateStoryViewer().H(kjcVar.getContext(), j, zeb.a((hf9) kjcVar.getParent()));
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x92(kb9 kb9Var, iwb iwbVar) {
        super(iwbVar, false);
        this.T = kb9Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x92(y92 y92Var) {
        super(null, true);
        this.T = y92Var;
    }
}
