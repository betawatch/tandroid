// default package

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class xb8 extends FrameLayout {
    public df0 a;
    public FrameLayout b;
    public vh2 c;
    public TextView d;
    public wb8 e;
    public int f;
    public int h;

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.c.b(brb.W9, brb.X9, brb.V9);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.f + this.h, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(this.f, TLObject.FLAG_30));
    }

    public void setImage(lq6 lq6Var) {
        wb8 wb8Var = this.e;
        df0 df0Var = this.a;
        Drawable drawable = getResources().getDrawable(R.drawable.nophotos);
        String str = lq6Var.c;
        int i = lq6Var.C;
        if (str != null) {
            df0Var.p(str, null, drawable);
            return;
        }
        if (lq6Var.I == null) {
            df0Var.setImageDrawable(drawable);
            return;
        }
        df0Var.s(lq6Var.J, lq6Var.K, true);
        if (lq6Var.d()) {
            wb8Var.setVisibility(4);
            setContentDescription(nd6.M0(2131753923, null));
            StringBuilder m = mk9.m(i, "thumb://", ":");
            m.append(lq6Var.I);
            df0Var.p(m.toString(), null, drawable);
            return;
        }
        if (!lq6Var.b) {
            wb8Var.setVisibility(4);
            setContentDescription(nd6.M0(2131753909, null));
            StringBuilder m2 = mk9.m(i, "thumb://", ":");
            m2.append(lq6Var.I);
            df0Var.p(m2.toString(), null, drawable);
            return;
        }
        wb8Var.setVisibility(0);
        this.d.setText(hm.g0(lq6Var.E, false, false));
        setContentDescription(nd6.M0(2131753894, null) + ", " + nd6.z(lq6Var.E));
        df0Var.p("vthumb://" + i + ":" + lq6Var.I, null, drawable);
    }

    public void setNum(int i) {
        this.c.setNum(i);
    }

    public void setImage(pq6 pq6Var) {
        df0 df0Var = this.a;
        Drawable drawable = getResources().getDrawable(R.drawable.nophotos);
        TLRPC.PhotoSize photoSize = pq6Var.M;
        if (photoSize != null) {
            df0Var.n(ep5.i(photoSize, pq6Var.K), null, drawable, pq6Var);
            return;
        }
        TLRPC.PhotoSize photoSize2 = pq6Var.L;
        if (photoSize2 != null) {
            df0Var.n(ep5.i(photoSize2, pq6Var.K), "80_80", drawable, pq6Var);
            return;
        }
        String str = pq6Var.c;
        if (str != null) {
            df0Var.p(str, null, drawable);
            return;
        }
        String str2 = pq6Var.D;
        if (str2 != null && str2.length() > 0) {
            df0Var.p(pq6Var.D, null, drawable);
        } else if (s67.W2(pq6Var.J)) {
            df0Var.n(ep5.c(ad4.w(pq6Var.J.thumbs, op7.q5, false, null, false), pq6Var.J), null, drawable, pq6Var);
        } else {
            df0Var.setImageDrawable(drawable);
        }
    }
}
