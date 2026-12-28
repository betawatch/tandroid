// default package

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class xh8 extends FrameLayout {
    public cg0 a;
    public FrameLayout b;
    public ji2 c;
    public TextView d;
    public wh8 e;
    public int f;
    public int h;

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.c.b(aje.Q9, aje.R9, aje.P9);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.f + this.h, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(this.f, TLObject.FLAG_30));
    }

    public void setImage(uu6 uu6Var) {
        wh8 wh8Var = this.e;
        cg0 cg0Var = this.a;
        Drawable drawable = getResources().getDrawable(R.drawable.nophotos);
        String str = uu6Var.c;
        int i = uu6Var.C;
        if (str != null) {
            cg0Var.p(str, null, drawable);
            return;
        }
        if (uu6Var.I == null) {
            cg0Var.setImageDrawable(drawable);
            return;
        }
        cg0Var.s(uu6Var.J, uu6Var.K, true);
        if (uu6Var.d()) {
            wh8Var.setVisibility(4);
            setContentDescription(ki6.M0(2131753915, null));
            StringBuilder m = emb.m(i, "thumb://", ":");
            m.append(uu6Var.I);
            cg0Var.p(m.toString(), null, drawable);
            return;
        }
        if (!uu6Var.b) {
            wh8Var.setVisibility(4);
            setContentDescription(ki6.M0(2131753901, null));
            StringBuilder m2 = emb.m(i, "thumb://", ":");
            m2.append(uu6Var.I);
            cg0Var.p(m2.toString(), null, drawable);
            return;
        }
        wh8Var.setVisibility(0);
        this.d.setText(nm.h0(uu6Var.E, false, false));
        setContentDescription(ki6.M0(2131753886, null) + ", " + ki6.z(uu6Var.E));
        cg0Var.p("vthumb://" + i + ":" + uu6Var.I, null, drawable);
    }

    public void setNum(int i) {
        this.c.setNum(i);
    }

    public void setImage(yu6 yu6Var) {
        cg0 cg0Var = this.a;
        Drawable drawable = getResources().getDrawable(R.drawable.nophotos);
        TLRPC.PhotoSize photoSize = yu6Var.M;
        if (photoSize != null) {
            cg0Var.m(yt5.i(photoSize, yu6Var.K), null, drawable, yu6Var);
            return;
        }
        TLRPC.PhotoSize photoSize2 = yu6Var.L;
        if (photoSize2 != null) {
            cg0Var.m(yt5.i(photoSize2, yu6Var.K), "80_80", drawable, yu6Var);
            return;
        }
        String str = yu6Var.c;
        if (str != null) {
            cg0Var.p(str, null, drawable);
            return;
        }
        String str2 = yu6Var.D;
        if (str2 != null && str2.length() > 0) {
            cg0Var.p(yu6Var.D, null, drawable);
        } else if (xa7.j3(yu6Var.J)) {
            cg0Var.m(yt5.c(og4.y(yu6Var.J.thumbs, yv7.q5, false, null, false), yu6Var.J), null, drawable, yu6Var);
        } else {
            cg0Var.setImageDrawable(drawable);
        }
    }
}
