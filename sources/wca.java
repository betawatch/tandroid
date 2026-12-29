// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class wca extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ xca c;

    public /* synthetic */ wca(xca xcaVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = xcaVar;
        this.b = arrayList;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xca xcaVar = this.c;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    xcaVar.removeView((View) arrayList.get(i));
                }
                xcaVar.getClass();
                xcaVar.h.clear();
                xcaVar.b = null;
                xcaVar.c = false;
                ((yca) xcaVar.n).b.setAllowDrawCursor(true);
                break;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    xcaVar.removeView((View) arrayList.get(i2));
                }
                xcaVar.h.clear();
                xcaVar.b = null;
                xcaVar.c = false;
                ((yca) xcaVar.n).b.setAllowDrawCursor(true);
                break;
        }
    }
}
