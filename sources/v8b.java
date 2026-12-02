// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class v8b extends FrameLayout {
    public final TextView a;
    public final TextView b;
    public final TextView c;
    public final ImageView d;
    public boolean e;
    public CharSequence f;
    public int h;
    public int n;
    public CharSequence r;
    public int s;
    public final atb w;

    public v8b(Context context, boolean z, boolean z2, atb atbVar, boolean z3) {
        super(context);
        ViewGroup.LayoutParams d;
        int p1;
        int i;
        ytb K;
        ytb K2;
        ViewGroup.LayoutParams d2;
        this.w = atbVar;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        TextView textView = new TextView(context);
        this.a = textView;
        cub.Y(textView, z3 ? cub.g(etb.Nl, or7.i2) : cub.M(etb.Lf), atbVar);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(gl.o());
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setSingleLine(true);
        if (z) {
            textView.setGravity(17);
            textView.setTextAlignment(4);
        }
        if (z2) {
            d = vxe.i(-2.0f, -2.0f, 8388659, z ? 5.0f : 15.0f, 5.0f, z ? 15.0f : 25.0f, 0.0f);
        } else {
            d = vxe.d(-2, -2.0f, 51, z ? 5.0f : 15.0f, 5.0f, z ? 15.0f : 25.0f, 0.0f);
        }
        addView(linearLayout, d);
        TextView m = zo8.m(linearLayout, textView, vxe.p(-2, -2, 1.0f, 16), context);
        this.c = m;
        cub.Y(m, z3 ? cub.g(etb.Nl, or7.i2) : cub.M(etb.Lf), atbVar);
        m.setTextSize(1, 11.0f);
        m.setTypeface(gl.o());
        m.setEllipsize(truncateAt);
        m.setPadding(gl.M(6.0f), 0, gl.M(6.33f), 0);
        int M = gl.M(9.0f);
        if (z3) {
            int i2 = etb.Nl;
            i = yn2.o(etb.v0(i2, atbVar), 12);
            p1 = yn2.o(etb.v0(i2, atbVar), 20);
        } else {
            int i3 = etb.Lf;
            int p12 = etb.p1(0.1f, etb.v0(i3, atbVar));
            p1 = etb.p1(0.24f, etb.v0(i3, atbVar));
            i = p12;
        }
        rf0 i0 = etb.i0(M, M, M, M, i, p1, p1);
        if (z3) {
            int i4 = etb.Nl;
            K = cub.g(i4, 12);
            K2 = cub.g(i4, 20);
        } else {
            int i5 = etb.Lf;
            K = cub.K(0.1f, i5);
            K2 = cub.K(0.24f, i5);
        }
        m.setBackground(i0);
        cub.j(m, i0, K, K2, atbVar);
        m.setGravity(17);
        m.setSingleLine(true);
        g4f.a(m);
        linearLayout.addView(m, vxe.q(-2, -2, 0.0f, 16, 5, 1, 0, 0));
        m.setVisibility(8);
        TextView textView2 = new TextView(context);
        this.b = textView2;
        cub.Y(textView2, z3 ? cub.g(etb.Nl, or7.i2) : cub.M(etb.Lf), atbVar);
        textView2.setTextSize(1, 12.0f);
        textView2.setEllipsize(truncateAt);
        textView2.setSingleLine(true);
        textView2.setVisibility(4);
        addView(textView2, z2 ? vxe.i(-2.0f, -2.0f, 8388661, 12.0f, 6.0f, 17.0f, 0.0f) : vxe.d(-2, -2.0f, 53, 12.0f, 6.0f, 17.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ytb g = z3 ? cub.g(etb.Nl, or7.i2) : cub.M(etb.Nf);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        int i6 = g.a;
        int i7 = g.b;
        byte b = g.c;
        float f = g.d;
        int P = cub.P(i6, i7, b, f, atbVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView.setColorFilter(porterDuffColorFilter);
        cub.N(imageView, 5, i6, i7, b, f, atbVar, P, porterDuffColorFilter).h = mode;
        int i8 = etb.i6;
        rf0 f0 = etb.f0(etb.v0(i8, atbVar), 3, -1);
        ytb M2 = cub.M(i8);
        imageView.setBackground(f0);
        cub.j(imageView, f0, null, M2, atbVar);
        if (z2) {
            d2 = vxe.i(24.0f, 24.0f, 8388661, 0.0f, 0.0f, z ? 0.0f : 10.0f, 0.0f);
        } else {
            d2 = vxe.d(24, 24.0f, 53, 0.0f, 0.0f, z ? 0.0f : 10.0f, 0.0f);
        }
        imageView.setTranslationY(gl.M(4.0f));
        addView(imageView, d2);
    }

    public final void a(int i, CharSequence charSequence) {
        b(charSequence, i, null, 0, 0);
    }

    public final void b(CharSequence charSequence, int i, String str, int i2, int i3) {
        this.f = charSequence;
        this.h = i2;
        this.n = i3;
        TextView textView = this.a;
        ImageView imageView = this.d;
        if (charSequence == null) {
            this.e = true;
            textView.setText("");
            imageView.setVisibility(4);
        } else {
            this.e = false;
            if (i3 != 0) {
                d();
            } else {
                textView.setText(yw3.m(charSequence, textView.getPaint().getFontMetricsInt(), false, null, 0));
            }
            if (i != 0) {
                imageView.setImageResource(i);
                imageView.setContentDescription(str);
                imageView.setVisibility(0);
            } else {
                imageView.setVisibility(4);
            }
        }
        this.c.setVisibility(8);
    }

    public final void c(int i, CharSequence charSequence) {
        this.r = charSequence;
        this.s = i;
        this.b.setVisibility(charSequence != null ? 0 : 8);
        e();
    }

    public final void d() {
        if (this.f == null || this.n <= 0) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f);
        try {
            gq4 gq4Var = new gq4(etb.Mf, this.w);
            int i = this.h;
            spannableStringBuilder.setSpan(gq4Var, i, this.n + i, 33);
        } catch (Exception unused) {
        }
        TextView textView = this.a;
        textView.setText(yw3.m(spannableStringBuilder, textView.getPaint().getFontMetricsInt(), false, null, 0));
    }

    public final void e() {
        atb atbVar = this.w;
        if (this.r != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.r);
            try {
                spannableStringBuilder.setSpan(new u8b(etb.Mf, atbVar), 0, this.s, 33);
                spannableStringBuilder.setSpan(new u8b(etb.Lf, atbVar), this.s, this.r.length(), 33);
            } catch (Exception unused) {
            }
            this.b.setText(spannableStringBuilder);
        }
    }

    public TextView getTextView() {
        return this.a;
    }

    @Override // android.view.View
    public final void invalidate() {
        this.a.invalidate();
        super.invalidate();
    }

    @Override // android.view.ViewGroup
    public final void measureChildWithMargins(View view, int i, int i2, int i3, int i4) {
        if (view == this.b) {
            i2 = nm9.v(16.0f, this.a.getMeasuredWidth(), i2);
        }
        super.measureChildWithMargins(view, i, i2, i3, i4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.e) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), 1073741825);
        } else {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(27.0f), TLObject.FLAG_30));
        }
    }

    public void setEdit(View.OnClickListener onClickListener) {
        TextView textView = this.c;
        textView.setVisibility(0);
        textView.setText(ue6.M0(2131751214, null));
        textView.setOnClickListener(onClickListener);
    }

    public void setHeaderOnClick(View.OnClickListener onClickListener) {
        this.a.setOnClickListener(onClickListener);
    }

    public void setOnIconClickListener(View.OnClickListener onClickListener) {
        this.d.setOnClickListener(onClickListener);
    }

    public void setTitleColor(int i) {
        this.a.setTextColor(i);
    }
}
