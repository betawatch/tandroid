// default package

import android.os.Bundle;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class z86 implements ek7 {
    public final /* synthetic */ n86 a;
    public final /* synthetic */ String b;
    public final /* synthetic */ e c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Integer e;
    public final /* synthetic */ Bundle f;
    public final /* synthetic */ LaunchActivity h;

    public z86(LaunchActivity launchActivity, n86 n86Var, String str, e eVar, long j, Integer num, Bundle bundle) {
        this.h = launchActivity;
        this.a = n86Var;
        this.b = str;
        this.c = eVar;
        this.d = j;
        this.e = num;
        this.f = bundle;
    }

    @Override // ek7
    public final void a() {
        LaunchActivity launchActivity = this.h;
        if (!launchActivity.isFinishing()) {
            dk.r0((e) o40.h(1, launchActivity.e0), null, wi6.M0(2131748747, null), null);
        }
        try {
            this.a.run();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // ek7
    public final void e() {
        try {
            this.a.run();
        } catch (Exception e) {
            zf4.g(e, true);
        }
        LaunchActivity launchActivity = this.h;
        if (launchActivity.isFinishing()) {
            return;
        }
        String str = this.b;
        long j = this.d;
        e eVar = this.c;
        if (str == null || !(eVar instanceof zv1) || ((zv1) eVar).a() != j) {
            if (eVar instanceof zv1) {
                zv1 zv1Var = (zv1) eVar;
                if (zv1Var.a() == j && this.e == null) {
                    bm.E3(5.0f, zv1Var.B0, null);
                    cy0.E.a();
                    ps1 ps1Var = zv1Var.b0;
                    for (int i = 0; i < ps1Var.getChildCount(); i++) {
                        bm.E3(5.0f, ps1Var.getChildAt(i), null);
                    }
                    a actionBar = zv1Var.getActionBar();
                    for (int i2 = 0; i2 < actionBar.getChildCount(); i2++) {
                        bm.E3(5.0f, actionBar.getChildAt(i2), null);
                    }
                }
            }
            eVar = new zv1(this.f);
            ((ActionBarLayout) launchActivity.O()).R(eVar);
        }
        bm.h3(new ph7(this, this.b, this.d, eVar, (byte) 13), 150L);
    }
}
