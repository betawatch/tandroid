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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class wia extends FrameLayout {
    public final View a;
    public final dra b;
    public final dra c;
    public final hv8 d;
    public boolean e;
    public AnimatorSet f;
    public final Paint h;
    public final RectF n;
    public final /* synthetic */ ija r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wia(ija ijaVar, Context context) {
        super(context);
        this.r = ijaVar;
        final byte b = 1;
        this.h = new Paint(1);
        this.n = new RectF();
        View view = new View(context);
        this.a = view;
        int M = gl.M(18.0f);
        int i = ctb.O5;
        int i2 = ija.P2;
        Drawable b0 = ctb.b0(M, ctb.v0(i, ijaVar.H0));
        wtb M2 = aub.M(i);
        ysb ysbVar = ijaVar.H0;
        view.setBackground(b0);
        aub.j(view, b0, M2, null, ysbVar);
        addView(view, uxe.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        hv8 hv8Var = new hv8((byte) 7, context, this);
        this.d = hv8Var;
        addView(hv8Var, uxe.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        dra draVar = new dra(context);
        this.c = draVar;
        int i3 = ctb.eh;
        aub.W(draVar, i3, ijaVar.H0);
        draVar.setTextSize(13);
        draVar.setLeftDrawable(R.drawable.msg_tabs_mic1);
        final byte b2 = 0;
        draVar.l(ve6.M0(2131743019, null), false);
        draVar.setGravity(17);
        addView(draVar, uxe.d(-1, -1.0f, 51, 14.0f, 0.0f, 0.0f, 0.0f));
        draVar.setOnClickListener(new View.OnClickListener(this) { // from class: hja
            public final /* synthetic */ wia b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b2;
                wia wiaVar = this.b;
                switch (b3) {
                    case 0:
                        wiaVar.a(0);
                        break;
                    default:
                        wiaVar.a(1);
                        break;
                }
            }
        });
        dra draVar2 = new dra(context);
        this.b = draVar2;
        aub.W(draVar2, i3, ijaVar.H0);
        draVar2.setTextSize(13);
        draVar2.setLeftDrawable(R.drawable.msg_tabs_mic2);
        draVar2.l(ve6.M0(2131743018, null), false);
        draVar2.setGravity(17);
        addView(draVar2, uxe.d(-1, -1.0f, 51, 0.0f, 0.0f, 14.0f, 0.0f));
        draVar2.setOnClickListener(new View.OnClickListener(this) { // from class: hja
            public final /* synthetic */ wia b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b;
                wia wiaVar = this.b;
                switch (b3) {
                    case 0:
                        wiaVar.a(0);
                        break;
                    default:
                        wiaVar.a(1);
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
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this.d, (Property<hv8, Float>) View.TRANSLATION_X, !z ? 0.0f : r1.getMeasuredWidth()));
        this.f.setDuration(180L);
        this.f.setInterpolator(q53.g);
        this.f.addListener(new ya9(this, (byte) 13));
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
        hv8 hv8Var = this.d;
        ((FrameLayout.LayoutParams) hv8Var.getLayoutParams()).width = size;
        AnimatorSet animatorSet = this.f;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        hv8Var.setTranslationX(!this.e ? 0.0f : r2.width);
        super.onMeasure(i, i2);
    }
}
