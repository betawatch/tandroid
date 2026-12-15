// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class yca extends c38 {
    public final /* synthetic */ gmb c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ bda e;

    public yca(bda bdaVar, gmb gmbVar, Context context) {
        this.e = bdaVar;
        this.c = gmbVar;
        this.d = context;
    }

    @Override // c38
    public final void a(fsc fscVar, Object obj) {
        fscVar.removeView((View) obj);
        this.e.H.remove(obj);
    }

    @Override // c38
    public final int b() {
        return this.e.G.size();
    }

    @Override // c38
    public final Object e(fsc fscVar, int i) {
        bda bdaVar = this.e;
        xca xcaVar = new xca(this, this.c, this.d, bdaVar.I, new kq9(this, (byte) 5));
        xcaVar.setTag(Integer.valueOf(i));
        xcaVar.setShadowDrawable(bdaVar.s);
        xcaVar.setPadding(0, bm.M(16.0f), 0, 0);
        xcaVar.f(bdaVar.E, (ada) bdaVar.G.get(i));
        xcaVar.setListBottomPadding(bdaVar.d);
        fscVar.addView(xcaVar);
        bdaVar.H.add(xcaVar);
        return xcaVar;
    }

    @Override // c38
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}
