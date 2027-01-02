// default package

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class zna extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ View a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ aoa c;
    public final /* synthetic */ fm0 d;

    public zna(fm0 fm0Var, View view, ArrayList arrayList, aoa aoaVar) {
        this.d = fm0Var;
        this.a = view;
        this.b = arrayList;
        this.c = aoaVar;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        View view = this.a;
        int scrollY = view.getScrollY() + y;
        int paddingLeft = x - view.getPaddingLeft();
        int paddingTop = scrollY - view.getPaddingTop();
        fm0 fm0Var = this.d;
        int i = paddingLeft - fm0Var.b;
        int i2 = paddingTop - fm0Var.c;
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            if (((wna) obj).getBounds().contains(i, i2)) {
                fm0Var.a = true;
                return true;
            }
        }
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        fm0 fm0Var = this.d;
        if (fm0Var.a) {
            View view = this.a;
            view.playSoundEffect(0);
            fm0Var.a = false;
            int x = (int) motionEvent.getX();
            int scrollY = view.getScrollY() + ((int) motionEvent.getY());
            int paddingLeft = x - view.getPaddingLeft();
            int paddingTop = scrollY - view.getPaddingTop();
            int i = paddingLeft - fm0Var.b;
            int i2 = paddingTop - fm0Var.c;
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                wna wnaVar = (wna) obj;
                if (wnaVar.getBounds().contains(i, i2)) {
                    this.c.h(wnaVar, i, i2);
                    return true;
                }
            }
        }
        return false;
    }
}
