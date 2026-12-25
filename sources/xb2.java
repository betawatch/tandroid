// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class xb2 extends ipb {
    public final /* synthetic */ byte S = 2;
    public final /* synthetic */ View T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xb2(vuc vucVar) {
        super(null, false);
        this.T = vucVar;
    }

    @Override // ipb
    public final void f(long j) {
        byte b = this.S;
        View view = this.T;
        switch (b) {
            case 0:
                yb2 yb2Var = (yb2) view;
                yb2Var.L.getOrCreateStoryViewer().H(yb2Var.getContext(), j, new ye1(this, (byte) 23));
                break;
            case 1:
                ((yj9) view).b(j);
                break;
            default:
                vuc vucVar = (vuc) view;
                e R = LaunchActivity.R();
                if (R != null) {
                    R.getOrCreateStoryViewer().getClass();
                    R.getOrCreateStoryViewer().H(vucVar.getContext(), j, cpb.a((un9) vucVar.getParent()));
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xb2(yj9 yj9Var, z6c z6cVar) {
        super(z6cVar, false);
        this.T = yj9Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xb2(yb2 yb2Var) {
        super(null, true);
        this.T = yb2Var;
    }
}
