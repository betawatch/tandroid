// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class zp7 extends FrameLayout {
    public final bqd a;
    public final af0 b;
    public final TextView[] c;
    public final TextView[] d;
    public float e;
    public ValueAnimator f;

    public zp7(Context context, bqd bqdVar) {
        super(context);
        this.c = new TextView[2];
        this.d = new TextView[2];
        this.a = bqdVar;
        setWillNotDraw(false);
        af0 af0Var = new af0(this, false);
        this.b = af0Var;
        af0Var.l = true;
        af0Var.p = an.M(75.0f);
        af0Var.o = an.M(48.0f);
        af0Var.x = true;
        af0Var.s = an.M(22.0f);
        int i = 0;
        while (i < 2) {
            this.c[i] = new TextView(context);
            hrd.X(this.c[i], fqd.A6, bqdVar);
            this.c[i].setTypeface(an.o());
            this.c[i].setTextSize(1, 14.0f);
            int i2 = 8;
            this.c[i].setVisibility(i == 0 ? 0 : 8);
            addView(this.c[i], hyg.d(-1, -2.0f, 48, 76.0f, 7.0f, 40.0f, 0.0f));
            this.d[i] = new TextView(context);
            hrd.X(this.d[i], fqd.t6, bqdVar);
            this.d[i].setTextSize(1, 12.0f);
            TextView textView = this.d[i];
            if (i == 0) {
                i2 = 0;
            }
            textView.setVisibility(i2);
            addView(this.d[i], hyg.d(-1, -2.0f, 48, 76.0f, 26.33f, 40.0f, 0.0f));
            i++;
        }
        ImageView l = jl4.l(context, R.drawable.msg_arrowright);
        hrd.s(l, fqd.J5, bqdVar, PorterDuff.Mode.SRC_IN);
        addView(l, hyg.d(24, 24.0f, 21, 0.0f, 0.0f, 8.66f, 0.0f));
    }

    public final boolean a(bob bobVar) {
        String str;
        af0 af0Var;
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = bobVar.i;
            str = bobVar.D;
            int size = arrayList.size();
            af0Var = this.b;
            if (i >= size || i2 >= 3) {
                break;
            }
            hh7 hh7Var = (hh7) bobVar.i.get(i);
            long j = hh7Var.l.dialogId;
            TextUtils.isEmpty(str);
            af0Var.j(i2, bobVar.c, hh7Var.l);
            i2++;
            i++;
        }
        af0Var.i(i2);
        af0Var.a(false, true);
        boolean isEmpty = TextUtils.isEmpty(str);
        TextView[] textViewArr = this.c;
        if (isEmpty) {
            textViewArr[0].setText(oo6.H(' ', "HashtagStoriesFound", bobVar.J));
        } else {
            textViewArr[0].setText(c(oo6.K("HashtagStoriesFoundChannel", bobVar.J, ' ', w50.i("@", str))));
        }
        this.d[0].setText(oo6.a0(null, null, 2131748990, bobVar.C));
        return i2 > 0;
    }

    public final void b(int i, String str, String str2) {
        boolean isEmpty = TextUtils.isEmpty(str2);
        TextView[] textViewArr = this.c;
        if (isEmpty) {
            textViewArr[1].setText(oo6.H(' ', "HashtagMessagesFound", i));
        } else {
            textViewArr[1].setText(c(oo6.K("HashtagMessagesFoundChannel", i, ' ', w50.i("@", str2))));
        }
        this.d[1].setText(oo6.a0(null, null, 2131748999, str));
    }

    public final SpannableStringBuilder c(String str) {
        int i = fqd.xi;
        bqd bqdVar = this.a;
        SpannableStringBuilder R2 = an.R2(str, i, bqdVar, null, false);
        try {
            CharacterStyle[] characterStyleArr = (CharacterStyle[]) R2.getSpans(0, R2.length(), CharacterStyle.class);
            for (int i2 = 0; i2 < characterStyleArr.length; i2++) {
                int spanStart = R2.getSpanStart(characterStyleArr[i2]);
                int spanEnd = R2.getSpanEnd(characterStyleArr[i2]);
                R2.removeSpan(characterStyleArr[i2]);
                R2.setSpan(new yw4(fqd.xi, bqdVar), spanStart, spanEnd, 0);
            }
            return R2;
        } catch (Exception e) {
            lk4.g(e, true);
            return R2;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.e > 0.0f) {
            canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - this.e) * 255.0f), 31);
        } else {
            canvas.save();
        }
        canvas.translate(an.Y1(this.e, 0, -an.M(62.0f)), 0.0f);
        this.b.g(canvas);
        canvas.restore();
        super.onDraw(canvas);
        Paint V0 = fqd.V0(this.a);
        if (V0 == null) {
            V0 = fqd.h0;
        }
        canvas.drawRect(0.0f, getHeight() - 1, getWidth(), getHeight(), V0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(48.0f), TLObject.FLAG_30));
    }
}
