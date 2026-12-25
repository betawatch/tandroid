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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class xva extends FrameLayout {
    public final View a;
    public final q4b b;
    public final q4b c;
    public final a79 d;
    public boolean e;
    public AnimatorSet f;
    public final Paint h;
    public final RectF n;
    public final /* synthetic */ jwa r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xva(jwa jwaVar, Context context) {
        super(context);
        this.r = jwaVar;
        final byte b = 1;
        this.h = new Paint(1);
        this.n = new RectF();
        View view = new View(context);
        this.a = view;
        int M = cn.M(18.0f);
        int i = d7c.I5;
        int i2 = jwa.S2;
        Drawable Z = d7c.Z(M, d7c.u0(i, jwaVar.K0));
        b8c M2 = f8c.M(i);
        z6c z6cVar = jwaVar.K0;
        view.setBackground(Z);
        f8c.j(view, Z, M2, null, z6cVar);
        addView(view, eff.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        a79 a79Var = new a79((byte) 8, context, this);
        this.d = a79Var;
        addView(a79Var, eff.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        q4b q4bVar = new q4b(context);
        this.c = q4bVar;
        int i3 = d7c.Wg;
        f8c.W(q4bVar, i3, jwaVar.K0);
        q4bVar.setTextSize(13);
        q4bVar.setLeftDrawable(R.drawable.msg_tabs_mic1);
        final byte b2 = 0;
        q4bVar.l(uo6.M0(2131742820, null), false);
        q4bVar.setGravity(17);
        addView(q4bVar, eff.d(-1, -1.0f, 51, 14.0f, 0.0f, 0.0f, 0.0f));
        q4bVar.setOnClickListener(new View.OnClickListener(this) { // from class: iwa
            public final /* synthetic */ xva b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b2;
                xva xvaVar = this.b;
                switch (b3) {
                    case 0:
                        xvaVar.a(0);
                        break;
                    default:
                        xvaVar.a(1);
                        break;
                }
            }
        });
        q4b q4bVar2 = new q4b(context);
        this.b = q4bVar2;
        f8c.W(q4bVar2, i3, jwaVar.K0);
        q4bVar2.setTextSize(13);
        q4bVar2.setLeftDrawable(R.drawable.msg_tabs_mic2);
        q4bVar2.l(uo6.M0(2131742819, null), false);
        q4bVar2.setGravity(17);
        addView(q4bVar2, eff.d(-1, -1.0f, 51, 0.0f, 0.0f, 14.0f, 0.0f));
        q4bVar2.setOnClickListener(new View.OnClickListener(this) { // from class: iwa
            public final /* synthetic */ xva b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b;
                xva xvaVar = this.b;
                switch (b3) {
                    case 0:
                        xvaVar.a(0);
                        break;
                    default:
                        xvaVar.a(1);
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
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this.d, (Property<a79, Float>) View.TRANSLATION_X, !z ? 0.0f : r1.getMeasuredWidth()));
        this.f.setDuration(180L);
        this.f.setInterpolator(k93.g);
        this.f.addListener(new k49(this, (byte) 22));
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
        a79 a79Var = this.d;
        ((FrameLayout.LayoutParams) a79Var.getLayoutParams()).width = size;
        AnimatorSet animatorSet = this.f;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        a79Var.setTranslationX(!this.e ? 0.0f : r2.width);
        super.onMeasure(i, i2);
    }
}
