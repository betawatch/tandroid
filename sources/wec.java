// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class wec extends be9 {
    public final Context c;
    public final /* synthetic */ TwoStepVerificationActivity d;

    public wec(TwoStepVerificationActivity twoStepVerificationActivity, Context context) {
        this.d = twoStepVerificationActivity;
        this.c = context;
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        return ef9Var.f == 0;
    }

    @Override // ie9
    public final int b() {
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        if (twoStepVerificationActivity.H || twoStepVerificationActivity.J == null) {
            return 0;
        }
        return twoStepVerificationActivity.U;
    }

    @Override // ie9
    public final int d(int i) {
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        return (i == twoStepVerificationActivity.Q || i == twoStepVerificationActivity.T) ? 1 : 0;
    }

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        int i2;
        int i3;
        int i4 = ef9Var.f;
        View view = ef9Var.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        if (i4 != 0) {
            if (i4 == 1) {
                atb atbVar = (atb) view;
                if (i == twoStepVerificationActivity.Q) {
                    atbVar.setText(fg6.M0(2131745221, null));
                    return;
                } else {
                    if (i == twoStepVerificationActivity.T) {
                        atbVar.setText(fg6.M0(2131751100, null));
                        return;
                    }
                    return;
                }
            }
            return;
        }
        iub iubVar = (iub) view;
        int i5 = svb.G6;
        iubVar.setTag(Integer.valueOf(i5));
        qwb.X(iubVar.getTextView(), i5, null);
        i2 = twoStepVerificationActivity.changePasswordRow;
        if (i == i2) {
            iubVar.b(fg6.M0(2131752515, null), true);
            return;
        }
        if (i == twoStepVerificationActivity.P) {
            iubVar.b(fg6.M0(2131745222, null), true);
            return;
        }
        i3 = twoStepVerificationActivity.turnPasswordOffRow;
        if (i == i3) {
            iubVar.b(fg6.M0(2131743539, null), true);
        } else if (i == twoStepVerificationActivity.S) {
            iubVar.b(fg6.M0(2131752505, null), false);
        } else if (i == twoStepVerificationActivity.R) {
            iubVar.b(fg6.M0(2131745188, null), false);
        }
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        View iubVar;
        Context context = this.c;
        if (i != 0) {
            iubVar = new atb(context);
        } else {
            iubVar = new iub(context);
            qwb.h(svb.d6, null, iubVar);
        }
        return new md9(iubVar);
    }
}
