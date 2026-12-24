// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class yh1 extends vj6 {
    public final /* synthetic */ byte P;
    public final /* synthetic */ Object Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yh1(byte b, Context context, Object obj) {
        super(context, null);
        this.P = b;
        this.Q = obj;
    }

    @Override // vj6
    public final int a() {
        switch (this.P) {
            case 4:
                return ((UndoView) this.Q).a;
            default:
                return super.a();
        }
    }

    @Override // vj6
    public final int c() {
        switch (this.P) {
            case 3:
                Integer num = ((s5c) this.Q).d;
                if (num == null) {
                    break;
                } else {
                    break;
                }
        }
        return super.c();
    }

    @Override // vj6, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.P;
        Object obj = this.Q;
        switch (b) {
            case 2:
                super.onDraw(canvas);
                ((jl2) obj).f();
                break;
            case 3:
                s5c s5cVar = (s5c) obj;
                s5cVar.b();
                super.onDraw(canvas);
                s5cVar.a();
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [android.widget.TextView, java.lang.Object, vj6, yh1] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v3, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v6, types: [android.text.SpannableStringBuilder] */
    @Override // vj6, android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        byte b = this.P;
        Object obj = this.Q;
        int i = 0;
        switch (b) {
            case 0:
                if (charSequence != 0) {
                    charSequence = cn.W2(charSequence.toString());
                    int indexOf = charSequence.toString().indexOf(10);
                    if (indexOf >= 0) {
                        charSequence.replace(indexOf, indexOf + 1, " ");
                        charSequence.setSpan(new fx4(l8c.j7, ((zh1) obj).e.getResourceProvider()), 0, indexOf, 33);
                    }
                    etc[] etcVarArr = (etc[]) charSequence.getSpans(0, charSequence.length(), etc.class);
                    while (i < etcVarArr.length) {
                        charSequence.setSpan(new a61(this, (byte) 1), charSequence.getSpanStart(etcVarArr[i]), charSequence.getSpanEnd(etcVarArr[i]), 33);
                        charSequence.removeSpan(etcVarArr[i]);
                        i++;
                    }
                }
                super.setText(charSequence, bufferType);
                break;
            case 1:
                ll1 ll1Var = (ll1) obj;
                if (charSequence != 0) {
                    charSequence = cn.W2(charSequence.toString());
                    int indexOf2 = charSequence.toString().indexOf(10);
                    if (indexOf2 >= 0) {
                        charSequence.replace(indexOf2, indexOf2 + 1, " ");
                        charSequence.setSpan(new fx4(l8c.j7, ll1Var.getResourceProvider()), 0, indexOf2, 33);
                    }
                    etc[] etcVarArr2 = (etc[]) charSequence.getSpans(0, charSequence.length(), etc.class);
                    EditTextBoldCursor editTextBoldCursor = ll1Var.x;
                    String obj2 = (editTextBoldCursor == null || editTextBoldCursor.getText() == null) ? "" : ll1Var.x.getText().toString();
                    while (i < etcVarArr2.length) {
                        charSequence.setSpan(new q1((Object) this, (Object) obj2, (byte) 2), charSequence.getSpanStart(etcVarArr2[i]), charSequence.getSpanEnd(etcVarArr2[i]), 33);
                        charSequence.removeSpan(etcVarArr2[i]);
                        i++;
                    }
                }
                super.setText(charSequence, bufferType);
                break;
            case 2:
                super.setText(u24.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), bufferType);
                break;
            default:
                super.setText(charSequence, bufferType);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yh1(s5c s5cVar, Context context, sj6 sj6Var, h8c h8cVar) {
        super(context, sj6Var, h8cVar);
        this.P = (byte) 3;
        this.Q = s5cVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yh1(UndoView undoView, Context context, h8c h8cVar) {
        super(context, h8cVar);
        this.P = (byte) 4;
        this.Q = undoView;
    }
}
