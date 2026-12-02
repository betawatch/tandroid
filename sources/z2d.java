// default package

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class z2d extends gdc {
    public static final /* synthetic */ int b = 0;

    static {
        gdc.h(new z2d());
    }

    @Override // gdc
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        a3d a3dVar = (a3d) view;
        String str = hdcVar.o;
        String str2 = (String) hdcVar.m;
        long j = hdcVar.C;
        ImageView imageView = a3dVar.a;
        a3dVar.b.setText(str);
        qx0 qx0Var = a3dVar.c;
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
        a3dVar.e = str2;
        if (TextUtils.isEmpty(str)) {
            str = (str2.isEmpty() || TextUtils.isEmpty(str2)) ? "" : str2;
        }
        String charSequence = str.toString();
        vl vlVar = a3dVar.d;
        if (vlVar != null) {
            vlVar.o(imageView);
            a3dVar.d = null;
        }
        a3dVar.h = null;
        if (j != 0) {
            vl m = vl.m(dgc.t0, j, null, 1);
            a3dVar.d = m;
            m.b(imageView);
            imageView.setImageDrawable(a3dVar.d);
        } else {
            ShapeDrawable b0 = etb.b0(gl.M(6.0f), etb.p1(0.1f, etb.w0(null, etb.G6, false)));
            a3dVar.h = b0;
            co2 co2Var = new co2(b0, new jj5(charSequence));
            int M = gl.M(28.0f);
            int M2 = gl.M(28.0f);
            co2Var.h = M;
            co2Var.n = M2;
            imageView.setImageDrawable(co2Var);
        }
        a3dVar.f = z;
        a3dVar.invalidate();
    }

    @Override // gdc
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new a3d(context);
    }
}
