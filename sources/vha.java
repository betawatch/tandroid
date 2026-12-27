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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class vha extends FrameLayout {
    public final TextView a;
    public final ti9 b;
    public final ImageView c;
    public float d;
    public ValueAnimator e;
    public final /* synthetic */ pia f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vha(pia piaVar, Context context, boolean z) {
        super(context);
        this.f = piaVar;
        LinearLayout j = dd9.j(context, 0);
        addView(j, hyg.e(-2, -2, z ? 3 : 17));
        ti9 ti9Var = new ti9(context);
        this.b = ti9Var;
        ti9Var.f(R.raw.unlock_icon, 20, 20, null);
        int i = fqd.Ff;
        bqd bqdVar = piaVar.d1;
        hrd.s(ti9Var, i, bqdVar, PorterDuff.Mode.SRC_ATOP);
        j.addView(ti9Var, hyg.o(20, 20));
        TextView textView = new TextView(context);
        this.a = textView;
        hrd.X(textView, i, bqdVar);
        textView.setTypeface(an.o());
        textView.setTextSize(1, 14.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        j.addView(textView, hyg.r(-2, -2, 17));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(R.drawable.msg_close);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        hrd.s(imageView, fqd.Hf, bqdVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, hyg.e(24, 24, 21));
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
        ti9 ti9Var = this.b;
        ti9Var.setTranslationX(M);
        this.a.setTranslationX((1.0f - this.d) * an.M(-8.0f));
        ti9Var.setAlpha(this.d);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(30.0f), TLObject.FLAG_30));
    }
}
