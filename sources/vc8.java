// default package

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class vc8 extends FrameLayout {
    public de0 a;
    public FrameLayout b;
    public yg2 c;
    public TextView d;
    public uc8 e;
    public int f;
    public int h;

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.c.b(xrb.W9, xrb.X9, xrb.V9);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.f + this.h, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(this.f, TLObject.FLAG_30));
    }

    public void setImage(uq6 uq6Var) {
        uc8 uc8Var = this.e;
        de0 de0Var = this.a;
        Drawable drawable = getResources().getDrawable(R.drawable.nophotos);
        String str = uq6Var.c;
        int i = uq6Var.C;
        if (str != null) {
            de0Var.p(str, null, drawable);
            return;
        }
        if (uq6Var.I == null) {
            de0Var.setImageDrawable(drawable);
            return;
        }
        de0Var.s(uq6Var.J, uq6Var.K, true);
        if (uq6Var.d()) {
            uc8Var.setVisibility(4);
            setContentDescription(xd6.M0(2131753947, null));
            StringBuilder l = jl9.l(i, "thumb://", ":");
            l.append(uq6Var.I);
            de0Var.p(l.toString(), null, drawable);
            return;
        }
        if (!uq6Var.b) {
            uc8Var.setVisibility(4);
            setContentDescription(xd6.M0(2131753933, null));
            StringBuilder l2 = jl9.l(i, "thumb://", ":");
            l2.append(uq6Var.I);
            de0Var.p(l2.toString(), null, drawable);
            return;
        }
        uc8Var.setVisibility(0);
        this.d.setText(hl.h0(uq6Var.E, false, false));
        setContentDescription(xd6.M0(2131753918, null) + ", " + xd6.z(uq6Var.E));
        de0Var.p("vthumb://" + i + ":" + uq6Var.I, null, drawable);
    }

    public void setNum(int i) {
        this.c.setNum(i);
    }

    public void setImage(yq6 yq6Var) {
        de0 de0Var = this.a;
        Drawable drawable = getResources().getDrawable(R.drawable.nophotos);
        TLRPC.PhotoSize photoSize = yq6Var.M;
        if (photoSize != null) {
            de0Var.n(mp5.i(photoSize, yq6Var.K), null, drawable, yq6Var);
            return;
        }
        TLRPC.PhotoSize photoSize2 = yq6Var.L;
        if (photoSize2 != null) {
            de0Var.n(mp5.i(photoSize2, yq6Var.K), "80_80", drawable, yq6Var);
            return;
        }
        String str = yq6Var.c;
        if (str != null) {
            de0Var.p(str, null, drawable);
            return;
        }
        String str2 = yq6Var.D;
        if (str2 != null && str2.length() > 0) {
            de0Var.p(yq6Var.D, null, drawable);
        } else if (a77.W2(yq6Var.J)) {
            de0Var.n(mp5.c(zc4.x(yq6Var.J.thumbs, lq7.q5, false, null, false), yq6Var.J), null, drawable, yq6Var);
        } else {
            de0Var.setImageDrawable(drawable);
        }
    }
}
