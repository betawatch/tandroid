// default package

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class wz7 extends lx3 {
    public final /* synthetic */ int D1;
    public final /* synthetic */ h08 E1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wz7(h08 h08Var, Context context, xm5 xm5Var, int i) {
        super(xm5Var, context, false, false);
        this.E1 = h08Var;
        this.D1 = i;
    }

    @Override // lx3
    public final boolean E0(Integer num) {
        c08 c08Var = this.E1.H0;
        if (num.intValue() == 3) {
            int i = 0;
            for (int i2 = 0; i2 < c08Var.getChildCount(); i2++) {
                if (c08Var.getChildAt(i2) instanceof g79) {
                    i++;
                }
            }
            int f = ef7.s1(this.a).l4.G1.f();
            ex0 ex0Var = this.c;
            if (i >= f && !wec.h(this.a).p()) {
                String G = xd6.G(ef7.s1(this.a).l4.H1.f(), "StoryPremiumWidgets2", new Object[0]);
                try {
                    ex0Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                new e31(ex0Var, this.J0).I(R.raw.star_premium_2, xd6.M0(2131748945, null), hl.O2(G, xrb.Xc, 0, new lh3(this, (byte) 28), this.J0)).k(true);
                return false;
            }
            if (i >= ef7.s1(this.a).l4.H1.f()) {
                try {
                    ex0Var.performHapticFeedback(3);
                } catch (Exception unused2) {
                }
                new e31(ex0Var, this.J0).I(R.raw.chats_infotip, xd6.M0(2131748724, "LimitReached"), xd6.G(ef7.s1(this.a).l4.H1.f(), "StoryReactionsWidgetLimit2", new Object[0])).k(true);
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0040 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0041 A[RETURN] */
    @Override // lx3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean F0(Integer num) {
        ic1 ic1Var;
        h08 h08Var = this.E1;
        c08 c08Var = h08Var.H0;
        boolean z = false;
        if (h08Var.N1) {
            return num.intValue() == 2;
        }
        if (num.intValue() == 5) {
            int i = 0;
            while (true) {
                if (i >= c08Var.getChildCount()) {
                    break;
                }
                if (c08Var.getChildAt(i) instanceof j1d) {
                    z = true;
                    break;
                }
                i++;
            }
            return !z;
        }
        if (num.intValue() != 6 || ((ic1Var = h08Var.a2) != null && ic1Var.c())) {
        }
    }

    @Override // lx3
    public final boolean G0(Runnable runnable) {
        qfb qfbVar = ((ueb) this.E1).u2;
        Activity activity = qfbVar.b;
        if (activity == null) {
            return true;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            if (activity.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") == 0) {
                return true;
            }
            activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_AUDIO"}, lq7.z1);
            qfbVar.z2 = (tl3) runnable;
            return false;
        }
        if (activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") == 0) {
            return true;
        }
        activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, lq7.z1);
        qfbVar.z2 = (tl3) runnable;
        return false;
    }

    @Override // nx0
    public final void l0() {
        this.E1.Q0(this.D1);
    }
}
