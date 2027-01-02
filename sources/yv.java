// default package

import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import java.util.HashMap;
import org.telegram.messenger.a;
import org.telegram.ui.h;
import org.telegram.ui.l;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class yv implements f7g {
    public final /* synthetic */ h a;

    public yv(h hVar) {
        this.a = hVar;
    }

    @Override // f7g
    public final TextureView b(View view, boolean z, float f, int i, boolean z2) {
        h hVar = this.a;
        l lVar = hVar.y;
        if (z) {
            lVar.V.addView(lVar.U, f2i.c(-1.0f, -1));
            lVar.V.setVisibility(0);
            lVar.V.a(f, i);
            lVar.J0 = hVar.b;
            lVar.T.addView(view, f2i.c(-1.0f, -1));
            lVar.T.setVisibility(0);
        } else {
            lVar.V.removeView(lVar.U);
            lVar.J0 = null;
            lVar.V.setVisibility(8);
            lVar.T.setVisibility(4);
        }
        return lVar.U;
    }

    @Override // f7g
    public final void d(float f) {
        this.a.y.V.a(f, 0);
    }

    @Override // f7g
    public final void e() {
        this.a.a.setVisibility(0);
        this.a.b.setVisibility(4);
        this.a.b.g(null, null, null, null, false);
        HashMap hashMap = new HashMap();
        hashMap.put("Referer", a.b.getPackageName());
        h hVar = this.a;
        hVar.a.loadUrl(hVar.w.url, hashMap);
    }

    @Override // f7g
    public final TextureView f(View view, boolean z, int i, int i2, boolean z2) {
        return null;
    }

    @Override // f7g
    public final void g(i7g i7gVar, boolean z) {
        l lVar = this.a.y;
        if (!z) {
            if (lVar.I0 == i7gVar) {
                lVar.I0 = null;
            }
            try {
                lVar.P.getWindow().clearFlags(128);
                return;
            } catch (Exception e) {
                xc4.g(e, true);
                return;
            }
        }
        i7g i7gVar2 = lVar.I0;
        if (i7gVar2 != null && i7gVar2 != i7gVar) {
            i7gVar2.a.f0();
            i7gVar2.n();
            i7gVar2.j0.d(true, true);
        }
        lVar.I0 = i7gVar;
        try {
            lVar.P.getWindow().addFlags(128);
        } catch (Exception e2) {
            xc4.g(e2, true);
        }
    }

    @Override // f7g
    public final ViewGroup h() {
        return null;
    }

    @Override // f7g
    public final boolean i() {
        return false;
    }

    @Override // f7g
    public final void c() {
    }

    @Override // f7g
    public final void a(boolean z, b7g b7gVar, float f, boolean z2) {
    }
}
