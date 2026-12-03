// default package

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class x3d extends aec {
    public static final /* synthetic */ int b = 0;

    static {
        aec.h(new x3d());
    }

    @Override // aec
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        y3d y3dVar = (y3d) view;
        String str = becVar.o;
        String str2 = (String) becVar.m;
        long j = becVar.C;
        ImageView imageView = y3dVar.a;
        y3dVar.b.setText(str);
        cy0 cy0Var = y3dVar.c;
        cy0Var.setText(str2);
        if (TextUtils.isEmpty(str)) {
            cy0Var.setTranslationY(-ol.M(14.0f));
            cy0Var.setScaleX(1.3f);
            cy0Var.setScaleY(1.3f);
        } else {
            cy0Var.setTranslationY(0.0f);
            cy0Var.setScaleX(1.0f);
            cy0Var.setScaleY(1.0f);
        }
        y3dVar.e = str2;
        if (TextUtils.isEmpty(str)) {
            str = (str2.isEmpty() || TextUtils.isEmpty(str2)) ? "" : str2;
        }
        String charSequence = str.toString();
        dm dmVar = y3dVar.d;
        if (dmVar != null) {
            dmVar.o(imageView);
            y3dVar.d = null;
        }
        y3dVar.h = null;
        if (j != 0) {
            dm m = dm.m(xgc.t0, j, null, 1);
            y3dVar.d = m;
            m.b(imageView);
            imageView.setImageDrawable(y3dVar.d);
        } else {
            ShapeDrawable b0 = wtb.b0(ol.M(6.0f), wtb.p1(0.1f, wtb.w0(null, wtb.G6, false)));
            y3dVar.h = b0;
            po2 po2Var = new po2(b0, new dk5(charSequence));
            int M = ol.M(28.0f);
            int M2 = ol.M(28.0f);
            po2Var.h = M;
            po2Var.n = M2;
            imageView.setImageDrawable(po2Var);
        }
        y3dVar.f = z;
        y3dVar.invalidate();
    }

    @Override // aec
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        return new y3d(context);
    }
}
