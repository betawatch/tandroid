// default package

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class wg1 extends dh1 {
    public final j9d V;
    public final /* synthetic */ fh1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wg1(fh1 fh1Var, Context context) {
        super(fh1Var, context);
        this.W = fh1Var;
        this.V = new j9d();
    }

    @Override // oya
    public final void N(Drawable drawable) {
        j9d j9dVar = this.V;
        p55 c = j9dVar.c(drawable);
        j9dVar.a(c);
        Typeface typeface = bm.a;
        fh1 fh1Var = this.W;
        fh1Var.a.a = c;
        j02 j02Var = fh1Var.X;
        if (j02Var != null) {
            j02Var.invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        sl4 sl4Var = sl4.f;
        if (sl4Var == null || !sl4Var.a) {
            return super.dispatchTouchEvent(motionEvent);
        }
        cd0 cd0Var = (cd0) sl4.t().d;
        if (cd0Var == null) {
            return true;
        }
        cd0Var.onTouchEvent(motionEvent);
        return true;
    }

    @Override // oya, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        fc7 fc7Var = MediaController.y().v0;
        if (fc7Var == null || !fc7Var.q4() || fc7Var.T == 0) {
            return;
        }
        long E0 = fc7.E0(fc7Var.k);
        fh1 fh1Var = this.W;
        if (E0 == (-fh1Var.f.id)) {
            MediaController.y().o0(fh1Var.O0(false), fh1Var.f0, fh1Var.e0, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0081  */
    @Override // oya, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        a aVar;
        a aVar2;
        int i11;
        a aVar3;
        a aVar4;
        a aVar5;
        a aVar6;
        int childCount = getChildCount();
        int i12 = 0;
        while (true) {
            fh1 fh1Var = this.W;
            if (i12 >= childCount) {
                fh1Var.h1();
                K();
                return;
            }
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i13 = layoutParams.gravity;
                if (i13 == -1) {
                    i13 = 51;
                }
                int i14 = i13 & xw7.w1;
                int i15 = i13 & 7;
                if (i15 == 1) {
                    i5 = (((i3 - i) - measuredWidth) / 2) + layoutParams.leftMargin;
                    i6 = layoutParams.rightMargin;
                } else if (i15 != 5) {
                    i7 = layoutParams.leftMargin;
                    if (i14 == 16) {
                        if (i14 == 48) {
                            i10 = layoutParams.topMargin + getPaddingTop();
                            aVar4 = ((e) fh1Var).actionBar;
                            if (childAt != aVar4) {
                                aVar5 = ((e) fh1Var).actionBar;
                                if (aVar5.getVisibility() == 0) {
                                    aVar6 = ((e) fh1Var).actionBar;
                                    i10 += aVar6.getMeasuredHeight();
                                }
                            }
                        } else if (i14 != 80) {
                            i10 = layoutParams.topMargin;
                        } else {
                            i8 = (i4 - i2) - measuredHeight;
                            i9 = layoutParams.bottomMargin;
                        }
                        if (childAt == fh1Var.I) {
                            int M = bm.M(24.0f);
                            aVar2 = ((e) fh1Var).actionBar;
                            if (aVar2.getVisibility() == 0) {
                                aVar3 = ((e) fh1Var).actionBar;
                                i11 = aVar3.getMeasuredHeight() / 2;
                            } else {
                                i11 = 0;
                            }
                            i10 -= M - i11;
                        } else {
                            aVar = ((e) fh1Var).actionBar;
                            if (childAt == aVar) {
                                i10 -= getPaddingTop();
                            } else if (childAt == this.M || childAt == fh1Var.X) {
                                i10 = 0;
                            } else if (childAt == fh1Var.w) {
                                i10 = -fh1Var.e;
                            }
                        }
                        childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
                    } else {
                        i8 = (((i4 - i2) - measuredHeight) / 2) + layoutParams.topMargin;
                        i9 = layoutParams.bottomMargin;
                    }
                    i10 = i8 - i9;
                    if (childAt == fh1Var.I) {
                    }
                    childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
                } else {
                    i5 = i3 - measuredWidth;
                    i6 = layoutParams.rightMargin;
                }
                i7 = i5 - i6;
                if (i14 == 16) {
                }
                i10 = i8 - i9;
                if (childAt == fh1Var.I) {
                }
                childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
            }
            i12++;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        a aVar2;
        a aVar3;
        a aVar4;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        fh1 fh1Var = this.W;
        p55 p55Var = fh1Var.a.a;
        if (p55Var instanceof t55) {
            t55 t55Var = (t55) p55Var;
            t55Var.h = size;
            t55Var.n = size2;
        }
        setMeasuredDimension(size, size2);
        int paddingTop = size2 - getPaddingTop();
        aVar = ((e) fh1Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        aVar2 = ((e) fh1Var).actionBar;
        int measuredHeight = aVar2.getMeasuredHeight();
        aVar3 = ((e) fh1Var).actionBar;
        if (aVar3.getVisibility() == 0) {
            paddingTop -= measuredHeight;
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar4 = ((e) fh1Var).actionBar;
                if (childAt != aVar4) {
                    if (childAt == fh1Var.w || childAt == fh1Var.n) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.max(bm.M(10.0f), View.MeasureSpec.getSize(i2)) + (fh1Var.e << 1), TLObject.FLAG_30));
                    } else if (childAt == fh1Var.I) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(paddingTop, TLObject.FLAG_30));
                    } else {
                        measureChildWithMargins(childAt, i, 0, i2, 0);
                    }
                }
            }
        }
    }
}
