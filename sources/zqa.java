// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class zqa extends FrameLayout {
    public final tra[] a;
    public tra b;
    public tra c;
    public CharSequence d;
    public int e;
    public Runnable f;
    public byte h;
    public final int[] n;
    public boolean r;
    public final /* synthetic */ ara s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zqa(ara araVar, Context context) {
        super(context);
        this.s = araVar;
        this.a = new tra[2];
        this.n = new int[2];
        setClipChildren(false);
    }

    public final void a(int i) {
        tra traVar = this.a[i];
        if (traVar != null) {
            this.n[i] = this.h;
            traVar.i(null);
            traVar.setLeftDrawable((Drawable) null);
            traVar.setDrawablePadding(ol.M(4.0f));
            byte b = this.h;
            ara araVar = this.s;
            if (b == 1) {
                Drawable mutate = getContext().getDrawable(R.drawable.ic_arrow_drop_down).mutate();
                mutate.setColorFilter(new PorterDuffColorFilter(araVar.p0, PorterDuff.Mode.SRC_IN));
                traVar.i(new InsetDrawable(mutate, -ol.M(7.0f), 0, -ol.M(7.0f), 0));
                traVar.setRightDrawableTopPadding(-ol.M(1.0f));
                traVar.setDrawablePadding(ol.M(6.0f));
                return;
            }
            if (b == 2 || b == 3) {
                Drawable mutate2 = getContext().getDrawable(this.h == 2 ? R.drawable.attach_arrow_right : R.drawable.attach_arrow_left).mutate();
                mutate2.setColorFilter(new PorterDuffColorFilter(araVar.p0, PorterDuff.Mode.SRC_IN));
                if (this.h == 2) {
                    traVar.i(mutate2);
                    traVar.setRightDrawableTopPadding(ol.M(1.0f));
                } else {
                    traVar.setLeftDrawable(mutate2);
                    traVar.setLeftDrawableTopPadding(ol.M(1.0f));
                }
            }
        }
    }

    public final tra b() {
        tra traVar = new tra(getContext());
        traVar.setGravity(17);
        traVar.setTextSize(14);
        traVar.setTextColor(this.s.q0);
        addView(traVar, sye.e(-2, -2, 51));
        return traVar;
    }

    public final void c(int i) {
        tra[] traVarArr = this.a;
        if (traVarArr[i] != null) {
            return;
        }
        tra traVar = new tra(getContext());
        traVar.setGravity(17);
        traVar.setTypeface(ol.o());
        traVar.setTextSize(17);
        ara araVar = this.s;
        traVar.setTextColor(araVar.p0);
        traVar.setEmojiColor(araVar.p0);
        traVar.setDrawablePadding(ol.M(4.0f));
        traVar.setPadding(0, ol.M(8.0f), 0, ol.M(8.0f));
        traVar.setRightDrawableTopPadding(-ol.M(1.0f));
        traVarArr[i] = traVar;
        if (this.h != 0) {
            a(i);
        }
        addView(traVar, 0, sye.e(-2, -2, 51));
    }

    public final void d(CharSequence charSequence) {
        this.d = charSequence;
        tra traVar = this.c;
        if (traVar != null) {
            traVar.animate().cancel();
            this.c.setVisibility(8);
        }
        tra traVar2 = this.b;
        if (traVar2 == null) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            traVar2 = b();
            this.b = traVar2;
        }
        traVar2.animate().cancel();
        this.b.setAlpha(1.0f);
        this.b.setTranslationY(0.0f);
        this.b.k(charSequence);
        this.b.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
        requestLayout();
    }

    public final void e(CharSequence charSequence, boolean z, long j, j63 j63Var) {
        c(0);
        byte b = 1;
        c(1);
        tra[] traVarArr = this.a;
        tra traVar = traVarArr[0];
        tra traVar2 = traVarArr[1];
        traVarArr[0] = traVar2;
        traVarArr[1] = traVar;
        int[] iArr = this.n;
        int i = iArr[0];
        iArr[0] = iArr[1];
        iArr[1] = i;
        traVar2.animate().cancel();
        traVar2.k(charSequence);
        traVar2.setVisibility(0);
        traVar2.setAlpha(0.0f);
        int M = ol.M(16.0f);
        if (!z) {
            M = -M;
        }
        traVar2.setTranslationY(M);
        traVar2.animate().alpha(1.0f).translationY(0.0f).setDuration(j).setInterpolator(j63Var).start();
        traVar.animate().cancel();
        traVar.animate().alpha(0.0f).translationY(z ? -ol.M(16.0f) : ol.M(16.0f)).setDuration(j).setInterpolator(j63Var).withEndAction(new yqa(traVar, b)).start();
        requestLayout();
    }

    public final void f() {
        ara araVar;
        int i = 0;
        while (true) {
            tra[] traVarArr = this.a;
            int length = traVarArr.length;
            araVar = this.s;
            if (i >= length) {
                break;
            }
            tra traVar = traVarArr[i];
            if (traVar != null) {
                traVar.setTextColor(araVar.p0);
                traVar.setEmojiColor(araVar.p0);
                int i2 = this.n[i];
                if (i2 != 0) {
                    Drawable leftDrawable = i2 == 3 ? traVar.getLeftDrawable() : traVar.getRightDrawable();
                    if (leftDrawable != null) {
                        leftDrawable.setColorFilter(new PorterDuffColorFilter(araVar.p0, PorterDuff.Mode.SRC_IN));
                    }
                }
            }
            i++;
        }
        tra traVar2 = this.b;
        if (traVar2 != null) {
            traVar2.setTextColor(araVar.q0);
        }
        tra traVar3 = this.c;
        if (traVar3 != null) {
            traVar3.setTextColor(araVar.q0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        int i6 = i4 - i2;
        tra traVar = this.b;
        boolean z2 = (traVar == null || traVar.getVisibility() == 8) ? false : true;
        tra[] traVarArr = this.a;
        for (tra traVar2 : traVarArr) {
            if (traVar2 != null && traVar2.getVisibility() != 8) {
                int M = z2 ? ol.M(5.0f) + (((i6 / 2) - traVar2.getTextHeight()) / 2) : (i6 - traVar2.getTextHeight()) / 2;
                int measuredWidth = (i5 - traVar2.getMeasuredWidth()) / 2;
                int paddingTop = M - traVar2.getPaddingTop();
                traVar2.layout(measuredWidth, paddingTop, traVar2.getMeasuredWidth() + measuredWidth, traVar2.getMeasuredHeight() + paddingTop);
            }
        }
        if (z2) {
            tra[] traVarArr2 = {this.b, this.c};
            for (int i7 = 0; i7 < 2; i7++) {
                tra traVar3 = traVarArr2[i7];
                if (traVar3 != null && traVar3.getVisibility() != 8) {
                    int i8 = i6 / 2;
                    int textHeight = (((i8 - traVar3.getTextHeight()) / 2) + i8) - ol.M(2.0f);
                    int measuredWidth2 = (i5 - traVar3.getMeasuredWidth()) / 2;
                    traVar3.layout(measuredWidth2, textHeight, traVar3.getMeasuredWidth() + measuredWidth2, traVar3.getTextHeight() + textHeight);
                }
            }
        }
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt != traVarArr[0] && childAt != traVarArr[1] && childAt != this.b && childAt != this.c && childAt.getVisibility() != 8) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                int i10 = layoutParams.leftMargin;
                int measuredHeight = (((i6 - childAt.getMeasuredHeight()) / 2) + layoutParams.topMargin) - layoutParams.bottomMargin;
                childAt.layout(i10, measuredHeight, childAt.getMeasuredWidth() + i10, childAt.getMeasuredHeight() + measuredHeight);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int max = Math.max(0, size - (this.e << 1));
        tra[] traVarArr = this.a;
        for (tra traVar : traVarArr) {
            if (traVar != null && traVar.getVisibility() != 8) {
                traVar.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(traVar.getPaddingBottom() + traVar.getPaddingTop() + ol.M(24.0f), TLObject.FLAG_31));
            }
        }
        tra traVar2 = this.b;
        if (traVar2 != null && traVar2.getVisibility() != 8) {
            this.b.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ol.M(20.0f), TLObject.FLAG_31));
        }
        tra traVar3 = this.c;
        if (traVar3 != null && traVar3.getVisibility() != 8) {
            this.c.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ol.M(20.0f), TLObject.FLAG_31));
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != traVarArr[0] && childAt != traVarArr[1] && childAt != this.b && childAt != this.c && childAt.getVisibility() != 8) {
                measureChildWithMargins(childAt, i, 0, i2, 0);
            }
        }
        setMeasuredDimension(size, size2);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0064  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float titlePillLeft;
        boolean z;
        int actionMasked;
        float titlePillRight;
        tra traVar = this.a[0];
        if (this.f == null || traVar == null || traVar.getVisibility() != 0) {
            this.r = false;
            return false;
        }
        float x = getX() + motionEvent.getX();
        float y = motionEvent.getY();
        ara araVar = this.s;
        titlePillLeft = araVar.getTitlePillLeft();
        if (x >= titlePillLeft) {
            titlePillRight = araVar.getTitlePillRight();
            if (x <= titlePillRight && y >= 0.0f && y <= getHeight()) {
                z = true;
                actionMasked = motionEvent.getActionMasked();
                if (actionMasked != 0) {
                    this.r = z;
                    return z;
                }
                if (actionMasked != 1) {
                    if (actionMasked != 3) {
                        return this.r;
                    }
                    this.r = false;
                    return true;
                }
                if (this.r && z) {
                    playSoundEffect(0);
                    this.f.run();
                }
                this.r = false;
                return true;
            }
        }
        z = false;
        actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
        }
    }
}
