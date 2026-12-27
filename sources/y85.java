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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class y85 extends jfe {
    public final TextView f0;
    public final FrameLayout g0;
    public Drawable h0;
    public Drawable i0;
    public TL_stories.Boost j0;
    public final s23 k0;

    public y85(Context context) {
        super(context, 0, 0, false);
        this.k0 = new s23(getContext());
        this.g0 = new FrameLayout(getContext());
        TextView textView = new TextView(getContext());
        this.f0 = textView;
        textView.setTextColor(ord.u0(ord.A6, this.H));
        this.f0.setTypeface(an.o());
        this.f0.setTextSize(12.0f);
        this.f0.setGravity(17);
        this.g0.addView(this.f0, tzg.c(22.0f, -2));
        this.g0.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
        FrameLayout frameLayout = this.g0;
        boolean z = qo6.a0;
        addView(frameLayout, tzg.d(-2, -2.0f, (z ? 3 : 5) | 48, z ? 9 : 0, 9.0f, z ? 0 : 9, 0.0f));
    }

    private void setAvatarColorByMonths(int i) {
        je0 je0Var = this.I;
        if (i == 12) {
            je0Var.h(-31392, -2796986);
        } else if (i == 6) {
            je0Var.h(-10703110, -12481584);
        } else {
            je0Var.h(-6631068, -11945404);
        }
    }

    public TL_stories.Boost getBoost() {
        return this.j0;
    }

    @Override // jfe, android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.W) {
            canvas.drawLine(qo6.a0 ? 0.0f : an.M(70.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (qo6.a0 ? an.M(70.0f) : 0), getMeasuredHeight() - 1, ord.h0);
        }
    }

    public void setStatus(TL_stories.Boost boost) {
        this.j0 = boost;
        boolean z = boost.gift;
        FrameLayout frameLayout = this.g0;
        TextView textView = this.f0;
        i5b i5bVar = this.b;
        if (z || boost.giveaway) {
            frameLayout.setVisibility(0);
            int i = ((boost.expires - boost.date) / 30) / 86400;
            long j = boost.stars;
            ee0 ee0Var = this.a;
            je0 je0Var = this.I;
            if (j > 0) {
                i5bVar.l(qo6.G((int) j, "BoostingBoostStars", new Object[0]), false);
                je0Var.f(26);
                ee0Var.g(null, je0Var);
                i5bVar.i(null);
            } else if (boost.unclaimed) {
                i5bVar.l(qo6.M0(2131753132, null), false);
                je0Var.f(18);
                setAvatarColorByMonths(i);
                ee0Var.g(null, je0Var);
                i5bVar.i(null);
            } else if (boost.user_id == -1) {
                i5bVar.l(qo6.M0(2131753133, null), false);
                je0Var.f(19);
                setAvatarColorByMonths(i);
                ee0Var.g(null, je0Var);
                i5bVar.i(null);
            }
            String format = qo6.D0().n0().format(new Date(boost.expires * 1000));
            long j2 = boost.stars;
            i5b i5bVar2 = this.c;
            if (j2 > 0) {
                i5bVar2.l(qo6.a0(null, null, 2131753199, format), false);
            } else {
                i5bVar2.l(qo6.a0(null, null, 2131753479, format), false);
            }
            if (boost.gift) {
                if (this.i0 == null) {
                    Drawable drawable = getResources().getDrawable(R.drawable.mini_gift);
                    this.i0 = drawable;
                    drawable.setColorFilter(new PorterDuffColorFilter(-3240417, PorterDuff.Mode.MULTIPLY));
                }
                textView.setTextColor(-3240417);
                textView.setCompoundDrawablesWithIntrinsicBounds(this.i0, (Drawable) null, (Drawable) null, (Drawable) null);
                textView.setCompoundDrawablePadding(an.M(4.0f));
                textView.setText(qo6.M0(2131753456, null));
                frameLayout.setBackground(ord.a0(an.M(12.0f), an.M(12.0f), ord.q1(0.2f, -3240417)));
            }
            if (boost.giveaway) {
                if (this.h0 == null) {
                    Drawable drawable2 = getResources().getDrawable(R.drawable.mini_giveaway);
                    this.h0 = drawable2;
                    drawable2.setColorFilter(new PorterDuffColorFilter(-13397548, PorterDuff.Mode.MULTIPLY));
                }
                textView.setTextColor(-13397548);
                textView.setCompoundDrawablesWithIntrinsicBounds(this.h0, (Drawable) null, (Drawable) null, (Drawable) null);
                textView.setCompoundDrawablePadding(an.M(4.0f));
                textView.setText(qo6.M0(2131753447, null));
                frameLayout.setBackground(ord.a0(an.M(12.0f), an.M(12.0f), ord.q1(0.2f, -13397548)));
            }
        } else {
            frameLayout.setVisibility(8);
        }
        int i2 = boost.multiplier;
        if (i2 > 0) {
            String valueOf = String.valueOf(i2);
            s23 s23Var = this.k0;
            s23Var.c = valueOf;
            s23Var.e = s23Var.b.measureText(valueOf);
            s23Var.invalidateSelf();
            i5bVar.i(s23Var);
        } else {
            i5bVar.i(null);
        }
        if (frameLayout.getVisibility() != 0) {
            i5bVar.setPadding(0, i5bVar.getPaddingTop(), 0, i5bVar.getPaddingBottom());
        } else {
            int M = an.M(22.0f) + ((int) g19.e(textView, textView.getPaint()));
            i5bVar.setPadding(qo6.a0 ? M : 0, i5bVar.getPaddingTop(), qo6.a0 ? 0 : M, i5bVar.getPaddingBottom());
        }
    }
}
