// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class waa extends a18 {
    public final /* synthetic */ ujb c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ zaa e;

    public waa(zaa zaaVar, ujb ujbVar, Context context) {
        this.e = zaaVar;
        this.c = ujbVar;
        this.d = context;
    }

    @Override // a18
    public final void a(vpc vpcVar, Object obj) {
        vpcVar.removeView((View) obj);
        this.e.H.remove(obj);
    }

    @Override // a18
    public final int b() {
        return this.e.G.size();
    }

    @Override // a18
    public final Object e(vpc vpcVar, int i) {
        zaa zaaVar = this.e;
        vaa vaaVar = new vaa(this, this.c, this.d, zaaVar.I, new pw9(this, (byte) 4));
        vaaVar.setTag(Integer.valueOf(i));
        vaaVar.setShadowDrawable(zaaVar.s);
        vaaVar.setPadding(0, pl.M(16.0f), 0, 0);
        vaaVar.f(zaaVar.E, (yaa) zaaVar.G.get(i));
        vaaVar.setListBottomPadding(zaaVar.d);
        vpcVar.addView(vaaVar);
        zaaVar.H.add(vaaVar);
        return vaaVar;
    }

    @Override // a18
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}
