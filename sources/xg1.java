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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class xg1 extends fh1 {
    public final f4d U;
    public final /* synthetic */ hh1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xg1(hh1 hh1Var, Context context) {
        super(hh1Var, context);
        this.V = hh1Var;
        this.U = new f4d();
    }

    @Override // hva
    public final void N(Drawable drawable) {
        f4d f4dVar = this.U;
        q45 c = f4dVar.c(drawable);
        f4dVar.a(c);
        Typeface typeface = bm.a;
        hh1 hh1Var = this.V;
        hh1Var.a.a = c;
        t02 t02Var = hh1Var.X;
        if (t02Var != null) {
            t02Var.invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        hl4 hl4Var = hl4.f;
        if (hl4Var == null || !hl4Var.a) {
            return super.dispatchTouchEvent(motionEvent);
        }
        bd0 bd0Var = (bd0) hl4.r().d;
        if (bd0Var == null) {
            return true;
        }
        bd0Var.onTouchEvent(motionEvent);
        return true;
    }

    @Override // hva, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        pa7 pa7Var = MediaController.z().v0;
        if (pa7Var == null || !pa7Var.h4() || pa7Var.T == 0) {
            return;
        }
        long B0 = pa7.B0(pa7Var.k);
        hh1 hh1Var = this.V;
        if (B0 == (-hh1Var.f.id)) {
            MediaController.z().s0(hh1Var.N0(false), hh1Var.f0, hh1Var.e0, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0081  */
    @Override // hva, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
            hh1 hh1Var = this.V;
            if (i12 >= childCount) {
                hh1Var.h1();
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
                int i14 = i13 & dv7.w1;
                int i15 = i13 & 7;
                if (i15 == 1) {
                    i5 = (((i3 - i) - measuredWidth) / 2) + layoutParams.leftMargin;
                    i6 = layoutParams.rightMargin;
                } else if (i15 != 5) {
                    i7 = layoutParams.leftMargin;
                    if (i14 == 16) {
                        if (i14 == 48) {
                            i10 = layoutParams.topMargin + getPaddingTop();
                            aVar4 = ((e) hh1Var).actionBar;
                            if (childAt != aVar4) {
                                aVar5 = ((e) hh1Var).actionBar;
                                if (aVar5.getVisibility() == 0) {
                                    aVar6 = ((e) hh1Var).actionBar;
                                    i10 += aVar6.getMeasuredHeight();
                                }
                            }
                        } else if (i14 != 80) {
                            i10 = layoutParams.topMargin;
                        } else {
                            i8 = (i4 - i2) - measuredHeight;
                            i9 = layoutParams.bottomMargin;
                        }
                        if (childAt == hh1Var.I) {
                            int M = bm.M(24.0f);
                            aVar2 = ((e) hh1Var).actionBar;
                            if (aVar2.getVisibility() == 0) {
                                aVar3 = ((e) hh1Var).actionBar;
                                i11 = aVar3.getMeasuredHeight() / 2;
                            } else {
                                i11 = 0;
                            }
                            i10 -= M - i11;
                        } else {
                            aVar = ((e) hh1Var).actionBar;
                            if (childAt == aVar) {
                                i10 -= getPaddingTop();
                            } else if (childAt == this.M || childAt == hh1Var.X) {
                                i10 = 0;
                            } else if (childAt == hh1Var.w) {
                                i10 = -hh1Var.e;
                            }
                        }
                        childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
                    } else {
                        i8 = (((i4 - i2) - measuredHeight) / 2) + layoutParams.topMargin;
                        i9 = layoutParams.bottomMargin;
                    }
                    i10 = i8 - i9;
                    if (childAt == hh1Var.I) {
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
                if (childAt == hh1Var.I) {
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
        hh1 hh1Var = this.V;
        q45 q45Var = hh1Var.a.a;
        if (q45Var instanceof r45) {
            ((r45) q45Var).c(size, size2);
        }
        setMeasuredDimension(size, size2);
        int paddingTop = size2 - getPaddingTop();
        aVar = ((e) hh1Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        aVar2 = ((e) hh1Var).actionBar;
        int measuredHeight = aVar2.getMeasuredHeight();
        aVar3 = ((e) hh1Var).actionBar;
        if (aVar3.getVisibility() == 0) {
            paddingTop -= measuredHeight;
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar4 = ((e) hh1Var).actionBar;
                if (childAt != aVar4) {
                    if (childAt == hh1Var.w || childAt == hh1Var.n) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.max(bm.M(10.0f), View.MeasureSpec.getSize(i2)) + (hh1Var.e << 1), TLObject.FLAG_30));
                    } else if (childAt == hh1Var.I) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(paddingTop, TLObject.FLAG_30));
                    } else {
                        measureChildWithMargins(childAt, i, 0, i2, 0);
                    }
                }
            }
        }
    }
}
