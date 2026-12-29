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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class y45 extends q9f {
    public final TextView f0;
    public final FrameLayout g0;
    public Drawable h0;
    public Drawable i0;
    public TL_stories.Boost j0;
    public final zz2 k0;

    public y45(Context context) {
        super(context, 0, 0, false);
        this.k0 = new zz2(getContext());
        this.g0 = new FrameLayout(getContext());
        TextView textView = new TextView(getContext());
        this.f0 = textView;
        textView.setTextColor(yle.u0(yle.A6, this.H));
        this.f0.setTypeface(nm.o());
        this.f0.setTextSize(12.0f);
        this.f0.setGravity(17);
        this.g0.addView(this.f0, euh.c(22.0f, -2));
        this.g0.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
        FrameLayout frameLayout = this.g0;
        boolean z = fj6.a0;
        addView(frameLayout, euh.d(-2, -2.0f, (z ? 3 : 5) | 48, z ? 9 : 0, 9.0f, z ? 0 : 9, 0.0f));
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

    @Override // q9f, android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.W) {
            canvas.drawLine(fj6.a0 ? 0.0f : nm.M(70.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (fj6.a0 ? nm.M(70.0f) : 0), getMeasuredHeight() - 1, yle.h0);
        }
    }

    public void setStatus(TL_stories.Boost boost) {
        this.j0 = boost;
        boolean z = boost.gift;
        FrameLayout frameLayout = this.g0;
        TextView textView = this.f0;
        bwa bwaVar = this.b;
        if (z || boost.giveaway) {
            frameLayout.setVisibility(0);
            int i = ((boost.expires - boost.date) / 30) / 86400;
            long j = boost.stars;
            od0 od0Var = this.a;
            sd0 sd0Var = this.I;
            if (j > 0) {
                bwaVar.l(fj6.G((int) j, "BoostingBoostStars", new Object[0]), false);
                sd0Var.f(26);
                od0Var.g(null, sd0Var);
                bwaVar.i(null);
            } else if (boost.unclaimed) {
                bwaVar.l(fj6.M0(2131753132, null), false);
                sd0Var.f(18);
                setAvatarColorByMonths(i);
                od0Var.g(null, sd0Var);
                bwaVar.i(null);
            } else if (boost.user_id == -1) {
                bwaVar.l(fj6.M0(2131753133, null), false);
                sd0Var.f(19);
                setAvatarColorByMonths(i);
                od0Var.g(null, sd0Var);
                bwaVar.i(null);
            }
            String format = fj6.D0().n0().format(new Date(boost.expires * 1000));
            long j2 = boost.stars;
            bwa bwaVar2 = this.c;
            if (j2 > 0) {
                bwaVar2.l(fj6.a0(null, null, 2131753199, format), false);
            } else {
                bwaVar2.l(fj6.a0(null, null, 2131753479, format), false);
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
                textView.setText(fj6.M0(2131753456, null));
                frameLayout.setBackground(yle.a0(nm.M(12.0f), nm.M(12.0f), yle.q1(0.2f, -3240417)));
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
                textView.setText(fj6.M0(2131753447, null));
                frameLayout.setBackground(yle.a0(nm.M(12.0f), nm.M(12.0f), yle.q1(0.2f, -13397548)));
            }
        } else {
            frameLayout.setVisibility(8);
        }
        int i2 = boost.multiplier;
        if (i2 > 0) {
            String valueOf = String.valueOf(i2);
            zz2 zz2Var = this.k0;
            zz2Var.c = valueOf;
            zz2Var.e = zz2Var.b.measureText(valueOf);
            zz2Var.invalidateSelf();
            bwaVar.i(zz2Var);
        } else {
            bwaVar.i(null);
        }
        if (frameLayout.getVisibility() != 0) {
            bwaVar.setPadding(0, bwaVar.getPaddingTop(), 0, bwaVar.getPaddingBottom());
        } else {
            int M = nm.M(22.0f) + ((int) nu8.e(textView, textView.getPaint()));
            bwaVar.setPadding(fj6.a0 ? M : 0, bwaVar.getPaddingTop(), fj6.a0 ? 0 : M, bwaVar.getPaddingBottom());
        }
    }
}
