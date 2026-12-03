// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class zcc extends kc9 {
    public final Context c;
    public final /* synthetic */ TwoStepVerificationActivity d;

    public zcc(TwoStepVerificationActivity twoStepVerificationActivity, Context context) {
        this.d = twoStepVerificationActivity;
        this.c = context;
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        return od9Var.f == 0;
    }

    @Override // rc9
    public final int b() {
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        if (twoStepVerificationActivity.H || twoStepVerificationActivity.J == null) {
            return 0;
        }
        return twoStepVerificationActivity.U;
    }

    @Override // rc9
    public final int d(int i) {
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        return (i == twoStepVerificationActivity.Q || i == twoStepVerificationActivity.T) ? 1 : 0;
    }

    @Override // rc9
    public final void t(od9 od9Var, int i) {
        int i2;
        int i3;
        int i4 = od9Var.f;
        View view = od9Var.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        if (i4 != 0) {
            if (i4 == 1) {
                frb frbVar = (frb) view;
                if (i == twoStepVerificationActivity.Q) {
                    frbVar.setText(of6.M0(2131745263, null));
                    return;
                } else {
                    if (i == twoStepVerificationActivity.T) {
                        frbVar.setText(of6.M0(2131751099, null));
                        return;
                    }
                    return;
                }
            }
            return;
        }
        nsb nsbVar = (nsb) view;
        int i5 = wtb.G6;
        nsbVar.setTag(Integer.valueOf(i5));
        uub.X(nsbVar.getTextView(), i5, null);
        i2 = twoStepVerificationActivity.changePasswordRow;
        if (i == i2) {
            nsbVar.b(of6.M0(2131752514, null), true);
            return;
        }
        if (i == twoStepVerificationActivity.P) {
            nsbVar.b(of6.M0(2131745264, null), true);
            return;
        }
        i3 = twoStepVerificationActivity.turnPasswordOffRow;
        if (i == i3) {
            nsbVar.b(of6.M0(2131743583, null), true);
        } else if (i == twoStepVerificationActivity.S) {
            nsbVar.b(of6.M0(2131752504, null), false);
        } else if (i == twoStepVerificationActivity.R) {
            nsbVar.b(of6.M0(2131745230, null), false);
        }
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        View nsbVar;
        Context context = this.c;
        if (i != 0) {
            nsbVar = new frb(context);
        } else {
            nsbVar = new nsb(context);
            uub.h(wtb.d6, null, nsbVar);
        }
        return new vb9(nsbVar);
    }
}
