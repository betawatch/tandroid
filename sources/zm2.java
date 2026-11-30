// default package

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class zm2 extends FrameLayout {
    public final TextView a;
    public final wm2 b;
    public final EditTextBoldCursor c;
    public byte d;
    public boolean e;
    public final /* synthetic */ bn2 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zm2(bn2 bn2Var, Context context) {
        super(context);
        this.f = bn2Var;
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextColor(-1711276033);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(gl.o());
        addView(textView, que.d(-2, -2.0f, 3, 8.0f, 0.0f, 8.0f, 0.0f));
        wm2 wm2Var = new wm2(bn2Var, context);
        this.b = wm2Var;
        addView(wm2Var, que.d(-1, -1.0f, 3, 0.0f, 16.0f, 78.0f, 0.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.c = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 16.0f);
        editTextBoldCursor.setBackground(pqb.b0(gl.M(10.0f), 436207615));
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setTextColor(-1);
        editTextBoldCursor.setGravity(17);
        editTextBoldCursor.setSingleLine();
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setImeActionLabel(sc6.M0(2131751311, null), 6);
        byte b = 2;
        editTextBoldCursor.setInputType(2);
        editTextBoldCursor.setTypeface(gl.o());
        editTextBoldCursor.addTextChangedListener(new qy(this));
        editTextBoldCursor.setOnFocusChangeListener(new ts0(this, b));
        editTextBoldCursor.setOnEditorActionListener(new lh(b));
        addView(editTextBoldCursor, que.e(72, 36, 85));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(int i) {
        this.d = i;
        this.b.c = i;
        TextView textView = this.a;
        if (i == 0) {
            textView.setText(sc6.M0(2131747383, null).toUpperCase());
        } else if (i == 1) {
            textView.setText(sc6.M0(2131747385, null).toUpperCase());
        } else if (i == 2) {
            textView.setText(sc6.M0(2131747386, null).toUpperCase());
        }
        b();
    }

    public final void b() {
        this.e = true;
        wm2 wm2Var = this.b;
        wm2Var.d = en2.o(wm2Var.e.p1, ep7.d4);
        wm2Var.a();
        wm2Var.invalidate();
        EditTextBoldCursor editTextBoldCursor = this.c;
        int selectionStart = editTextBoldCursor.getSelectionStart();
        int selectionEnd = editTextBoldCursor.getSelectionEnd();
        byte b = this.d;
        bn2 bn2Var = this.f;
        if (b == 0) {
            editTextBoldCursor.setText(String.valueOf(Color.red(bn2Var.p1)));
        } else if (b == 1) {
            editTextBoldCursor.setText(String.valueOf(Color.green(bn2Var.p1)));
        } else if (b == 2) {
            editTextBoldCursor.setText(String.valueOf(Color.blue(bn2Var.p1)));
        }
        editTextBoldCursor.setSelection(selectionStart, selectionEnd);
        this.e = false;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(52.0f), TLObject.FLAG_30));
    }
}
