// default package

import android.content.Context;
import android.graphics.Point;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class wx0 extends v32 {
    public final /* synthetic */ byte d0;
    public final /* synthetic */ Object e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wx0(byte b, Context context, Object obj) {
        super(context);
        this.d0 = b;
        this.e0 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0096  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        int i3;
        float f;
        int size;
        byte b = this.d0;
        Object obj = this.e0;
        switch (b) {
            case 0:
                fy0 fy0Var = (fy0) obj;
                by0 by0Var = fy0Var.n0;
                int size2 = View.MeasureSpec.getSize(i2);
                if (!bm.R1()) {
                    Point point = bm.q;
                    if (point.x > point.y) {
                        i3 = (int) (size2 / 3.5f);
                        if (i3 < 0) {
                            i3 = 0;
                        }
                        f = i3;
                        if (getOffsetY() != f && !fy0Var.e0 && fy0Var.V0) {
                            fy0Var.H = true;
                            setOffsetY(f);
                            fy0Var.H = false;
                            fy0Var.V0 = false;
                        }
                        if (!fy0Var.f0 && bm.R1() && !bm.E && !bm.Q1()) {
                            Point point2 = bm.q;
                            i = View.MeasureSpec.makeMeasureSpec((int) (Math.min(point2.x, point2.y) * 0.8f), TLObject.FLAG_30);
                        }
                        size = View.MeasureSpec.getSize(i2);
                        if (!fy0Var.f0) {
                            size = (size - bm.m) - a.getCurrentActionBarHeight();
                        }
                        if (by0Var != null && by0Var.getTotalHeight() > 0) {
                            size -= by0Var.getTotalHeight();
                        }
                        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(24.0f) + size, TLObject.FLAG_30));
                        break;
                    }
                }
                i3 = (size2 / 5) << 1;
                if (i3 < 0) {
                }
                f = i3;
                if (getOffsetY() != f) {
                    fy0Var.H = true;
                    setOffsetY(f);
                    fy0Var.H = false;
                    fy0Var.V0 = false;
                }
                if (!fy0Var.f0) {
                    Point point22 = bm.q;
                    i = View.MeasureSpec.makeMeasureSpec((int) (Math.min(point22.x, point22.y) * 0.8f), TLObject.FLAG_30);
                }
                size = View.MeasureSpec.getSize(i2);
                if (!fy0Var.f0) {
                }
                if (by0Var != null) {
                    size -= by0Var.getTotalHeight();
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(24.0f) + size, TLObject.FLAG_30));
            default:
                w32 w32Var = (w32) obj;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(((View.MeasureSpec.getSize(i2) - w32Var.d.N0()) - bm.M(84.0f)) + w32Var.b0, TLObject.FLAG_30));
                break;
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        switch (this.d0) {
            case 0:
                if (!((fy0) this.e0).H) {
                    super.requestLayout();
                    break;
                }
                break;
            default:
                super.requestLayout();
                break;
        }
    }

    @Override // v32, android.view.View
    public final void setTranslationY(float f) {
        switch (this.d0) {
            case 0:
                super.setTranslationY(f);
                fy0 fy0Var = (fy0) this.e0;
                hr0 hr0Var = fy0Var.o0;
                if (hr0Var != null) {
                    hr0Var.setTranslationY(bm.M(24.0f) + f);
                }
                FrameLayout frameLayout = fy0Var.r0;
                if (frameLayout != null) {
                    frameLayout.setTranslationY(fy0Var.x.getTranslationY() + bm.X1(fy0Var.h0, a.getCurrentActionBarHeight() - bm.M(24.0f), bm.M(70.0f) + fy0Var.n.top));
                    break;
                }
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }
}
