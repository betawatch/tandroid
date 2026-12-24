// default package

import android.content.Context;
import android.os.Trace;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class zo9 {
    public final ap9 a = new ap9();
    public boolean b = false;

    public void B(bp9 bp9Var) {
        this.a.registerObserver(bp9Var);
    }

    public final void C(boolean z) {
        if (this.a.a()) {
            w5c.h("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
        } else {
            this.b = z;
        }
    }

    public final vp9 a(ViewGroup viewGroup, int i) {
        try {
            int i2 = kmc.a;
            Trace.beginSection("RV CreateView");
            vp9 x = x(viewGroup, i);
            if (x.a.getParent() != null) {
                throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
            }
            x.f = i;
            Trace.endSection();
            return x;
        } catch (Throwable th) {
            int i3 = kmc.a;
            Trace.endSection();
            throw th;
        }
    }

    public int b() {
        return 14;
    }

    public long c(int i) {
        return -1L;
    }

    public int d(int i) {
        return 0;
    }

    public int e() {
        return b();
    }

    public void f() {
        this.a.b();
    }

    public void g(int i) {
        this.a.d(i, 1, null);
    }

    public final void h(int i, Object obj) {
        this.a.d(i, 1, obj);
    }

    public void i(int i) {
        this.a.e(i, 1);
    }

    public void j(int i, int i2) {
        this.a.c(i, i2);
    }

    public void m(int i, int i2) {
        this.a.d(i, i2, null);
    }

    public void n(int i, int i2, Object obj) {
        this.a.d(i, i2, obj);
    }

    public void p(int i, int i2) {
        this.a.e(i, i2);
    }

    public void q(int i, int i2) {
        this.a.f(i, i2);
    }

    public void s(int i) {
        this.a.f(i, 1);
    }

    public void w(vp9 vp9Var, int i, List list) {
        t(vp9Var, i);
    }

    public vp9 x(ViewGroup viewGroup, int i) {
        Context context = viewGroup.getContext();
        bs0 bs0Var = new bs0(context);
        bs0Var.setOrientation(0);
        bs0Var.setPadding(cn.M(16.0f), cn.M(8.0f), cn.M(16.0f), cn.M(8.0f));
        ac acVar = new ac(context, (byte) 13);
        bs0Var.b = acVar;
        j38.i(acVar);
        acVar.setTextSize(1, 16.0f);
        int i2 = l8c.A6;
        n9c.X(acVar, i2, null);
        acVar.setTag(Integer.valueOf(i2));
        acVar.setMaxLines(2);
        acVar.setEllipsize(TextUtils.TruncateAt.END);
        bs0Var.addView(acVar, mgf.q(-1, -2, 1.0f, 16, 0, 0, cn.M(8.0f), 0));
        TextView textView = new TextView(context);
        bs0Var.a = textView;
        textView.setTextSize(1, 14.0f);
        int i3 = l8c.s6;
        n9c.X(textView, i3, null);
        textView.setTag(Integer.valueOf(i3));
        bs0Var.addView(textView, mgf.p(-2, -2, 0.0f, 16));
        bs0Var.setLayoutParams(new hp9(-1, -2));
        return new eo9(bs0Var);
    }

    public void A(vp9 vp9Var) {
    }

    public void y(vp9 vp9Var) {
    }

    public void z(vp9 vp9Var) {
    }

    public void t(vp9 vp9Var, int i) {
    }
}
