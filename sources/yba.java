// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class yba extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ zba c;

    public /* synthetic */ yba(zba zbaVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = zbaVar;
        this.b = arrayList;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zba zbaVar = this.c;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    zbaVar.removeView((View) arrayList.get(i));
                }
                zbaVar.getClass();
                zbaVar.h.clear();
                zbaVar.b = null;
                zbaVar.c = false;
                ((aca) zbaVar.n).b.setAllowDrawCursor(true);
                break;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    zbaVar.removeView((View) arrayList.get(i2));
                }
                zbaVar.h.clear();
                zbaVar.b = null;
                zbaVar.c = false;
                ((aca) zbaVar.n).b.setAllowDrawCursor(true);
                break;
        }
    }
}
