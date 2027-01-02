// default package

import android.content.Context;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class w47 extends z79 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ kn0 d;
    public final /* synthetic */ j20 e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ j08 h;

    public w47(j08 j08Var, Context context, kn0 kn0Var, j20 j20Var, boolean z) {
        this.h = j08Var;
        this.c = context;
        this.d = kn0Var;
        this.e = j20Var;
        this.f = z;
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        return true;
    }

    @Override // d89
    public final int b() {
        return this.h.x0.size();
    }

    @Override // d89
    public final int d(int i) {
        return s92.c((n57) this.h.x0.get((r1.size() - 1) - i)).ordinal();
    }

    @Override // d89
    public final void t(z89 z89Var, int i) {
        boolean z;
        f57 e;
        j08 j08Var = this.h;
        ArrayList arrayList = j08Var.x0;
        n57 n57Var = (n57) arrayList.get((arrayList.size() - 1) - i);
        View view = z89Var.a;
        if (!(view instanceof nb2)) {
            if (view instanceof pl1) {
                ((pl1) view).setMessageObject(n57Var);
                return;
            }
            return;
        }
        nb2 nb2Var = (nb2) view;
        i57 i57Var = j08Var.y0;
        if (i57Var == null || (e = i57Var.e(n57Var)) == null) {
            z = false;
        } else {
            z = e.c != 0;
        }
        i57 i57Var2 = j08Var.y0;
        nb2Var.O3(n57Var, i57Var2, i57Var2 != null, z, false);
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        x47 x47Var = this.h.I0;
        s92 s92Var = s92.P[i];
        boolean b = s92Var.b();
        Context context = this.c;
        if (!b) {
            v47 v47Var = new v47(this, context, yhf.w0, x47Var);
            v47Var.l6 = true;
            return new k79(v47Var);
        }
        pl1 y = pl1.y(context, s92Var, false, x47Var);
        on0 on0Var = new on0(this.d, y, 10, false);
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTypeface(pm.o());
        textPaint.setTextSize(pm.M(Math.max(16, yda.S0) - 2));
        textPaint.setColor(-1);
        y.setPaintsOverride(new lu6((Object) this, (Object) textPaint, (Object) on0Var, (byte) 3));
        return new k79(y);
    }
}
