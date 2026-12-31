// default package

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class w28 extends fz3 {
    public final /* synthetic */ int C1;
    public final /* synthetic */ g38 D1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w28(g38 g38Var, Context context, do5 do5Var, int i) {
        super(do5Var, context, false, false);
        this.D1 = g38Var;
        this.C1 = i;
    }

    @Override // fz3
    public final boolean A0(Runnable runnable) {
        neb nebVar = ((sdb) this.D1).k2;
        Activity activity = nebVar.b;
        if (activity == null) {
            return true;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            if (activity.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") == 0) {
                return true;
            }
            activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_AUDIO"}, ws7.z1);
            nebVar.C2 = (w03) runnable;
            return false;
        }
        if (activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") == 0) {
            return true;
        }
        activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, ws7.z1);
        nebVar.C2 = (w03) runnable;
        return false;
    }

    @Override // sy0
    public final void g0() {
        this.D1.L0(this.C1);
    }

    @Override // fz3
    public final boolean y0(Integer num) {
        c38 c38Var = this.D1.v0;
        byte b = 1;
        if (num.intValue() == 3) {
            int i = 0;
            for (int i2 = 0; i2 < c38Var.getChildCount(); i2++) {
                if (c38Var.getChildAt(i2) instanceof o89) {
                    i++;
                }
            }
            int f = gg7.w1(this.a).r4.P1.f();
            jy0 jy0Var = this.c;
            if (i >= f && !zhf.h(this.a).p()) {
                String G = rf6.G(gg7.w1(this.a).r4.Q1.f(), "StoryPremiumWidgets2", new Object[0]);
                try {
                    jy0Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                new j41(jy0Var, this.K0).I(R.raw.star_premium_2, rf6.M0(2131748841, null), pm.S2(G, ave.Rc, 0, new xx3(this, b), this.K0)).k(true);
                return false;
            }
            if (i >= gg7.w1(this.a).r4.Q1.f()) {
                try {
                    jy0Var.performHapticFeedback(3);
                } catch (Exception unused2) {
                }
                new j41(jy0Var, this.K0).I(R.raw.chats_infotip, rf6.M0(2131748614, "LimitReached"), rf6.G(gg7.w1(this.a).r4.Q1.f(), "StoryReactionsWidgetLimit2", new Object[0])).k(true);
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0040 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0041 A[RETURN] */
    @Override // fz3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean z0(Integer num) {
        hd1 hd1Var;
        g38 g38Var = this.D1;
        c38 c38Var = g38Var.v0;
        boolean z = false;
        if (g38Var.D1) {
            return num.intValue() == 2;
        }
        if (num.intValue() == 5) {
            int i = 0;
            while (true) {
                if (i >= c38Var.getChildCount()) {
                    break;
                }
                if (c38Var.getChildAt(i) instanceof c6g) {
                    z = true;
                    break;
                }
                i++;
            }
            return !z;
        }
        if (num.intValue() != 6 || ((hd1Var = g38Var.Q1) != null && hd1Var.c())) {
        }
    }
}
