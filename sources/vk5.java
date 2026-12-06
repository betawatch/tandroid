// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class vk5 extends FrameLayout {
    public final zb a;
    public final ImageView b;
    public View c;
    public AnimatorSet d;
    public Runnable e;
    public final byte f;
    public final boolean h;
    public float n;
    public float r;
    public int s;
    public long w;
    public boolean x;
    Path y;

    /* JADX WARN: Multi-variable type inference failed */
    public vk5(int i, nvb nvbVar, Context context, boolean z) {
        super(context);
        int i2;
        this.w = 2000L;
        this.f = i;
        this.h = z;
        zb zbVar = new zb(context, (byte) 18);
        this.a = zbVar;
        int i3 = svb.gg;
        qwb.X(zbVar, i3, nvbVar);
        zbVar.setTextSize(1, 14.0f);
        zbVar.setMaxLines(2);
        if (i == 7 || i == 8 || i == 9) {
            zbVar.setMaxWidth(ul.M(310.0f));
        } else if (i == 4) {
            zbVar.setMaxWidth(ul.M(280.0f));
        } else {
            zbVar.setMaxWidth(ul.M(250.0f));
        }
        if (i == 3) {
            zbVar.setGravity(19);
            int M = ul.M(5.0f);
            i2 = svb.hg;
            ShapeDrawable b0 = svb.b0(M, svb.w0(i2, nvbVar));
            mwb M2 = qwb.M(i2);
            zbVar.setBackground(b0);
            qwb.j(zbVar, b0, M2, null, nvbVar);
            zbVar.setPadding(ul.M(10.0f), 0, ul.M(10.0f), 0);
            addView(zbVar, n0f.d(-2, 30.0f, 51, 0.0f, z ? 6.0f : 0.0f, 0.0f, z ? 0.0f : 6.0f));
        } else {
            zbVar.setGravity(51);
            int M3 = ul.M(10.0f);
            i2 = svb.hg;
            ShapeDrawable b02 = svb.b0(M3, svb.w0(i2, nvbVar));
            mwb M4 = qwb.M(i2);
            zbVar.setBackground(b02);
            qwb.j(zbVar, b02, M4, null, nvbVar);
            zbVar.setPadding(ul.M(i == 0 ? 54.0f : 12.0f), ul.M(9.0f), ul.M(12.0f), ul.M(10.0f));
            addView(zbVar, n0f.d(-2, -2.0f, 51, 0.0f, z ? 6.0f : 0.0f, 0.0f, z ? 0.0f : 6.0f));
        }
        if (i == 0) {
            zbVar.setText(fg6.M0(2131753747, null));
            ImageView imageView = new ImageView(context);
            imageView.setImageResource(R.drawable.tooltip_sound);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            qwb.s(imageView, i3, nvbVar, PorterDuff.Mode.MULTIPLY);
            addView(imageView, n0f.d(38, 34.0f, 51, 7.0f, 7.0f, 0.0f, 0.0f));
        }
        ImageView imageView2 = new ImageView(context);
        this.b = imageView2;
        imageView2.setImageResource(z ? R.drawable.tooltip_arrow_up : R.drawable.tooltip_arrow);
        qwb.s(imageView2, i2, nvbVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView2, n0f.d(14, 6.0f, (z ? 48 : 80) | 3, 0.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void a() {
        if (getTag() == null) {
            return;
        }
        setTag(null);
        Runnable runnable = this.e;
        if (runnable != null) {
            ul.r(runnable);
            this.e = null;
        }
        AnimatorSet animatorSet = this.d;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.d = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.d = animatorSet2;
        boolean z = this.x;
        byte b = 1;
        Property property = View.ALPHA;
        if (z) {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(this, (Property<vk5, Float>) property, 1.0f, 0.0f), ObjectAnimator.ofFloat(this, (Property<vk5, Float>) View.SCALE_Y, 1.0f, 0.5f), ObjectAnimator.ofFloat(this, (Property<vk5, Float>) View.SCALE_X, 1.0f, 0.5f));
            this.d.setDuration(150L);
            this.d.setInterpolator(n63.f);
        } else {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(this, (Property<vk5, Float>) property, 0.0f));
            this.d.setDuration(300L);
        }
        this.d.addListener(new rk5(this, b));
        this.d.start();
    }

    public final void b() {
        zb zbVar = this.a;
        qwb.q(zbVar);
        ImageView imageView = this.b;
        qwb.q(imageView);
        zbVar.setTextColor(-1);
        imageView.setColorFilter(new PorterDuffColorFilter(-366530760, PorterDuff.Mode.MULTIPLY));
        byte b = this.f;
        zbVar.setBackground(svb.b0(ul.M((b == 7 || b == 8) ? 6.0f : 3.0f), -366530760));
    }

    public final void c(View view) {
        if (this.c == view || getTag() != null) {
            if (getTag() != null) {
                d(view);
                return;
            }
            return;
        }
        Runnable runnable = this.e;
        if (runnable != null) {
            ul.r(runnable);
            this.e = null;
        }
        d(view);
        this.c = view;
        AnimatorSet animatorSet = this.d;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.d = null;
        }
        setTag(1);
        byte b = 0;
        setVisibility(0);
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.d = animatorSet2;
        boolean z = this.x;
        Property property = View.ALPHA;
        if (z) {
            ImageView imageView = this.b;
            setPivotX((imageView.getMeasuredWidth() / 2.0f) + imageView.getX());
            setPivotY((imageView.getMeasuredHeight() / 2.0f) + imageView.getY());
            this.d.playTogether(ObjectAnimator.ofFloat(this, (Property<vk5, Float>) property, 0.0f, 1.0f), ObjectAnimator.ofFloat(this, (Property<vk5, Float>) View.SCALE_Y, 0.5f, 1.0f), ObjectAnimator.ofFloat(this, (Property<vk5, Float>) View.SCALE_X, 0.5f, 1.0f));
            this.d.setDuration(350L);
            this.d.setInterpolator(n63.h);
        } else {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(this, (Property<vk5, Float>) property, 0.0f, 1.0f));
            this.d.setDuration(300L);
        }
        this.d.addListener(new rk5(this, b));
        this.d.start();
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x0135, code lost:
    
        if (r3 < 0) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0151, code lost:
    
        r7 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x014f, code lost:
    
        if (r3 >= 0) goto L55;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(View view) {
        int measuredWidth;
        int i;
        int i2;
        int measuredWidth2;
        Point point = ul.q;
        measure(View.MeasureSpec.makeMeasureSpec(point.x, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.x, TLObject.FLAG_31));
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        int M = iArr[1] - ul.M(4.0f);
        boolean z = this.h;
        byte b = this.f;
        if (b == 4) {
            M += ul.M(4.0f);
        } else if (b == 6 && z) {
            M = to9.w(10.0f, getMeasuredHeight() + view.getMeasuredHeight(), M);
        } else {
            if (b != 7) {
                if (b == 8) {
                    if (!z) {
                        M -= ul.M(10.0f);
                    }
                }
            }
            M = to9.w(8.0f, getMeasuredHeight() + view.getMeasuredHeight(), M);
        }
        int i3 = 0;
        if (b != 8 || !z) {
            measuredWidth = b == 3 ? iArr[0] : (view.getMeasuredWidth() / 2) + iArr[0];
        } else if (view instanceof tta) {
            tta ttaVar = (tta) view;
            Drawable rightDrawable = ttaVar.getRightDrawable();
            measuredWidth = (iArr[0] + (rightDrawable != null ? rightDrawable.getBounds().centerX() : ttaVar.getTextWidth() / 2)) - ul.M(8.0f);
        } else {
            measuredWidth = view instanceof TextView ? (((TextView) view).getMeasuredWidth() + iArr[0]) - ul.M(16.5f) : iArr[0];
        }
        View view2 = (View) getParent();
        view2.getLocationInWindow(iArr);
        int i4 = measuredWidth - iArr[0];
        int i5 = (M - iArr[1]) - this.s;
        int measuredWidth3 = view2.getMeasuredWidth();
        if (!z || b == 6 || b == 7 || b == 8) {
            float f = this.r;
            float measuredHeight = i5 - getMeasuredHeight();
            this.n = measuredHeight;
            setTranslationY(f + measuredHeight);
        } else {
            float f2 = this.r;
            float M2 = ul.M(44.0f);
            this.n = M2;
            setTranslationY(f2 + M2);
        }
        if (getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            i = ((ViewGroup.MarginLayoutParams) getLayoutParams()).leftMargin;
            i2 = ((ViewGroup.MarginLayoutParams) getLayoutParams()).rightMargin;
        } else {
            i = 0;
            i2 = 0;
        }
        ImageView imageView = this.b;
        if (b == 8 && !z) {
            i3 = (((measuredWidth3 - i) - i2) - getMeasuredWidth()) / 2;
        } else if (i4 > view2.getMeasuredWidth() / 2) {
            if (b == 3) {
                measuredWidth2 = (int) (measuredWidth3 - (getMeasuredWidth() * 1.5f));
            } else {
                i3 = (measuredWidth3 - getMeasuredWidth()) - (i2 + i);
            }
        } else if (b == 3) {
            measuredWidth2 = (i4 - (getMeasuredWidth() / 2)) - imageView.getMeasuredWidth();
        }
        setTranslationX(i3);
        float measuredWidth4 = (i4 - (i + i3)) - (imageView.getMeasuredWidth() / 2.0f);
        if (b == 7) {
            measuredWidth4 += ul.M(2.0f);
        }
        imageView.setTranslationX(measuredWidth4);
        if (i4 > view2.getMeasuredWidth() / 2) {
            if (measuredWidth4 < ul.M(10.0f)) {
                float M3 = measuredWidth4 - ul.M(10.0f);
                setTranslationX(getTranslationX() + M3);
                imageView.setTranslationX(measuredWidth4 - M3);
                return;
            }
            return;
        }
        if (measuredWidth4 > getMeasuredWidth() - ul.M(24.0f)) {
            float measuredWidth5 = (measuredWidth4 - getMeasuredWidth()) + ul.M(24.0f);
            setTranslationX(measuredWidth5);
            imageView.setTranslationX(measuredWidth4 - measuredWidth5);
        } else if (measuredWidth4 < ul.M(10.0f)) {
            float M4 = measuredWidth4 - ul.M(10.0f);
            setTranslationX(getTranslationX() + M4);
            imageView.setTranslationX(measuredWidth4 - M4);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    public float getBaseTranslationY() {
        return this.n;
    }

    public qd2 getMessageCell() {
        return null;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    public void setBottomOffset(int i) {
        this.s = i;
    }

    public void setExtraTranslationY(float f) {
        this.r = f;
        setTranslationY(f + this.n);
    }

    public void setOverrideText(String str) {
        this.a.setText(str);
    }

    public void setShowingDuration(long j) {
        this.w = j;
    }

    public void setText(CharSequence charSequence) {
        this.a.setText(charSequence);
    }

    public void setUseScale(boolean z) {
        this.x = z;
    }

    public void setVisibleListener(sk5 sk5Var) {
    }

    public vk5(Context context, int i) {
        this(i, null, context, false);
    }
}
