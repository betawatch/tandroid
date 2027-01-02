// default package

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class w51 {
    public float a;
    public float b;
    public int c;
    public StaticLayout d;
    public TextPaint e;
    public final ArrayList f = new ArrayList();
    public final AtomicReference g = new AtomicReference();
    public ln h;
    public final /* synthetic */ x51 i;

    public w51(x51 x51Var) {
        this.i = x51Var;
    }

    public final void a(int i, TextPaint textPaint, CharSequence charSequence) {
        this.e = textPaint;
        this.c = i;
        StaticLayout staticLayout = new StaticLayout(charSequence, textPaint, i, Layout.Alignment.ALIGN_CENTER, 1.1f, 0.0f, false);
        this.d = staticLayout;
        x51 x51Var = this.i;
        n57 n57Var = x51Var.i;
        ArrayList arrayList = this.f;
        if (n57Var == null || !n57Var.N0) {
            wna.b(x51Var.a, staticLayout, -1, i, null, arrayList);
        } else {
            arrayList.clear();
        }
        this.h = pn.update(0, (View) x51Var.a, false, this.h, this.d);
    }
}
