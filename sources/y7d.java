// default package

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class y7d extends yhc {
    public static final /* synthetic */ int b = 0;

    static {
        yhc.h(new y7d());
    }

    @Override // yhc
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        z7d z7dVar = (z7d) view;
        String str = zhcVar.o;
        String str2 = (String) zhcVar.m;
        long j = zhcVar.C;
        ImageView imageView = z7dVar.a;
        z7dVar.b.setText(str);
        ny0 ny0Var = z7dVar.c;
        ny0Var.setText(str2);
        if (TextUtils.isEmpty(str)) {
            ny0Var.setTranslationY(-bm.M(14.0f));
            ny0Var.setScaleX(1.3f);
            ny0Var.setScaleY(1.3f);
        } else {
            ny0Var.setTranslationY(0.0f);
            ny0Var.setScaleX(1.0f);
            ny0Var.setScaleY(1.0f);
        }
        z7dVar.e = str2;
        if (TextUtils.isEmpty(str)) {
            str = (str2.isEmpty() || TextUtils.isEmpty(str2)) ? "" : str2;
        }
        String charSequence = str.toString();
        qm qmVar = z7dVar.d;
        if (qmVar != null) {
            qmVar.o(imageView);
            z7dVar.d = null;
        }
        z7dVar.h = null;
        if (j != 0) {
            qm m = qm.m(wkc.t0, j, null, 1);
            z7dVar.d = m;
            m.b(imageView);
            imageView.setImageDrawable(z7dVar.d);
        } else {
            ShapeDrawable Y = vxb.Y(bm.M(6.0f), vxb.p1(0.1f, vxb.v0(null, vxb.A6, false)));
            z7dVar.h = Y;
            lp2 lp2Var = new lp2(Y, new rm5(charSequence));
            int M = bm.M(28.0f);
            int M2 = bm.M(28.0f);
            lp2Var.h = M;
            lp2Var.n = M2;
            imageView.setImageDrawable(lp2Var);
        }
        z7dVar.f = z;
        z7dVar.invalidate();
    }

    @Override // yhc
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        return new z7d(context);
    }
}
