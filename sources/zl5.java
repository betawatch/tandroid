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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public class zl5 extends FrameLayout {
    public final ac a;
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
    public zl5(int i, iwb iwbVar, Context context, boolean z) {
        super(context);
        int i2;
        this.w = 2000L;
        this.f = i;
        this.h = z;
        ac acVar = new ac(context, (byte) 18);
        this.a = acVar;
        int i3 = nwb.gg;
        lxb.X(acVar, i3, iwbVar);
        acVar.setTextSize(1, 14.0f);
        acVar.setMaxLines(2);
        if (i == 7 || i == 8 || i == 9) {
            acVar.setMaxWidth(bm.M(310.0f));
        } else if (i == 4) {
            acVar.setMaxWidth(bm.M(280.0f));
        } else {
            acVar.setMaxWidth(bm.M(250.0f));
        }
        if (i == 3) {
            acVar.setGravity(19);
            int M = bm.M(5.0f);
            i2 = nwb.hg;
            ShapeDrawable b0 = nwb.b0(M, nwb.w0(i2, iwbVar));
            hxb M2 = lxb.M(i2);
            acVar.setBackground(b0);
            lxb.j(acVar, b0, M2, null, iwbVar);
            acVar.setPadding(bm.M(10.0f), 0, bm.M(10.0f), 0);
            addView(acVar, k1f.d(-2, 30.0f, 51, 0.0f, z ? 6.0f : 0.0f, 0.0f, z ? 0.0f : 6.0f));
        } else {
            acVar.setGravity(51);
            int M3 = bm.M(10.0f);
            i2 = nwb.hg;
            ShapeDrawable b02 = nwb.b0(M3, nwb.w0(i2, iwbVar));
            hxb M4 = lxb.M(i2);
            acVar.setBackground(b02);
            lxb.j(acVar, b02, M4, null, iwbVar);
            acVar.setPadding(bm.M(i == 0 ? 54.0f : 12.0f), bm.M(9.0f), bm.M(12.0f), bm.M(10.0f));
            addView(acVar, k1f.d(-2, -2.0f, 51, 0.0f, z ? 6.0f : 0.0f, 0.0f, z ? 0.0f : 6.0f));
        }
        if (i == 0) {
            acVar.setText(kh6.M0(2131753747, null));
            ImageView imageView = new ImageView(context);
            imageView.setImageResource(R.drawable.tooltip_sound);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            lxb.s(imageView, i3, iwbVar, PorterDuff.Mode.MULTIPLY);
            addView(imageView, k1f.d(38, 34.0f, 51, 7.0f, 7.0f, 0.0f, 0.0f));
        }
        ImageView imageView2 = new ImageView(context);
        this.b = imageView2;
        imageView2.setImageResource(z ? R.drawable.tooltip_arrow_up : R.drawable.tooltip_arrow);
        lxb.s(imageView2, i2, iwbVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView2, k1f.d(14, 6.0f, (z ? 48 : 80) | 3, 0.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void a() {
        if (getTag() == null) {
            return;
        }
        setTag(null);
        Runnable runnable = this.e;
        if (runnable != null) {
            bm.r(runnable);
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
            animatorSet2.playTogether(ObjectAnimator.ofFloat(this, (Property<zl5, Float>) property, 1.0f, 0.0f), ObjectAnimator.ofFloat(this, (Property<zl5, Float>) View.SCALE_Y, 1.0f, 0.5f), ObjectAnimator.ofFloat(this, (Property<zl5, Float>) View.SCALE_X, 1.0f, 0.5f));
            this.d.setDuration(150L);
            this.d.setInterpolator(t63.f);
        } else {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(this, (Property<zl5, Float>) property, 0.0f));
            this.d.setDuration(300L);
        }
        this.d.addListener(new vl5(this, b));
        this.d.start();
    }

    public final void b() {
        ac acVar = this.a;
        lxb.q(acVar);
        ImageView imageView = this.b;
        lxb.q(imageView);
        acVar.setTextColor(-1);
        imageView.setColorFilter(new PorterDuffColorFilter(-366530760, PorterDuff.Mode.MULTIPLY));
        byte b = this.f;
        acVar.setBackground(nwb.b0(bm.M((b == 7 || b == 8) ? 6.0f : 3.0f), -366530760));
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
            bm.r(runnable);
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
            this.d.playTogether(ObjectAnimator.ofFloat(this, (Property<zl5, Float>) property, 0.0f, 1.0f), ObjectAnimator.ofFloat(this, (Property<zl5, Float>) View.SCALE_Y, 0.5f, 1.0f), ObjectAnimator.ofFloat(this, (Property<zl5, Float>) View.SCALE_X, 0.5f, 1.0f));
            this.d.setDuration(350L);
            this.d.setInterpolator(t63.h);
        } else {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(this, (Property<zl5, Float>) property, 0.0f, 1.0f));
            this.d.setDuration(300L);
        }
        this.d.addListener(new vl5(this, b));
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
        Point point = bm.q;
        measure(View.MeasureSpec.makeMeasureSpec(point.x, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.x, TLObject.FLAG_31));
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        int M = iArr[1] - bm.M(4.0f);
        boolean z = this.h;
        byte b = this.f;
        if (b == 4) {
            M += bm.M(4.0f);
        } else if (b == 6 && z) {
            M = op9.w(10.0f, getMeasuredHeight() + view.getMeasuredHeight(), M);
        } else {
            if (b != 7) {
                if (b == 8) {
                    if (!z) {
                        M -= bm.M(10.0f);
                    }
                }
            }
            M = op9.w(8.0f, getMeasuredHeight() + view.getMeasuredHeight(), M);
        }
        int i3 = 0;
        if (b != 8 || !z) {
            measuredWidth = b == 3 ? iArr[0] : (view.getMeasuredWidth() / 2) + iArr[0];
        } else if (view instanceof qua) {
            qua quaVar = (qua) view;
            Drawable rightDrawable = quaVar.getRightDrawable();
            measuredWidth = (iArr[0] + (rightDrawable != null ? rightDrawable.getBounds().centerX() : quaVar.getTextWidth() / 2)) - bm.M(8.0f);
        } else {
            measuredWidth = view instanceof TextView ? (((TextView) view).getMeasuredWidth() + iArr[0]) - bm.M(16.5f) : iArr[0];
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
            float M2 = bm.M(44.0f);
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
            measuredWidth4 += bm.M(2.0f);
        }
        imageView.setTranslationX(measuredWidth4);
        if (i4 > view2.getMeasuredWidth() / 2) {
            if (measuredWidth4 < bm.M(10.0f)) {
                float M3 = measuredWidth4 - bm.M(10.0f);
                setTranslationX(getTranslationX() + M3);
                imageView.setTranslationX(measuredWidth4 - M3);
                return;
            }
            return;
        }
        if (measuredWidth4 > getMeasuredWidth() - bm.M(24.0f)) {
            float measuredWidth5 = (measuredWidth4 - getMeasuredWidth()) + bm.M(24.0f);
            setTranslationX(measuredWidth5);
            imageView.setTranslationX(measuredWidth4 - measuredWidth5);
        } else if (measuredWidth4 < bm.M(10.0f)) {
            float M4 = measuredWidth4 - bm.M(10.0f);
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

    public vd2 getMessageCell() {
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

    public void setVisibleListener(wl5 wl5Var) {
    }

    public zl5(Context context, int i) {
        this(i, null, context, false);
    }
}
