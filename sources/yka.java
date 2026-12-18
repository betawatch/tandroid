// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class yka extends x98 {
    public final /* synthetic */ kub c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ bla e;

    public yka(bla blaVar, kub kubVar, Context context) {
        this.e = blaVar;
        this.c = kubVar;
        this.d = context;
    }

    @Override // x98
    public final void a(z2d z2dVar, Object obj) {
        z2dVar.removeView((View) obj);
        this.e.K.remove(obj);
    }

    @Override // x98
    public final int b() {
        return this.e.J.size();
    }

    @Override // x98
    public final Object e(z2d z2dVar, int i) {
        bla blaVar = this.e;
        xka xkaVar = new xka(this, this.c, this.d, blaVar.L, new nx9(this, (byte) 5));
        xkaVar.setTag(Integer.valueOf(i));
        xkaVar.setShadowDrawable(blaVar.s);
        xkaVar.setPadding(0, cm.M(16.0f), 0, 0);
        xkaVar.f(blaVar.H, (ala) blaVar.J.get(i));
        xkaVar.setListBottomPadding(blaVar.d);
        z2dVar.addView(xkaVar);
        blaVar.K.add(xkaVar);
        return xkaVar;
    }

    @Override // x98
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}
