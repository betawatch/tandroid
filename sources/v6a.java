// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class v6a extends bx7 {
    public final /* synthetic */ lfb c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ y6a e;

    public v6a(y6a y6aVar, lfb lfbVar, Context context) {
        this.e = y6aVar;
        this.c = lfbVar;
        this.d = context;
    }

    @Override // bx7
    public final void a(hlc hlcVar, Object obj) {
        hlcVar.removeView((View) obj);
        this.e.H.remove(obj);
    }

    @Override // bx7
    public final int b() {
        return this.e.G.size();
    }

    @Override // bx7
    public final Object e(hlc hlcVar, int i) {
        y6a y6aVar = this.e;
        u6a u6aVar = new u6a(this, this.c, this.d, y6aVar.I, new kk9(this, (byte) 5));
        u6aVar.setTag(Integer.valueOf(i));
        u6aVar.setShadowDrawable(y6aVar.s);
        u6aVar.setPadding(0, hm.L(16.0f), 0, 0);
        u6aVar.f(y6aVar.E, (x6a) y6aVar.G.get(i));
        u6aVar.setListBottomPadding(y6aVar.d);
        hlcVar.addView(u6aVar);
        y6aVar.H.add(u6aVar);
        return u6aVar;
    }

    @Override // bx7
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}
