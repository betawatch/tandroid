// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class vf1 extends oa6 {
    public final /* synthetic */ byte M;
    public final /* synthetic */ Object N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vf1(byte b, Context context, Object obj) {
        super(context, null);
        this.M = b;
        this.N = obj;
    }

    @Override // oa6
    public final int a() {
        switch (this.M) {
            case 4:
                return ((UndoView) this.N).a;
            default:
                return super.a();
        }
    }

    @Override // oa6
    public final int c() {
        switch (this.M) {
            case 3:
                Integer num = ((grb) this.N).d;
                if (num == null) {
                    break;
                } else {
                    break;
                }
        }
        return super.c();
    }

    @Override // oa6, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.M;
        Object obj = this.N;
        switch (b) {
            case 2:
                super.onDraw(canvas);
                ((ji2) obj).f();
                break;
            case 3:
                grb grbVar = (grb) obj;
                grbVar.b();
                super.onDraw(canvas);
                grbVar.a();
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [android.widget.TextView, java.lang.Object, oa6, vf1] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v3, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v6, types: [android.text.SpannableStringBuilder] */
    @Override // oa6, android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        byte b = this.M;
        Object obj = this.N;
        int i = 0;
        switch (b) {
            case 0:
                if (charSequence != 0) {
                    charSequence = pl.U2(charSequence.toString());
                    int indexOf = charSequence.toString().indexOf(10);
                    if (indexOf >= 0) {
                        charSequence.replace(indexOf, indexOf + 1, " ");
                        charSequence.setSpan(new br4(wtb.p7, ((wf1) obj).e.getResourceProvider()), 0, indexOf, 33);
                    }
                    zdc[] zdcVarArr = (zdc[]) charSequence.getSpans(0, charSequence.length(), zdc.class);
                    while (i < zdcVarArr.length) {
                        charSequence.setSpan(new z31(this, (byte) 1), charSequence.getSpanStart(zdcVarArr[i]), charSequence.getSpanEnd(zdcVarArr[i]), 33);
                        charSequence.removeSpan(zdcVarArr[i]);
                        i++;
                    }
                }
                super.setText(charSequence, bufferType);
                break;
            case 1:
                ij1 ij1Var = (ij1) obj;
                if (charSequence != 0) {
                    charSequence = pl.U2(charSequence.toString());
                    int indexOf2 = charSequence.toString().indexOf(10);
                    if (indexOf2 >= 0) {
                        charSequence.replace(indexOf2, indexOf2 + 1, " ");
                        charSequence.setSpan(new br4(wtb.p7, ij1Var.getResourceProvider()), 0, indexOf2, 33);
                    }
                    zdc[] zdcVarArr2 = (zdc[]) charSequence.getSpans(0, charSequence.length(), zdc.class);
                    EditTextBoldCursor editTextBoldCursor = ij1Var.y;
                    String obj2 = (editTextBoldCursor == null || editTextBoldCursor.getText() == null) ? "" : ij1Var.y.getText().toString();
                    while (i < zdcVarArr2.length) {
                        charSequence.setSpan(new r1((Object) this, (Object) obj2, (byte) 2), charSequence.getSpanStart(zdcVarArr2[i]), charSequence.getSpanEnd(zdcVarArr2[i]), 33);
                        charSequence.removeSpan(zdcVarArr2[i]);
                        i++;
                    }
                }
                super.setText(charSequence, bufferType);
                break;
            case 2:
                super.setText(tx3.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), bufferType);
                break;
            default:
                super.setText(charSequence, bufferType);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vf1(grb grbVar, Context context, la6 la6Var, stb stbVar) {
        super(context, la6Var, stbVar);
        this.M = (byte) 3;
        this.N = grbVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vf1(UndoView undoView, Context context, stb stbVar) {
        super(context, stbVar);
        this.M = (byte) 4;
        this.N = undoView;
    }
}
