// default package

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class v7b extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ View a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ w7b c;
    public final /* synthetic */ kn0 d;

    public v7b(kn0 kn0Var, View view, ArrayList arrayList, w7b w7bVar) {
        this.d = kn0Var;
        this.a = view;
        this.b = arrayList;
        this.c = w7bVar;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        View view = this.a;
        int scrollY = view.getScrollY() + y;
        int paddingLeft = x - view.getPaddingLeft();
        int paddingTop = scrollY - view.getPaddingTop();
        kn0 kn0Var = this.d;
        int i = paddingLeft - kn0Var.b;
        int i2 = paddingTop - kn0Var.c;
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            if (((s7b) obj).getBounds().contains(i, i2)) {
                kn0Var.a = true;
                return true;
            }
        }
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        kn0 kn0Var = this.d;
        if (kn0Var.a) {
            View view = this.a;
            view.playSoundEffect(0);
            kn0Var.a = false;
            int x = (int) motionEvent.getX();
            int scrollY = view.getScrollY() + ((int) motionEvent.getY());
            int paddingLeft = x - view.getPaddingLeft();
            int paddingTop = scrollY - view.getPaddingTop();
            int i = paddingLeft - kn0Var.b;
            int i2 = paddingTop - kn0Var.c;
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                s7b s7bVar = (s7b) obj;
                if (s7bVar.getBounds().contains(i, i2)) {
                    this.c.i(s7bVar, i, i2);
                    return true;
                }
            }
        }
        return false;
    }
}
