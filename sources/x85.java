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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class x85 extends xde {
    public final TextView f0;
    public final FrameLayout g0;
    public Drawable h0;
    public Drawable i0;
    public TL_stories.Boost j0;
    public final r23 k0;

    public x85(Context context) {
        super(context, 0, 0, false);
        this.k0 = new r23(getContext());
        this.g0 = new FrameLayout(getContext());
        TextView textView = new TextView(getContext());
        this.f0 = textView;
        textView.setTextColor(fqd.u0(fqd.A6, this.H));
        this.f0.setTypeface(an.o());
        this.f0.setTextSize(12.0f);
        this.f0.setGravity(17);
        this.g0.addView(this.f0, hyg.c(22.0f, -2));
        this.g0.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
        FrameLayout frameLayout = this.g0;
        boolean z = oo6.a0;
        addView(frameLayout, hyg.d(-2, -2.0f, (z ? 3 : 5) | 48, z ? 9 : 0, 9.0f, z ? 0 : 9, 0.0f));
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

    @Override // xde, android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.W) {
            canvas.drawLine(oo6.a0 ? 0.0f : an.M(70.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (oo6.a0 ? an.M(70.0f) : 0), getMeasuredHeight() - 1, fqd.h0);
        }
    }

    public void setStatus(TL_stories.Boost boost) {
        this.j0 = boost;
        boolean z = boost.gift;
        FrameLayout frameLayout = this.g0;
        TextView textView = this.f0;
        j4b j4bVar = this.b;
        if (z || boost.giveaway) {
            frameLayout.setVisibility(0);
            int i = ((boost.expires - boost.date) / 30) / 86400;
            long j = boost.stars;
            ee0 ee0Var = this.a;
            je0 je0Var = this.I;
            if (j > 0) {
                j4bVar.l(oo6.G((int) j, "BoostingBoostStars", new Object[0]), false);
                je0Var.f(26);
                ee0Var.g(null, je0Var);
                j4bVar.i(null);
            } else if (boost.unclaimed) {
                j4bVar.l(oo6.M0(2131753132, null), false);
                je0Var.f(18);
                setAvatarColorByMonths(i);
                ee0Var.g(null, je0Var);
                j4bVar.i(null);
            } else if (boost.user_id == -1) {
                j4bVar.l(oo6.M0(2131753133, null), false);
                je0Var.f(19);
                setAvatarColorByMonths(i);
                ee0Var.g(null, je0Var);
                j4bVar.i(null);
            }
            String format = oo6.D0().n0().format(new Date(boost.expires * 1000));
            long j2 = boost.stars;
            j4b j4bVar2 = this.c;
            if (j2 > 0) {
                j4bVar2.l(oo6.a0(null, null, 2131753199, format), false);
            } else {
                j4bVar2.l(oo6.a0(null, null, 2131753479, format), false);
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
                textView.setText(oo6.M0(2131753456, null));
                frameLayout.setBackground(fqd.a0(an.M(12.0f), an.M(12.0f), fqd.q1(0.2f, -3240417)));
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
                textView.setText(oo6.M0(2131753447, null));
                frameLayout.setBackground(fqd.a0(an.M(12.0f), an.M(12.0f), fqd.q1(0.2f, -13397548)));
            }
        } else {
            frameLayout.setVisibility(8);
        }
        int i2 = boost.multiplier;
        if (i2 > 0) {
            String valueOf = String.valueOf(i2);
            r23 r23Var = this.k0;
            r23Var.c = valueOf;
            r23Var.e = r23Var.b.measureText(valueOf);
            r23Var.invalidateSelf();
            j4bVar.i(r23Var);
        } else {
            j4bVar.i(null);
        }
        if (frameLayout.getVisibility() != 0) {
            j4bVar.setPadding(0, j4bVar.getPaddingTop(), 0, j4bVar.getPaddingBottom());
        } else {
            int M = an.M(22.0f) + ((int) g09.e(textView, textView.getPaint()));
            j4bVar.setPadding(oo6.a0 ? M : 0, j4bVar.getPaddingTop(), oo6.a0 ? 0 : M, j4bVar.getPaddingBottom());
        }
    }
}
