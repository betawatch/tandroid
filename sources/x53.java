// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.os.Build;
import android.text.InputFilter;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.GestureDetector;
import android.view.Menu;
import android.view.MotionEvent;
import java.util.HashSet;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class x53 extends lu3 implements qrb {
    public final trb f2;
    public final bj4 g2;
    public Runnable h2;
    public int i2;

    public x53(int i, trb trbVar, Context context) {
        super(context, trbVar);
        this.f2 = trbVar;
        this.g2 = new bj4(getContext(), new w53());
        setBackground(null);
        setIncludeFontPadding(true);
        setShowSoftInputOnFocus(false);
        setSingleLine(false);
        setMaxLines(50);
        this.i2 = i;
        setFilters(new InputFilter[]{new InputFilter.LengthFilter(i)});
        setTextSize(1, 22.0f);
        setGravity(80);
        setPadding(hl.M(18.0f), hl.M(4.0f), hl.M(18.0f), hl.M(12.0f));
        vsb.X(this, xrb.Le, trbVar);
        vsb.G(this, xrb.Yc, trbVar);
        vsb.C(this, xrb.lg, trbVar);
        int i2 = xrb.Me;
        vsb.l(this, 34, i2, trbVar);
        vsb.D(this, i2, trbVar);
        vsb.l(this, 30, xrb.Ne, trbVar);
        vsb.l(this, 36, xrb.mg, trbVar);
        if (Build.VERSION.SDK_INT >= 28) {
            setFallbackLineSpacing(false);
        }
        setOnFocusChangeListener(new ts0((x82) this, (byte) 4));
        setTextIsSelectable(true);
        setLongClickable(false);
        setFocusableInTouchMode(false);
    }

    public final void J() {
        setLongClickable(false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(getText());
        if (((qa[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), qa.class)).length == 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x");
            qa qaVar = new qa(this.f2);
            ValueAnimator ofInt = ValueAnimator.ofInt(qaVar.f, lq7.d4);
            ofInt.addUpdateListener(new pa(qaVar, this, (byte) 0));
            ofInt.setDuration(200L);
            ofInt.start();
            spannableStringBuilder2.setSpan(qaVar, 0, spannableStringBuilder2.length(), 33);
            setText(getText().append((CharSequence) spannableStringBuilder2));
        }
    }

    public final void K(boolean z) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(getText());
        for (qa qaVar : (qa[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), qa.class)) {
            mv2 mv2Var = new mv2(this, qaVar, (byte) 23);
            if (z) {
                setCursorVisible(false);
                ValueAnimator ofInt = ValueAnimator.ofInt(qaVar.f, 0);
                ofInt.addUpdateListener(new pa(qaVar, this, (byte) 1));
                ofInt.addListener(new h0(mv2Var, (byte) 4));
                ofInt.setDuration(200L);
                ofInt.start();
            } else {
                mv2Var.run();
            }
        }
    }

    @Override // pu3, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!((GestureDetector) this.g2.b).onTouchEvent(motionEvent) || isLongClickable()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    public int getEditTextSelectionEnd() {
        int selectionEnd = getSelectionEnd();
        if (selectionEnd < 0) {
            return 0;
        }
        return selectionEnd;
    }

    public int getEditTextSelectionStart() {
        int selectionStart = getSelectionStart();
        if (selectionStart < 0) {
            return 0;
        }
        return selectionStart;
    }

    public Paint.FontMetricsInt getFontMetricsInt() {
        return getPaint().getFontMetricsInt();
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public final void o(ActionMode actionMode, Menu menu) {
        menu.clear();
        menu.add(R.id.menu_delete, R.id.menu_delete, 0, xd6.M0(2131751555, null));
    }

    @Override // pu3, android.widget.TextView
    public final void onSelectionChanged(int i, int i2) {
        super.onSelectionChanged(i, i2);
        if (!hasSelection() || ((qa[]) getText().getSpans(i, i2, qa.class)).length == 0) {
            return;
        }
        setSelection(i, i2 - 1);
    }

    public void setMaxLength(int i) {
        if (this.i2 != i) {
            this.i2 = i;
            setFilters(new InputFilter[]{new InputFilter.LengthFilter(i)});
        }
    }

    public void setOnFocused(Runnable runnable) {
        this.h2 = runnable;
    }

    @Override // qrb
    public final void updateColors() {
        trb trbVar = this.f2;
        try {
            setHintColor(xrb.v0(xrb.Me, trbVar));
            setCursorColor(xrb.v0(xrb.Ne, trbVar));
            setHandlesColor(xrb.v0(xrb.mg, trbVar));
            invalidate();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
    }
}
