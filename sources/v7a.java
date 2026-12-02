// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
