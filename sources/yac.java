// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class yac extends qa9 {
    public final Context c;
    public final /* synthetic */ TwoStepVerificationActivity d;

    public yac(TwoStepVerificationActivity twoStepVerificationActivity, Context context) {
        this.d = twoStepVerificationActivity;
        this.c = context;
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        return ub9Var.f == 0;
    }

    @Override // xa9
    public final int b() {
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        if (twoStepVerificationActivity.H || twoStepVerificationActivity.J == null) {
            return 0;
        }
        return twoStepVerificationActivity.U;
    }

    @Override // xa9
    public final int d(int i) {
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        return (i == twoStepVerificationActivity.Q || i == twoStepVerificationActivity.T) ? 1 : 0;
    }

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
        int i2;
        int i3;
        int i4 = ub9Var.f;
        View view = ub9Var.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        if (i4 != 0) {
            if (i4 == 1) {
                fpb fpbVar = (fpb) view;
                if (i == twoStepVerificationActivity.Q) {
                    fpbVar.setText(xd6.M0(2131745268, null));
                    return;
                } else {
                    if (i == twoStepVerificationActivity.T) {
                        fpbVar.setText(xd6.M0(2131751099, null));
                        return;
                    }
                    return;
                }
            }
            return;
        }
        oqb oqbVar = (oqb) view;
        int i5 = xrb.G6;
        oqbVar.setTag(Integer.valueOf(i5));
        vsb.X(oqbVar.getTextView(), i5, null);
        i2 = twoStepVerificationActivity.changePasswordRow;
        if (i == i2) {
            oqbVar.b(xd6.M0(2131752514, null), true);
            return;
        }
        if (i == twoStepVerificationActivity.P) {
            oqbVar.b(xd6.M0(2131745269, null), true);
            return;
        }
        i3 = twoStepVerificationActivity.turnPasswordOffRow;
        if (i == i3) {
            oqbVar.b(xd6.M0(2131743589, null), true);
        } else if (i == twoStepVerificationActivity.S) {
            oqbVar.b(xd6.M0(2131752504, null), false);
        } else if (i == twoStepVerificationActivity.R) {
            oqbVar.b(xd6.M0(2131745235, null), false);
        }
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        View oqbVar;
        Context context = this.c;
        if (i != 0) {
            oqbVar = new fpb(context);
        } else {
            oqbVar = new oqb(context);
            vsb.h(xrb.d6, null, oqbVar);
        }
        return new ba9(oqbVar);
    }
}
