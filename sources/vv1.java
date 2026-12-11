// default package

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class vv1 extends TextView implements bwb {
    public final pg0 a;
    public int b;
    public boolean c;
    public final /* synthetic */ hw1 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vv1(hw1 hw1Var, Activity activity) {
        super(activity);
        this.d = hw1Var;
        setSingleLine(true);
        setLines(1);
        setMaxLines(1);
        setEllipsize(TextUtils.TruncateAt.END);
        hxb.X(this, jwb.Hi, hw1Var.getResourceProvider());
        int themedColor = hw1Var.getThemedColor(jwb.Di);
        this.b = themedColor;
        pg0 e = awb.e(themedColor, 16.0f);
        this.a = e;
        setBackground(e);
        setTextSize(1, 14.0f);
        setTypeface(am.o());
        setGravity(17);
        setPadding(am.M(14.0f), 0, am.M(14.0f), 0);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), (int) (am.q.x * 0.45f)), TLObject.FLAG_31), i2);
    }

    @Override // bwb
    public final void updateColors() {
        try {
            int themedColor = this.d.getThemedColor(jwb.Di);
            if (themedColor == this.b && this.c == jwb.I.o()) {
                return;
            }
            Drawable background = getBackground();
            pg0 pg0Var = this.a;
            if (background == pg0Var) {
                this.c = jwb.I.o();
                jwb.H1(pg0Var, themedColor, false);
                jwb.H1(pg0Var, awb.b(themedColor), true);
                this.b = themedColor;
                invalidate();
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
