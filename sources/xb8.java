// default package

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class xb8 extends v24 {
    public final /* synthetic */ int C1;
    public final /* synthetic */ ic8 D1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xb8(ic8 ic8Var, Context context, yv5 yv5Var, int i) {
        super(yv5Var, context, false, false);
        this.D1 = ic8Var;
        this.C1 = i;
    }

    @Override // v24
    public final boolean A0(Runnable runnable) {
        qtb qtbVar = ((vsb) this.D1).i2;
        Activity activity = qtbVar.b;
        if (activity == null) {
            return true;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            if (activity.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") == 0) {
                return true;
            }
            activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_AUDIO"}, v18.z1);
            qtbVar.C2 = (k43) runnable;
            return false;
        }
        if (activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") == 0) {
            return true;
        }
        activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, v18.z1);
        qtbVar.C2 = (k43) runnable;
        return false;
    }

    @Override // jz0
    public final void f0() {
        this.D1.L0(this.C1);
    }

    @Override // v24
    public final boolean x0(Integer num) {
        dc8 dc8Var = this.D1.v0;
        if (num.intValue() == 3) {
            int i = 0;
            for (int i2 = 0; i2 < dc8Var.getChildCount(); i2++) {
                if (dc8Var.getChildAt(i2) instanceof tj9) {
                    i++;
                }
            }
            int f = ep7.s1(this.a).q4.H1.f();
            az0 az0Var = this.c;
            if (i >= f && !ztc.h(this.a).p()) {
                String G = on6.G(ep7.s1(this.a).q4.I1.f(), "StoryPremiumWidgets2", new Object[0]);
                try {
                    az0Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                new d51(az0Var, this.K0).I(R.raw.star_premium_2, on6.M0(2131748884, null), cm.Q2(G, j6c.Rc, 0, new pi3(this, (byte) 29), this.K0)).k(true);
                return false;
            }
            if (i >= ep7.s1(this.a).q4.I1.f()) {
                try {
                    az0Var.performHapticFeedback(3);
                } catch (Exception unused2) {
                }
                new d51(az0Var, this.K0).I(R.raw.chats_infotip, on6.M0(2131748660, "LimitReached"), on6.G(ep7.s1(this.a).q4.I1.f(), "StoryReactionsWidgetLimit2", new Object[0])).k(true);
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0040 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0041 A[RETURN] */
    @Override // v24
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean y0(Integer num) {
        ke1 ke1Var;
        ic8 ic8Var = this.D1;
        dc8 dc8Var = ic8Var.v0;
        boolean z = false;
        if (ic8Var.B1) {
            return num.intValue() == 2;
        }
        if (num.intValue() == 5) {
            int i = 0;
            while (true) {
                if (i >= dc8Var.getChildCount()) {
                    break;
                }
                if (dc8Var.getChildAt(i) instanceof iid) {
                    z = true;
                    break;
                }
                i++;
            }
            return !z;
        }
        if (num.intValue() != 6 || ((ke1Var = ic8Var.O1) != null && ke1Var.c())) {
        }
    }
}
