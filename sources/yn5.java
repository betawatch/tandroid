// default package

import android.graphics.RectF;
import android.location.Location;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yn5 implements qm9, ro6 {
    public final /* synthetic */ co5 a;

    public /* synthetic */ yn5(co5 co5Var) {
        this.a = co5Var;
    }

    @Override // qm9
    public final boolean J(View view) {
        return false;
    }

    @Override // ro6
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        co5 co5Var = this.a;
        Location location = co5Var.W;
        location.setLatitude(messageMedia.geo.lat);
        location.setLongitude(messageMedia.geo._long);
        co5Var.V = messageMedia.address;
    }

    @Override // qm9
    public final void f(float f, float f2, int i, View view) {
        RectF rectF;
        boolean z = view instanceof z4c;
        co5 co5Var = this.a;
        if (z) {
            if (!cm.K1(co5Var)) {
                return;
            }
            vo6 vo6Var = new vo6(4);
            vo6Var.p0 = 0L;
            vo6Var.P0 = new yn5(co5Var);
            co5Var.presentFragment(vo6Var);
        }
        if (!(view instanceof b3c) || co5Var.R == 5) {
            return;
        }
        b3c b3cVar = (b3c) view;
        u80 u80Var = new u80(co5Var.getParentActivity(), null, new kn4(co5Var), false, 1, co5Var.getResourceProvider());
        u80Var.u(co5Var.Y);
        ko koVar = b3cVar.c;
        float d = koVar.d();
        float height = b3cVar.getHeight();
        float M = cm.M(12.0f);
        float max = Math.max(height, (M * 2.0f) + d);
        float height2 = koVar.getHeight() / 2.0f;
        if (on6.a0) {
            float f3 = -M;
            float f4 = height / 2.0f;
            rectF = new RectF(f3, height2 - f4, max + f3, height2 + f4);
        } else {
            float f5 = height / 2.0f;
            rectF = new RectF((koVar.getWidth() + M) - max, height2 - f5, koVar.getWidth() + M, height2 + f5);
        }
        co5Var.showSimpleMenu(koVar, rectF, -cm.M(8.0f), cm.M(8.0f), (ActionBarPopupWindow$ActionBarPopupWindowLayout) u80Var.b, true, null);
    }

    @Override // qm9
    public final void y(View view, float f, float f2) {
    }
}
