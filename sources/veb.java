// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class veb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ w7a c;

    public /* synthetic */ veb(w7a w7aVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = w7aVar;
        this.b = arrayList;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        w7a w7aVar = this.c;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    w7aVar.removeView((View) arrayList.get(i));
                }
                w7aVar.getClass();
                web webVar = (web) w7aVar.n;
                w7aVar.h.clear();
                w7aVar.b = null;
                w7aVar.c = false;
                webVar.b.setAllowDrawCursor(true);
                keb kebVar = webVar.h;
                if (kebVar != null) {
                    kebVar.run();
                }
                if (webVar.M) {
                    webVar.fullScroll(or7.N1);
                    webVar.M = false;
                    break;
                }
                break;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    w7aVar.removeView((View) arrayList.get(i2));
                }
                ArrayList arrayList2 = w7aVar.h;
                web webVar2 = (web) w7aVar.n;
                arrayList2.clear();
                w7aVar.b = null;
                w7aVar.c = false;
                webVar2.b.setAllowDrawCursor(true);
                keb kebVar2 = webVar2.h;
                if (kebVar2 != null) {
                    kebVar2.run();
                }
                if (webVar2.M) {
                    webVar2.fullScroll(or7.N1);
                    webVar2.M = false;
                    break;
                }
                break;
        }
    }
}
