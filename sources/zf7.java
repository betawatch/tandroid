// default package

import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class zf7 extends FrameLayout implements ypd {
    public TLRPC.User a;
    public nj6 b;
    public ht4 c;
    public boolean d;
    public int e;

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        nj6 nj6Var = this.b;
        ht4 ht4Var = this.c;
        View view = (View) getParent();
        if (view != null && view.getWidth() > 0) {
            i = View.MeasureSpec.makeMeasureSpec(view.getWidth(), TLObject.FLAG_30);
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(an.M(36.0f), TLObject.FLAG_30);
        this.d = true;
        boolean z = ht4Var.getVisibility() == 0;
        nj6Var.setVisibility(8);
        if (z) {
            ht4Var.setVisibility(8);
        }
        super.onMeasure(i, makeMeasureSpec);
        if (z) {
            ht4Var.getLayoutParams().width = getMeasuredWidth();
            ht4Var.setVisibility(0);
        }
        nj6Var.setVisibility(0);
        nj6Var.getLayoutParams().width = getMeasuredWidth() - an.M(24.0f);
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

    @Override // ypd
    public final void updateColors() {
        try {
            int v0 = fqd.v0(null, fqd.C5, false);
            if (v0 != this.e) {
                this.e = v0;
                fqd.G1(getBackground(), v0, true);
            }
            invalidate();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}
