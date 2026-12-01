// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class v7a extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ w7a c;

    public /* synthetic */ v7a(w7a w7aVar, ArrayList arrayList, byte b) {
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
                w7aVar.h.clear();
                w7aVar.b = null;
                w7aVar.c = false;
                ((x7a) w7aVar.n).b.setAllowDrawCursor(true);
                break;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    w7aVar.removeView((View) arrayList.get(i2));
                }
                w7aVar.h.clear();
                w7aVar.b = null;
                w7aVar.c = false;
                ((x7a) w7aVar.n).b.setAllowDrawCursor(true);
                break;
        }
    }
}
