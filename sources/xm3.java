// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class xm3 extends FrameLayout {
    public boolean a;
    public final /* synthetic */ ym3 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xm3(ym3 ym3Var, Context context) {
        super(context);
        this.b = ym3Var;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        ym3 ym3Var = this.b;
        int size = ym3Var.N.size();
        int i5 = ym3Var.r;
        boolean z = i5 == 0 && ym3Var.h == 0 && ij7.s1(ym3Var.G).T.f(2305843009213693953L) != null;
        View view = (View) getParent();
        int i6 = view instanceof bn0 ? ((bn0) view).g3 : 0;
        boolean z2 = ym3Var.K;
        int paddingTop = view.getPaddingTop();
        int paddingBottom = view.getPaddingBottom();
        int i7 = paddingTop - i6;
        if (i5 == 1 && size == 1 && ((wm3) ym3Var.N.get(0)).a == 19) {
            i3 = View.MeasureSpec.getSize(i2);
            if (i3 == 0) {
                i3 = view.getMeasuredHeight();
            }
            if (i3 == 0) {
                i3 = (bm.q.y - a.getCurrentActionBarHeight()) - bm.m;
            }
            if (ym3Var.S.L) {
                i3 += bm.M(81.0f);
            }
        } else {
            if (size != 0 && (i7 != 0 || z)) {
                int size2 = View.MeasureSpec.getSize(i2);
                if (size2 == 0) {
                    size2 = view.getMeasuredHeight();
                }
                if (size2 == 0) {
                    size2 = (bm.q.y - a.getCurrentActionBarHeight()) - bm.m;
                }
                int i8 = size2 - i6;
                int M = bm.M(doa.l1 ? 76.0f : 70.0f);
                int i9 = 0;
                for (int i10 = 0; i10 < size; i10++) {
                    int i11 = ((wm3) ym3Var.N.get(i10)).a;
                    ArrayList arrayList = ym3Var.N;
                    if (i11 == 0) {
                        if (((wm3) arrayList.get(i10)).f && !z2) {
                            i9 += bm.M(doa.l1 ? 86.0f : 91.0f);
                        }
                        i9 += M;
                    } else {
                        if (((wm3) arrayList.get(i10)).a != 1) {
                        }
                        i9 += M;
                    }
                }
                int i12 = (size - 1) + i9;
                ArrayList arrayList2 = ym3Var.d;
                if (arrayList2 != null) {
                    i12 = ms9.v(52.0f, (ym3Var.d.size() - 1) + (bm.M(58.0f) * arrayList2.size()), i12);
                }
                int i13 = z ? M + 1 : 0;
                if (i12 < i8) {
                    i3 = ((i8 - i12) + i13) - paddingBottom;
                    if (i7 != 0) {
                        i3 -= bm.m;
                        if (!z2) {
                            if (!ym3Var.T) {
                                i3 -= a.getCurrentActionBarHeight();
                                if (getParent() instanceof jm3) {
                                    i4 = ((jm3) getParent()).B3;
                                    i3 -= i4;
                                }
                            }
                        }
                        i3 -= i7;
                    }
                } else {
                    int i14 = i12 - i8;
                    if (i14 < i13) {
                        i3 = (i13 - i14) - paddingBottom;
                        if (i7 != 0) {
                            i3 -= bm.m;
                            if (!z2) {
                                if (!ym3Var.T) {
                                    i3 -= a.getCurrentActionBarHeight();
                                    if (getParent() instanceof jm3) {
                                        i4 = ((jm3) getParent()).B3;
                                        i3 -= i4;
                                    }
                                }
                            }
                            i3 -= i7;
                        }
                    }
                }
            }
            i3 = 0;
        }
        int i15 = i3 >= 0 ? i3 : 0;
        if (ym3Var.T) {
            i15 += bm.M(1000.0f);
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i15, TLObject.FLAG_30));
    }
}
