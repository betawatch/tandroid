// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class xba extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ yba c;

    public /* synthetic */ xba(yba ybaVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = ybaVar;
        this.b = arrayList;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        yba ybaVar = this.c;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    ybaVar.removeView((View) arrayList.get(i));
                }
                ybaVar.getClass();
                ybaVar.h.clear();
                ybaVar.b = null;
                ybaVar.c = false;
                ((zba) ybaVar.n).b.setAllowDrawCursor(true);
                break;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ybaVar.removeView((View) arrayList.get(i2));
                }
                ybaVar.h.clear();
                ybaVar.b = null;
                ybaVar.c = false;
                ((zba) ybaVar.n).b.setAllowDrawCursor(true);
                break;
        }
    }
}
