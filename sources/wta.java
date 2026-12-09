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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class wta extends FrameLayout {
    public final qua[] a;
    public qua b;
    public qua c;
    public CharSequence d;
    public int e;
    public Runnable f;
    public byte h;
    public final int[] n;
    public boolean r;
    public final /* synthetic */ xta s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wta(xta xtaVar, Context context) {
        super(context);
        this.s = xtaVar;
        this.a = new qua[2];
        this.n = new int[2];
        setClipChildren(false);
    }

    public final void a(int i) {
        qua quaVar = this.a[i];
        if (quaVar != null) {
            this.n[i] = this.h;
            quaVar.i(null);
            quaVar.setLeftDrawable((Drawable) null);
            quaVar.setDrawablePadding(bm.M(4.0f));
            byte b = this.h;
            xta xtaVar = this.s;
            if (b == 1) {
                Drawable mutate = getContext().getDrawable(R.drawable.ic_arrow_drop_down).mutate();
                mutate.setColorFilter(new PorterDuffColorFilter(xtaVar.p0, PorterDuff.Mode.SRC_IN));
                quaVar.i(new InsetDrawable(mutate, -bm.M(7.0f), 0, -bm.M(7.0f), 0));
                quaVar.setRightDrawableTopPadding(-bm.M(1.0f));
                quaVar.setDrawablePadding(bm.M(6.0f));
                return;
            }
            if (b == 2 || b == 3) {
                Drawable mutate2 = getContext().getDrawable(this.h == 2 ? R.drawable.attach_arrow_right : R.drawable.attach_arrow_left).mutate();
                mutate2.setColorFilter(new PorterDuffColorFilter(xtaVar.p0, PorterDuff.Mode.SRC_IN));
                if (this.h == 2) {
                    quaVar.i(mutate2);
                    quaVar.setRightDrawableTopPadding(bm.M(1.0f));
                } else {
                    quaVar.setLeftDrawable(mutate2);
                    quaVar.setLeftDrawableTopPadding(bm.M(1.0f));
                }
            }
        }
    }

    public final qua b() {
        qua quaVar = new qua(getContext());
        quaVar.setGravity(17);
        quaVar.setTextSize(14);
        quaVar.setTextColor(this.s.q0);
        addView(quaVar, k1f.e(-2, -2, 51));
        return quaVar;
    }

    public final void c(int i) {
        qua[] quaVarArr = this.a;
        if (quaVarArr[i] != null) {
            return;
        }
        qua quaVar = new qua(getContext());
        quaVar.setGravity(17);
        quaVar.setTypeface(bm.o());
        quaVar.setTextSize(17);
        xta xtaVar = this.s;
        quaVar.setTextColor(xtaVar.p0);
        quaVar.setEmojiColor(xtaVar.p0);
        quaVar.setDrawablePadding(bm.M(4.0f));
        quaVar.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        quaVar.setRightDrawableTopPadding(-bm.M(1.0f));
        quaVarArr[i] = quaVar;
        if (this.h != 0) {
            a(i);
        }
        addView(quaVar, 0, k1f.e(-2, -2, 51));
    }

    public final void d(CharSequence charSequence) {
        this.d = charSequence;
        qua quaVar = this.c;
        if (quaVar != null) {
            quaVar.animate().cancel();
            this.c.setVisibility(8);
        }
        qua quaVar2 = this.b;
        if (quaVar2 == null) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            quaVar2 = b();
            this.b = quaVar2;
        }
        quaVar2.animate().cancel();
        this.b.setAlpha(1.0f);
        this.b.setTranslationY(0.0f);
        this.b.k(charSequence);
        this.b.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
        requestLayout();
    }

    public final void e(CharSequence charSequence, boolean z, long j, t63 t63Var) {
        c(0);
        byte b = 1;
        c(1);
        qua[] quaVarArr = this.a;
        qua quaVar = quaVarArr[0];
        qua quaVar2 = quaVarArr[1];
        quaVarArr[0] = quaVar2;
        quaVarArr[1] = quaVar;
        int[] iArr = this.n;
        int i = iArr[0];
        iArr[0] = iArr[1];
        iArr[1] = i;
        quaVar2.animate().cancel();
        quaVar2.k(charSequence);
        quaVar2.setVisibility(0);
        quaVar2.setAlpha(0.0f);
        int M = bm.M(16.0f);
        if (!z) {
            M = -M;
        }
        quaVar2.setTranslationY(M);
        quaVar2.animate().alpha(1.0f).translationY(0.0f).setDuration(j).setInterpolator(t63Var).start();
        quaVar.animate().cancel();
        quaVar.animate().alpha(0.0f).translationY(z ? -bm.M(16.0f) : bm.M(16.0f)).setDuration(j).setInterpolator(t63Var).withEndAction(new vta(quaVar, b)).start();
        requestLayout();
    }

    public final void f() {
        xta xtaVar;
        int i = 0;
        while (true) {
            qua[] quaVarArr = this.a;
            int length = quaVarArr.length;
            xtaVar = this.s;
            if (i >= length) {
                break;
            }
            qua quaVar = quaVarArr[i];
            if (quaVar != null) {
                quaVar.setTextColor(xtaVar.p0);
                quaVar.setEmojiColor(xtaVar.p0);
                int i2 = this.n[i];
                if (i2 != 0) {
                    Drawable leftDrawable = i2 == 3 ? quaVar.getLeftDrawable() : quaVar.getRightDrawable();
                    if (leftDrawable != null) {
                        leftDrawable.setColorFilter(new PorterDuffColorFilter(xtaVar.p0, PorterDuff.Mode.SRC_IN));
                    }
                }
            }
            i++;
        }
        qua quaVar2 = this.b;
        if (quaVar2 != null) {
            quaVar2.setTextColor(xtaVar.q0);
        }
        qua quaVar3 = this.c;
        if (quaVar3 != null) {
            quaVar3.setTextColor(xtaVar.q0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        int i6 = i4 - i2;
        qua quaVar = this.b;
        boolean z2 = (quaVar == null || quaVar.getVisibility() == 8) ? false : true;
        qua[] quaVarArr = this.a;
        for (qua quaVar2 : quaVarArr) {
            if (quaVar2 != null && quaVar2.getVisibility() != 8) {
                int M = z2 ? bm.M(5.0f) + (((i6 / 2) - quaVar2.getTextHeight()) / 2) : (i6 - quaVar2.getTextHeight()) / 2;
                int measuredWidth = (i5 - quaVar2.getMeasuredWidth()) / 2;
                int paddingTop = M - quaVar2.getPaddingTop();
                quaVar2.layout(measuredWidth, paddingTop, quaVar2.getMeasuredWidth() + measuredWidth, quaVar2.getMeasuredHeight() + paddingTop);
            }
        }
        if (z2) {
            qua[] quaVarArr2 = {this.b, this.c};
            for (int i7 = 0; i7 < 2; i7++) {
                qua quaVar3 = quaVarArr2[i7];
                if (quaVar3 != null && quaVar3.getVisibility() != 8) {
                    int i8 = i6 / 2;
                    int textHeight = (((i8 - quaVar3.getTextHeight()) / 2) + i8) - bm.M(2.0f);
                    int measuredWidth2 = (i5 - quaVar3.getMeasuredWidth()) / 2;
                    quaVar3.layout(measuredWidth2, textHeight, quaVar3.getMeasuredWidth() + measuredWidth2, quaVar3.getTextHeight() + textHeight);
                }
            }
        }
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt != quaVarArr[0] && childAt != quaVarArr[1] && childAt != this.b && childAt != this.c && childAt.getVisibility() != 8) {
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
        qua[] quaVarArr = this.a;
        for (qua quaVar : quaVarArr) {
            if (quaVar != null && quaVar.getVisibility() != 8) {
                quaVar.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(quaVar.getPaddingBottom() + quaVar.getPaddingTop() + bm.M(24.0f), TLObject.FLAG_31));
            }
        }
        qua quaVar2 = this.b;
        if (quaVar2 != null && quaVar2.getVisibility() != 8) {
            this.b.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_31));
        }
        qua quaVar3 = this.c;
        if (quaVar3 != null && quaVar3.getVisibility() != 8) {
            this.c.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_31));
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != quaVarArr[0] && childAt != quaVarArr[1] && childAt != this.b && childAt != this.c && childAt.getVisibility() != 8) {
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
        qua quaVar = this.a[0];
        if (this.f == null || quaVar == null || quaVar.getVisibility() != 0) {
            this.r = false;
            return false;
        }
        float x = getX() + motionEvent.getX();
        float y = motionEvent.getY();
        xta xtaVar = this.s;
        titlePillLeft = xtaVar.getTitlePillLeft();
        if (x >= titlePillLeft) {
            titlePillRight = xtaVar.getTitlePillRight();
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
