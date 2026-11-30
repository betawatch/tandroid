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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class wy4 extends mdc {
    public final TextView c0;
    public final FrameLayout d0;
    public Drawable e0;
    public Drawable f0;
    public TL_stories.Boost g0;
    public final ly2 h0;

    public wy4(Context context) {
        super(context, 0, 0, false);
        this.h0 = new ly2(getContext());
        this.d0 = new FrameLayout(getContext());
        TextView textView = new TextView(getContext());
        this.c0 = textView;
        textView.setTextColor(pqb.v0(pqb.G6, this.E));
        this.c0.setTypeface(gl.o());
        this.c0.setTextSize(12.0f);
        this.c0.setGravity(17);
        this.d0.addView(this.c0, que.c(22.0f, -2));
        this.d0.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        FrameLayout frameLayout = this.d0;
        boolean z = sc6.a0;
        addView(frameLayout, que.d(-2, -2.0f, (z ? 3 : 5) | 48, z ? 9 : 0, 9.0f, z ? 0 : 9, 0.0f));
    }

    private void setAvatarColorByMonths(int i) {
        rb0 rb0Var = this.F;
        if (i == 12) {
            rb0Var.h(-31392, -2796986);
        } else if (i == 6) {
            rb0Var.h(-10703110, -12481584);
        } else {
            rb0Var.h(-6631068, -11945404);
        }
    }

    public TL_stories.Boost getBoost() {
        return this.g0;
    }

    @Override // mdc, android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.T) {
            canvas.drawLine(sc6.a0 ? 0.0f : gl.M(70.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (sc6.a0 ? gl.M(70.0f) : 0), getMeasuredHeight() - 1, pqb.j0);
        }
    }

    public void setStatus(TL_stories.Boost boost) {
        this.g0 = boost;
        boolean z = boost.gift;
        FrameLayout frameLayout = this.d0;
        TextView textView = this.c0;
        qoa qoaVar = this.b;
        if (z || boost.giveaway) {
            frameLayout.setVisibility(0);
            int i = ((boost.expires - boost.date) / 30) / 86400;
            long j = boost.stars;
            mb0 mb0Var = this.a;
            rb0 rb0Var = this.F;
            if (j > 0) {
                qoaVar.l(sc6.G((int) j, "BoostingBoostStars", new Object[0]), false);
                rb0Var.f(26);
                mb0Var.g(null, rb0Var);
                qoaVar.i(null);
            } else if (boost.unclaimed) {
                qoaVar.l(sc6.M0(2131753162, null), false);
                rb0Var.f(18);
                setAvatarColorByMonths(i);
                mb0Var.g(null, rb0Var);
                qoaVar.i(null);
            } else if (boost.user_id == -1) {
                qoaVar.l(sc6.M0(2131753163, null), false);
                rb0Var.f(19);
                setAvatarColorByMonths(i);
                mb0Var.g(null, rb0Var);
                qoaVar.i(null);
            }
            String format = sc6.D0().n0().format(new Date(boost.expires * 1000));
            long j2 = boost.stars;
            qoa qoaVar2 = this.c;
            if (j2 > 0) {
                qoaVar2.l(sc6.a0(null, null, 2131753229, format), false);
            } else {
                qoaVar2.l(sc6.a0(null, null, 2131753509, format), false);
            }
            if (boost.gift) {
                if (this.f0 == null) {
                    Drawable drawable = getResources().getDrawable(R.drawable.mini_gift);
                    this.f0 = drawable;
                    drawable.setColorFilter(new PorterDuffColorFilter(-3240417, PorterDuff.Mode.MULTIPLY));
                }
                textView.setTextColor(-3240417);
                textView.setCompoundDrawablesWithIntrinsicBounds(this.f0, (Drawable) null, (Drawable) null, (Drawable) null);
                textView.setCompoundDrawablePadding(gl.M(4.0f));
                textView.setText(sc6.M0(2131753486, null));
                frameLayout.setBackground(pqb.c0(gl.M(12.0f), gl.M(12.0f), pqb.p1(0.2f, -3240417)));
            }
            if (boost.giveaway) {
                if (this.e0 == null) {
                    Drawable drawable2 = getResources().getDrawable(R.drawable.mini_giveaway);
                    this.e0 = drawable2;
                    drawable2.setColorFilter(new PorterDuffColorFilter(-13397548, PorterDuff.Mode.MULTIPLY));
                }
                textView.setTextColor(-13397548);
                textView.setCompoundDrawablesWithIntrinsicBounds(this.e0, (Drawable) null, (Drawable) null, (Drawable) null);
                textView.setCompoundDrawablePadding(gl.M(4.0f));
                textView.setText(sc6.M0(2131753477, null));
                frameLayout.setBackground(pqb.c0(gl.M(12.0f), gl.M(12.0f), pqb.p1(0.2f, -13397548)));
            }
        } else {
            frameLayout.setVisibility(8);
        }
        int i2 = boost.multiplier;
        if (i2 > 0) {
            String valueOf = String.valueOf(i2);
            ly2 ly2Var = this.h0;
            ly2Var.c = valueOf;
            ly2Var.e = ly2Var.b.measureText(valueOf);
            ly2Var.invalidateSelf();
            qoaVar.i(ly2Var);
        } else {
            qoaVar.i(null);
        }
        if (frameLayout.getVisibility() != 0) {
            qoaVar.setPadding(0, qoaVar.getPaddingTop(), 0, qoaVar.getPaddingBottom());
        } else {
            int M = gl.M(22.0f) + ((int) textView.getPaint().measureText(textView.getText().toString()));
            qoaVar.setPadding(sc6.a0 ? M : 0, qoaVar.getPaddingTop(), sc6.a0 ? 0 : M, qoaVar.getPaddingBottom());
        }
    }
}
