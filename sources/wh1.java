// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class wh1 extends tj6 {
    public final /* synthetic */ byte P;
    public final /* synthetic */ Object Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wh1(byte b, Context context, Object obj) {
        super(context, null);
        this.P = b;
        this.Q = obj;
    }

    @Override // tj6
    public final int a() {
        switch (this.P) {
            case 4:
                return ((UndoView) this.Q).a;
            default:
                return super.a();
        }
    }

    @Override // tj6
    public final int c() {
        switch (this.P) {
            case 3:
                Integer num = ((m4c) this.Q).d;
                if (num == null) {
                    break;
                } else {
                    break;
                }
        }
        return super.c();
    }

    @Override // tj6, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.P;
        Object obj = this.Q;
        switch (b) {
            case 2:
                super.onDraw(canvas);
                ((hl2) obj).f();
                break;
            case 3:
                m4c m4cVar = (m4c) obj;
                m4cVar.b();
                super.onDraw(canvas);
                m4cVar.a();
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [android.widget.TextView, java.lang.Object, tj6, wh1] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v3, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v6, types: [android.text.SpannableStringBuilder] */
    @Override // tj6, android.widget.TextView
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
                        charSequence.setSpan(new dx4(d7c.j7, ((xh1) obj).e.getResourceProvider()), 0, indexOf, 33);
                    }
                    vrc[] vrcVarArr = (vrc[]) charSequence.getSpans(0, charSequence.length(), vrc.class);
                    while (i < vrcVarArr.length) {
                        charSequence.setSpan(new y51(this, (byte) 1), charSequence.getSpanStart(vrcVarArr[i]), charSequence.getSpanEnd(vrcVarArr[i]), 33);
                        charSequence.removeSpan(vrcVarArr[i]);
                        i++;
                    }
                }
                super.setText(charSequence, bufferType);
                break;
            case 1:
                jl1 jl1Var = (jl1) obj;
                if (charSequence != 0) {
                    charSequence = cn.W2(charSequence.toString());
                    int indexOf2 = charSequence.toString().indexOf(10);
                    if (indexOf2 >= 0) {
                        charSequence.replace(indexOf2, indexOf2 + 1, " ");
                        charSequence.setSpan(new dx4(d7c.j7, jl1Var.getResourceProvider()), 0, indexOf2, 33);
                    }
                    vrc[] vrcVarArr2 = (vrc[]) charSequence.getSpans(0, charSequence.length(), vrc.class);
                    EditTextBoldCursor editTextBoldCursor = jl1Var.x;
                    String obj2 = (editTextBoldCursor == null || editTextBoldCursor.getText() == null) ? "" : jl1Var.x.getText().toString();
                    while (i < vrcVarArr2.length) {
                        charSequence.setSpan(new q1((Object) this, (Object) obj2, (byte) 2), charSequence.getSpanStart(vrcVarArr2[i]), charSequence.getSpanEnd(vrcVarArr2[i]), 33);
                        charSequence.removeSpan(vrcVarArr2[i]);
                        i++;
                    }
                }
                super.setText(charSequence, bufferType);
                break;
            case 2:
                super.setText(s24.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), bufferType);
                break;
            default:
                super.setText(charSequence, bufferType);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wh1(m4c m4cVar, Context context, qj6 qj6Var, z6c z6cVar) {
        super(context, qj6Var, z6cVar);
        this.P = (byte) 3;
        this.Q = m4cVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wh1(UndoView undoView, Context context, z6c z6cVar) {
        super(context, z6cVar);
        this.P = (byte) 4;
        this.Q = undoView;
    }
}
