// default package

import android.content.Context;
import android.graphics.Typeface;
import android.widget.ImageView;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class y31 extends z21 {
    public final jb9 a;
    public final jo b;
    public final jo c;

    public y31(Context context, cyb cybVar) {
        super(context, cybVar);
        int i = gyb.qj;
        getThemedColor(i);
        setBackground(getThemedColor(gyb.oj));
        jb9 jb9Var = new jb9(context);
        this.a = jb9Var;
        jb9Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(jb9Var, l3f.h(56.0f, 48.0f, 8388627));
        getThemedColor(i);
        getThemedColor(gyb.pj);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, l3f.i(-1.0f, -2.0f, 8388627, 52.0f, 8.0f, 8.0f, 8.0f));
        jo joVar = new jo(context, true, true, true);
        this.b = joVar;
        joVar.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
        izb.U(joVar, i, cybVar);
        joVar.setTextSize(bm.M(14.0f));
        joVar.setTypeface(bm.o());
        joVar.setEllipsizeByGradient(true);
        linearLayout.addView(joVar, l3f.o(-1, 20));
        jo joVar2 = new jo(context, true, true, true);
        this.c = joVar2;
        joVar2.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
        izb.U(joVar2, i, cybVar);
        joVar2.setTypeface(Typeface.SANS_SERIF);
        joVar2.setTextSize(bm.M(13.0f));
        joVar2.setEllipsizeByGradient(true);
        linearLayout.addView(joVar2, l3f.o(-1, 18));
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
