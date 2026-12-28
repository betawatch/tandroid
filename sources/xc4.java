// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class xc4 extends FrameLayout implements tie {
    public int H;
    public int I;
    public CharSequence J;
    public int K;
    public float L;
    public final wie M;
    public boolean N;
    public int O;
    public int P;
    public final boolean a;
    public final TextView b;
    public final TextView c;
    public final l49 d;
    public final TextView e;
    public rrc f;
    public AnimatorSet h;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public final int x;
    public final Paint y;

    public xc4(int i, wie wieVar, Context context, boolean z, boolean z2) {
        super(context);
        this.x = b6f.w0;
        this.y = new Paint(1);
        this.a = z2;
        this.M = wieVar;
        TextView textView = new TextView(context);
        this.b = textView;
        rh4.w(textView, aje.Ef, wieVar, 1, 17.0f);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setSingleLine(true);
        addView(textView, z ? nqh.i(-2.0f, -2.0f, 8388659, i, 8.0f, 40.0f, 0.0f) : nqh.d(-2, -2.0f, 51, i, 8.0f, 40.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        cke.X(textView2, aje.If, wieVar);
        textView2.setTextSize(1, 13.0f);
        textView2.setEllipsize(truncateAt);
        textView2.setSingleLine(true);
        addView(textView2, z ? nqh.i(-2.0f, -2.0f, 8388659, i, 30.0f, 100.0f, 0.0f) : nqh.d(-2, -2.0f, 51, i, 30.0f, 100.0f, 0.0f));
        if (z2) {
            l49 l49Var = new l49(context);
            this.d = l49Var;
            cke.X(l49Var, aje.Bi, wieVar);
            l49Var.setText(ki6.M0(2131754479, null));
            addView(l49Var, z ? nqh.i(-2.0f, 28.0f, 8388661, 0.0f, 16.0f, 14.0f, 0.0f) : nqh.d(-2, 28.0f, 53, 0.0f, 16.0f, 14.0f, 0.0f));
            TextView textView3 = new TextView(context);
            this.e = textView3;
            textView3.setGravity(17);
            rh4.w(textView3, aje.Ai, wieVar, 1, 14.0f);
            textView3.setText(ki6.M0(2131744308, null));
            addView(textView3, z ? nqh.i(-2.0f, 28.0f, 8388661, 0.0f, 16.0f, 14.0f, 0.0f) : nqh.d(-2, 28.0f, 53, 0.0f, 16.0f, 14.0f, 0.0f));
        }
        setWillNotDraw(false);
        updateColors();
    }

    public static void a(ArrayList arrayList, dke dkeVar) {
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, dkeVar, aje.wi));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, dkeVar, aje.xi));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, dkeVar, aje.zi));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, dkeVar, aje.k6));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, dkeVar, aje.If));
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.X6));
        hashSet.add(Integer.valueOf(aje.Ci));
    }

    public final void b(boolean z, boolean z2) {
        if (this.a) {
            this.d.a(z, z2);
        }
    }

    public final void c(rrc rrcVar, boolean z, boolean z2, int i, int i2, boolean z3) {
        AnimatorSet animatorSet = this.h;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.h = null;
        }
        if (this.f != rrcVar) {
            this.L = z ? 1.0f : 0.0f;
            invalidate();
        }
        this.f = rrcVar;
        this.H = i;
        this.I = i2;
        TextView textView = this.b;
        if (i2 == 0) {
            textView.setText(rrcVar.set.title);
        } else if (i2 != 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f.set.title);
            try {
                at4 at4Var = new at4(aje.k6, this.M);
                int i3 = this.H;
                spannableStringBuilder.setSpan(at4Var, i3, this.I + i3, 33);
            } catch (Exception unused) {
            }
            textView.setText(spannableStringBuilder);
        }
        TLRPC.StickerSet stickerSet = rrcVar.set;
        boolean z4 = stickerSet.emojis;
        int i4 = stickerSet.count;
        TextView textView2 = this.c;
        if (z4) {
            textView2.setText(ki6.G(i4, "EmojiCount", new Object[0]));
        } else {
            textView2.setText(ki6.G(i4, "Stickers", new Object[0]));
        }
        this.w = z;
        if (this.a) {
            boolean z5 = this.s;
            l49 l49Var = this.d;
            if (!z5) {
                l49Var.setVisibility(8);
                return;
            }
            l49Var.setVisibility(0);
            boolean z6 = z3 || sy6.e0(this.x).E0(rrcVar.set.id, true);
            this.r = z6;
            TextView textView3 = this.e;
            if (!z2) {
                if (z6) {
                    textView3.setVisibility(0);
                    textView3.setAlpha(1.0f);
                    textView3.setScaleX(1.0f);
                    textView3.setScaleY(1.0f);
                    l49Var.setVisibility(4);
                    l49Var.setAlpha(0.0f);
                    l49Var.setScaleX(0.0f);
                    l49Var.setScaleY(0.0f);
                    return;
                }
                l49Var.setVisibility(0);
                l49Var.setAlpha(1.0f);
                l49Var.setScaleX(1.0f);
                l49Var.setScaleY(1.0f);
                textView3.setVisibility(4);
                textView3.setAlpha(0.0f);
                textView3.setScaleX(0.0f);
                textView3.setScaleY(0.0f);
                return;
            }
            if (z6) {
                textView3.setVisibility(0);
            } else {
                l49Var.setVisibility(0);
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.h = animatorSet2;
            animatorSet2.setDuration(250L);
            AnimatorSet animatorSet3 = this.h;
            float[] fArr = {this.r ? 1.0f : 0.0f};
            Property property = View.ALPHA;
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property, fArr);
            float[] fArr2 = {this.r ? 1.0f : 0.0f};
            Property property2 = View.SCALE_X;
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property2, fArr2);
            float[] fArr3 = {this.r ? 1.0f : 0.0f};
            Property property3 = View.SCALE_Y;
            animatorSet3.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property3, fArr3), ObjectAnimator.ofFloat(l49Var, (Property<l49, Float>) property, this.r ? 0.0f : 1.0f), ObjectAnimator.ofFloat(l49Var, (Property<l49, Float>) property2, this.r ? 0.0f : 1.0f), ObjectAnimator.ofFloat(l49Var, (Property<l49, Float>) property3, this.r ? 0.0f : 1.0f));
            this.h.addListener(new ch2((Object) this, (byte) 25));
            this.h.setInterpolator(new OvershootInterpolator(1.02f));
            this.h.start();
        }
    }

    public final void d(int i, CharSequence charSequence) {
        this.J = charSequence;
        this.K = i;
        wie wieVar = this.M;
        if (charSequence != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.J);
            try {
                spannableStringBuilder.setSpan(new wc4(aje.k6, wieVar), 0, this.K, 33);
                spannableStringBuilder.setSpan(new wc4(aje.If, wieVar), this.K, this.J.length(), 33);
            } catch (Exception unused) {
            }
            this.c.setText(spannableStringBuilder);
        }
    }

    public rrc getStickerSet() {
        return this.f;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        boolean z = this.w;
        float f = this.L;
        wie wieVar = this.M;
        if (!z) {
            if (f != 0.0f) {
                if (f != 0.0f) {
                    float f2 = f - 0.16f;
                    this.L = f2;
                    if (f2 < 0.0f) {
                        this.L = 0.0f;
                    } else {
                        invalidate();
                    }
                }
            }
            if (this.n) {
                return;
            }
            canvas.drawLine(0.0f, 0.0f, getWidth(), 0.0f, aje.V0(wieVar));
            return;
        }
        if (f != 1.0f) {
            float f3 = f + 0.16f;
            this.L = f3;
            if (f3 > 1.0f) {
                this.L = 1.0f;
            } else {
                invalidate();
            }
        }
        int u0 = aje.u0(aje.Ci, wieVar);
        Paint paint = this.y;
        paint.setColor(u0);
        canvas.drawCircle(nm.M(12.0f) + this.b.getRight(), nm.M(20.0f), nm.M(4.0f) * this.L, paint);
        if (this.n) {
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(60.0f), TLObject.FLAG_30));
        if (this.a) {
            int measuredWidth = this.d.getMeasuredWidth();
            TextView textView = this.e;
            int measuredWidth2 = textView.getMeasuredWidth();
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView.getLayoutParams();
            if (measuredWidth2 < measuredWidth) {
                layoutParams.rightMargin = vs8.h(measuredWidth, measuredWidth2, 2, nm.M(14.0f));
            } else {
                layoutParams.rightMargin = nm.M(14.0f);
            }
            measureChildWithMargins(this.b, i, measuredWidth, i2, 0);
        }
    }

    public void setAddOnClickListener(View.OnClickListener onClickListener) {
        if (this.a) {
            this.s = true;
            this.d.setOnClickListener(onClickListener);
            this.e.setOnClickListener(onClickListener);
        }
    }

    public void setNeedDivider(boolean z) {
        this.n = z;
    }

    @Override // tie
    public final void updateColors() {
        l49 l49Var;
        if (this.a && (l49Var = this.d) != null) {
            int i = aje.wi;
            wie wieVar = this.M;
            l49Var.setProgressColor(aje.u0(i, wieVar));
            int u0 = aje.u0(aje.xi, wieVar);
            int u02 = aje.u0(aje.zi, wieVar);
            if (!this.N || this.O != u0 || this.P != u02) {
                this.N = true;
                this.O = u0;
                this.P = u02;
                l49Var.setBackground(sie.e(u0, 14.0f));
            }
            l49Var.invalidate();
        }
        TextView textView = this.b;
        if (textView != null) {
            textView.invalidate();
        }
        TextView textView2 = this.c;
        if (textView2 != null) {
            textView2.invalidate();
        }
    }
}
