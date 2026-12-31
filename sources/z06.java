// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class z06 extends FrameLayout implements tue {
    public final kpa a;
    public final de0 b;
    public boolean c;
    public int d;
    public final /* synthetic */ a16 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z06(a16 a16Var, Context context) {
        super(context);
        this.e = a16Var;
        int i = ave.c6;
        this.d = ave.v0(null, i, false);
        kpa kpaVar = new kpa(context);
        this.a = kpaVar;
        kpaVar.setTextSize(16);
        kpaVar.setEllipsizeByGradient(true);
        kpaVar.setRightPadding(pm.M(68.0f));
        bwe.W(kpaVar, ave.d5, null);
        addView(kpaVar, g2i.d(0, -2.0f, 19, 19.0f, 0.0f, 19.0f, 0.0f));
        de0 de0Var = new de0(context, false);
        this.b = de0Var;
        de0Var.a.a = true;
        de0Var.setStyle(11);
        de0Var.setAvatarsTextSize(pm.M(22.0f));
        addView(de0Var, g2i.d(56, -1.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
        setBackground(ave.W(ave.v0(null, i, false), 0, 4));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        View view = (View) getParent();
        if (view != null && view.getWidth() > 0) {
            i = View.MeasureSpec.makeMeasureSpec(view.getWidth(), TLObject.FLAG_30);
        }
        this.c = true;
        kpa kpaVar = this.a;
        kpaVar.setVisibility(8);
        super.onMeasure(i, i2);
        kpaVar.setVisibility(0);
        kpaVar.getLayoutParams().width = getMeasuredWidth();
        this.c = false;
        this.e.g();
        super.onMeasure(i, i2);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.c) {
            return;
        }
        super.requestLayout();
    }

    @Override // tue
    public final void updateColors() {
        try {
            int v0 = ave.v0(null, ave.c6, false);
            if (v0 != this.d) {
                this.d = v0;
                ave.G1(getBackground(), v0, true);
                invalidate();
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }
}
