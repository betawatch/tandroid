// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class v7a extends yx7 {
    public final /* synthetic */ jgb c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ y7a e;

    public v7a(y7a y7aVar, jgb jgbVar, Context context) {
        this.e = y7aVar;
        this.c = jgbVar;
        this.d = context;
    }

    @Override // yx7
    public final void a(emc emcVar, Object obj) {
        emcVar.removeView((View) obj);
        this.e.H.remove(obj);
    }

    @Override // yx7
    public final int b() {
        return this.e.G.size();
    }

    @Override // yx7
    public final Object e(emc emcVar, int i) {
        y7a y7aVar = this.e;
        u7a u7aVar = new u7a(this, this.c, this.d, y7aVar.I, new hl9(this, (byte) 5));
        u7aVar.setTag(Integer.valueOf(i));
        u7aVar.setShadowDrawable(y7aVar.s);
        u7aVar.setPadding(0, hl.M(16.0f), 0, 0);
        u7aVar.f(y7aVar.E, (x7a) y7aVar.G.get(i));
        u7aVar.setListBottomPadding(y7aVar.d);
        emcVar.addView(u7aVar);
        y7aVar.H.add(u7aVar);
        return u7aVar;
    }

    @Override // yx7
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}
