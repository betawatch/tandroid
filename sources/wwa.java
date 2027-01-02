// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.ImageView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class wwa extends yef {
    public static final /* synthetic */ int b = 0;

    static {
        yef.h(new wwa());
    }

    @Override // yef
    public final void b(View view, zef zefVar, boolean z, jgf jgfVar, ogf ogfVar) {
        xwa xwaVar = (xwa) view;
        ImageView imageView = xwaVar.b;
        xo xoVar = xwaVar.a;
        int i = xwaVar.c;
        int i2 = zefVar.d;
        boolean z2 = i == i2;
        xwaVar.c = i2;
        xoVar.c(zefVar.m, z2, true);
        eve.t0(zefVar.r ? eve.i6 : eve.A6);
        fwe.U(xoVar, zefVar.r ? eve.i6 : eve.A6, null);
        fwe.s(imageView, zefVar.r ? eve.i6 : eve.A6, null, PorterDuff.Mode.SRC_IN);
        if (z2) {
            imageView.animate().rotation(zefVar.f ? 0.0f : 180.0f).setDuration(340L).setInterpolator(q33.h);
        } else {
            imageView.setRotation(zefVar.f ? 0.0f : 180.0f);
        }
        xwaVar.d = z;
        xwaVar.setWillNotDraw(!z);
    }

    @Override // yef
    public final View d(Context context, a89 a89Var, int i, ave aveVar) {
        return new xwa(context);
    }
}
