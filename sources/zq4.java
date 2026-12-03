// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public class zq4 extends CharacterStyle implements UpdateAppearance {
    public int a;
    public int b;
    public float c;
    public final rtb d;

    public zq4(int i, rtb rtbVar) {
        this.c = 1.0f;
        this.b = i;
        this.d = rtbVar;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        this.a = wtb.p1(this.c, wtb.v0(this.b, this.d));
        int color = textPaint.getColor();
        int i = this.a;
        if (color != i) {
            textPaint.setColor(i);
        }
    }

    public zq4(int i) {
        this(i, null);
    }
}
