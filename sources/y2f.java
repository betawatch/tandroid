// default package

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class y2f extends yae {
    public static final /* synthetic */ int b = 0;

    static {
        yae.h(new y2f());
    }

    @Override // yae
    public final void b(View view, zae zaeVar, boolean z, kce kceVar, qce qceVar) {
        z2f z2fVar = (z2f) view;
        String str = zaeVar.o;
        String str2 = (String) zaeVar.m;
        long j = zaeVar.C;
        ImageView imageView = z2fVar.a;
        z2fVar.b.setText(str);
        vz0 vz0Var = z2fVar.c;
        vz0Var.setText(str2);
        if (TextUtils.isEmpty(str)) {
            vz0Var.setTranslationY(-an.M(14.0f));
            vz0Var.setScaleX(1.3f);
            vz0Var.setScaleY(1.3f);
        } else {
            vz0Var.setTranslationY(0.0f);
            vz0Var.setScaleX(1.0f);
            vz0Var.setScaleY(1.0f);
        }
        z2fVar.e = str2;
        if (TextUtils.isEmpty(str)) {
            str = (str2.isEmpty() || TextUtils.isEmpty(str2)) ? "" : str2;
        }
        String charSequence = str.toString();
        pn pnVar = z2fVar.d;
        if (pnVar != null) {
            pnVar.o(imageView);
            z2fVar.d = null;
        }
        z2fVar.h = null;
        if (j != 0) {
            pn m = pn.m(aee.w0, j, null, 1);
            z2fVar.d = m;
            m.b(imageView);
            imageView.setImageDrawable(z2fVar.d);
        } else {
            ShapeDrawable Z = fqd.Z(an.M(6.0f), fqd.q1(0.1f, fqd.v0(null, fqd.A6, false)));
            z2fVar.h = Z;
            jr2 jr2Var = new jr2(Z, new ks5(charSequence));
            int M = an.M(28.0f);
            int M2 = an.M(28.0f);
            jr2Var.h = M;
            jr2Var.n = M2;
            imageView.setImageDrawable(jr2Var);
        }
        z2fVar.f = z;
        z2fVar.invalidate();
    }

    @Override // yae
    public final View d(Context context, pn9 pn9Var, int i, bqd bqdVar) {
        return new z2f(context);
    }
}
