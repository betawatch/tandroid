// default package

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class y28 extends ez3 {
    public final /* synthetic */ j38 A1;
    public final /* synthetic */ int z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y28(j38 j38Var, Context context, xo5 xo5Var, int i) {
        super(xo5Var, context, false, false);
        this.A1 = j38Var;
        this.z1 = i;
    }

    @Override // ez3
    public final boolean A0(Runnable runnable) {
        bjb bjbVar = ((fib) this.A1).y2;
        Activity activity = bjbVar.b;
        if (activity == null) {
            return true;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            if (activity.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") == 0) {
                return true;
            }
            activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_AUDIO"}, rt7.z1);
            bjbVar.z2 = (en3) runnable;
            return false;
        }
        if (activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") == 0) {
            return true;
        }
        activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, rt7.z1);
        bjbVar.z2 = (en3) runnable;
        return false;
    }

    @Override // ly0
    public final void g0() {
        this.A1.S0(this.z1);
    }

    @Override // ez3
    public final boolean y0(Integer num) {
        e38 e38Var = this.A1.L0;
        if (num.intValue() == 3) {
            byte b = 0;
            int i = 0;
            for (int i2 = 0; i2 < e38Var.getChildCount(); i2++) {
                if (e38Var.getChildAt(i2) instanceof ka9) {
                    i++;
                }
            }
            int f = kh7.s1(this.a).n4.I1.f();
            cy0 cy0Var = this.c;
            if (i >= f && !nic.h(this.a).p()) {
                String G = ag6.G(kh7.s1(this.a).n4.J1.f(), "StoryPremiumWidgets2", new Object[0]);
                try {
                    cy0Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                new c41(cy0Var, this.H0).I(R.raw.star_premium_2, ag6.M0(2131748945, null), pl.P2(G, lvb.Xc, 0, new zx3(this, b), this.H0)).k(true);
                return false;
            }
            if (i >= kh7.s1(this.a).n4.J1.f()) {
                try {
                    cy0Var.performHapticFeedback(3);
                } catch (Exception unused2) {
                }
                new c41(cy0Var, this.H0).I(R.raw.chats_infotip, ag6.M0(2131748721, "LimitReached"), ag6.G(kh7.s1(this.a).n4.J1.f(), "StoryReactionsWidgetLimit2", new Object[0])).k(true);
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0040 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0041 A[RETURN] */
    @Override // ez3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean z0(Integer num) {
        gd1 gd1Var;
        j38 j38Var = this.A1;
        e38 e38Var = j38Var.L0;
        boolean z = false;
        if (j38Var.R1) {
            return num.intValue() == 2;
        }
        if (num.intValue() == 5) {
            int i = 0;
            while (true) {
                if (i >= e38Var.getChildCount()) {
                    break;
                }
                if (e38Var.getChildAt(i) instanceof b5d) {
                    z = true;
                    break;
                }
                i++;
            }
            return !z;
        }
        if (num.intValue() != 6 || ((gd1Var = j38Var.e2) != null && gd1Var.c())) {
        }
    }
}
