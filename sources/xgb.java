// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class xgb extends c3f {
    public static final /* synthetic */ int b = 0;

    static {
        c3f.h(new xgb());
    }

    @Override // c3f
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        ygb ygbVar = (ygb) view;
        Object obj = d3fVar.H;
        j2d j2dVar = obj instanceof j2d ? (j2d) obj : null;
        View.OnClickListener onClickListener = d3fVar.E;
        vo voVar = ygbVar.e;
        ImageView imageView = ygbVar.b;
        ImageView imageView2 = ygbVar.c;
        boolean z2 = (j2dVar == null || (j2dVar instanceof p2d)) ? false : true;
        imageView.setAlpha(z2 ? 1.0f : 0.0f);
        imageView.setScaleX(z2 ? 1.0f : 0.4f);
        imageView.setScaleY(z2 ? 1.0f : 0.4f);
        imageView2.setAlpha(z2 ? 0.0f : 1.0f);
        imageView2.setScaleX(z2 ? 0.4f : 1.0f);
        imageView2.setScaleY(z2 ? 0.4f : 1.0f);
        vo voVar2 = ygbVar.d;
        if (z2) {
            voVar2.c(TextUtils.isEmpty(j2dVar.site_name) ? j2dVar.title : j2dVar.site_name, false, true);
            voVar.c(j2dVar.description, false, true);
        } else {
            voVar2.c(ygbVar.h, false, true);
            voVar.c(ygbVar.n, false, true);
        }
        ygbVar.f.setOnClickListener(onClickListener);
    }

    @Override // c3f
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        return new ygb(context);
    }
}
