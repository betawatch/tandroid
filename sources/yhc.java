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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class yhc extends ly0 {
    public final Drawable h1;
    public final xhc i1;
    public AnimatorSet j1;
    public final View k1;
    public final LinearLayout l1;
    public int m1;
    public final int[] n1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yhc(Context context, ki0 ki0Var) {
        super(context, false);
        final byte b = 0;
        this.n1 = new int[2];
        setCanceledOnTouchOutside(false);
        this.t0 = false;
        this.u0 = false;
        Drawable e = a10.e(context, R.drawable.sheet_shadow_round);
        this.h1 = e;
        e.setColorFilter(new PorterDuffColorFilter(lvb.w0(null, lvb.h5, false), PorterDuff.Mode.MULTIPLY));
        qfb qfbVar = new qfb((byte) 7, context, this);
        qfbVar.setWillNotDraw(false);
        this.b = qfbVar;
        xhc xhcVar = new xhc(this, context);
        this.i1 = xhcVar;
        final byte b2 = 1;
        xhcVar.setFillViewport(true);
        xhcVar.setWillNotDraw(false);
        xhcVar.setClipToPadding(false);
        xhcVar.setVerticalScrollBarEnabled(false);
        qfbVar.addView(xhcVar, j0f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 130.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.l1 = linearLayout;
        linearLayout.setOrientation(1);
        xhcVar.addView(linearLayout, j0f.x(-1, -2, 51));
        TextView textView = new TextView(context);
        xq8.v(textView, 1, 20.0f);
        int i = lvb.j5;
        textView.setTextColor(lvb.w0(null, i, false));
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setText(ag6.M0(2131754214, null));
        linearLayout.addView(textView, j0f.t(-2, -2, 49, 23, 16, 23, 0));
        TextView textView2 = new TextView(getContext());
        textView2.setTextColor(lvb.w0(null, lvb.r5, false));
        textView2.setTextSize(1, 14.0f);
        textView2.setMovementMethod(new ll((byte) 0));
        int i2 = lvb.k5;
        textView2.setLinkTextColor(lvb.w0(null, i2, false));
        textView2.setText(ag6.a0(null, null, 2131754227, ki0Var.b, Integer.valueOf(ki0Var.a)));
        textView2.setGravity(49);
        linearLayout.addView(textView2, j0f.t(-2, -2, 49, 23, 0, 23, 5));
        String str = ki0Var.c;
        if (!TextUtils.isEmpty(str)) {
            TextView textView3 = new TextView(getContext());
            textView3.setTextColor(lvb.w0(null, i, false));
            textView3.setTextSize(1, 14.0f);
            textView3.setMovementMethod(new ll((byte) 0));
            textView3.setLinkTextColor(lvb.w0(null, i2, false));
            textView3.setText(ux3.m(str, textView3.getPaint().getFontMetricsInt(), false, null, 0));
            rt7.i(textView3);
            textView3.setGravity(51);
            linearLayout.addView(textView3, j0f.t(-2, -2, 51, 23, 15, 23, 0));
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, pl.g1(), 83);
        layoutParams.bottomMargin = pl.M(130.0f);
        View view = new View(context);
        this.k1 = view;
        view.setBackgroundColor(lvb.w0(null, lvb.V5, false));
        view.setAlpha(0.0f);
        view.setTag(1);
        qfbVar.addView(view, layoutParams);
        b61 b61Var = new b61(null, context, true);
        File g = a.a.g();
        if (g != null) {
            b61Var.i(ag6.a0(null, null, 2131754210, new Object[0]), false, true);
            b61Var.setOnClickListener(new npb(this, g, (byte) 11));
        } else {
            b61Var.i(ag6.a0(null, null, 2131754212, new Object[0]), false, true);
            b61Var.setOnClickListener(new View.OnClickListener(this) { // from class: whc
                public final /* synthetic */ yhc b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b3 = b;
                    yhc yhcVar = this.b;
                    switch (b3) {
                        case 0:
                            ((ApplicationLoaderImpl) a.a).getClass();
                            ni0.e().b(false);
                            yhcVar.dismiss();
                            break;
                        default:
                            yhcVar.dismiss();
                            break;
                    }
                }
            });
        }
        qfbVar.addView(b61Var, j0f.d(-1, 48.0f, 87, 20.0f, 0.0f, 20.0f, 60.0f));
        b61 b61Var2 = new b61(null, context, false);
        b61Var2.i(ag6.M0(2131754209, null), false, true);
        b61Var2.setOnClickListener(new View.OnClickListener(this) { // from class: whc
            public final /* synthetic */ yhc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b2;
                yhc yhcVar = this.b;
                switch (b3) {
                    case 0:
                        ((ApplicationLoaderImpl) a.a).getClass();
                        ni0.e().b(false);
                        yhcVar.dismiss();
                        break;
                    default:
                        yhcVar.dismiss();
                        break;
                }
            }
        });
        qfbVar.addView(b61Var2, j0f.d(-1, 48.0f, 87, 20.0f, 4.0f, 20.0f, 8.0f));
    }

    public final void y0(boolean z) {
        Integer num;
        View view = this.k1;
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
        AnimatorSet animatorSet = this.j1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.j1 = animatorSet2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, z ? 1.0f : 0.0f));
        this.j1.setDuration(150L);
        this.j1.addListener(new b8a((byte) 13, this, z));
        this.j1.start();
    }

    @Override // ly0
    public final boolean z() {
        return false;
    }

    public final void z0() {
        View childAt = this.l1.getChildAt(0);
        int[] iArr = this.n1;
        childAt.getLocationInWindow(iArr);
        int max = Math.max(iArr[1] - pl.M(24.0f), 0);
        if (r0.getMeasuredHeight() + iArr[1] <= this.b.getTranslationY() + (this.c.getMeasuredHeight() - pl.M(113.0f))) {
            y0(false);
        } else {
            y0(true);
        }
        if (this.m1 != max) {
            this.m1 = max;
            this.i1.invalidate();
        }
    }
}
