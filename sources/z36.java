// default package

import android.os.Bundle;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class z36 implements te7 {
    public final /* synthetic */ qi5 a;
    public final /* synthetic */ String b;
    public final /* synthetic */ e c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Integer e;
    public final /* synthetic */ Bundle f;
    public final /* synthetic */ LaunchActivity h;

    public z36(LaunchActivity launchActivity, qi5 qi5Var, String str, e eVar, long j, Integer num, Bundle bundle) {
        this.h = launchActivity;
        this.a = qi5Var;
        this.b = str;
        this.c = eVar;
        this.d = j;
        this.e = num;
        this.f = bundle;
    }

    @Override // te7
    public final void a() {
        LaunchActivity launchActivity = this.h;
        if (!launchActivity.isFinishing()) {
            jj.r0((e) b00.g(1, launchActivity.e0), null, xd6.M0(2131748821, null), null);
        }
        try {
            this.a.run();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // te7
    public final void l(boolean z) {
        try {
            this.a.run();
        } catch (Exception e) {
            ed4.g(e, true);
        }
        LaunchActivity launchActivity = this.h;
        if (launchActivity.isFinishing()) {
            return;
        }
        String str = this.b;
        long j = this.d;
        e eVar = this.c;
        if (str == null || !(eVar instanceof cv1) || ((cv1) eVar).a() != j) {
            if (eVar instanceof cv1) {
                cv1 cv1Var = (cv1) eVar;
                if (cv1Var.a() == j && this.e == null) {
                    hl.B3(5.0f, cv1Var.A0, null);
                    yw0.E.a();
                    pr1 pr1Var = cv1Var.a0;
                    for (int i = 0; i < pr1Var.getChildCount(); i++) {
                        hl.B3(5.0f, pr1Var.getChildAt(i), null);
                    }
                    a actionBar = cv1Var.getActionBar();
                    for (int i2 = 0; i2 < actionBar.getChildCount(); i2++) {
                        hl.B3(5.0f, actionBar.getChildAt(i2), null);
                    }
                }
            }
            eVar = new cv1(this.f);
            ((ActionBarLayout) launchActivity.N()).S(eVar);
        }
        hl.e3(new lc7(this, this.b, this.d, eVar, (byte) 13), 150L);
    }
}
