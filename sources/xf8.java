// default package

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class xf8 extends FrameLayout {
    public bf0 a;
    public FrameLayout b;
    public di2 c;
    public TextView d;
    public wf8 e;
    public int f;
    public int h;

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.c.b(lvb.W9, lvb.X9, lvb.V9);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.f + this.h, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(this.f, TLObject.FLAG_30));
    }

    public void setImage(ws6 ws6Var) {
        wf8 wf8Var = this.e;
        bf0 bf0Var = this.a;
        Drawable drawable = getResources().getDrawable(R.drawable.nophotos);
        String str = ws6Var.c;
        int i = ws6Var.C;
        if (str != null) {
            bf0Var.p(str, null, drawable);
            return;
        }
        if (ws6Var.I == null) {
            bf0Var.setImageDrawable(drawable);
            return;
        }
        bf0Var.s(ws6Var.J, ws6Var.K, true);
        if (ws6Var.d()) {
            wf8Var.setVisibility(4);
            setContentDescription(ag6.M0(2131753947, null));
            StringBuilder l = io9.l(i, "thumb://", ":");
            l.append(ws6Var.I);
            bf0Var.p(l.toString(), null, drawable);
            return;
        }
        if (!ws6Var.b) {
            wf8Var.setVisibility(4);
            setContentDescription(ag6.M0(2131753933, null));
            StringBuilder l2 = io9.l(i, "thumb://", ":");
            l2.append(ws6Var.I);
            bf0Var.p(l2.toString(), null, drawable);
            return;
        }
        wf8Var.setVisibility(0);
        this.d.setText(pl.h0(ws6Var.E, false, false));
        setContentDescription(ag6.M0(2131753918, null) + ", " + ag6.z(ws6Var.E));
        bf0Var.p("vthumb://" + i + ":" + ws6Var.I, null, drawable);
    }

    public void setNum(int i) {
        this.c.setNum(i);
    }

    public void setImage(at6 at6Var) {
        bf0 bf0Var = this.a;
        Drawable drawable = getResources().getDrawable(R.drawable.nophotos);
        TLRPC.PhotoSize photoSize = at6Var.M;
        if (photoSize != null) {
            bf0Var.n(lr5.i(photoSize, at6Var.K), null, drawable, at6Var);
            return;
        }
        TLRPC.PhotoSize photoSize2 = at6Var.L;
        if (photoSize2 != null) {
            bf0Var.n(lr5.i(photoSize2, at6Var.K), "80_80", drawable, at6Var);
            return;
        }
        String str = at6Var.c;
        if (str != null) {
            bf0Var.p(str, null, drawable);
            return;
        }
        String str2 = at6Var.D;
        if (str2 != null && str2.length() > 0) {
            bf0Var.p(at6Var.D, null, drawable);
        } else if (e97.X2(at6Var.J)) {
            bf0Var.n(lr5.c(ze4.x(at6Var.J.thumbs, rt7.q5, false, null, false), at6Var.J), null, drawable, at6Var);
        } else {
            bf0Var.setImageDrawable(drawable);
        }
    }
}
