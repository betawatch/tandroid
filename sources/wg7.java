// default package

import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class wg7 extends FrameLayout implements e8c {
    public TLRPC.User a;
    public vj6 b;
    public pt4 c;
    public boolean d;
    public int e;

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        vj6 vj6Var = this.b;
        pt4 pt4Var = this.c;
        View view = (View) getParent();
        if (view != null && view.getWidth() > 0) {
            i = View.MeasureSpec.makeMeasureSpec(view.getWidth(), TLObject.FLAG_30);
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(cn.M(36.0f), TLObject.FLAG_30);
        this.d = true;
        boolean z = pt4Var.getVisibility() == 0;
        vj6Var.setVisibility(8);
        if (z) {
            pt4Var.setVisibility(8);
        }
        super.onMeasure(i, makeMeasureSpec);
        if (z) {
            pt4Var.getLayoutParams().width = getMeasuredWidth();
            pt4Var.setVisibility(0);
        }
        vj6Var.setVisibility(0);
        vj6Var.getLayoutParams().width = getMeasuredWidth() - cn.M(24.0f);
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

    @Override // e8c
    public final void updateColors() {
        try {
            int v0 = l8c.v0(null, l8c.C5, false);
            if (v0 != this.e) {
                this.e = v0;
                l8c.G1(getBackground(), v0, true);
            }
            invalidate();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
    }
}
