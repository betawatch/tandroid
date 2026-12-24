// default package

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class zf1 extends FrameLayout implements h0c {
    public final EditTextBoldCursor a;
    public final TextView b;
    public final /* synthetic */ fg1 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zf1(fg1 fg1Var, Activity activity) {
        super(activity);
        this.c = fg1Var;
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(getContext());
        this.a = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 17.0f);
        r1c.D(editTextBoldCursor, p0c.B6, null);
        int i = p0c.A6;
        r1c.X(editTextBoldCursor, i, null);
        editTextBoldCursor.setBackgroundDrawable(null);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setSingleLine(true);
        byte b = 5;
        editTextBoldCursor.setGravity((wi6.a0 ? 5 : 3) | 48);
        editTextBoldCursor.setInputType(180224);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setHint(wi6.M0(2131743125, null));
        r1c.l(editTextBoldCursor, 30, i, null);
        editTextBoldCursor.setCursorSize(bm.M(19.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setOnEditorActionListener(new t6(this, (byte) 4));
        String str = fg1Var.r;
        long j = fg1Var.y;
        editTextBoldCursor.setText(str);
        editTextBoldCursor.addTextChangedListener(new d7(this, b));
        if (j != 0) {
            editTextBoldCursor.setEnabled(false);
        }
        TextView textView = new TextView(getContext());
        this.b = textView;
        textView.setMaxLines(1);
        textView.setLines(1);
        textView.setPadding(0, 0, 0, 0);
        textView.setSingleLine(true);
        textView.setText(fg1Var.getMessagesController().P2 + "/");
        textView.setTextSize(1, 17.0f);
        r1c.X(textView, i, null);
        textView.setGravity((wi6.a0 ? 5 : 3) | 48);
        textView.setTranslationY(-bm.M(3.0f));
        linearLayout.addView(textView, n6f.q(-2, -2, 0.0f, 16, 21, 15, 0, 15));
        linearLayout.addView(editTextBoldCursor, n6f.q(-2, -2, 1.0f, 16, 0, 15, 21, 15));
        addView(linearLayout, n6f.e(-1, -1, 48));
        if (j != 0) {
            editTextBoldCursor.setAlpha(0.6f);
            textView.setAlpha(0.6f);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(50.0f), TLObject.FLAG_30));
    }

    @Override // h0c
    public final void updateColors() {
        try {
            this.a.setCursorColor(p0c.v0(null, p0c.A6, false));
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
    }
}
