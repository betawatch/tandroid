// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class xaa extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ yaa c;

    public /* synthetic */ xaa(yaa yaaVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = yaaVar;
        this.b = arrayList;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        yaa yaaVar = this.c;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    yaaVar.removeView((View) arrayList.get(i));
                }
                yaaVar.getClass();
                yaaVar.h.clear();
                yaaVar.b = null;
                yaaVar.c = false;
                ((zaa) yaaVar.n).b.setAllowDrawCursor(true);
                break;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    yaaVar.removeView((View) arrayList.get(i2));
                }
                yaaVar.h.clear();
                yaaVar.b = null;
                yaaVar.c = false;
                ((zaa) yaaVar.n).b.setAllowDrawCursor(true);
                break;
        }
    }
}
