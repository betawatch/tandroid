// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ve1 extends s76 {
    public final /* synthetic */ byte M;
    public final /* synthetic */ Object N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ve1(byte b, Context context, Object obj) {
        super(context, null);
        this.M = b;
        this.N = obj;
    }

    @Override // s76
    public final int a() {
        switch (this.M) {
            case 4:
                return ((UndoView) this.N).a;
            default:
                return super.a();
        }
    }

    @Override // s76
    public final int c() {
        switch (this.M) {
            case 3:
                Integer num = ((xnb) this.N).d;
                if (num == null) {
                    break;
                } else {
                    break;
                }
        }
        return super.c();
    }

    @Override // s76, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.M;
        Object obj = this.N;
        switch (b) {
            case 2:
                super.onDraw(canvas);
                ((bh2) obj).f();
                break;
            case 3:
                xnb xnbVar = (xnb) obj;
                xnbVar.b();
                super.onDraw(canvas);
                xnbVar.a();
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [android.widget.TextView, java.lang.Object, s76, ve1] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v3, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v6, types: [android.text.SpannableStringBuilder] */
    @Override // s76, android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        byte b = this.M;
        Object obj = this.N;
        int i = 0;
        switch (b) {
            case 0:
                if (charSequence != 0) {
                    charSequence = gl.T2(charSequence.toString());
                    int indexOf = charSequence.toString().indexOf(10);
                    if (indexOf >= 0) {
                        charSequence.replace(indexOf, indexOf + 1, " ");
                        charSequence.setSpan(new fp4(pqb.p7, ((we1) obj).e.getResourceProvider()), 0, indexOf, 33);
                    }
                    qac[] qacVarArr = (qac[]) charSequence.getSpans(0, charSequence.length(), qac.class);
                    while (i < qacVarArr.length) {
                        charSequence.setSpan(new b31(this, (byte) 1), charSequence.getSpanStart(qacVarArr[i]), charSequence.getSpanEnd(qacVarArr[i]), 33);
                        charSequence.removeSpan(qacVarArr[i]);
                        i++;
                    }
                }
                super.setText(charSequence, bufferType);
                break;
            case 1:
                ii1 ii1Var = (ii1) obj;
                if (charSequence != 0) {
                    charSequence = gl.T2(charSequence.toString());
                    int indexOf2 = charSequence.toString().indexOf(10);
                    if (indexOf2 >= 0) {
                        charSequence.replace(indexOf2, indexOf2 + 1, " ");
                        charSequence.setSpan(new fp4(pqb.p7, ii1Var.getResourceProvider()), 0, indexOf2, 33);
                    }
                    qac[] qacVarArr2 = (qac[]) charSequence.getSpans(0, charSequence.length(), qac.class);
                    EditTextBoldCursor editTextBoldCursor = ii1Var.y;
                    String obj2 = (editTextBoldCursor == null || editTextBoldCursor.getText() == null) ? "" : ii1Var.y.getText().toString();
                    while (i < qacVarArr2.length) {
                        charSequence.setSpan(new r1((Object) this, (Object) obj2, (byte) 2), charSequence.getSpanStart(qacVarArr2[i]), charSequence.getSpanEnd(qacVarArr2[i]), 33);
                        charSequence.removeSpan(qacVarArr2[i]);
                        i++;
                    }
                }
                super.setText(charSequence, bufferType);
                break;
            case 2:
                super.setText(yv3.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), bufferType);
                break;
            default:
                super.setText(charSequence, bufferType);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ve1(xnb xnbVar, Context context, p76 p76Var, kqb kqbVar) {
        super(context, p76Var, kqbVar);
        this.M = (byte) 3;
        this.N = xnbVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ve1(UndoView undoView, Context context, kqb kqbVar) {
        super(context, kqbVar);
        this.M = (byte) 4;
        this.N = undoView;
    }
}
