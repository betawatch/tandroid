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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class zsa extends FrameLayout {
    public final tta[] a;
    public tta b;
    public tta c;
    public CharSequence d;
    public int e;
    public Runnable f;
    public byte h;
    public final int[] n;
    public boolean r;
    public final /* synthetic */ ata s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zsa(ata ataVar, Context context) {
        super(context);
        this.s = ataVar;
        this.a = new tta[2];
        this.n = new int[2];
        setClipChildren(false);
    }

    public final void a(int i) {
        tta ttaVar = this.a[i];
        if (ttaVar != null) {
            this.n[i] = this.h;
            ttaVar.i(null);
            ttaVar.setLeftDrawable((Drawable) null);
            ttaVar.setDrawablePadding(ul.M(4.0f));
            byte b = this.h;
            ata ataVar = this.s;
            if (b == 1) {
                Drawable mutate = getContext().getDrawable(R.drawable.ic_arrow_drop_down).mutate();
                mutate.setColorFilter(new PorterDuffColorFilter(ataVar.p0, PorterDuff.Mode.SRC_IN));
                ttaVar.i(new InsetDrawable(mutate, -ul.M(7.0f), 0, -ul.M(7.0f), 0));
                ttaVar.setRightDrawableTopPadding(-ul.M(1.0f));
                ttaVar.setDrawablePadding(ul.M(6.0f));
                return;
            }
            if (b == 2 || b == 3) {
                Drawable mutate2 = getContext().getDrawable(this.h == 2 ? R.drawable.attach_arrow_right : R.drawable.attach_arrow_left).mutate();
                mutate2.setColorFilter(new PorterDuffColorFilter(ataVar.p0, PorterDuff.Mode.SRC_IN));
                if (this.h == 2) {
                    ttaVar.i(mutate2);
                    ttaVar.setRightDrawableTopPadding(ul.M(1.0f));
                } else {
                    ttaVar.setLeftDrawable(mutate2);
                    ttaVar.setLeftDrawableTopPadding(ul.M(1.0f));
                }
            }
        }
    }

    public final tta b() {
        tta ttaVar = new tta(getContext());
        ttaVar.setGravity(17);
        ttaVar.setTextSize(14);
        ttaVar.setTextColor(this.s.q0);
        addView(ttaVar, n0f.e(-2, -2, 51));
        return ttaVar;
    }

    public final void c(int i) {
        tta[] ttaVarArr = this.a;
        if (ttaVarArr[i] != null) {
            return;
        }
        tta ttaVar = new tta(getContext());
        ttaVar.setGravity(17);
        ttaVar.setTypeface(ul.o());
        ttaVar.setTextSize(17);
        ata ataVar = this.s;
        ttaVar.setTextColor(ataVar.p0);
        ttaVar.setEmojiColor(ataVar.p0);
        ttaVar.setDrawablePadding(ul.M(4.0f));
        ttaVar.setPadding(0, ul.M(8.0f), 0, ul.M(8.0f));
        ttaVar.setRightDrawableTopPadding(-ul.M(1.0f));
        ttaVarArr[i] = ttaVar;
        if (this.h != 0) {
            a(i);
        }
        addView(ttaVar, 0, n0f.e(-2, -2, 51));
    }

    public final void d(CharSequence charSequence) {
        this.d = charSequence;
        tta ttaVar = this.c;
        if (ttaVar != null) {
            ttaVar.animate().cancel();
            this.c.setVisibility(8);
        }
        tta ttaVar2 = this.b;
        if (ttaVar2 == null) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            ttaVar2 = b();
            this.b = ttaVar2;
        }
        ttaVar2.animate().cancel();
        this.b.setAlpha(1.0f);
        this.b.setTranslationY(0.0f);
        this.b.k(charSequence);
        this.b.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
        requestLayout();
    }

    public final void e(CharSequence charSequence, boolean z, long j, n63 n63Var) {
        c(0);
        byte b = 1;
        c(1);
        tta[] ttaVarArr = this.a;
        tta ttaVar = ttaVarArr[0];
        tta ttaVar2 = ttaVarArr[1];
        ttaVarArr[0] = ttaVar2;
        ttaVarArr[1] = ttaVar;
        int[] iArr = this.n;
        int i = iArr[0];
        iArr[0] = iArr[1];
        iArr[1] = i;
        ttaVar2.animate().cancel();
        ttaVar2.k(charSequence);
        ttaVar2.setVisibility(0);
        ttaVar2.setAlpha(0.0f);
        int M = ul.M(16.0f);
        if (!z) {
            M = -M;
        }
        ttaVar2.setTranslationY(M);
        ttaVar2.animate().alpha(1.0f).translationY(0.0f).setDuration(j).setInterpolator(n63Var).start();
        ttaVar.animate().cancel();
        ttaVar.animate().alpha(0.0f).translationY(z ? -ul.M(16.0f) : ul.M(16.0f)).setDuration(j).setInterpolator(n63Var).withEndAction(new ysa(ttaVar, b)).start();
        requestLayout();
    }

    public final void f() {
        ata ataVar;
        int i = 0;
        while (true) {
            tta[] ttaVarArr = this.a;
            int length = ttaVarArr.length;
            ataVar = this.s;
            if (i >= length) {
                break;
            }
            tta ttaVar = ttaVarArr[i];
            if (ttaVar != null) {
                ttaVar.setTextColor(ataVar.p0);
                ttaVar.setEmojiColor(ataVar.p0);
                int i2 = this.n[i];
                if (i2 != 0) {
                    Drawable leftDrawable = i2 == 3 ? ttaVar.getLeftDrawable() : ttaVar.getRightDrawable();
                    if (leftDrawable != null) {
                        leftDrawable.setColorFilter(new PorterDuffColorFilter(ataVar.p0, PorterDuff.Mode.SRC_IN));
                    }
                }
            }
            i++;
        }
        tta ttaVar2 = this.b;
        if (ttaVar2 != null) {
            ttaVar2.setTextColor(ataVar.q0);
        }
        tta ttaVar3 = this.c;
        if (ttaVar3 != null) {
            ttaVar3.setTextColor(ataVar.q0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        int i6 = i4 - i2;
        tta ttaVar = this.b;
        boolean z2 = (ttaVar == null || ttaVar.getVisibility() == 8) ? false : true;
        tta[] ttaVarArr = this.a;
        for (tta ttaVar2 : ttaVarArr) {
            if (ttaVar2 != null && ttaVar2.getVisibility() != 8) {
                int M = z2 ? ul.M(5.0f) + (((i6 / 2) - ttaVar2.getTextHeight()) / 2) : (i6 - ttaVar2.getTextHeight()) / 2;
                int measuredWidth = (i5 - ttaVar2.getMeasuredWidth()) / 2;
                int paddingTop = M - ttaVar2.getPaddingTop();
                ttaVar2.layout(measuredWidth, paddingTop, ttaVar2.getMeasuredWidth() + measuredWidth, ttaVar2.getMeasuredHeight() + paddingTop);
            }
        }
        if (z2) {
            tta[] ttaVarArr2 = {this.b, this.c};
            for (int i7 = 0; i7 < 2; i7++) {
                tta ttaVar3 = ttaVarArr2[i7];
                if (ttaVar3 != null && ttaVar3.getVisibility() != 8) {
                    int i8 = i6 / 2;
                    int textHeight = (((i8 - ttaVar3.getTextHeight()) / 2) + i8) - ul.M(2.0f);
                    int measuredWidth2 = (i5 - ttaVar3.getMeasuredWidth()) / 2;
                    ttaVar3.layout(measuredWidth2, textHeight, ttaVar3.getMeasuredWidth() + measuredWidth2, ttaVar3.getTextHeight() + textHeight);
                }
            }
        }
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt != ttaVarArr[0] && childAt != ttaVarArr[1] && childAt != this.b && childAt != this.c && childAt.getVisibility() != 8) {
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
        tta[] ttaVarArr = this.a;
        for (tta ttaVar : ttaVarArr) {
            if (ttaVar != null && ttaVar.getVisibility() != 8) {
                ttaVar.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ttaVar.getPaddingBottom() + ttaVar.getPaddingTop() + ul.M(24.0f), TLObject.FLAG_31));
            }
        }
        tta ttaVar2 = this.b;
        if (ttaVar2 != null && ttaVar2.getVisibility() != 8) {
            this.b.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ul.M(20.0f), TLObject.FLAG_31));
        }
        tta ttaVar3 = this.c;
        if (ttaVar3 != null && ttaVar3.getVisibility() != 8) {
            this.c.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ul.M(20.0f), TLObject.FLAG_31));
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != ttaVarArr[0] && childAt != ttaVarArr[1] && childAt != this.b && childAt != this.c && childAt.getVisibility() != 8) {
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
        tta ttaVar = this.a[0];
        if (this.f == null || ttaVar == null || ttaVar.getVisibility() != 0) {
            this.r = false;
            return false;
        }
        float x = getX() + motionEvent.getX();
        float y = motionEvent.getY();
        ata ataVar = this.s;
        titlePillLeft = ataVar.getTitlePillLeft();
        if (x >= titlePillLeft) {
            titlePillRight = ataVar.getTitlePillRight();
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
