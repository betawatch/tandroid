// default package

import android.content.Context;
import android.os.Trace;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.List;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public abstract class yd9 {
    public final zd9 a = new zd9();
    public boolean b = false;

    public void B(ae9 ae9Var) {
        this.a.registerObserver(ae9Var);
    }

    public final void C(boolean z) {
        if (this.a.a()) {
            xob.c("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
        } else {
            this.b = z;
        }
    }

    public final ue9 a(ViewGroup viewGroup, int i) {
        try {
            int i2 = z8c.a;
            Trace.beginSection("RV CreateView");
            ue9 x = x(viewGroup, i);
            if (x.a.getParent() != null) {
                throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
            }
            x.f = i;
            Trace.endSection();
            return x;
        } catch (Throwable th) {
            int i3 = z8c.a;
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

    public void w(ue9 ue9Var, int i, List list) {
        t(ue9Var, i);
    }

    public ue9 x(ViewGroup viewGroup, int i) {
        Context context = viewGroup.getContext();
        aq0 aq0Var = new aq0(context);
        aq0Var.setOrientation(0);
        aq0Var.setPadding(pl.M(16.0f), pl.M(8.0f), pl.M(16.0f), pl.M(8.0f));
        xb xbVar = new xb(context, (byte) 13);
        aq0Var.b = xbVar;
        rt7.i(xbVar);
        xbVar.setTextSize(1, 16.0f);
        int i2 = lvb.G6;
        jwb.X(xbVar, i2, null);
        xbVar.setTag(Integer.valueOf(i2));
        xbVar.setMaxLines(2);
        xbVar.setEllipsize(TextUtils.TruncateAt.END);
        aq0Var.addView(xbVar, j0f.q(-1, -2, 1.0f, 16, 0, 0, pl.M(8.0f), 0));
        TextView textView = new TextView(context);
        aq0Var.a = textView;
        textView.setTextSize(1, 14.0f);
        int i3 = lvb.y6;
        jwb.X(textView, i3, null);
        textView.setTag(Integer.valueOf(i3));
        aq0Var.addView(textView, j0f.p(-2, -2, 0.0f, 16));
        aq0Var.setLayoutParams(new ge9(-1, -2));
        return new dd9(aq0Var);
    }

    public void A(ue9 ue9Var) {
    }

    public void y(ue9 ue9Var) {
    }

    public void z(ue9 ue9Var) {
    }

    public void t(ue9 ue9Var, int i) {
    }
}
