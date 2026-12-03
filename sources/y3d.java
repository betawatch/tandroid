// default package

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class y3d extends bec {
    public static final /* synthetic */ int b = 0;

    static {
        bec.h(new y3d());
    }

    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        z3d z3dVar = (z3d) view;
        String str = cecVar.o;
        String str2 = (String) cecVar.m;
        long j = cecVar.C;
        ImageView imageView = z3dVar.a;
        z3dVar.b.setText(str);
        dy0 dy0Var = z3dVar.c;
        dy0Var.setText(str2);
        if (TextUtils.isEmpty(str)) {
            dy0Var.setTranslationY(-pl.M(14.0f));
            dy0Var.setScaleX(1.3f);
            dy0Var.setScaleY(1.3f);
        } else {
            dy0Var.setTranslationY(0.0f);
            dy0Var.setScaleX(1.0f);
            dy0Var.setScaleY(1.0f);
        }
        z3dVar.e = str2;
        if (TextUtils.isEmpty(str)) {
            str = (str2.isEmpty() || TextUtils.isEmpty(str2)) ? "" : str2;
        }
        String charSequence = str.toString();
        em emVar = z3dVar.d;
        if (emVar != null) {
            emVar.o(imageView);
            z3dVar.d = null;
        }
        z3dVar.h = null;
        if (j != 0) {
            em m = em.m(ygc.t0, j, null, 1);
            z3dVar.d = m;
            m.b(imageView);
            imageView.setImageDrawable(z3dVar.d);
        } else {
            ShapeDrawable b0 = wtb.b0(pl.M(6.0f), wtb.p1(0.1f, wtb.w0(null, wtb.G6, false)));
            z3dVar.h = b0;
            qo2 qo2Var = new qo2(b0, new fk5(charSequence));
            int M = pl.M(28.0f);
            int M2 = pl.M(28.0f);
            qo2Var.h = M;
            qo2Var.n = M2;
            imageView.setImageDrawable(qo2Var);
        }
        z3dVar.f = z;
        z3dVar.invalidate();
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new z3d(context);
    }
}
