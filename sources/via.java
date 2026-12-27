// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class via extends FrameLayout {
    public final TextView a;
    public final tj9 b;
    public final ImageView c;
    public float d;
    public ValueAnimator e;
    public final /* synthetic */ pja f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public via(pja pjaVar, Context context, boolean z) {
        super(context);
        this.f = pjaVar;
        LinearLayout j = de9.j(context, 0);
        addView(j, tzg.e(-2, -2, z ? 3 : 17));
        tj9 tj9Var = new tj9(context);
        this.b = tj9Var;
        tj9Var.f(R.raw.unlock_icon, 20, 20, null);
        int i = ord.Ff;
        krd krdVar = pjaVar.d1;
        qsd.s(tj9Var, i, krdVar, PorterDuff.Mode.SRC_ATOP);
        j.addView(tj9Var, tzg.o(20, 20));
        TextView textView = new TextView(context);
        this.a = textView;
        qsd.X(textView, i, krdVar);
        textView.setTypeface(an.o());
        textView.setTextSize(1, 14.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        j.addView(textView, tzg.r(-2, -2, 17));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(R.drawable.msg_close);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        qsd.s(imageView, ord.Hf, krdVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, tzg.e(24, 24, 21));
    }

    public final void a(String str, boolean z) {
        this.a.setText(str);
        b(z);
    }

    public final void b(boolean z) {
        ValueAnimator valueAnimator = this.e;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.e = null;
        }
        this.d = z ? 1.0f : 0.0f;
        float M = (1.0f - this.d) * an.M(-8.0f);
        tj9 tj9Var = this.b;
        tj9Var.setTranslationX(M);
        this.a.setTranslationX((1.0f - this.d) * an.M(-8.0f));
        tj9Var.setAlpha(this.d);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(30.0f), TLObject.FLAG_30));
    }
}
