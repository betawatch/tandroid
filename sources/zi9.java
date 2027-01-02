// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Editable;
import android.text.style.ReplacementSpan;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class zi9 extends ReplacementSpan {
    public final yrc a;
    public zj9 b;
    public View c;
    public int d = yhf.w0;
    public ave e;

    public zi9(yrc yrcVar) {
        this.a = yrcVar;
    }

    public static boolean c(bxb bxbVar) {
        return (bxbVar instanceof ixb) || (bxbVar instanceof exb) || (bxbVar instanceof kxb);
    }

    public final void a(int i, ave aveVar, View view) {
        View view2;
        zj9 zj9Var = this.b;
        if (zj9Var != null && (view2 = this.c) != null) {
            zj9Var.h = null;
            zj9Var.a.a.f(view2);
        }
        this.c = view;
        this.d = i;
        this.e = aveVar;
        this.b = null;
        b();
    }

    public final zj9 b() {
        if (this.b == null) {
            int i = this.d;
            int M = pm.M(240.0f);
            zj9 zj9Var = new zj9(new al9(i, M, this.e), M, this.a, Boolean.FALSE);
            this.b = zj9Var;
            View view = this.c;
            if (view != null) {
                zj9Var.a(view);
            }
        }
        return this.b;
    }

    public final void d(Editable editable) {
        int spanStart = editable.getSpanStart(this);
        int spanEnd = editable.getSpanEnd(this);
        if (spanStart < 0 || spanEnd <= spanStart) {
            return;
        }
        for (ReplacementSpan replacementSpan : (ReplacementSpan[]) editable.getSpans(spanStart, spanEnd, ReplacementSpan.class)) {
            if (replacementSpan != this) {
                int spanStart2 = editable.getSpanStart(replacementSpan);
                int spanEnd2 = editable.getSpanEnd(replacementSpan);
                if (spanStart2 < spanEnd && spanEnd2 > spanStart) {
                    editable.removeSpan(replacementSpan);
                }
            }
        }
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        b().draw(canvas, charSequence, i, i2, f, i3, i4, i5, paint);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        return b().getSize(paint, charSequence, i, i2, fontMetricsInt);
    }
}
