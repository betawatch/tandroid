// default package

import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class v77 extends View {
    public final ArrayList a;
    public final int b;
    public final ViewGroup c;
    public final rc6 d;

    public v77(ViewGroup viewGroup, int i) {
        super(viewGroup.getContext());
        this.a = new ArrayList();
        this.d = new rc6(this, (byte) 25);
        this.c = viewGroup;
        this.b = i;
    }

    public final void a() {
        ArrayList arrayList = this.a;
        boolean isEmpty = arrayList.isEmpty();
        rc6 rc6Var = this.d;
        int i = this.b;
        if (isEmpty && getVisibility() != 8) {
            es7.f(i).e.remove(rc6Var);
            es7.f(i).d(rc6Var);
        } else {
            if (arrayList.isEmpty() || getVisibility() == 0) {
                return;
            }
            es7.f(i).e.remove(rc6Var);
            setVisibility(0);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty()) {
            return;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            ((u77) arrayList.get(i)).a(canvas);
        }
    }
}
