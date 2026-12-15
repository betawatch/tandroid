// default package

import android.content.Context;
import android.graphics.Typeface;
import android.widget.ImageView;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class y31 extends z21 {
    public final db9 a;
    public final jo b;
    public final jo c;

    public y31(Context context, rxb rxbVar) {
        super(context, rxbVar);
        int i = vxb.qj;
        getThemedColor(i);
        setBackground(getThemedColor(vxb.oj));
        db9 db9Var = new db9(context);
        this.a = db9Var;
        db9Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(db9Var, x2f.h(56.0f, 48.0f, 8388627));
        getThemedColor(i);
        getThemedColor(vxb.pj);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, x2f.i(-1.0f, -2.0f, 8388627, 52.0f, 8.0f, 8.0f, 8.0f));
        jo joVar = new jo(context, true, true, true);
        this.b = joVar;
        joVar.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
        xyb.U(joVar, i, rxbVar);
        joVar.setTextSize(bm.M(14.0f));
        joVar.setTypeface(bm.o());
        joVar.setEllipsizeByGradient(true);
        linearLayout.addView(joVar, x2f.o(-1, 20));
        jo joVar2 = new jo(context, true, true, true);
        this.c = joVar2;
        joVar2.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
        xyb.U(joVar2, i, rxbVar);
        joVar2.setTypeface(Typeface.SANS_SERIF);
        joVar2.setTextSize(bm.M(13.0f));
        joVar2.setEllipsizeByGradient(true);
        linearLayout.addView(joVar2, x2f.o(-1, 18));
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
