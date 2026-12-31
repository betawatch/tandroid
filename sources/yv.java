// default package

import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import java.util.HashMap;
import org.telegram.messenger.a;
import org.telegram.ui.h;
import org.telegram.ui.l;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class yv implements k7g {
    public final /* synthetic */ h a;

    public yv(h hVar) {
        this.a = hVar;
    }

    @Override // k7g
    public final TextureView b(View view, boolean z, float f, int i, boolean z2) {
        h hVar = this.a;
        l lVar = hVar.y;
        if (z) {
            lVar.V.addView(lVar.U, g2i.c(-1.0f, -1));
            lVar.V.setVisibility(0);
            lVar.V.a(f, i);
            lVar.J0 = hVar.b;
            lVar.T.addView(view, g2i.c(-1.0f, -1));
            lVar.T.setVisibility(0);
        } else {
            lVar.V.removeView(lVar.U);
            lVar.J0 = null;
            lVar.V.setVisibility(8);
            lVar.T.setVisibility(4);
        }
        return lVar.U;
    }

    @Override // k7g
    public final void d(float f) {
        this.a.y.V.a(f, 0);
    }

    @Override // k7g
    public final void e() {
        this.a.a.setVisibility(0);
        this.a.b.setVisibility(4);
        this.a.b.g(null, null, null, null, false);
        HashMap hashMap = new HashMap();
        hashMap.put("Referer", a.b.getPackageName());
        h hVar = this.a;
        hVar.a.loadUrl(hVar.w.url, hashMap);
    }

    @Override // k7g
    public final TextureView f(View view, boolean z, int i, int i2, boolean z2) {
        return null;
    }

    @Override // k7g
    public final void g(n7g n7gVar, boolean z) {
        l lVar = this.a.y;
        if (!z) {
            if (lVar.I0 == n7gVar) {
                lVar.I0 = null;
            }
            try {
                lVar.P.getWindow().clearFlags(128);
                return;
            } catch (Exception e) {
                qe4.g(e, true);
                return;
            }
        }
        n7g n7gVar2 = lVar.I0;
        if (n7gVar2 != null && n7gVar2 != n7gVar) {
            n7gVar2.a.f0();
            n7gVar2.n();
            n7gVar2.j0.d(true, true);
        }
        lVar.I0 = n7gVar;
        try {
            lVar.P.getWindow().addFlags(128);
        } catch (Exception e2) {
            qe4.g(e2, true);
        }
    }

    @Override // k7g
    public final ViewGroup h() {
        return null;
    }

    @Override // k7g
    public final boolean i() {
        return false;
    }

    @Override // k7g
    public final void c() {
    }

    @Override // k7g
    public final void a(boolean z, g7g g7gVar, float f, boolean z2) {
    }
}
