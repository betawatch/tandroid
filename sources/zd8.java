// default package

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class zd8 extends FrameLayout {
    public ne0 a;
    public FrameLayout b;
    public qh2 c;
    public TextView d;
    public yd8 e;
    public int f;
    public int h;

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.c.b(etb.W9, etb.X9, etb.V9);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.f + this.h, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(this.f, TLObject.FLAG_30));
    }

    public void setImage(rr6 rr6Var) {
        yd8 yd8Var = this.e;
        ne0 ne0Var = this.a;
        Drawable drawable = getResources().getDrawable(R.drawable.nophotos);
        String str = rr6Var.c;
        int i = rr6Var.C;
        if (str != null) {
            ne0Var.p(str, null, drawable);
            return;
        }
        if (rr6Var.I == null) {
            ne0Var.setImageDrawable(drawable);
            return;
        }
        ne0Var.s(rr6Var.J, rr6Var.K, true);
        if (rr6Var.d()) {
            yd8Var.setVisibility(4);
            setContentDescription(ue6.M0(2131753947, null));
            StringBuilder l = nm9.l(i, "thumb://", ":");
            l.append(rr6Var.I);
            ne0Var.p(l.toString(), null, drawable);
            return;
        }
        if (!rr6Var.b) {
            yd8Var.setVisibility(4);
            setContentDescription(ue6.M0(2131753933, null));
            StringBuilder l2 = nm9.l(i, "thumb://", ":");
            l2.append(rr6Var.I);
            ne0Var.p(l2.toString(), null, drawable);
            return;
        }
        yd8Var.setVisibility(0);
        this.d.setText(gl.h0(rr6Var.E, false, false));
        setContentDescription(ue6.M0(2131753918, null) + ", " + ue6.z(rr6Var.E));
        ne0Var.p("vthumb://" + i + ":" + rr6Var.I, null, drawable);
    }

    public void setNum(int i) {
        this.c.setNum(i);
    }

    public void setImage(vr6 vr6Var) {
        ne0 ne0Var = this.a;
        Drawable drawable = getResources().getDrawable(R.drawable.nophotos);
        TLRPC.PhotoSize photoSize = vr6Var.M;
        if (photoSize != null) {
            ne0Var.n(iq5.i(photoSize, vr6Var.K), null, drawable, vr6Var);
            return;
        }
        TLRPC.PhotoSize photoSize2 = vr6Var.L;
        if (photoSize2 != null) {
            ne0Var.n(iq5.i(photoSize2, vr6Var.K), "80_80", drawable, vr6Var);
            return;
        }
        String str = vr6Var.c;
        if (str != null) {
            ne0Var.p(str, null, drawable);
            return;
        }
        String str2 = vr6Var.D;
        if (str2 != null && str2.length() > 0) {
            ne0Var.p(vr6Var.D, null, drawable);
        } else if (z77.W2(vr6Var.J)) {
            ne0Var.n(iq5.c(ud4.x(vr6Var.J.thumbs, or7.q5, false, null, false), vr6Var.J), null, drawable, vr6Var);
        } else {
            ne0Var.setImageDrawable(drawable);
        }
    }
}
