// default package

import android.content.Context;
import android.graphics.Point;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class zw0 extends d32 {
    public final /* synthetic */ byte d0;
    public final /* synthetic */ Object e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zw0(byte b, Context context, Object obj) {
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
                ix0 ix0Var = (ix0) obj;
                ex0 ex0Var = ix0Var.n0;
                int size2 = View.MeasureSpec.getSize(i2);
                if (!gl.P1()) {
                    Point point = gl.q;
                    if (point.x > point.y) {
                        i3 = (int) (size2 / 3.5f);
                        if (i3 < 0) {
                            i3 = 0;
                        }
                        f = i3;
                        if (getOffsetY() != f && !ix0Var.e0 && ix0Var.V0) {
                            ix0Var.H = true;
                            setOffsetY(f);
                            ix0Var.H = false;
                            ix0Var.V0 = false;
                        }
                        if (!ix0Var.f0 && gl.P1() && !gl.E && !gl.O1()) {
                            Point point2 = gl.q;
                            i = View.MeasureSpec.makeMeasureSpec((int) (Math.min(point2.x, point2.y) * 0.8f), TLObject.FLAG_30);
                        }
                        size = View.MeasureSpec.getSize(i2);
                        if (!ix0Var.f0) {
                            size = (size - gl.m) - a.getCurrentActionBarHeight();
                        }
                        if (ex0Var != null && ex0Var.getTotalHeight() > 0) {
                            size -= ex0Var.getTotalHeight();
                        }
                        super.onMeasure(i, zo8.E(24.0f, size, TLObject.FLAG_30));
                        break;
                    }
                }
                i3 = (size2 / 5) << 1;
                if (i3 < 0) {
                }
                f = i3;
                if (getOffsetY() != f) {
                    ix0Var.H = true;
                    setOffsetY(f);
                    ix0Var.H = false;
                    ix0Var.V0 = false;
                }
                if (!ix0Var.f0) {
                    Point point22 = gl.q;
                    i = View.MeasureSpec.makeMeasureSpec((int) (Math.min(point22.x, point22.y) * 0.8f), TLObject.FLAG_30);
                }
                size = View.MeasureSpec.getSize(i2);
                if (!ix0Var.f0) {
                }
                if (ex0Var != null) {
                    size -= ex0Var.getTotalHeight();
                }
                super.onMeasure(i, zo8.E(24.0f, size, TLObject.FLAG_30));
            default:
                e32 e32Var = (e32) obj;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(((View.MeasureSpec.getSize(i2) - e32Var.d.N0()) - gl.M(84.0f)) + e32Var.b0, TLObject.FLAG_30));
                break;
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        switch (this.d0) {
            case 0:
                if (!((ix0) this.e0).H) {
                    super.requestLayout();
                    break;
                }
                break;
            default:
                super.requestLayout();
                break;
        }
    }

    @Override // d32, android.view.View
    public final void setTranslationY(float f) {
        switch (this.d0) {
            case 0:
                super.setTranslationY(f);
                ix0 ix0Var = (ix0) this.e0;
                jq0 jq0Var = ix0Var.o0;
                if (jq0Var != null) {
                    jq0Var.setTranslationY(gl.M(24.0f) + f);
                }
                FrameLayout frameLayout = ix0Var.r0;
                if (frameLayout != null) {
                    frameLayout.setTranslationY(ix0Var.x.getTranslationY() + gl.V1(ix0Var.h0, a.getCurrentActionBarHeight() - gl.M(24.0f), gl.M(70.0f) + ix0Var.n.top));
                    break;
                }
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }
}
