// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class w26 implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ LaunchActivity b;

    public /* synthetic */ w26(LaunchActivity launchActivity, byte b) {
        this.a = b;
        this.b = launchActivity;
    }

    @Override // xjf
    public final void a(Object obj) {
        e lastFragment;
        byte b = this.a;
        LaunchActivity launchActivity = this.b;
        switch (b) {
            case 0:
                w8d w8dVar = (w8d) obj;
                String str = LaunchActivity.I1;
                rd7.w1(launchActivity.S).L3(null, w8dVar, null, 0, null, false, false);
                break;
            default:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                String str2 = LaunchActivity.I1;
                if (launchActivity.s0 != null && booleanValue && a3i.c() < 100 && (lastFragment = launchActivity.s0.getLastFragment()) != null && !(lastFragment instanceof x96)) {
                    int b2 = a3i.b();
                    d41 b0 = d41.b0(lastFragment);
                    vi0 vi0Var = new vi0(b2 / 100.0f, lastFragment.getThemedColor(eve.S5));
                    String M0 = md6.M0(2131748321, null);
                    String a0 = md6.a0("LowPowerEnabledSubtitle", null, 2131748322, String.format("%d%%", Integer.valueOf(b2)));
                    String M02 = md6.M0(2131751358, null);
                    e16 e16Var = new e16(launchActivity, (byte) 10);
                    b0.getClass();
                    Context X = b0.X();
                    ave aveVar = b0.c;
                    t31 t31Var = new t31(X, aveVar);
                    t31Var.a.setImageDrawable(vi0Var);
                    t31Var.b.setText(M0);
                    t31Var.c.setText(a0);
                    u31 u31Var = new u31(aveVar, b0.X(), true);
                    u31Var.e(M02);
                    u31Var.b = e16Var;
                    t31Var.setButton(u31Var);
                    w31 b3 = b0.b(t31Var, 2750);
                    b3.j = 5000;
                    b3.j();
                    break;
                }
                break;
        }
    }
}
