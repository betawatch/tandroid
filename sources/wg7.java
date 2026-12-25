// default package

import android.content.Context;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class wg7 extends tn9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ so0 d;
    public final /* synthetic */ g30 e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ pc8 h;

    public wg7(pc8 pc8Var, Context context, so0 so0Var, g30 g30Var, boolean z) {
        this.h = pc8Var;
        this.c = context;
        this.d = so0Var;
        this.e = g30Var;
        this.f = z;
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        return true;
    }

    @Override // zn9
    public final int b() {
        return this.h.x0.size();
    }

    @Override // zn9
    public final int d(int i) {
        return ee2.c((qh7) this.h.x0.get((r1.size() - 1) - i)).ordinal();
    }

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        boolean z;
        ih7 e;
        pc8 pc8Var = this.h;
        ArrayList arrayList = pc8Var.x0;
        qh7 qh7Var = (qh7) arrayList.get((arrayList.size() - 1) - i);
        View view = vo9Var.a;
        if (!(view instanceof dg2)) {
            if (view instanceof do1) {
                ((do1) view).setMessageObject(qh7Var);
                return;
            }
            return;
        }
        dg2 dg2Var = (dg2) view;
        lh7 lh7Var = pc8Var.y0;
        if (lh7Var == null || (e = lh7Var.e(qh7Var)) == null) {
            z = false;
        } else {
            z = e.c != 0;
        }
        lh7 lh7Var2 = pc8Var.y0;
        dg2Var.L3(qh7Var, lh7Var2, lh7Var2 != null, z, false);
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        yg7 yg7Var = this.h.I0;
        ee2 ee2Var = ee2.P[i];
        boolean b = ee2Var.b();
        Context context = this.c;
        if (!b) {
            vg7 vg7Var = new vg7(this, context, yuc.w0, yg7Var);
            vg7Var.l6 = true;
            return new en9(vg7Var);
        }
        do1 z = do1.z(context, ee2Var, false, yg7Var);
        wo0 wo0Var = new wo0(this.d, z, 10, false);
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTypeface(cn.o());
        textPaint.setTextSize(cn.M(Math.max(16, xwa.S0) - 2));
        textPaint.setColor(-1);
        z.setPaintsOverride(new z63(this, textPaint, wo0Var));
        return new en9(z);
    }
}
