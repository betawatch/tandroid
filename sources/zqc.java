// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.Locale;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class zqc extends tn9 {
    public final Context c;
    public final /* synthetic */ TwoStepVerificationActivity d;

    public zqc(TwoStepVerificationActivity twoStepVerificationActivity, Context context) {
        this.d = twoStepVerificationActivity;
        this.c = context;
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        return vo9Var.f == 0;
    }

    @Override // zn9
    public final int b() {
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        if (twoStepVerificationActivity.x || twoStepVerificationActivity.H == null) {
            return 0;
        }
        return twoStepVerificationActivity.Z;
    }

    @Override // zn9
    public final int d(int i) {
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        if (i == twoStepVerificationActivity.O || i == twoStepVerificationActivity.R || i == twoStepVerificationActivity.Y) {
            return 1;
        }
        if (i == twoStepVerificationActivity.S) {
            return 2;
        }
        if (i == twoStepVerificationActivity.U) {
            return 3;
        }
        return i == twoStepVerificationActivity.V ? 4 : 0;
    }

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        int i2;
        int i3;
        int i4 = vo9Var.f;
        View view = vo9Var.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        if (i4 != 0) {
            if (i4 == 1) {
                m4c m4cVar = (m4c) view;
                if (i == twoStepVerificationActivity.O) {
                    m4cVar.setText(uo6.M0(2131745104, null));
                    return;
                }
                if (i == twoStepVerificationActivity.R) {
                    m4cVar.setText(uo6.M0(2131751065, null));
                    return;
                } else {
                    if (i == twoStepVerificationActivity.Y) {
                        int max = Math.max(1, twoStepVerificationActivity.H.pending_reset_date - twoStepVerificationActivity.getConnectionsManager().getCurrentTime());
                        m4cVar.setText(uo6.a0("RestorePasswordResetIn", null, 2131745630, max > 86400 ? uo6.G(max / 86400, "Days", new Object[0]) : max >= 3600 ? uo6.G(max / 3600, "Hours", new Object[0]) : String.format(Locale.US, "%02d:%02d", Integer.valueOf(max / 60), Integer.valueOf(max % 60))));
                        return;
                    }
                    return;
                }
            }
            return;
        }
        u5c u5cVar = (u5c) view;
        if (i == twoStepVerificationActivity.W || i == twoStepVerificationActivity.X) {
            f8c.X(u5cVar.getTextView(), d7c.k6, null);
        } else {
            f8c.X(u5cVar.getTextView(), d7c.A6, null);
        }
        i2 = twoStepVerificationActivity.changePasswordRow;
        if (i == i2) {
            u5cVar.b(uo6.M0(2131752484, null), true);
            return;
        }
        if (i == twoStepVerificationActivity.N) {
            u5cVar.b(uo6.M0(2131745105, null), true);
            return;
        }
        i3 = twoStepVerificationActivity.turnPasswordOffRow;
        if (i == i3) {
            u5cVar.b(uo6.M0(2131743391, null), true);
            return;
        }
        if (i == twoStepVerificationActivity.Q) {
            u5cVar.b(uo6.M0(2131752474, null), false);
            return;
        }
        if (i == twoStepVerificationActivity.P) {
            u5cVar.b(uo6.M0(2131745071, null), false);
        } else if (i == twoStepVerificationActivity.W) {
            u5cVar.b(uo6.M0(twoStepVerificationActivity.H.pending_reset_date == 0 ? 2131750509 : 2131745654, null), false);
        } else if (i == twoStepVerificationActivity.X) {
            u5cVar.b(uo6.M0(2131752514, null), false);
        }
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        View u5cVar;
        Context context = this.c;
        if (i != 0) {
            TwoStepVerificationActivity twoStepVerificationActivity = this.d;
            if (i == 2) {
                u5cVar = twoStepVerificationActivity.d;
                cn.F2(u5cVar);
            } else if (i != 3) {
                u5cVar = i != 4 ? new m4c(context) : new qua(context, (hd9) null);
            } else {
                u5cVar = twoStepVerificationActivity.n;
                cn.F2(u5cVar);
            }
        } else {
            u5cVar = new u5c(context);
        }
        en9 en9Var = new en9(u5cVar);
        if (i != 2 && i != 3) {
            return en9Var;
        }
        en9Var.q(false);
        return en9Var;
    }
}
