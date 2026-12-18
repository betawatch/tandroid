// default package

import android.animation.ValueAnimator;
import android.graphics.Path;
import android.text.Layout;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class w6b extends Path {
    public final /* synthetic */ View a;
    public final /* synthetic */ Layout b;
    public final /* synthetic */ Stack c;
    public final /* synthetic */ List d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;
    public final /* synthetic */ ArrayList g;

    public w6b(View view, Layout layout, Stack stack, List list, int i, int i2, ArrayList arrayList) {
        this.a = view;
        this.b = layout;
        this.c = stack;
        this.d = list;
        this.e = i;
        this.f = i2;
        this.g = arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a6 A[LOOP:1: B:28:0x0099->B:30:0x00a6, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    @Override // android.graphics.Path
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void addRect(float f, float f2, float f3, float f4, Path.Direction direction) {
        b7b b7bVar;
        ArrayList arrayList;
        ValueAnimator valueAnimator;
        int b;
        Stack stack;
        View view;
        Stack stack2 = this.c;
        int i = 0;
        if (stack2 != null) {
            short s = b7b.A;
            if (!stack2.isEmpty()) {
                b7bVar = (b7b) stack2.remove(0);
                b7bVar.y = false;
                arrayList = this.g;
                if (arrayList != null) {
                    float f5 = (f2 + f4) / 2.0f;
                    while (true) {
                        if (i >= arrayList.size()) {
                            break;
                        }
                        nh9 nh9Var = (nh9) arrayList.get(i);
                        if (f5 >= nh9Var.b && f5 <= nh9Var.c) {
                            b7bVar.y = true;
                            break;
                        }
                        i++;
                    }
                }
                b7bVar.n = -1.0f;
                valueAnimator = b7bVar.r;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                b7bVar.p = true;
                int max = (int) Math.max(f, this.e);
                int i2 = (int) f2;
                int i3 = this.f;
                b7bVar.setBounds(max, i2, (int) Math.min(f3, i3 > 0 ? 2.1474836E9f : i3), (int) f4);
                b7bVar.h(this.b.getPaint().getColor());
                b7bVar.t = ry3.c;
                int width = b7bVar.getBounds().width() / cm.M(6.0f);
                byte b2 = b7b.B;
                b = dff.b(width * b2, b2, b7b.A);
                stack = b7bVar.c;
                b7bVar.d = b;
                while (b7bVar.h.size() + stack.size() < b) {
                    stack.push(new x6b());
                }
                view = this.a;
                if (view != null) {
                    b7bVar.i = view;
                }
                this.d.add(b7bVar);
            }
        }
        b7bVar = new b7b();
        b7bVar.y = false;
        arrayList = this.g;
        if (arrayList != null) {
        }
        b7bVar.n = -1.0f;
        valueAnimator = b7bVar.r;
        if (valueAnimator != null) {
        }
        b7bVar.p = true;
        int max2 = (int) Math.max(f, this.e);
        int i22 = (int) f2;
        int i32 = this.f;
        b7bVar.setBounds(max2, i22, (int) Math.min(f3, i32 > 0 ? 2.1474836E9f : i32), (int) f4);
        b7bVar.h(this.b.getPaint().getColor());
        b7bVar.t = ry3.c;
        int width2 = b7bVar.getBounds().width() / cm.M(6.0f);
        byte b22 = b7b.B;
        b = dff.b(width2 * b22, b22, b7b.A);
        stack = b7bVar.c;
        b7bVar.d = b;
        while (b7bVar.h.size() + stack.size() < b) {
        }
        view = this.a;
        if (view != null) {
        }
        this.d.add(b7bVar);
    }
}
