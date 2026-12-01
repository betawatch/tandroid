// default package

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class y2d extends edc {
    public static final /* synthetic */ int b = 0;

    static {
        edc.h(new y2d());
    }

    @Override // edc
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        z2d z2dVar = (z2d) view;
        String str = fdcVar.o;
        String str2 = (String) fdcVar.m;
        long j = fdcVar.C;
        ImageView imageView = z2dVar.a;
        z2dVar.b.setText(str);
        qx0 qx0Var = z2dVar.c;
        qx0Var.setText(str2);
        if (TextUtils.isEmpty(str)) {
            qx0Var.setTranslationY(-gl.M(14.0f));
            qx0Var.setScaleX(1.3f);
            qx0Var.setScaleY(1.3f);
        } else {
            qx0Var.setTranslationY(0.0f);
            qx0Var.setScaleX(1.0f);
            qx0Var.setScaleY(1.0f);
        }
        z2dVar.e = str2;
        if (TextUtils.isEmpty(str)) {
            str = (str2.isEmpty() || TextUtils.isEmpty(str2)) ? "" : str2;
        }
        String charSequence = str.toString();
        vl vlVar = z2dVar.d;
        if (vlVar != null) {
            vlVar.o(imageView);
            z2dVar.d = null;
        }
        z2dVar.h = null;
        if (j != 0) {
            vl m = vl.m(bgc.t0, j, null, 1);
            z2dVar.d = m;
            m.b(imageView);
            imageView.setImageDrawable(z2dVar.d);
        } else {
            ShapeDrawable b0 = ctb.b0(gl.M(6.0f), ctb.p1(0.1f, ctb.w0(null, ctb.G6, false)));
            z2dVar.h = b0;
            co2 co2Var = new co2(b0, new kj5(charSequence));
            int M = gl.M(28.0f);
            int M2 = gl.M(28.0f);
            co2Var.h = M;
            co2Var.n = M2;
            imageView.setImageDrawable(co2Var);
        }
        z2dVar.f = z;
        z2dVar.invalidate();
    }

    @Override // edc
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        return new z2d(context);
    }
}
