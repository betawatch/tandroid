// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class y7a extends y08 {
    public final /* synthetic */ efb c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ b8a e;

    public y7a(b8a b8aVar, efb efbVar, Context context) {
        this.e = b8aVar;
        this.c = efbVar;
        this.d = context;
    }

    @Override // y08
    public final void a(erf erfVar, Object obj) {
        erfVar.removeView((View) obj);
        this.e.K.remove(obj);
    }

    @Override // y08
    public final int b() {
        return this.e.J.size();
    }

    @Override // y08
    public final Object e(erf erfVar, int i) {
        b8a b8aVar = this.e;
        x7a x7aVar = new x7a(this, this.c, this.d, b8aVar.L, new pk9(this, (byte) 6));
        x7aVar.setTag(Integer.valueOf(i));
        x7aVar.setShadowDrawable(b8aVar.s);
        x7aVar.setPadding(0, pm.M(16.0f), 0, 0);
        x7aVar.f(b8aVar.H, (a8a) b8aVar.J.get(i));
        x7aVar.setListBottomPadding(b8aVar.d);
        erfVar.addView(x7aVar);
        b8aVar.K.add(x7aVar);
        return x7aVar;
    }

    @Override // y08
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}
