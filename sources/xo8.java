// default package

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class xo8 extends FrameLayout {
    public xf0 a;
    public FrameLayout b;
    public ck2 c;
    public TextView d;
    public wo8 e;
    public int f;
    public int h;

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.c.b(j6c.Q9, j6c.R9, j6c.P9);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.f + this.h, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(this.f, TLObject.FLAG_30));
    }

    public void setImage(p07 p07Var) {
        wo8 wo8Var = this.e;
        xf0 xf0Var = this.a;
        Drawable drawable = getResources().getDrawable(R.drawable.nophotos);
        String str = p07Var.c;
        int i = p07Var.C;
        if (str != null) {
            xf0Var.p(str, null, drawable);
            return;
        }
        if (p07Var.I == null) {
            xf0Var.setImageDrawable(drawable);
            return;
        }
        xf0Var.s(p07Var.J, p07Var.K, true);
        if (p07Var.d()) {
            wo8Var.setVisibility(4);
            setContentDescription(on6.M0(2131753947, null));
            StringBuilder m = le9.m(i, "thumb://", ":");
            m.append(p07Var.I);
            xf0Var.p(m.toString(), null, drawable);
            return;
        }
        if (!p07Var.b) {
            wo8Var.setVisibility(4);
            setContentDescription(on6.M0(2131753933, null));
            StringBuilder m2 = le9.m(i, "thumb://", ":");
            m2.append(p07Var.I);
            xf0Var.p(m2.toString(), null, drawable);
            return;
        }
        wo8Var.setVisibility(0);
        this.d.setText(cm.h0(p07Var.E, false, false));
        setContentDescription(on6.M0(2131753918, null) + ", " + on6.z(p07Var.E));
        xf0Var.p("vthumb://" + i + ":" + p07Var.I, null, drawable);
    }

    public void setNum(int i) {
        this.c.setNum(i);
    }

    public void setImage(t07 t07Var) {
        xf0 xf0Var = this.a;
        Drawable drawable = getResources().getDrawable(R.drawable.nophotos);
        TLRPC.PhotoSize photoSize = t07Var.M;
        if (photoSize != null) {
            xf0Var.m(qy5.i(photoSize, t07Var.K), null, drawable, t07Var);
            return;
        }
        TLRPC.PhotoSize photoSize2 = t07Var.L;
        if (photoSize2 != null) {
            xf0Var.m(qy5.i(photoSize2, t07Var.K), "80_80", drawable, t07Var);
            return;
        }
        String str = t07Var.c;
        if (str != null) {
            xf0Var.p(str, null, drawable);
            return;
        }
        String str2 = t07Var.D;
        if (str2 != null && str2.length() > 0) {
            xf0Var.p(t07Var.D, null, drawable);
        } else if (ug7.b3(t07Var.J)) {
            xf0Var.m(qy5.c(kj4.x(t07Var.J.thumbs, v18.q5, false, null, false), t07Var.J), null, drawable, t07Var);
        } else {
            xf0Var.setImageDrawable(drawable);
        }
    }
}
