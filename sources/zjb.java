// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class zjb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ bca c;

    public /* synthetic */ zjb(bca bcaVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = bcaVar;
        this.b = arrayList;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        bca bcaVar = this.c;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    bcaVar.removeView((View) arrayList.get(i));
                }
                bcaVar.getClass();
                akb akbVar = (akb) bcaVar.n;
                bcaVar.h.clear();
                bcaVar.b = null;
                bcaVar.c = false;
                akbVar.b.setAllowDrawCursor(true);
                ojb ojbVar = akbVar.h;
                if (ojbVar != null) {
                    ojbVar.run();
                }
                if (akbVar.M) {
                    akbVar.fullScroll(uv7.N1);
                    akbVar.M = false;
                    break;
                }
                break;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    bcaVar.removeView((View) arrayList.get(i2));
                }
                ArrayList arrayList2 = bcaVar.h;
                akb akbVar2 = (akb) bcaVar.n;
                arrayList2.clear();
                bcaVar.b = null;
                bcaVar.c = false;
                akbVar2.b.setAllowDrawCursor(true);
                ojb ojbVar2 = akbVar2.h;
                if (ojbVar2 != null) {
                    ojbVar2.run();
                }
                if (akbVar2.M) {
                    akbVar2.fullScroll(uv7.N1);
                    akbVar2.M = false;
                    break;
                }
                break;
        }
    }
}
