// default package

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class x61 {
    public float a;
    public float b;
    public int c;
    public StaticLayout d;
    public TextPaint e;
    public final ArrayList f = new ArrayList();
    public final AtomicReference g = new AtomicReference();
    public ym h;
    public final /* synthetic */ y61 i;

    public x61(y61 y61Var) {
        this.i = y61Var;
    }

    public final void a(int i, TextPaint textPaint, CharSequence charSequence) {
        this.e = textPaint;
        this.c = i;
        StaticLayout staticLayout = new StaticLayout(charSequence, textPaint, i, Layout.Alignment.ALIGN_CENTER, 1.1f, 0.0f, false);
        this.d = staticLayout;
        y61 y61Var = this.i;
        ug7 ug7Var = y61Var.i;
        ArrayList arrayList = this.f;
        if (ug7Var == null || !ug7Var.N0) {
            b7b.b(y61Var.a, staticLayout, -1, i, null, arrayList);
        } else {
            arrayList.clear();
        }
        this.h = cn.update(0, (View) y61Var.a, false, this.h, this.d);
    }
}
