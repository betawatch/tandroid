// default package

import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class y97 extends View {
    public final ArrayList a;
    public final int b;
    public final ViewGroup c;
    public final d86 d;

    public y97(ViewGroup viewGroup, int i) {
        super(viewGroup.getContext());
        this.a = new ArrayList();
        this.d = new d86(this, (byte) 29);
        this.c = viewGroup;
        this.b = i;
    }

    public final void a() {
        ArrayList arrayList = this.a;
        boolean isEmpty = arrayList.isEmpty();
        d86 d86Var = this.d;
        int i = this.b;
        if (isEmpty && getVisibility() != 8) {
            ov7.f(i).e.remove(d86Var);
            ov7.f(i).d(d86Var);
        } else {
            if (arrayList.isEmpty() || getVisibility() == 0) {
                return;
            }
            ov7.f(i).e.remove(d86Var);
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
            ((x97) arrayList.get(i)).a(canvas);
        }
    }
}
