// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class wf1 extends aa6 {
    public final /* synthetic */ byte P;
    public final /* synthetic */ Object Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wf1(byte b, Context context, Object obj) {
        super(context, null);
        this.P = b;
        this.Q = obj;
    }

    @Override // aa6
    public final int a() {
        switch (this.P) {
            case 4:
                return ((UndoView) this.Q).a;
            default:
                return super.a();
        }
    }

    @Override // aa6
    public final int c() {
        switch (this.P) {
            case 3:
                Integer num = ((hse) this.Q).d;
                if (num == null) {
                    break;
                } else {
                    break;
                }
        }
        return super.c();
    }

    @Override // aa6, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.P;
        Object obj = this.Q;
        switch (b) {
            case 2:
                super.onDraw(canvas);
                ((bh2) obj).f();
                break;
            case 3:
                hse hseVar = (hse) obj;
                hseVar.b();
                super.onDraw(canvas);
                hseVar.a();
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [aa6, android.widget.TextView, java.lang.Object, wf1] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v3, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v6, types: [android.text.SpannableStringBuilder] */
    @Override // aa6, android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        byte b = this.P;
        Object obj = this.Q;
        int i = 0;
        switch (b) {
            case 0:
                if (charSequence != 0) {
                    charSequence = pm.X2(charSequence.toString());
                    int indexOf = charSequence.toString().indexOf(10);
                    if (indexOf >= 0) {
                        charSequence.replace(indexOf, indexOf + 1, " ");
                        charSequence.setSpan(new nq4(ave.j7, ((xf1) obj).e.getResourceProvider()), 0, indexOf, 33);
                    }
                    xef[] xefVarArr = (xef[]) charSequence.getSpans(0, charSequence.length(), xef.class);
                    while (i < xefVarArr.length) {
                        charSequence.setSpan(new g41(this, (byte) 1), charSequence.getSpanStart(xefVarArr[i]), charSequence.getSpanEnd(xefVarArr[i]), 33);
                        charSequence.removeSpan(xefVarArr[i]);
                        i++;
                    }
                }
                super.setText(charSequence, bufferType);
                break;
            case 1:
                ej1 ej1Var = (ej1) obj;
                if (charSequence != 0) {
                    charSequence = pm.X2(charSequence.toString());
                    int indexOf2 = charSequence.toString().indexOf(10);
                    if (indexOf2 >= 0) {
                        charSequence.replace(indexOf2, indexOf2 + 1, " ");
                        charSequence.setSpan(new nq4(ave.j7, ej1Var.getResourceProvider()), 0, indexOf2, 33);
                    }
                    xef[] xefVarArr2 = (xef[]) charSequence.getSpans(0, charSequence.length(), xef.class);
                    EditTextBoldCursor editTextBoldCursor = ej1Var.x;
                    String obj2 = (editTextBoldCursor == null || editTextBoldCursor.getText() == null) ? "" : ej1Var.x.getText().toString();
                    while (i < xefVarArr2.length) {
                        charSequence.setSpan(new q1((Object) this, (Object) obj2, (byte) 2), charSequence.getSpanStart(xefVarArr2[i]), charSequence.getSpanEnd(xefVarArr2[i]), 33);
                        charSequence.removeSpan(xefVarArr2[i]);
                        i++;
                    }
                }
                super.setText(charSequence, bufferType);
                break;
            case 2:
                super.setText(wx3.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), bufferType);
                break;
            default:
                super.setText(charSequence, bufferType);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wf1(hse hseVar, Context context, x96 x96Var, wue wueVar) {
        super(context, x96Var, wueVar);
        this.P = (byte) 3;
        this.Q = hseVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wf1(UndoView undoView, Context context, wue wueVar) {
        super(context, wueVar);
        this.P = (byte) 4;
        this.Q = undoView;
    }
}
