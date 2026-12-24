// default package

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class x71 {
    public float a;
    public float b;
    public int c;
    public StaticLayout d;
    public TextPaint e;
    public final ArrayList f = new ArrayList();
    public final AtomicReference g = new AtomicReference();
    public yn h;
    public final /* synthetic */ y71 i;

    public x71(y71 y71Var) {
        this.i = y71Var;
    }

    public final void a(int i, TextPaint textPaint, CharSequence charSequence) {
        this.e = textPaint;
        this.c = i;
        StaticLayout staticLayout = new StaticLayout(charSequence, textPaint, i, Layout.Alignment.ALIGN_CENTER, 1.1f, 0.0f, false);
        this.d = staticLayout;
        y71 y71Var = this.i;
        fi7 fi7Var = y71Var.i;
        ArrayList arrayList = this.f;
        if (fi7Var == null || !fi7Var.N0) {
            y8b.b(y71Var.a, staticLayout, -1, i, null, arrayList);
        } else {
            arrayList.clear();
        }
        this.h = co.update(0, (View) y71Var.a, false, this.h, this.d);
    }
}
