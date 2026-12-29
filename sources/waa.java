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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class waa extends FrameLayout {
    public final TextView a;
    public final lc9 b;
    public final ImageView c;
    public float d;
    public ValueAnimator e;
    public final /* synthetic */ qba f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public waa(qba qbaVar, Context context, boolean z) {
        super(context);
        this.f = qbaVar;
        LinearLayout j = y69.j(context, 0);
        addView(j, euh.e(-2, -2, z ? 3 : 17));
        lc9 lc9Var = new lc9(context);
        this.b = lc9Var;
        lc9Var.f(R.raw.unlock_icon, 20, 20, null);
        int i = yle.Ff;
        ule uleVar = qbaVar.d1;
        ane.s(lc9Var, i, uleVar, PorterDuff.Mode.SRC_ATOP);
        j.addView(lc9Var, euh.o(20, 20));
        TextView textView = new TextView(context);
        this.a = textView;
        ane.X(textView, i, uleVar);
        textView.setTypeface(nm.o());
        textView.setTextSize(1, 14.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        j.addView(textView, euh.r(-2, -2, 17));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(R.drawable.msg_close);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ane.s(imageView, yle.Hf, uleVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, euh.e(24, 24, 21));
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
        float M = (1.0f - this.d) * nm.M(-8.0f);
        lc9 lc9Var = this.b;
        lc9Var.setTranslationX(M);
        this.a.setTranslationX((1.0f - this.d) * nm.M(-8.0f));
        lc9Var.setAlpha(this.d);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(30.0f), TLObject.FLAG_30));
    }
}
