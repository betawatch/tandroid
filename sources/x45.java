// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.Date;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class x45 extends y5f {
    public final TextView f0;
    public final FrameLayout g0;
    public Drawable h0;
    public Drawable i0;
    public TL_stories.Boost j0;
    public final xz2 k0;

    public x45(Context context) {
        super(context, 0, 0, false);
        this.k0 = new xz2(getContext());
        this.g0 = new FrameLayout(getContext());
        TextView textView = new TextView(getContext());
        this.f0 = textView;
        textView.setTextColor(aje.u0(aje.A6, this.H));
        this.f0.setTypeface(nm.o());
        this.f0.setTextSize(12.0f);
        this.f0.setGravity(17);
        this.g0.addView(this.f0, nqh.c(22.0f, -2));
        this.g0.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
        FrameLayout frameLayout = this.g0;
        boolean z = ki6.a0;
        addView(frameLayout, nqh.d(-2, -2.0f, (z ? 3 : 5) | 48, z ? 9 : 0, 9.0f, z ? 0 : 9, 0.0f));
    }

    private void setAvatarColorByMonths(int i) {
        sd0 sd0Var = this.I;
        if (i == 12) {
            sd0Var.h(-31392, -2796986);
        } else if (i == 6) {
            sd0Var.h(-10703110, -12481584);
        } else {
            sd0Var.h(-6631068, -11945404);
        }
    }

    public TL_stories.Boost getBoost() {
        return this.j0;
    }

    @Override // y5f, android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.W) {
            canvas.drawLine(ki6.a0 ? 0.0f : nm.M(70.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ki6.a0 ? nm.M(70.0f) : 0), getMeasuredHeight() - 1, aje.h0);
        }
    }

    public void setStatus(TL_stories.Boost boost) {
        this.j0 = boost;
        boolean z = boost.gift;
        FrameLayout frameLayout = this.g0;
        TextView textView = this.f0;
        hua huaVar = this.b;
        if (z || boost.giveaway) {
            frameLayout.setVisibility(0);
            int i = ((boost.expires - boost.date) / 30) / 86400;
            long j = boost.stars;
            od0 od0Var = this.a;
            sd0 sd0Var = this.I;
            if (j > 0) {
                huaVar.l(ki6.G((int) j, "BoostingBoostStars", new Object[0]), false);
                sd0Var.f(26);
                od0Var.g(null, sd0Var);
                huaVar.i(null);
            } else if (boost.unclaimed) {
                huaVar.l(ki6.M0(2131753132, null), false);
                sd0Var.f(18);
                setAvatarColorByMonths(i);
                od0Var.g(null, sd0Var);
                huaVar.i(null);
            } else if (boost.user_id == -1) {
                huaVar.l(ki6.M0(2131753133, null), false);
                sd0Var.f(19);
                setAvatarColorByMonths(i);
                od0Var.g(null, sd0Var);
                huaVar.i(null);
            }
            String format = ki6.D0().n0().format(new Date(boost.expires * 1000));
            long j2 = boost.stars;
            hua huaVar2 = this.c;
            if (j2 > 0) {
                huaVar2.l(ki6.a0(null, null, 2131753199, format), false);
            } else {
                huaVar2.l(ki6.a0(null, null, 2131753479, format), false);
            }
            if (boost.gift) {
                if (this.i0 == null) {
                    Drawable drawable = getResources().getDrawable(R.drawable.mini_gift);
                    this.i0 = drawable;
                    drawable.setColorFilter(new PorterDuffColorFilter(-3240417, PorterDuff.Mode.MULTIPLY));
                }
                textView.setTextColor(-3240417);
                textView.setCompoundDrawablesWithIntrinsicBounds(this.i0, (Drawable) null, (Drawable) null, (Drawable) null);
                textView.setCompoundDrawablePadding(nm.M(4.0f));
                textView.setText(ki6.M0(2131753456, null));
                frameLayout.setBackground(aje.a0(nm.M(12.0f), nm.M(12.0f), aje.q1(0.2f, -3240417)));
            }
            if (boost.giveaway) {
                if (this.h0 == null) {
                    Drawable drawable2 = getResources().getDrawable(R.drawable.mini_giveaway);
                    this.h0 = drawable2;
                    drawable2.setColorFilter(new PorterDuffColorFilter(-13397548, PorterDuff.Mode.MULTIPLY));
                }
                textView.setTextColor(-13397548);
                textView.setCompoundDrawablesWithIntrinsicBounds(this.h0, (Drawable) null, (Drawable) null, (Drawable) null);
                textView.setCompoundDrawablePadding(nm.M(4.0f));
                textView.setText(ki6.M0(2131753447, null));
                frameLayout.setBackground(aje.a0(nm.M(12.0f), nm.M(12.0f), aje.q1(0.2f, -13397548)));
            }
        } else {
            frameLayout.setVisibility(8);
        }
        int i2 = boost.multiplier;
        if (i2 > 0) {
            String valueOf = String.valueOf(i2);
            xz2 xz2Var = this.k0;
            xz2Var.c = valueOf;
            xz2Var.e = xz2Var.b.measureText(valueOf);
            xz2Var.invalidateSelf();
            huaVar.i(xz2Var);
        } else {
            huaVar.i(null);
        }
        if (frameLayout.getVisibility() != 0) {
            huaVar.setPadding(0, huaVar.getPaddingTop(), 0, huaVar.getPaddingBottom());
        } else {
            int M = nm.M(22.0f) + ((int) vs8.e(textView, textView.getPaint()));
            huaVar.setPadding(ki6.a0 ? M : 0, huaVar.getPaddingTop(), ki6.a0 ? 0 : M, huaVar.getPaddingBottom());
        }
    }
}
