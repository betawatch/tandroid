// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class xjb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ zba c;

    public /* synthetic */ xjb(zba zbaVar, ArrayList arrayList, byte b) {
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
                yjb yjbVar = (yjb) zbaVar.n;
                zbaVar.h.clear();
                zbaVar.b = null;
                zbaVar.c = false;
                yjbVar.b.setAllowDrawCursor(true);
                mjb mjbVar = yjbVar.h;
                if (mjbVar != null) {
                    mjbVar.run();
                }
                if (yjbVar.M) {
                    yjbVar.fullScroll(sv7.N1);
                    yjbVar.M = false;
                    break;
                }
                break;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    zbaVar.removeView((View) arrayList.get(i2));
                }
                ArrayList arrayList2 = zbaVar.h;
                yjb yjbVar2 = (yjb) zbaVar.n;
                arrayList2.clear();
                zbaVar.b = null;
                zbaVar.c = false;
                yjbVar2.b.setAllowDrawCursor(true);
                mjb mjbVar2 = yjbVar2.h;
                if (mjbVar2 != null) {
                    mjbVar2.run();
                }
                if (yjbVar2.M) {
                    yjbVar2.fullScroll(sv7.N1);
                    yjbVar2.M = false;
                    break;
                }
                break;
        }
    }
}
