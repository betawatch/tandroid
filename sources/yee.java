// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import org.telegram.messenger.ApplicationLoaderImpl;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class yee extends d01 {
    public final Drawable k1;
    public final xee l1;
    public AnimatorSet m1;
    public final View n1;
    public final LinearLayout o1;
    public int p1;
    public final int[] q1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yee(Context context, ek0 ek0Var) {
        super(context, false);
        final byte b = 0;
        this.q1 = new int[2];
        setCanceledOnTouchOutside(false);
        this.w0 = false;
        this.x0 = false;
        Drawable e = w50.e(context, R.drawable.sheet_shadow_round);
        this.k1 = e;
        e.setColorFilter(new PorterDuffColorFilter(ord.v0(null, ord.b5, false), PorterDuff.Mode.MULTIPLY));
        asb asbVar = new asb((byte) 7, context, this);
        asbVar.setWillNotDraw(false);
        this.b = asbVar;
        xee xeeVar = new xee(this, context);
        this.l1 = xeeVar;
        final byte b2 = 1;
        xeeVar.setFillViewport(true);
        xeeVar.setWillNotDraw(false);
        xeeVar.setClipToPadding(false);
        xeeVar.setVerticalScrollBarEnabled(false);
        asbVar.addView(xeeVar, tzg.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 130.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.o1 = linearLayout;
        linearLayout.setOrientation(1);
        xeeVar.addView(linearLayout, tzg.x(-1, -2, 51));
        TextView textView = new TextView(context);
        g19.w(textView, 1, 20.0f);
        int i = ord.d5;
        textView.setTextColor(ord.v0(null, i, false));
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setText(qo6.M0(2131754182, null));
        linearLayout.addView(textView, tzg.t(-2, -2, 49, 23, 16, 23, 0));
        TextView textView2 = new TextView(getContext());
        textView2.setTextColor(ord.v0(null, ord.l5, false));
        textView2.setTextSize(1, 14.0f);
        textView2.setMovementMethod(new wm((byte) 0));
        int i2 = ord.e5;
        textView2.setLinkTextColor(ord.v0(null, i2, false));
        textView2.setText(qo6.a0(null, null, 2131754195, ek0Var.b, Integer.valueOf(ek0Var.a)));
        textView2.setGravity(49);
        linearLayout.addView(textView2, tzg.t(-2, -2, 49, 23, 0, 23, 5));
        String str = ek0Var.c;
        if (!TextUtils.isEmpty(str)) {
            TextView textView3 = new TextView(getContext());
            textView3.setTextColor(ord.v0(null, i, false));
            textView3.setTextSize(1, 14.0f);
            textView3.setMovementMethod(new wm((byte) 0));
            textView3.setLinkTextColor(ord.v0(null, i2, false));
            textView3.setText(p24.m(str, textView3.getPaint().getFontMetricsInt(), false, null, 0));
            e38.i(textView3);
            textView3.setGravity(51);
            linearLayout.addView(textView3, tzg.t(-2, -2, 51, 23, 15, 23, 0));
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, an.i1(), 83);
        layoutParams.bottomMargin = an.M(130.0f);
        View view = new View(context);
        this.n1 = view;
        view.setBackgroundColor(ord.v0(null, ord.P5, false));
        view.setAlpha(0.0f);
        view.setTag(1);
        asbVar.addView(view, layoutParams);
        z71 z71Var = new z71(null, context, true);
        File g = a.a.g();
        if (g != null) {
            z71Var.i(qo6.a0(null, null, 2131754178, new Object[0]), false, true);
            z71Var.setOnClickListener(new tld(this, g, (byte) 11));
        } else {
            z71Var.i(qo6.a0(null, null, 2131754180, new Object[0]), false, true);
            z71Var.setOnClickListener(new View.OnClickListener(this) { // from class: wee
                public final /* synthetic */ yee b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b3 = b;
                    yee yeeVar = this.b;
                    switch (b3) {
                        case 0:
                            ((ApplicationLoaderImpl) a.a).getClass();
                            hk0.e().b(false);
                            yeeVar.dismiss();
                            break;
                        default:
                            yeeVar.dismiss();
                            break;
                    }
                }
            });
        }
        asbVar.addView(z71Var, tzg.d(-1, 48.0f, 87, 20.0f, 0.0f, 20.0f, 60.0f));
        z71 z71Var2 = new z71(null, context, false);
        z71Var2.i(qo6.M0(2131754177, null), false, true);
        z71Var2.setOnClickListener(new View.OnClickListener(this) { // from class: wee
            public final /* synthetic */ yee b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b2;
                yee yeeVar = this.b;
                switch (b3) {
                    case 0:
                        ((ApplicationLoaderImpl) a.a).getClass();
                        hk0.e().b(false);
                        yeeVar.dismiss();
                        break;
                    default:
                        yeeVar.dismiss();
                        break;
                }
            }
        });
        asbVar.addView(z71Var2, tzg.d(-1, 48.0f, 87, 20.0f, 4.0f, 20.0f, 8.0f));
    }

    public final void A0() {
        View childAt = this.o1.getChildAt(0);
        int[] iArr = this.q1;
        childAt.getLocationInWindow(iArr);
        int max = Math.max(iArr[1] - an.M(24.0f), 0);
        if (r0.getMeasuredHeight() + iArr[1] <= this.b.getTranslationY() + (this.c.getMeasuredHeight() - an.M(113.0f))) {
            z0(false);
        } else {
            z0(true);
        }
        if (this.p1 != max) {
            this.p1 = max;
            this.l1.invalidate();
        }
    }

    @Override // d01
    public final boolean z() {
        return false;
    }

    public final void z0(boolean z) {
        Integer num;
        View view = this.n1;
        Object tag = view.getTag();
        if (z) {
            if (tag == null) {
                return;
            } else {
                num = null;
            }
        } else if (tag != null) {
            return;
        } else {
            num = 1;
        }
        view.setTag(num);
        if (z) {
            view.setVisibility(0);
        }
        AnimatorSet animatorSet = this.m1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.m1 = animatorSet2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, z ? 1.0f : 0.0f));
        this.m1.setDuration(150L);
        this.m1.addListener(new sza((byte) 10, this, z));
        this.m1.start();
    }
}
