// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class w71 extends lh8 {
    public ub9 a;
    public final /* synthetic */ i81 b;

    public w71(i81 i81Var) {
        this.b = i81Var;
    }

    @Override // lh8, rh8
    public final sh8 M(z77 z77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        joa joaVar;
        ub9 listView = this.b.getListView();
        int i2 = 0;
        while (true) {
            if (i2 >= listView.getChildCount()) {
                joaVar = null;
                break;
            }
            View childAt = listView.getChildAt(i2);
            if (RecyclerView.S(childAt) == i && (childAt instanceof joa)) {
                joaVar = (joa) childAt;
                break;
            }
            i2++;
        }
        if (joaVar == null) {
            return null;
        }
        int[] iArr = new int[2];
        joaVar.getLocationInWindow(iArr);
        sh8 sh8Var = new sh8();
        sh8Var.b = iArr[0];
        sh8Var.c = iArr[1];
        sh8Var.d = this.a;
        ImageReceiver imageReceiver = joaVar.c;
        sh8Var.a = imageReceiver;
        sh8Var.e = imageReceiver.p();
        sh8Var.k = joaVar.getScaleX();
        return sh8Var;
    }
}
