// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class yw4 extends CharacterStyle implements UpdateAppearance {
    public int a;
    public int b;
    public float c;
    public final bqd d;

    public yw4(int i, bqd bqdVar) {
        this.c = 1.0f;
        this.b = i;
        this.d = bqdVar;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        this.a = fqd.q1(this.c, fqd.u0(this.b, this.d));
        int color = textPaint.getColor();
        int i = this.a;
        if (color != i) {
            textPaint.setColor(i);
        }
    }

    public yw4(int i) {
        this(i, null);
    }
}
