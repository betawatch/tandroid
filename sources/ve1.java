// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ve1 extends v86 {
    public final /* synthetic */ byte M;
    public final /* synthetic */ Object N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ve1(byte b, Context context, Object obj) {
        super(context, null);
        this.M = b;
        this.N = obj;
    }

    @Override // v86
    public final int a() {
        switch (this.M) {
            case 4:
                return ((UndoView) this.N).a;
            default:
                return super.a();
        }
    }

    @Override // v86
    public final int c() {
        switch (this.M) {
            case 3:
                Integer num = ((fpb) this.N).d;
                if (num == null) {
                    break;
                } else {
                    break;
                }
        }
        return super.c();
    }

    @Override // v86, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.M;
        Object obj = this.N;
        switch (b) {
            case 2:
                super.onDraw(canvas);
                ((ch2) obj).f();
                break;
            case 3:
                fpb fpbVar = (fpb) obj;
                fpbVar.b();
                super.onDraw(canvas);
                fpbVar.a();
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [android.widget.TextView, java.lang.Object, v86, ve1] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v3, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v6, types: [android.text.SpannableStringBuilder] */
    @Override // v86, android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        byte b = this.M;
        Object obj = this.N;
        int i = 0;
        switch (b) {
            case 0:
                if (charSequence != 0) {
                    charSequence = hl.T2(charSequence.toString());
                    int indexOf = charSequence.toString().indexOf(10);
                    if (indexOf >= 0) {
                        charSequence.replace(indexOf, indexOf + 1, " ");
                        charSequence.setSpan(new kp4(xrb.p7, ((we1) obj).e.getResourceProvider()), 0, indexOf, 33);
                    }
                    xbc[] xbcVarArr = (xbc[]) charSequence.getSpans(0, charSequence.length(), xbc.class);
                    while (i < xbcVarArr.length) {
                        charSequence.setSpan(new b31(this, (byte) 1), charSequence.getSpanStart(xbcVarArr[i]), charSequence.getSpanEnd(xbcVarArr[i]), 33);
                        charSequence.removeSpan(xbcVarArr[i]);
                        i++;
                    }
                }
                super.setText(charSequence, bufferType);
                break;
            case 1:
                ii1 ii1Var = (ii1) obj;
                if (charSequence != 0) {
                    charSequence = hl.T2(charSequence.toString());
                    int indexOf2 = charSequence.toString().indexOf(10);
                    if (indexOf2 >= 0) {
                        charSequence.replace(indexOf2, indexOf2 + 1, " ");
                        charSequence.setSpan(new kp4(xrb.p7, ii1Var.getResourceProvider()), 0, indexOf2, 33);
                    }
                    xbc[] xbcVarArr2 = (xbc[]) charSequence.getSpans(0, charSequence.length(), xbc.class);
                    EditTextBoldCursor editTextBoldCursor = ii1Var.y;
                    String obj2 = (editTextBoldCursor == null || editTextBoldCursor.getText() == null) ? "" : ii1Var.y.getText().toString();
                    while (i < xbcVarArr2.length) {
                        charSequence.setSpan(new r1((Object) this, (Object) obj2, (byte) 2), charSequence.getSpanStart(xbcVarArr2[i]), charSequence.getSpanEnd(xbcVarArr2[i]), 33);
                        charSequence.removeSpan(xbcVarArr2[i]);
                        i++;
                    }
                }
                super.setText(charSequence, bufferType);
                break;
            case 2:
                super.setText(bw3.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), bufferType);
                break;
            default:
                super.setText(charSequence, bufferType);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ve1(fpb fpbVar, Context context, s86 s86Var, trb trbVar) {
        super(context, s86Var, trbVar);
        this.M = (byte) 3;
        this.N = fpbVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ve1(UndoView undoView, Context context, trb trbVar) {
        super(context, trbVar);
        this.M = (byte) 4;
        this.N = undoView;
    }
}
