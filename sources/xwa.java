// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class xwa extends FrameLayout {
    public final View a;
    public final p5b b;
    public final p5b c;
    public final x79 d;
    public boolean e;
    public AnimatorSet f;
    public final Paint h;
    public final RectF n;
    public final /* synthetic */ jxa r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xwa(jxa jxaVar, Context context) {
        super(context);
        this.r = jxaVar;
        final byte b = 1;
        this.h = new Paint(1);
        this.n = new RectF();
        View view = new View(context);
        this.a = view;
        int M = cn.M(18.0f);
        int i = l8c.I5;
        int i2 = jxa.S2;
        Drawable Z = l8c.Z(M, l8c.u0(i, jxaVar.K0));
        j9c M2 = n9c.M(i);
        h8c h8cVar = jxaVar.K0;
        view.setBackground(Z);
        n9c.j(view, Z, M2, null, h8cVar);
        addView(view, mgf.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        x79 x79Var = new x79((byte) 8, context, this);
        this.d = x79Var;
        addView(x79Var, mgf.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        p5b p5bVar = new p5b(context);
        this.c = p5bVar;
        int i3 = l8c.Wg;
        n9c.W(p5bVar, i3, jxaVar.K0);
        p5bVar.setTextSize(13);
        p5bVar.setLeftDrawable(R.drawable.msg_tabs_mic1);
        final byte b2 = 0;
        p5bVar.l(xo6.M0(2131742817, null), false);
        p5bVar.setGravity(17);
        addView(p5bVar, mgf.d(-1, -1.0f, 51, 14.0f, 0.0f, 0.0f, 0.0f));
        p5bVar.setOnClickListener(new View.OnClickListener(this) { // from class: ixa
            public final /* synthetic */ xwa b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b2;
                xwa xwaVar = this.b;
                switch (b3) {
                    case 0:
                        xwaVar.a(0);
                        break;
                    default:
                        xwaVar.a(1);
                        break;
                }
            }
        });
        p5b p5bVar2 = new p5b(context);
        this.b = p5bVar2;
        n9c.W(p5bVar2, i3, jxaVar.K0);
        p5bVar2.setTextSize(13);
        p5bVar2.setLeftDrawable(R.drawable.msg_tabs_mic2);
        p5bVar2.l(xo6.M0(2131742816, null), false);
        p5bVar2.setGravity(17);
        addView(p5bVar2, mgf.d(-1, -1.0f, 51, 0.0f, 0.0f, 14.0f, 0.0f));
        p5bVar2.setOnClickListener(new View.OnClickListener(this) { // from class: ixa
            public final /* synthetic */ xwa b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b;
                xwa xwaVar = this.b;
                switch (b3) {
                    case 0:
                        xwaVar.a(0);
                        break;
                    default:
                        xwaVar.a(1);
                        break;
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(int i) {
        if (this.e == i) {
            return;
        }
        this.e = i;
        AnimatorSet animatorSet = this.f;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.f = animatorSet2;
        boolean z = this.e;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this.d, (Property<x79, Float>) View.TRANSLATION_X, !z ? 0.0f : r1.getMeasuredWidth()));
        this.f.setDuration(180L);
        this.f.setInterpolator(m93.g);
        this.f.addListener(new j59(this, (byte) 22));
        this.f.start();
        this.r.R0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = (View.MeasureSpec.getSize(i) - cn.M(28.0f)) / 2;
        ((FrameLayout.LayoutParams) this.c.getLayoutParams()).width = size;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        layoutParams.width = size;
        layoutParams.leftMargin = cn.M(14.0f) + size;
        x79 x79Var = this.d;
        ((FrameLayout.LayoutParams) x79Var.getLayoutParams()).width = size;
        AnimatorSet animatorSet = this.f;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        x79Var.setTranslationX(!this.e ? 0.0f : r2.width);
        super.onMeasure(i, i2);
    }
}
