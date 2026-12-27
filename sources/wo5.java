// default package

import android.graphics.RectF;
import android.location.Location;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wo5 implements do9, tp6 {
    public final /* synthetic */ ap5 a;

    public /* synthetic */ wo5(ap5 ap5Var) {
        this.a = ap5Var;
    }

    @Override // tp6
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        ap5 ap5Var = this.a;
        Location location = ap5Var.W;
        location.setLatitude(messageMedia.geo.lat);
        location.setLongitude(messageMedia.geo._long);
        ap5Var.V = messageMedia.address;
    }

    @Override // do9
    public final void d(float f, float f2, int i, View view) {
        RectF rectF;
        boolean z = view instanceof fqd;
        ap5 ap5Var = this.a;
        if (z) {
            if (!an.L1(ap5Var)) {
                return;
            }
            xp6 xp6Var = new xp6(4);
            xp6Var.p0 = 0L;
            xp6Var.P0 = new wo5(ap5Var);
            ap5Var.presentFragment(xp6Var);
        }
        if (!(view instanceof hod) || ap5Var.R == 5) {
            return;
        }
        hod hodVar = (hod) view;
        s90 s90Var = new s90(ap5Var.getParentActivity(), null, new hk3((Object) ap5Var, (byte) 14), false, 1, ap5Var.getResourceProvider());
        s90Var.u(ap5Var.Y);
        ip ipVar = hodVar.c;
        float d = ipVar.d();
        float height = hodVar.getHeight();
        float M = an.M(12.0f);
        float max = Math.max(height, (M * 2.0f) + d);
        float height2 = ipVar.getHeight() / 2.0f;
        if (qo6.a0) {
            float f3 = -M;
            float f4 = height / 2.0f;
            rectF = new RectF(f3, height2 - f4, max + f3, height2 + f4);
        } else {
            float f5 = height / 2.0f;
            rectF = new RectF((ipVar.getWidth() + M) - max, height2 - f5, ipVar.getWidth() + M, height2 + f5);
        }
        ap5Var.showSimpleMenu(ipVar, rectF, -an.M(8.0f), an.M(8.0f), (ActionBarPopupWindow$ActionBarPopupWindowLayout) s90Var.b, true, null);
    }

    @Override // do9
    public final boolean u(View view) {
        return false;
    }

    @Override // do9
    public final void q(View view, float f, float f2) {
    }
}
