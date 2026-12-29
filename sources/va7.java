// default package

import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class va7 extends FrameLayout implements rle {
    public k2d a;
    public od6 b;
    public lp4 c;
    public boolean d;
    public int e;

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        od6 od6Var = this.b;
        lp4 lp4Var = this.c;
        View view = (View) getParent();
        if (view != null && view.getWidth() > 0) {
            i = View.MeasureSpec.makeMeasureSpec(view.getWidth(), TLObject.FLAG_30);
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(nm.M(36.0f), TLObject.FLAG_30);
        this.d = true;
        boolean z = lp4Var.getVisibility() == 0;
        od6Var.setVisibility(8);
        if (z) {
            lp4Var.setVisibility(8);
        }
        super.onMeasure(i, makeMeasureSpec);
        if (z) {
            lp4Var.getLayoutParams().width = getMeasuredWidth();
            lp4Var.setVisibility(0);
        }
        od6Var.setVisibility(0);
        od6Var.getLayoutParams().width = getMeasuredWidth() - nm.M(24.0f);
        this.d = false;
        super.onMeasure(i, makeMeasureSpec);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.d) {
            return;
        }
        super.requestLayout();
    }

    @Override // rle
    public final void updateColors() {
        try {
            int v0 = yle.v0(null, yle.C5, false);
            if (v0 != this.e) {
                this.e = v0;
                yle.G1(getBackground(), v0, true);
            }
            invalidate();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
    }
}
