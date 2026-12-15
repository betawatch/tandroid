// default package

import android.content.Context;
import android.graphics.Typeface;
import android.widget.ImageView;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class y31 extends z21 {
    public final hb9 a;
    public final jo b;
    public final jo c;

    public y31(Context context, ayb aybVar) {
        super(context, aybVar);
        int i = eyb.qj;
        getThemedColor(i);
        setBackground(getThemedColor(eyb.oj));
        hb9 hb9Var = new hb9(context);
        this.a = hb9Var;
        hb9Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(hb9Var, j3f.h(56.0f, 48.0f, 8388627));
        getThemedColor(i);
        getThemedColor(eyb.pj);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, j3f.i(-1.0f, -2.0f, 8388627, 52.0f, 8.0f, 8.0f, 8.0f));
        jo joVar = new jo(context, true, true, true);
        this.b = joVar;
        joVar.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
        gzb.U(joVar, i, aybVar);
        joVar.setTextSize(bm.M(14.0f));
        joVar.setTypeface(bm.o());
        joVar.setEllipsizeByGradient(true);
        linearLayout.addView(joVar, j3f.o(-1, 20));
        jo joVar2 = new jo(context, true, true, true);
        this.c = joVar2;
        joVar2.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
        gzb.U(joVar2, i, aybVar);
        joVar2.setTypeface(Typeface.SANS_SERIF);
        joVar2.setTextSize(bm.M(13.0f));
        joVar2.setEllipsizeByGradient(true);
        linearLayout.addView(joVar2, j3f.o(-1, 18));
    }

    @Override // i31
    public CharSequence getAccessibilityText() {
        return ((Object) this.b.getText()) + ".\n" + ((Object) this.c.getText());
    }

    @Override // i31
    public final void onShow() {
        super.onShow();
        this.a.d();
    }
}
