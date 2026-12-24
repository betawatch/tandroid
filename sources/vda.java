// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class vda extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ wda c;

    public /* synthetic */ vda(wda wdaVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = wdaVar;
        this.b = arrayList;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        wda wdaVar = this.c;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    wdaVar.removeView((View) arrayList.get(i));
                }
                wdaVar.getClass();
                wdaVar.h.clear();
                wdaVar.b = null;
                wdaVar.c = false;
                ((xda) wdaVar.n).b.setAllowDrawCursor(true);
                break;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    wdaVar.removeView((View) arrayList.get(i2));
                }
                wdaVar.h.clear();
                wdaVar.b = null;
                wdaVar.c = false;
                ((xda) wdaVar.n).b.setAllowDrawCursor(true);
                break;
        }
    }
}
