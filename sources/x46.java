// default package

import android.os.Bundle;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class x46 implements uf7 {
    public final /* synthetic */ uj5 a;
    public final /* synthetic */ String b;
    public final /* synthetic */ e c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Integer e;
    public final /* synthetic */ Bundle f;
    public final /* synthetic */ LaunchActivity h;

    public x46(LaunchActivity launchActivity, uj5 uj5Var, String str, e eVar, long j, Integer num, Bundle bundle) {
        this.h = launchActivity;
        this.a = uj5Var;
        this.b = str;
        this.c = eVar;
        this.d = j;
        this.e = num;
        this.f = bundle;
    }

    @Override // uf7
    public final void a() {
        LaunchActivity launchActivity = this.h;
        if (!launchActivity.isFinishing()) {
            ij.r0((e) m00.g(1, launchActivity.e0), null, ve6.M0(2131748821, null), null);
        }
        try {
            this.a.run();
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override // uf7
    public final void f() {
        try {
            this.a.run();
        } catch (Exception e) {
            ae4.g(e, true);
        }
        LaunchActivity launchActivity = this.h;
        if (launchActivity.isFinishing()) {
            return;
        }
        String str = this.b;
        long j = this.d;
        e eVar = this.c;
        if (str == null || !(eVar instanceof ov1) || ((ov1) eVar).a() != j) {
            if (eVar instanceof ov1) {
                ov1 ov1Var = (ov1) eVar;
                if (ov1Var.a() == j && this.e == null) {
                    gl.B3(5.0f, ov1Var.A0, null);
                    jx0.E.a();
                    as1 as1Var = ov1Var.a0;
                    for (int i = 0; i < as1Var.getChildCount(); i++) {
                        gl.B3(5.0f, as1Var.getChildAt(i), null);
                    }
                    a actionBar = ov1Var.getActionBar();
                    for (int i2 = 0; i2 < actionBar.getChildCount(); i2++) {
                        gl.B3(5.0f, actionBar.getChildAt(i2), null);
                    }
                }
            }
            eVar = new ov1(this.f);
            ((ActionBarLayout) launchActivity.N()).S(eVar);
        }
        gl.e3(new md7(this, this.b, this.d, eVar, (byte) 13), 150L);
    }
}
