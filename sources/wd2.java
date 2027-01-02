// default package

import android.graphics.Bitmap;
import android.graphics.Point;
import android.os.Bundle;
import android.text.Editable;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class wd2 implements z02, gd7 {
    public long a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object h;

    @Override // z02
    public final void J(o1 o1Var) {
        o1Var.run();
    }

    @Override // z02
    public final void T1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        f12 f12Var = (f12) this.b;
        try {
            HashMap<Object, Object> selectedPhotos = f12Var.s1.getSelectedPhotos();
            if (selectedPhotos.isEmpty()) {
                return;
            }
            vp6 vp6Var = (vp6) selectedPhotos.values().iterator().next();
            String str = vp6Var.h;
            if (str == null) {
                str = vp6Var.I;
            }
            if (str != null) {
                File file = new File(sc4.B(4), Utilities.b.nextInt() + ".jpg");
                Point f1 = pm.f1();
                Bitmap H = uo5.H(str, null, (float) f1.x, (float) f1.y, true);
                H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
                vd2 vd2Var = new vd2(new c5g(file, file, ""), H, false, (byte) 0);
                vd2Var.a2 = (usd) this.c;
                vd2Var.a.a = (ave) this.d;
                vd2Var.u1 = (pk6) this.e;
                vd2Var.q1(false, false, 0.2f);
                vd2Var.p1(this.a);
                vd2Var.N1 = new ud2(f12Var, (rh1) this.f, (byte) 0);
                th0 th0Var = new th0();
                th0Var.a = true;
                th0Var.e = true;
                ((mi1) this.h).showAsSheet(vd2Var, th0Var);
                f12Var.dismiss();
            }
        } catch (Throwable th) {
            xc4.g(th, true);
        }
    }

    @Override // gd7
    public final void d() {
        LaunchActivity launchActivity = (LaunchActivity) this.h;
        if (!launchActivity.isFinishing()) {
            sk.r0((e) b50.g(1, launchActivity.h0), null, md6.M0(2131748717, null), null);
        }
        try {
            ((y06) this.b).run();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // z02
    public final void k1(Object obj) {
        vd2 vd2Var = new vd2(obj, null, true, (byte) 1);
        vd2Var.a2 = (usd) this.c;
        vd2Var.a.a = (ave) this.d;
        vd2Var.u1 = (pk6) this.e;
        vd2Var.p1(this.a);
        vd2Var.N1 = new ud2((f12) this.b, (rh1) this.f, (byte) 1);
        th0 th0Var = new th0();
        th0Var.a = true;
        th0Var.e = true;
        ((mi1) this.h).showAsSheet(vd2Var, th0Var);
    }

    @Override // z02
    public final boolean s2() {
        System.currentTimeMillis();
        return true;
    }

    @Override // gd7
    public final void w() {
        long j = this.a;
        LaunchActivity launchActivity = (LaunchActivity) this.h;
        e eVar = (e) this.d;
        try {
            ((y06) this.b).run();
        } catch (Exception e) {
            xc4.g(e, true);
        }
        if (launchActivity.isFinishing()) {
            return;
        }
        if (((String) this.c) == null || !(eVar instanceof ku1) || ((ku1) eVar).a() != j) {
            if (eVar instanceof ku1) {
                ku1 ku1Var = (ku1) eVar;
                if (ku1Var.a() == j && ((Integer) this.e) == null) {
                    pm.F3(5.0f, ku1Var.E0, null);
                    yx0.H.a();
                    pr1 pr1Var = ku1Var.e0;
                    for (int i = 0; i < pr1Var.getChildCount(); i++) {
                        pm.F3(5.0f, pr1Var.getChildAt(i), null);
                    }
                    a actionBar = ku1Var.getActionBar();
                    for (int i2 = 0; i2 < actionBar.getChildCount(); i2++) {
                        pm.F3(5.0f, actionBar.getChildAt(i2), null);
                    }
                }
            }
            eVar = new ku1((Bundle) this.f);
            ((ActionBarLayout) launchActivity.O()).S(eVar);
        }
        pm.i3(new qa7((Object) this, this.c, this.a, (Object) eVar, (byte) 13), 150L);
    }

    @Override // z02
    public final boolean x0() {
        return false;
    }

    @Override // z02
    public final void O0() {
    }

    @Override // z02
    public final void d1() {
    }

    @Override // z02
    public final void q0(w8d w8dVar) {
    }

    @Override // z02
    public final void n1(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
