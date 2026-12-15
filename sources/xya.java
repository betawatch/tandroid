// default package

import android.animation.ValueAnimator;
import android.graphics.Path;
import android.text.Layout;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public class xya extends Path {
    public final /* synthetic */ View a;
    public final /* synthetic */ Layout b;
    public final /* synthetic */ Stack c;
    public final /* synthetic */ List d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;
    public final /* synthetic */ ArrayList g;

    public xya(View view, Layout layout, Stack stack, List list, int i, int i2, ArrayList arrayList) {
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
        cza czaVar;
        ArrayList arrayList;
        ValueAnimator valueAnimator;
        int b;
        Stack stack;
        View view;
        Stack stack2 = this.c;
        int i = 0;
        if (stack2 != null) {
            short s = cza.A;
            if (!stack2.isEmpty()) {
                czaVar = (cza) stack2.remove(0);
                czaVar.y = false;
                arrayList = this.g;
                if (arrayList != null) {
                    float f5 = (f2 + f4) / 2.0f;
                    while (true) {
                        if (i >= arrayList.size()) {
                            break;
                        }
                        pa9 pa9Var = (pa9) arrayList.get(i);
                        if (f5 >= pa9Var.b && f5 <= pa9Var.c) {
                            czaVar.y = true;
                            break;
                        }
                        i++;
                    }
                }
                czaVar.n = -1.0f;
                valueAnimator = czaVar.r;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                czaVar.p = true;
                int max = (int) Math.max(f, this.e);
                int i2 = (int) f2;
                int i3 = this.f;
                czaVar.setBounds(max, i2, (int) Math.min(f3, i3 > 0 ? 2.1474836E9f : i3), (int) f4);
                czaVar.h(this.b.getPaint().getColor());
                czaVar.t = dw3.c;
                int width = czaVar.getBounds().width() / bm.M(6.0f);
                byte b2 = cza.B;
                b = m4f.b(width * b2, b2, cza.A);
                stack = czaVar.c;
                czaVar.d = b;
                while (czaVar.h.size() + stack.size() < b) {
                    stack.push(new yya());
                }
                view = this.a;
                if (view != null) {
                    czaVar.i = view;
                }
                this.d.add(czaVar);
            }
        }
        czaVar = new cza();
        czaVar.y = false;
        arrayList = this.g;
        if (arrayList != null) {
        }
        czaVar.n = -1.0f;
        valueAnimator = czaVar.r;
        if (valueAnimator != null) {
        }
        czaVar.p = true;
        int max2 = (int) Math.max(f, this.e);
        int i22 = (int) f2;
        int i32 = this.f;
        czaVar.setBounds(max2, i22, (int) Math.min(f3, i32 > 0 ? 2.1474836E9f : i32), (int) f4);
        czaVar.h(this.b.getPaint().getColor());
        czaVar.t = dw3.c;
        int width2 = czaVar.getBounds().width() / bm.M(6.0f);
        byte b22 = cza.B;
        b = m4f.b(width2 * b22, b22, cza.A);
        stack = czaVar.c;
        czaVar.d = b;
        while (czaVar.h.size() + stack.size() < b) {
        }
        view = this.a;
        if (view != null) {
        }
        this.d.add(czaVar);
    }
}
