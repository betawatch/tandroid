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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class xia extends FrameLayout {
    public final View a;
    public final era b;
    public final era c;
    public final iv8 d;
    public boolean e;
    public AnimatorSet f;
    public final Paint h;
    public final RectF n;
    public final /* synthetic */ jja r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xia(jja jjaVar, Context context) {
        super(context);
        this.r = jjaVar;
        final byte b = 1;
        this.h = new Paint(1);
        this.n = new RectF();
        View view = new View(context);
        this.a = view;
        int M = gl.M(18.0f);
        int i = etb.O5;
        int i2 = jja.P2;
        Drawable b0 = etb.b0(M, etb.v0(i, jjaVar.H0));
        ytb M2 = cub.M(i);
        atb atbVar = jjaVar.H0;
        view.setBackground(b0);
        cub.j(view, b0, M2, null, atbVar);
        addView(view, vxe.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        iv8 iv8Var = new iv8((byte) 7, context, this);
        this.d = iv8Var;
        addView(iv8Var, vxe.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        era eraVar = new era(context);
        this.c = eraVar;
        int i3 = etb.eh;
        cub.W(eraVar, i3, jjaVar.H0);
        eraVar.setTextSize(13);
        eraVar.setLeftDrawable(R.drawable.msg_tabs_mic1);
        final byte b2 = 0;
        eraVar.l(ue6.M0(2131743014, null), false);
        eraVar.setGravity(17);
        addView(eraVar, vxe.d(-1, -1.0f, 51, 14.0f, 0.0f, 0.0f, 0.0f));
        eraVar.setOnClickListener(new View.OnClickListener(this) { // from class: ija
            public final /* synthetic */ xia b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b2;
                xia xiaVar = this.b;
                switch (b3) {
                    case 0:
                        xiaVar.a(0);
                        break;
                    default:
                        xiaVar.a(1);
                        break;
                }
            }
        });
        era eraVar2 = new era(context);
        this.b = eraVar2;
        cub.W(eraVar2, i3, jjaVar.H0);
        eraVar2.setTextSize(13);
        eraVar2.setLeftDrawable(R.drawable.msg_tabs_mic2);
        eraVar2.l(ue6.M0(2131743013, null), false);
        eraVar2.setGravity(17);
        addView(eraVar2, vxe.d(-1, -1.0f, 51, 0.0f, 0.0f, 14.0f, 0.0f));
        eraVar2.setOnClickListener(new View.OnClickListener(this) { // from class: ija
            public final /* synthetic */ xia b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b;
                xia xiaVar = this.b;
                switch (b3) {
                    case 0:
                        xiaVar.a(0);
                        break;
                    default:
                        xiaVar.a(1);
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
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this.d, (Property<iv8, Float>) View.TRANSLATION_X, !z ? 0.0f : r1.getMeasuredWidth()));
        this.f.setDuration(180L);
        this.f.setInterpolator(q53.g);
        this.f.addListener(new za9(this, (byte) 13));
        this.f.start();
        this.r.Q0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = (View.MeasureSpec.getSize(i) - gl.M(28.0f)) / 2;
        ((FrameLayout.LayoutParams) this.c.getLayoutParams()).width = size;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        layoutParams.width = size;
        layoutParams.leftMargin = gl.M(14.0f) + size;
        iv8 iv8Var = this.d;
        ((FrameLayout.LayoutParams) iv8Var.getLayoutParams()).width = size;
        AnimatorSet animatorSet = this.f;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        iv8Var.setTranslationX(!this.e ? 0.0f : r2.width);
        super.onMeasure(i, i2);
    }
}
