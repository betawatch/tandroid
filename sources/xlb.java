// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class xlb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ wda c;

    public /* synthetic */ xlb(wda wdaVar, ArrayList arrayList, byte b) {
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
                ylb ylbVar = (ylb) wdaVar.n;
                wdaVar.h.clear();
                wdaVar.b = null;
                wdaVar.c = false;
                ylbVar.b.setAllowDrawCursor(true);
                mlb mlbVar = ylbVar.h;
                if (mlbVar != null) {
                    mlbVar.run();
                }
                if (ylbVar.M) {
                    ylbVar.fullScroll(xw7.N1);
                    ylbVar.M = false;
                    break;
                }
                break;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    wdaVar.removeView((View) arrayList.get(i2));
                }
                ArrayList arrayList2 = wdaVar.h;
                ylb ylbVar2 = (ylb) wdaVar.n;
                arrayList2.clear();
                wdaVar.b = null;
                wdaVar.c = false;
                ylbVar2.b.setAllowDrawCursor(true);
                mlb mlbVar2 = ylbVar2.h;
                if (mlbVar2 != null) {
                    mlbVar2.run();
                }
                if (ylbVar2.M) {
                    ylbVar2.fullScroll(xw7.N1);
                    ylbVar2.M = false;
                    break;
                }
                break;
        }
    }
}
