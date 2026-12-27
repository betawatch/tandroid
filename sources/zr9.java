// default package

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class zr9 extends FrameLayout implements ypd {
    public int a;
    public lhc b;
    public h6c c;
    public g6c d;
    public final FrameLayout e;
    public final qce f;
    public final dr0 h;
    public gh1 n;
    public FrameLayout r;
    public y71 s;
    public final /* synthetic */ as9 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zr9(as9 as9Var, Context context) {
        super(context);
        this.w = as9Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setPadding(0, an.m, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, hyg.e(-1, -1, q28.D1));
        int i = as9.u1;
        dr0 dr0Var = new dr0(context, as9Var.K0);
        TextView textView = (TextView) dr0Var.b;
        this.h = dr0Var;
        dr0Var.e = new yr9(this, (byte) 0);
        if (as9Var.n1) {
            textView.setText(oo6.M0(2131745796, null));
        } else if (as9Var.o1) {
            textView.setText(oo6.M0(2131745757, null));
        } else {
            textView.setText(oo6.M0(2131745805, null));
        }
        ((yf0) dr0Var.d).a(fqd.u0(fqd.A6, as9Var.K0));
        hrd.h(fqd.b5, as9Var.K0, dr0Var);
        addView(dr0Var, hyg.e(-1, -2, 55));
        qce qceVar = new qce(context, as9Var.a, 0, true, new hy8(this, (byte) 9), new uj9((Object) this, (byte) 3), null, as9Var.K0);
        this.f = qceVar;
        qceVar.setClipToPadding(false);
        qceVar.i3.j1(true);
        qceVar.setOnScrollListener(new nj7(this, (byte) 14));
        frameLayout.addView(qceVar, hyg.c(-1.0f, -1));
    }

    public final void a(int i) {
        this.a = i;
        this.h.a(i != 0);
        qce qceVar = this.f;
        if (qceVar != null) {
            qceVar.j3.O(true);
        }
    }

    public final void b(g6c g6cVar) {
        this.b = null;
        this.c = null;
        this.d = g6cVar;
        this.f.j3.O(false);
        if (this.n != null) {
            an.i3(new yr9(this, (byte) 1), 120L);
        }
    }

    @Override // ypd
    public final void updateColors() {
        yf0 yf0Var;
        try {
            dr0 dr0Var = this.h;
            if (dr0Var == null || (yf0Var = (yf0) dr0Var.d) == null) {
                return;
            }
            int i = fqd.A6;
            as9 as9Var = this.w;
            int i2 = as9.u1;
            yf0Var.a(fqd.u0(i, as9Var.K0));
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}
