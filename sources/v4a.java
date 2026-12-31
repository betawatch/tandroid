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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class v4a extends FrameLayout {
    public final TextView a;
    public final d79 b;
    public final ImageView c;
    public float d;
    public ValueAnimator e;
    public final /* synthetic */ q5a f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v4a(q5a q5aVar, Context context, boolean z) {
        super(context);
        this.f = q5aVar;
        LinearLayout j = dd8.j(context, 0);
        addView(j, g2i.e(-2, -2, z ? 3 : 17));
        d79 d79Var = new d79(context);
        this.b = d79Var;
        d79Var.f(R.raw.unlock_icon, 20, 20, null);
        int i = ave.Ff;
        wue wueVar = q5aVar.d1;
        bwe.s(d79Var, i, wueVar, PorterDuff.Mode.SRC_ATOP);
        j.addView(d79Var, g2i.o(20, 20));
        TextView textView = new TextView(context);
        this.a = textView;
        bwe.X(textView, i, wueVar);
        textView.setTypeface(pm.o());
        textView.setTextSize(1, 14.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        j.addView(textView, g2i.r(-2, -2, 17));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(R.drawable.msg_close);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        bwe.s(imageView, ave.Hf, wueVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, g2i.e(24, 24, 21));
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
        float M = (1.0f - this.d) * pm.M(-8.0f);
        d79 d79Var = this.b;
        d79Var.setTranslationX(M);
        this.a.setTranslationX((1.0f - this.d) * pm.M(-8.0f));
        d79Var.setAlpha(this.d);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(30.0f), TLObject.FLAG_30));
    }
}
